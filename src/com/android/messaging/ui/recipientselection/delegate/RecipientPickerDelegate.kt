package com.android.messaging.ui.recipientselection.delegate

import androidx.lifecycle.SavedStateHandle
import com.android.messaging.data.contact.formatter.ContactDestinationFormatter
import com.android.messaging.data.contact.model.Contact
import com.android.messaging.data.contact.model.ContactsContinuation
import com.android.messaging.data.contact.model.ContactsPage
import com.android.messaging.data.contact.repository.ContactsRepository
import com.android.messaging.data.phone.formatter.PhoneNumberFormatter
import com.android.messaging.di.core.DefaultDispatcher
import com.android.messaging.domain.contacts.usecase.IsReadContactsPermissionGranted
import com.android.messaging.sms.MmsSmsUtils
import com.android.messaging.ui.contact.mapper.ContactUiModelMapper
import com.android.messaging.ui.contact.model.ContactDestinationUiModel
import com.android.messaging.ui.contact.model.ContactUiModel
import com.android.messaging.ui.recipientselection.model.picker.RecipientPickerListItem
import com.android.messaging.ui.recipientselection.model.picker.RecipientPickerUiState
import com.android.messaging.util.PhoneUtils
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal interface RecipientPickerDelegate {
    val state: StateFlow<RecipientPickerUiState>

    fun bind(scope: CoroutineScope)

    fun onLoadMore()

    fun onExcludedDestinationsChanged(destinations: Set<String>)

    fun onQueryChanged(query: String)

    fun clearQuery()

    fun refresh()
}

internal class RecipientPickerDelegateImpl @Inject constructor(
    private val contactDestinationFormatter: ContactDestinationFormatter,
    private val phoneNumberFormatter: PhoneNumberFormatter,
    private val contactUiModelMapper: ContactUiModelMapper,
    private val contactsRepository: ContactsRepository,
    private val isReadContactsPermissionGranted: IsReadContactsPermissionGranted,
    private val savedStateHandle: SavedStateHandle,
    @param:DefaultDispatcher
    private val defaultDispatcher: CoroutineDispatcher,
) : RecipientPickerDelegate {

    private val queryFlow = MutableStateFlow(
        value = savedStateHandle.get<String>(SEARCH_QUERY_KEY).orEmpty(),
    )
    private val excludedDestinationsFlow = MutableStateFlow<Set<String>>(
        value = emptySet(),
    )
    private val refreshTriggers = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    private val _state = MutableStateFlow(
        value = RecipientPickerUiState(
            query = queryFlow.value,
            isLoading = false,
        ),
    )

    override val state = _state.asStateFlow()

    private var boundScope: CoroutineScope? = null

    private var searchSession = ContactSearchSession(
        query = queryFlow.value,
        hasCompletedInitialLoad = false,
        continuation = null,
    )

    private val searchSessionMutex = Mutex()

    override fun bind(scope: CoroutineScope) {
        if (boundScope != null) {
            return
        }

        boundScope = scope

        scope.launch(defaultDispatcher) {
            combine(
                queryFlow,
                excludedDestinationsFlow,
                refreshTriggers.onStart { emit(Unit) },
            ) { query, excludedDestinations, _ ->
                SearchInputs(
                    query = query,
                    excludedDestinations = excludedDestinations,
                )
            }.collectLatest { searchInputs ->
                handleSearchInputsChanged(searchInputs = searchInputs)
            }
        }
    }

    override fun onLoadMore() {
        boundScope?.launch(defaultDispatcher) {
            val loadMoreRequest = createLoadMoreRequest() ?: return@launch
            loadMore(request = loadMoreRequest)
        }
    }

    override fun onExcludedDestinationsChanged(destinations: Set<String>) {
        val canonicalDestinations = destinations
            .asSequence()
            .map { contactDestinationFormatter.canonicalize(value = it) }
            .filter { it.isNotEmpty() }
            .toSet()

        excludedDestinationsFlow.value = canonicalDestinations
    }

    override fun onQueryChanged(query: String) {
        updateQueryInState(query = query)

        if (query != queryFlow.value) {
            queryFlow.value = query
            savedStateHandle[SEARCH_QUERY_KEY] = query
        }
    }

    override fun clearQuery() {
        if (queryFlow.value.isNotEmpty()) {
            onQueryChanged(query = "")
        }
    }

    override fun refresh() {
        refreshTriggers.tryEmit(Unit)
    }

    private suspend fun handleSearchInputsChanged(searchInputs: SearchInputs) {
        if (!isReadContactsPermissionGranted()) {
            applyPermissionDeniedState(query = searchInputs.query)
            return
        }

        startSearch(searchInputs = searchInputs)
    }

    private fun mergeContacts(
        existingContacts: List<ContactUiModel>,
        additionalContacts: List<ContactUiModel>,
    ): ImmutableList<ContactUiModel> {
        val seenContactIds = LinkedHashSet<Long>()

        return (existingContacts + additionalContacts)
            .asSequence()
            .filter { contact -> seenContactIds.add(contact.id) }
            .toImmutableList()
    }

    private suspend fun startSearch(searchInputs: SearchInputs) {
        applySearchStartedState()
        delay(searchDebounce)

        val initialSearchResult = resolveInitialSearch(searchInputs = searchInputs)
        updateSearchSession { currentSearchSession ->
            currentSearchSession.copy(
                query = initialSearchResult.query,
                hasCompletedInitialLoad = true,
                continuation = initialSearchResult.page.continuation,
            )
        }

        applyInitialSearchResult(result = initialSearchResult)
    }

    private suspend fun applyPermissionDeniedState(query: String) {
        val visibleItems = buildVisibleItems(
            query = query,
            contacts = persistentListOf(),
            excludedDestinations = excludedDestinationsFlow.value,
        )

        updateSearchSession { currentSearchSession ->
            currentSearchSession.copy(
                query = query,
                continuation = null,
            )
        }

        _state.update { currentState ->
            currentState.copy(
                canLoadMore = false,
                items = visibleItems,
                itemsQuery = query,
                hasContactsPermission = false,
                isLoading = false,
                isLoadingMore = false,
            )
        }
    }

    private suspend fun applySearchStartedState() {
        val shouldShowInitialLoader = searchSessionMutex.withLock {
            searchSession = searchSession.copy(continuation = null)
            !searchSession.hasCompletedInitialLoad
        }

        _state.update { currentState ->
            currentState.copy(
                canLoadMore = false,
                hasContactsPermission = true,
                isLoading = shouldShowInitialLoader,
                isLoadingMore = false,
            )
        }
    }

    private suspend fun resolveInitialSearch(
        searchInputs: SearchInputs,
    ): InitialSearchResult {
        val page = loadContactsPage(
            pageFlow = contactsRepository.searchContacts(query = searchInputs.query),
            excludedDestinations = searchInputs.excludedDestinations,
        )

        return InitialSearchResult(
            query = searchInputs.query,
            page = page,
        )
    }

    private suspend fun loadContactsPage(
        pageFlow: Flow<ContactsPage>,
        excludedDestinations: Set<String>,
    ): ContactsPage {
        var page = pageFlow
            .first()
            .withoutDestinations(excludedDestinations = excludedDestinations)
        var continuation = page.continuation

        while (page.contacts.isEmpty() && continuation != null) {
            page = contactsRepository
                .loadNextPage(continuation = continuation)
                .first()
                .withoutDestinations(excludedDestinations = excludedDestinations)
            continuation = page.continuation
        }

        return page
    }

    private fun ContactsPage.withoutDestinations(
        excludedDestinations: Set<String>,
    ): ContactsPage {
        val visibleContacts = contacts
            .mapNotNull { contact ->
                filterExcludedDestinations(
                    contact = contact,
                    excludedDestinations = excludedDestinations,
                )
            }
            .toImmutableList()

        return copy(contacts = visibleContacts)
    }

    private fun filterExcludedDestinations(
        contact: Contact,
        excludedDestinations: Set<String>,
    ): Contact? {
        if (excludedDestinations.isEmpty()) {
            return contact
        }

        val remainingDestinations = contact.destinations
            .filterNot { destination -> destination.normalizedValue in excludedDestinations }
            .toPersistentList()

        return when {
            remainingDestinations.isEmpty() -> null
            remainingDestinations.size == contact.destinations.size -> contact
            else -> {
                contact.copy(destinations = remainingDestinations)
            }
        }
    }

    private fun applyInitialSearchResult(result: InitialSearchResult) {
        _state.update { currentState ->
            currentState.copy(
                items = buildVisibleItems(
                    query = result.query,
                    contacts = result.page.contacts.map(contactUiModelMapper::map),
                    excludedDestinations = excludedDestinationsFlow.value,
                ),
                itemsQuery = result.query,
                canLoadMore = result.page.continuation != null,
                hasContactsPermission = true,
                isLoading = false,
                isLoadingMore = false,
            )
        }
    }

    private suspend fun createLoadMoreRequest(): LoadMoreRequest? {
        val currentState = _state.value

        return when {
            currentState.isLoading || currentState.isLoadingMore -> null
            !currentState.hasContactsPermission -> null

            else -> {
                searchSessionMutex.withLock {
                    val continuation = searchSession.continuation ?: return@withLock null

                    LoadMoreRequest(
                        query = searchSession.query,
                        excludedDestinations = excludedDestinationsFlow.value,
                        continuation = continuation,
                    )
                }
            }
        }
    }

    private suspend fun loadMore(request: LoadMoreRequest) {
        applyLoadMoreStartedState()

        val nextPage = loadContactsPage(
            pageFlow = contactsRepository.loadNextPage(continuation = request.continuation),
            excludedDestinations = request.excludedDestinations,
        )

        val isRequestCurrent = continueSearchSession(request = request, nextPage = nextPage)

        when {
            isRequestCurrent -> applyLoadMoreResult(query = request.query, page = nextPage)
            else -> applyLoadMoreStoppedState()
        }
    }

    private fun applyLoadMoreStartedState() {
        _state.update { currentState ->
            currentState.copy(
                isLoadingMore = true,
            )
        }
    }

    /**
     * Moves the session past [nextPage] unless a newer search has replaced the listing it is from.
     * Comparing queries isn't enough: a refresh keeps the query, and the rest of the older listing
     * must not follow the refreshed contacts.
     */
    private suspend fun continueSearchSession(
        request: LoadMoreRequest,
        nextPage: ContactsPage,
    ): Boolean {
        return searchSessionMutex.withLock {
            val isRequestCurrent = searchSession.continuation === request.continuation &&
                _state.value.query == request.query

            if (isRequestCurrent) {
                searchSession = searchSession.copy(continuation = nextPage.continuation)
            }

            isRequestCurrent
        }
    }

    private fun applyLoadMoreStoppedState() {
        _state.update { currentState ->
            currentState.copy(
                isLoadingMore = false,
            )
        }
    }

    private fun applyLoadMoreResult(query: String, page: ContactsPage) {
        _state.update { currentState ->
            val mergedContacts = mergeContacts(
                existingContacts = currentState.items.mapNotNull { item ->
                    when (item) {
                        is RecipientPickerListItem.Contact -> item.contact
                        is RecipientPickerListItem.SyntheticPhone -> null
                    }
                },
                additionalContacts = page.contacts.map(contactUiModelMapper::map),
            )

            val visibleItems = buildVisibleItems(
                query = query,
                contacts = mergedContacts,
                excludedDestinations = excludedDestinationsFlow.value,
            )

            currentState.copy(
                items = visibleItems,
                canLoadMore = page.continuation != null,
                isLoadingMore = false,
            )
        }
    }

    private fun updateQueryInState(query: String) {
        _state.update { currentState ->
            currentState.copy(
                query = query,
            )
        }
    }

    private suspend fun updateSearchSession(
        transform: (ContactSearchSession) -> ContactSearchSession,
    ) {
        searchSessionMutex.withLock {
            searchSession = transform(searchSession)
        }
    }

    private fun buildVisibleItems(
        query: String,
        contacts: List<ContactUiModel>,
        excludedDestinations: Set<String>,
    ): ImmutableList<RecipientPickerListItem> {
        val candidate = createSyntheticCandidateOrNull(query = query)

        val contactItems = contacts
            .map { contact ->
                RecipientPickerListItem.Contact(
                    contact = contact,
                    queryMatchedDestination = candidate?.matchingDestinationOrNull(
                        contact = contact,
                    ),
                )
            }
            .toImmutableList()

        val syntheticItem = createSyntheticItemOrNull(
            candidate = candidate,
            contactItems = contactItems,
            excludedDestinations = excludedDestinations,
        )

        return when {
            syntheticItem == null -> contactItems
            else -> {
                persistentListOf<RecipientPickerListItem>(syntheticItem)
                    .addingAll(contactItems)
            }
        }
    }

    private fun createSyntheticItemOrNull(
        candidate: SyntheticCandidate?,
        contactItems: List<RecipientPickerListItem.Contact>,
        excludedDestinations: Set<String>,
    ): RecipientPickerListItem.SyntheticPhone? {
        val isAlreadyAContactDestination = contactItems.any { item ->
            item.queryMatchedDestination != null
        }

        return when {
            candidate == null -> null
            candidate.isExcludedBy(excludedDestinations) -> null
            isAlreadyAContactDestination -> null
            else -> candidate.toListItem(phoneNumberFormatter)
        }
    }

    private fun createSyntheticCandidateOrNull(
        query: String,
    ): SyntheticCandidate? {
        val trimmedQuery = query.trim()

        return when {
            trimmedQuery.isEmpty() -> null
            !PhoneUtils.isValidSmsMmsDestination(trimmedQuery) -> null
            else -> createSyntheticCandidate(rawQuery = trimmedQuery)
        }
    }

    private fun createSyntheticCandidate(rawQuery: String): SyntheticCandidate {
        val countryCandidates = contactDestinationFormatter.countryCandidates()
        val destinationIdentity = DestinationIdentity(
            rawDestination = rawQuery,
            normalizedDestination = contactDestinationFormatter.canonicalize(
                value = rawQuery,
                countryCandidates = countryCandidates,
            ),
        )

        return SyntheticCandidate(
            rawQuery = rawQuery,
            destinationIdentity = destinationIdentity,
            unresolvedNumberMatcher = unresolvedNumberMatcherOrNull(
                destinationIdentity = destinationIdentity,
                country = countryCandidates.firstOrNull(),
            ),
        )
    }

    private fun unresolvedNumberMatcherOrNull(
        destinationIdentity: DestinationIdentity,
        country: String?,
    ): ((String) -> Boolean)? {
        val isResolvedNumber = destinationIdentity.normalizedDestination
            .startsWith(INTERNATIONAL_NUMBER_PREFIX)

        return when {
            country == null -> null
            MmsSmsUtils.isEmailAddress(destinationIdentity.rawDestination) -> null
            isResolvedNumber -> null
            else -> {
                phoneNumberFormatter.sameNumberMatcher(
                    number = destinationIdentity.rawDestination,
                    country = country,
                )
            }
        }
    }

    private fun SyntheticCandidate.matchingDestinationOrNull(
        contact: ContactUiModel,
    ): ContactDestinationUiModel? {
        return contact.destinations.firstOrNull { destination ->
            matchesDestination(destination = destination)
        } ?: contact.destinations.firstOrNull { destination ->
            isSameUnresolvedNumber(destination = destination)
        }
    }

    private fun SyntheticCandidate.matchesDestination(
        destination: ContactDestinationUiModel,
    ): Boolean {
        return destinationIdentity.matches(
            other = DestinationIdentity(
                rawDestination = destination.value,
                normalizedDestination = destination.normalizedValue,
            ),
        )
    }

    private fun SyntheticCandidate.isSameUnresolvedNumber(
        destination: ContactDestinationUiModel,
    ): Boolean {
        return unresolvedNumberMatcher != null &&
            destination.kind == ContactDestinationUiModel.Kind.PHONE &&
            unresolvedNumberMatcher(destination.value)
    }

    private data class InitialSearchResult(
        val query: String,
        val page: ContactsPage,
    )

    private data class LoadMoreRequest(
        val query: String,
        val excludedDestinations: Set<String>,
        val continuation: ContactsContinuation,
    )

    private data class ContactSearchSession(
        val query: String,
        val hasCompletedInitialLoad: Boolean,
        val continuation: ContactsContinuation?,
    )

    private data class SearchInputs(
        val query: String,
        val excludedDestinations: Set<String>,
    )

    private data class DestinationIdentity(
        val rawDestination: String,
        val normalizedDestination: String,
    ) {
        fun isExcludedBy(excludedDestinations: Set<String>): Boolean {
            return rawDestination in excludedDestinations ||
                normalizedDestination in excludedDestinations
        }

        fun matches(other: DestinationIdentity): Boolean {
            return matches(destination = other.rawDestination) ||
                matches(destination = other.normalizedDestination)
        }

        private fun matches(destination: String): Boolean {
            return destination.isNotEmpty() &&
                (rawDestination == destination || normalizedDestination == destination)
        }
    }

    private data class SyntheticCandidate(
        val rawQuery: String,
        val destinationIdentity: DestinationIdentity,
        val unresolvedNumberMatcher: ((String) -> Boolean)?,
    ) {
        fun isExcludedBy(excludedDestinations: Set<String>): Boolean {
            return destinationIdentity.isExcludedBy(excludedDestinations = excludedDestinations)
        }

        fun toListItem(
            phoneNumberFormatter: PhoneNumberFormatter,
        ): RecipientPickerListItem.SyntheticPhone {
            val displayName = phoneNumberFormatter.formatForDisplayUsingSimCountry(rawQuery)
            val secondaryText = phoneNumberFormatter.formatNormalizedUsingSimCountry(rawQuery)

            return RecipientPickerListItem.SyntheticPhone(
                id = "$SYNTHETIC_RECIPIENT_ID_PREFIX$rawQuery",
                rawQuery = rawQuery,
                destination = rawQuery,
                normalizedDestination = destinationIdentity.normalizedDestination,
                displayName = displayName,
                secondaryText = secondaryText,
            )
        }
    }

    private companion object {
        private val searchDebounce = 150L.milliseconds
        private const val SEARCH_QUERY_KEY = "search_query"
        private const val SYNTHETIC_RECIPIENT_ID_PREFIX = "synthetic:"
        private const val INTERNATIONAL_NUMBER_PREFIX = '+'
    }
}

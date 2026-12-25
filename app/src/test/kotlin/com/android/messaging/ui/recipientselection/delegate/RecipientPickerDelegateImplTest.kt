package com.android.messaging.ui.recipientselection.delegate

import androidx.lifecycle.SavedStateHandle
import com.android.messaging.data.contact.formatter.ContactDestinationFormatterImpl
import com.android.messaging.data.contact.model.Contact
import com.android.messaging.data.contact.model.ContactDestination
import com.android.messaging.data.contact.model.ContactsContinuation
import com.android.messaging.data.contact.model.ContactsPage
import com.android.messaging.data.contact.repository.ContactsRepository
import com.android.messaging.data.phone.formatter.PhoneNumberFormatterImpl
import com.android.messaging.domain.contacts.usecase.IsReadContactsPermissionGranted
import com.android.messaging.sms.MmsSmsUtils
import com.android.messaging.testutil.MainDispatcherRule
import com.android.messaging.ui.contact.mapper.ContactUiModelMapperImpl
import com.android.messaging.ui.recipientselection.model.picker.RecipientPickerListItem
import com.android.messaging.ui.recipientselection.model.picker.RecipientPickerUiState
import com.android.messaging.util.PhoneUtils
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import io.mockk.verify
import io.mockk.verifySequence
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RecipientPickerDelegateImplTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val phoneUtilsInstance = mockk<PhoneUtils>(relaxed = true)
    private var capturedContactsRepository: ContactsRepository? = null

    @Before
    fun setUp() {
        mockkStatic(PhoneUtils::class)
        mockkStatic(MmsSmsUtils::class)
        every { PhoneUtils.getDefault() } returns phoneUtilsInstance
        every { PhoneUtils.isValidSmsMmsDestination(any()) } answers {
            val raw = firstArg<String>()
            val isPhone = raw.isNotBlank() && raw.any { character -> character.isDigit() }
            isPhone || MmsSmsUtils.isEmailAddress(raw)
        }
        every { MmsSmsUtils.isEmailAddress(any()) } answers {
            val raw = firstArg<String>()
            "@" in raw
        }
        every { phoneUtilsInstance.getCanonicalForEnteredPhoneNumber(any()) } answers {
            firstArg<String>()
        }
        every { phoneUtilsInstance.getCanonicalForEnteredPhoneNumber(any(), any()) } answers {
            firstArg<String>()
        }
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun items_emptyQueryAndEmptyRepository_emitsEmpty() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to emptyPage()),
            )

            val finalState = bindAndAwait(delegate = delegate)

            assertTrue(finalState.items.isEmpty())
            assertFalse(finalState.canLoadMore)
            assertTrue(finalState.hasContactsPermission)
            assertFalse(finalState.isLoading)
            verify {
                capturedContactsRepository!!.searchContacts(query = "")
            }
        }
    }

    @Test
    fun search_multiDestinationContact_returnsContact() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val multiDestContact = contact(
                id = 11L,
                displayName = "Multi Dest",
                destinations = listOf(
                    destination(value = "+15550001", contactId = 11L),
                    destination(value = "+15550002", contactId = 11L),
                    destination(value = "multi@example.com", contactId = 11L, isEmail = true),
                ),
            )
            val delegate = createDelegate(
                initialQuery = "multi",
                pages = mapOf(
                    "multi" to pageOf(multiDestContact),
                ),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val contactItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
                .single()
            assertEquals(11L, contactItem.contact.id)
            assertEquals(3, contactItem.destinations.size)
            assertEquals(
                listOf("+15550001", "+15550002", "multi@example.com"),
                contactItem.destinations.map { it.value },
            )
        }
    }

    @Test
    fun excludedDestination_matchingDestination_removesOnlyDestination() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            every {
                phoneUtilsInstance.getCanonicalForEnteredPhoneNumber("(555) 000-0001")
            } returns "+15550001"
            val multiDestContact = contact(
                id = 12L,
                displayName = "Excluded Sample",
                destinations = listOf(
                    destination(
                        value = "+15550001",
                        contactId = 12L,
                        normalizedValue = "+15550001",
                    ),
                    destination(
                        value = "+15550002",
                        contactId = 12L,
                        normalizedValue = "+15550002",
                    ),
                ),
            )
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(multiDestContact)),
            )
            delegate.onExcludedDestinationsChanged(destinations = setOf("(555) 000-0001"))

            val finalState = bindAndAwait(delegate = delegate)

            val contactItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
                .single()
            assertEquals(1, contactItem.destinations.size)
            assertEquals("+15550002", contactItem.destinations.single().value)
        }
    }

    @Test
    fun excludedDestination_incomingValues_areCanonicalized() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            every {
                phoneUtilsInstance.getCanonicalForEnteredPhoneNumber("+1 555-000-0001")
            } returns "+15550001"
            val singleDestContact = contact(
                id = 13L,
                displayName = "Cross Format",
                destinations = listOf(
                    destination(
                        value = "(555) 000-0001",
                        contactId = 13L,
                        normalizedValue = "+15550001",
                    ),
                ),
            )
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(singleDestContact)),
            )
            delegate.onExcludedDestinationsChanged(destinations = setOf("+1 555-000-0001"))

            val finalState = bindAndAwait(delegate = delegate)

            val contactItems = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
            assertTrue(contactItems.isEmpty())
        }
    }

    @Test
    fun items_allDestinationsExcluded_loadsNextPage() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val firstPageContact = contact(
                id = 21L,
                displayName = "All Excluded",
                destinations = listOf(
                    destination(value = "+15550001", contactId = 21L),
                    destination(value = "+15550002", contactId = 21L),
                ),
            )
            val secondPageContact = contact(
                id = 22L,
                displayName = "Has Free Destination",
                destinations = listOf(destination(value = "+15550003", contactId = 22L)),
            )
            val continuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(firstPageContact, continuation = continuation)),
                nextPages = mapOf(continuation to pageOf(secondPageContact)),
            )
            delegate.onExcludedDestinationsChanged(
                destinations = setOf("+15550001", "+15550002"),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val contactItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
                .single()
            assertEquals(22L, contactItem.contact.id)
            assertFalse(finalState.canLoadMore)
        }
    }

    @Test
    fun loadMore_nextPage_appendsItems() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val firstContact = contact(
                id = 31L,
                displayName = "Alpha",
                destinations = listOf(destination(value = "+11111111", contactId = 31L)),
            )
            val secondContact = contact(
                id = 32L,
                displayName = "Beta",
                destinations = listOf(destination(value = "+22222222", contactId = 32L)),
            )
            val continuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(firstContact, continuation = continuation)),
                nextPages = mapOf(continuation to pageOf(secondContact)),
            )

            bindAndAwait(delegate = delegate)
            val finalState = loadMoreAndAwait(delegate = delegate)

            assertEquals(listOf(31L, 32L), contactIdsOf(state = finalState))
            assertFalse(finalState.canLoadMore)
        }
    }

    @Test
    fun loadMore_severalPages_continuesTheFirstSearch() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val firstContinuation = mockk<ContactsContinuation>()
            val secondContinuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(contact(id = 1L), continuation = firstContinuation)),
                nextPages = mapOf(
                    firstContinuation to pageOf(
                        contact(id = 2L),
                        continuation = secondContinuation,
                    ),
                    secondContinuation to pageOf(contact(id = 3L)),
                ),
            )

            bindAndAwait(delegate = delegate)
            loadMoreAndAwait(delegate = delegate)
            val finalState = loadMoreAndAwait(delegate = delegate)

            assertEquals(listOf(1L, 2L, 3L), contactIdsOf(state = finalState))
            verifySequence {
                capturedContactsRepository!!.searchContacts(query = "")
                capturedContactsRepository!!.loadNextPage(continuation = firstContinuation)
                capturedContactsRepository!!.loadNextPage(continuation = secondContinuation)
            }
        }
    }

    @Test
    fun loadMore_afterTheLastPage_loadsNothing() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val continuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(contact(id = 1L), continuation = continuation)),
                nextPages = mapOf(continuation to pageOf(contact(id = 2L))),
            )

            bindAndAwait(delegate = delegate)
            val lastPageState = loadMoreAndAwait(delegate = delegate)
            val finalState = loadMoreAndAwait(delegate = delegate)

            assertEquals(lastPageState, finalState)
            verify(exactly = 1) {
                capturedContactsRepository!!.loadNextPage(continuation = any())
            }
        }
    }

    @Test
    fun loadMore_whileANewSearchStarts_loadsNothing() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val continuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(contact(id = 1L), continuation = continuation)),
                nextPages = mapOf(continuation to pageOf(contact(id = 2L))),
            )

            bindAndAwait(delegate = delegate)
            delegate.refresh()
            testScheduler.runCurrent()
            delegate.onLoadMore()
            testScheduler.runCurrent()

            verify(exactly = 0) {
                capturedContactsRepository!!.loadNextPage(continuation = any())
            }
        }
    }

    @Test
    fun loadMore_savedState_holdsOnlyTheQuery() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val savedStateHandle = SavedStateHandle()
            val firstContinuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("Al" to pageOf(contact(id = 1L), continuation = firstContinuation)),
                nextPages = mapOf(
                    firstContinuation to pageOf(contact(id = 2L), continuation = mockk()),
                ),
                savedStateHandle = savedStateHandle,
            )

            bindAndAwait(delegate = delegate)
            delegate.onQueryChanged(query = "Al")
            settle()
            loadMoreAndAwait(delegate = delegate)

            assertEquals(setOf("search_query"), savedStateHandle.keys())
            assertEquals("Al", savedStateHandle.get<String>("search_query"))
        }
    }

    @Test
    fun refresh_afterLoadMore_searchesAgainAndContinuesTheNewListing() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val oldContinuation = mockk<ContactsContinuation>()
            val newContinuation = mockk<ContactsContinuation>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(contact(id = 1L), continuation = oldContinuation)),
                nextPages = mapOf(
                    oldContinuation to pageOf(contact(id = 2L), continuation = mockk()),
                    newContinuation to pageOf(contact(id = 4L)),
                ),
            )

            bindAndAwait(delegate = delegate)
            loadMoreAndAwait(delegate = delegate)
            givenSearchFinds(pageOf(contact(id = 3L), continuation = newContinuation))
            delegate.refresh()
            settle()

            assertEquals(listOf(3L), contactIdsOf(state = delegate.state.value))

            val finalState = loadMoreAndAwait(delegate = delegate)

            assertEquals(listOf(3L, 4L), contactIdsOf(state = finalState))
            assertFalse(finalState.canLoadMore)
        }
    }

    @Test
    fun refresh_whileTheNextPageLoads_dropsThatPage() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val oldContinuation = mockk<ContactsContinuation>()
            val newContinuation = mockk<ContactsContinuation>()
            val oldNextPage = MutableSharedFlow<ContactsPage>()
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf("" to pageOf(contact(id = 1L), continuation = oldContinuation)),
                nextPages = mapOf(newContinuation to pageOf(contact(id = 4L))),
            )
            every {
                capturedContactsRepository!!.loadNextPage(continuation = oldContinuation)
            } returns oldNextPage

            bindAndAwait(delegate = delegate)
            loadMoreAndAwait(delegate = delegate)
            givenSearchFinds(pageOf(contact(id = 3L), continuation = newContinuation))
            delegate.refresh()
            settle()
            oldNextPage.emit(pageOf(contact(id = 2L), continuation = mockk()))
            settle()

            val refreshedState = delegate.state.value
            assertEquals(listOf(3L), contactIdsOf(state = refreshedState))
            assertTrue(refreshedState.canLoadMore)
            assertFalse(refreshedState.isLoadingMore)

            val finalState = loadMoreAndAwait(delegate = delegate)

            assertEquals(listOf(3L, 4L), contactIdsOf(state = finalState))
        }
    }

    @Test
    fun queryChange_backToAnEarlierQuery_searchesAgain() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val delegate = createDelegate(
                initialQuery = "",
                pages = mapOf(
                    "" to pageOf(contact(id = 1L), continuation = mockk()),
                    "Al" to pageOf(contact(id = 2L), continuation = mockk()),
                ),
            )

            bindAndAwait(delegate = delegate)
            listOf("Al", "").forEach { query ->
                delegate.onQueryChanged(query = query)
                settle()
            }

            assertEquals(listOf(1L), contactIdsOf(state = delegate.state.value))
            verifySequence {
                capturedContactsRepository!!.searchContacts(query = "")
                capturedContactsRepository!!.searchContacts(query = "Al")
                capturedContactsRepository!!.searchContacts(query = "")
            }
        }
    }

    @Test
    fun itemsQuery_lagsQueryUntilSearchResultArrives() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val alpha = contact(
                id = 33L,
                displayName = "Alpha",
                destinations = listOf(destination(value = "+33333333", contactId = 33L)),
            )
            val delegate = createDelegate(
                initialQuery = "Al",
                pages = mapOf(
                    "Al" to pageOf(alpha),
                    "Alp" to pageOf(alpha),
                ),
            )

            bindAndAwait(delegate = delegate)
            delegate.onQueryChanged(query = "Alp")

            assertEquals("Alp", delegate.state.value.query)
            assertEquals("Al", delegate.state.value.itemsQuery)

            testScheduler.advanceTimeBy(delayTimeMillis = 1_000L)
            testScheduler.runCurrent()

            assertEquals("Alp", delegate.state.value.itemsQuery)
        }
    }

    @Test
    fun items_missingContactsPermission_emitsEmptyState() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val delegate = createDelegate(
                initialQuery = "",
                pages = emptyMap(),
                isPermissionGranted = false,
            )

            val finalState = bindAndAwait(delegate = delegate)

            assertTrue(finalState.items.isEmpty())
            assertFalse(finalState.hasContactsPermission)
            assertFalse(finalState.canLoadMore)
        }
    }

    @Test
    fun syntheticPhone_queryHasDigitsAndNoMatchingDestination_appears() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val contactWithDifferentNumber = contact(
                id = 41L,
                displayName = "Some Person",
                destinations = listOf(destination(value = "+19999999", contactId = 41L)),
            )
            val delegate = createDelegate(
                initialQuery = "5550001",
                pages = mapOf(
                    "5550001" to pageOf(contactWithDifferentNumber),
                ),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val syntheticItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.SyntheticPhone>()
                .single()
            assertEquals("5550001", syntheticItem.destination)
            assertEquals(2, finalState.items.size)
        }
    }

    @Test
    fun syntheticPhone_contactHasMatchingDestination_isSuppressed() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val contactWithMatchingNumber = contact(
                id = 51L,
                displayName = "Match",
                destinations = listOf(destination(value = "5550001", contactId = 51L)),
            )
            val delegate = createDelegate(
                initialQuery = "5550001",
                pages = mapOf(
                    "5550001" to pageOf(contactWithMatchingNumber),
                ),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val syntheticItems = finalState.items
                .filterIsInstance<RecipientPickerListItem.SyntheticPhone>()
            assertTrue(syntheticItems.isEmpty())
            assertEquals(1, finalState.items.size)
        }
    }

    @Test
    fun queryMatchedDestination_queryIsOneOfSeveralContactNumbers_isThatNumber() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val contactItem = soleContactItemForQuery(query = "+15550002")

            assertEquals("+15550002", contactItem.queryMatchedDestination?.value)
        }
    }

    @Test
    fun queryMatchedDestination_queryIsTheContactEmail_isThatEmail() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val contactItem = soleContactItemForQuery(query = "Multi@Example.com")

            assertEquals("multi@example.com", contactItem.queryMatchedDestination?.value)
        }
    }

    @Test
    fun queryMatchedDestination_savedEmailHasCapitals_isThatEmail() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val savedEmail = destination(
                value = "Ada@Example.com",
                contactId = 62L,
                isEmail = true,
                normalizedValue = "ada@example.com",
            )
            val delegate = createDelegate(
                initialQuery = "ada@example.com",
                pages = mapOf(
                    "ada@example.com" to pageOf(
                        contact(id = 62L, destinations = listOf(savedEmail)),
                    ),
                ),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val contactItem = finalState.items.single() as RecipientPickerListItem.Contact
            assertEquals("Ada@Example.com", contactItem.queryMatchedDestination?.value)
        }
    }

    @Test
    fun queryMatchedDestination_queryIsTheContactName_isNull() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val contactItem = soleContactItemForQuery(query = "Multi")

            assertNull(contactItem.queryMatchedDestination)
        }
    }

    @Test
    fun queryMatchedDestination_queryIsPartOfAContactNumber_isNull() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            val delegate = createDelegate(
                initialQuery = "555",
                pages = mapOf(
                    "555" to pageOf(multiDestinationContact()),
                ),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val contactItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
                .single()
            assertNull(contactItem.queryMatchedDestination)
            assertEquals(2, finalState.items.size)
        }
    }

    @Test
    fun queryMatchedDestination_severalListedNumbers_looksUpTheCountryOnce() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            every {
                phoneUtilsInstance.getCanonicalForEnteredPhoneNumber("5550002", any())
            } returns "+15550002"
            val savedNumbers = listOf("(555) 0001", "(555) 0002", "555-0003")
            val contacts = savedNumbers.mapIndexed { index, savedNumber ->
                val contactId = index + 1L
                contact(
                    id = contactId,
                    destinations = listOf(
                        destination(
                            value = savedNumber,
                            contactId = contactId,
                            normalizedValue = "+1555000$contactId",
                        ),
                    ),
                )
            }
            val delegate = createDelegate(
                initialQuery = "5550002",
                pages = mapOf("5550002" to pageOf(*contacts.toTypedArray())),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val matchedNumbers = finalState.items
                .filterIsInstance<RecipientPickerListItem.Contact>()
                .map { item -> item.queryMatchedDestination?.value }
            assertEquals(listOf(null, "(555) 0002", null), matchedNumbers)
            verify(exactly = 1) {
                phoneUtilsInstance.countryCandidatesForEnteredPhoneNumber
                phoneUtilsInstance.getCanonicalForEnteredPhoneNumber(any(), any())
            }
            verify(exactly = 0) {
                phoneUtilsInstance.getCanonicalForEnteredPhoneNumber(any())
            }
        }
    }

    private fun TestScope.soleContactItemForQuery(query: String): RecipientPickerListItem.Contact {
        val delegate = createDelegate(
            initialQuery = query,
            pages = mapOf(
                query to pageOf(multiDestinationContact()),
            ),
        )

        val finalState = bindAndAwait(delegate = delegate)

        return finalState.items.single() as RecipientPickerListItem.Contact
    }

    private fun multiDestinationContact(): Contact {
        return contact(
            id = 61L,
            displayName = "Multi",
            destinations = listOf(
                destination(value = "+15550001", contactId = 61L),
                destination(value = "+15550002", contactId = 61L),
                destination(value = "multi@example.com", contactId = 61L, isEmail = true),
            ),
        )
    }

    @Test
    fun syntheticPhoneDisplayName_simCountryFormatter_formatsValue() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            every {
                phoneUtilsInstance.formatForDisplayUsingSimCountry("5550123")
            } returns "(555) 012-3"

            val delegate = createDelegate(
                initialQuery = "5550123",
                pages = mapOf("5550123" to emptyPage()),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val syntheticItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.SyntheticPhone>()
                .single()
            assertEquals("(555) 012-3", syntheticItem.displayName)
        }
    }

    @Test
    fun syntheticPhoneSecondaryText_normalizedDestinationFormatter_formatsValue() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            every {
                phoneUtilsInstance.formatNormalizedDestinationUsingSimCountry("5550456")
            } returns "+15550456"

            val delegate = createDelegate(
                initialQuery = "5550456",
                pages = mapOf("5550456" to emptyPage()),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val syntheticItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.SyntheticPhone>()
                .single()
            assertEquals("+15550456", syntheticItem.secondaryText)
        }
    }

    @Test
    fun syntheticPhoneTextFields_formatterReturnsNull_fallBackToEmpty() {
        runTest(
            context = mainDispatcherRule.testDispatcher
        ) {
            every {
                phoneUtilsInstance.formatForDisplayUsingSimCountry(any())
            } returns null
            every {
                phoneUtilsInstance.formatNormalizedDestinationUsingSimCountry(any())
            } returns null

            val delegate = createDelegate(
                initialQuery = "5550789",
                pages = mapOf("5550789" to emptyPage()),
            )

            val finalState = bindAndAwait(delegate = delegate)

            val syntheticItem = finalState.items
                .filterIsInstance<RecipientPickerListItem.SyntheticPhone>()
                .single()
            assertEquals("", syntheticItem.displayName)
            assertEquals("", syntheticItem.secondaryText)
        }
    }

    private fun TestScope.bindAndAwait(
        delegate: RecipientPickerDelegateImpl,
    ): RecipientPickerUiState {
        delegate.bind(scope = backgroundScope)
        settle()
        return delegate.state.value
    }

    private fun TestScope.loadMoreAndAwait(
        delegate: RecipientPickerDelegateImpl,
    ): RecipientPickerUiState {
        delegate.onLoadMore()
        settle()
        return delegate.state.value
    }

    private fun TestScope.settle() {
        testScheduler.advanceTimeBy(delayTimeMillis = 1_000L)
        testScheduler.runCurrent()
    }

    private fun contactIdsOf(state: RecipientPickerUiState): List<Long> {
        return state.items
            .filterIsInstance<RecipientPickerListItem.Contact>()
            .map { item -> item.contact.id }
    }

    private fun createDelegate(
        initialQuery: String,
        pages: Map<String, ContactsPage>,
        nextPages: Map<ContactsContinuation, ContactsPage> = emptyMap(),
        isPermissionGranted: Boolean = true,
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            initialState = mapOf("search_query" to initialQuery),
        ),
    ): RecipientPickerDelegateImpl {
        return RecipientPickerDelegateImpl(
            contactDestinationFormatter = ContactDestinationFormatterImpl(
                PhoneNumberFormatterImpl(phoneUtilsInstance),
            ),
            phoneNumberFormatter = PhoneNumberFormatterImpl(phoneUtilsInstance),
            contactUiModelMapper = ContactUiModelMapperImpl(),
            contactsRepository = mockContactsRepository(pages = pages, nextPages = nextPages),
            isReadContactsPermissionGranted = mockIsReadContactsPermissionGranted(
                isPermissionGranted = isPermissionGranted,
            ),
            savedStateHandle = savedStateHandle,
            defaultDispatcher = mainDispatcherRule.testDispatcher,
        )
    }

    private fun mockContactsRepository(
        pages: Map<String, ContactsPage>,
        nextPages: Map<ContactsContinuation, ContactsPage>,
    ): ContactsRepository {
        val contactsRepository = mockk<ContactsRepository>()
        every { contactsRepository.searchContacts(query = any()) } answers {
            val page = pages[firstArg<String>()] ?: emptyPage()
            flowOf(page)
        }
        every { contactsRepository.loadNextPage(continuation = any()) } answers {
            val page = nextPages.getValue(firstArg<ContactsContinuation>())
            flowOf(page)
        }

        return contactsRepository.also { capturedContactsRepository = it }
    }

    private fun givenSearchFinds(page: ContactsPage) {
        every {
            capturedContactsRepository!!.searchContacts(query = any())
        } returns flowOf(page)
    }

    private fun mockIsReadContactsPermissionGranted(
        isPermissionGranted: Boolean,
    ): IsReadContactsPermissionGranted {
        val isReadContactsPermissionGranted = mockk<IsReadContactsPermissionGranted>()
        every { isReadContactsPermissionGranted() } returns isPermissionGranted

        return isReadContactsPermissionGranted
    }

    private fun emptyPage(): ContactsPage {
        return ContactsPage(
            contacts = persistentListOf(),
            continuation = null,
        )
    }

    private fun pageOf(
        vararg contacts: Contact,
        continuation: ContactsContinuation? = null,
    ): ContactsPage {
        return ContactsPage(
            contacts = contacts.toList().toImmutableList(),
            continuation = continuation,
        )
    }

    private fun contact(
        id: Long,
        displayName: String = "Contact $id",
        destinations: List<ContactDestination> = listOf(
            destination(value = "+1555000$id", contactId = id),
        ),
    ): Contact {
        return Contact(
            id = id,
            lookupKey = "lookup_$id",
            displayName = displayName,
            photoUri = null,
            destinations = destinations.toImmutableList(),
        )
    }

    private fun destination(
        value: String,
        contactId: Long,
        isEmail: Boolean = false,
        normalizedValue: String = value,
        displayValue: String = value,
    ): ContactDestination {
        return ContactDestination(
            dataId = contactId * 100 + value.hashCode().toLong(),
            contactId = contactId,
            value = value,
            normalizedValue = normalizedValue,
            displayValue = displayValue,
            kind = when {
                isEmail -> ContactDestination.Kind.EMAIL
                else -> ContactDestination.Kind.PHONE
            },
            type = 1,
            customLabel = null,
            isPrimary = false,
            isSuperPrimary = false,
        )
    }
}

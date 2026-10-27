package com.android.messaging.data.extension

import android.content.ContentResolver
import android.database.ContentObserver
import app.cash.turbine.test
import com.android.messaging.datamodel.MessagingContentProvider
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.slot
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ContentResolverExtensionsTest {

    private val contentResolver = mockk<ContentResolver>()
    private val registeredObservers = mutableListOf<ContentObserver>()
    private val unregisteredObserver = slot<ContentObserver>()

    @Test
    fun observeChanges_emitsOnStartAndOnEveryChangeOfAnyUri() {
        stubObservers()

        runTest {
            contentResolver.observeChanges(uris = URIS).test {
                awaitItem()

                registeredObservers.last().onChange(false)

                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
        }

        URIS.forEach { uri ->
            verify(exactly = 1) { contentResolver.registerContentObserver(uri, true, any()) }
        }
        assertEquals(1, registeredObservers.distinct().size)
    }

    @Test
    fun observeChanges_cancelled_unregistersItsObserver() {
        stubObservers()

        runTest {
            contentResolver.observeChanges(uris = URIS).test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
        }

        assertSame(registeredObservers.first(), unregisteredObserver.captured)
    }

    private fun stubObservers() {
        every {
            contentResolver.registerContentObserver(any(), true, capture(registeredObservers))
        } just runs
        every {
            contentResolver.unregisterContentObserver(capture(unregisteredObserver))
        } just runs
    }

    private companion object {
        private val URIS = listOf(
            MessagingContentProvider.CONVERSATIONS_URI,
            MessagingContentProvider.PARTICIPANTS_URI,
        )
    }
}

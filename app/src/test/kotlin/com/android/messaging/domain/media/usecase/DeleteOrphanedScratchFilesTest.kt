package com.android.messaging.domain.media.usecase

import android.database.sqlite.SQLiteException
import com.android.messaging.FactoryTestAccess
import com.android.messaging.data.media.repository.MediaScratchRepository
import com.android.messaging.testutil.FakeBuglePrefs
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.util.BuglePrefsKeys
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DeleteOrphanedScratchFilesTest {

    private val mediaScratchRepository = mockk<MediaScratchRepository>()
    private val prefs = FakeBuglePrefs()

    @Before
    fun setUp() {
        installTestFactory(
            context = RuntimeEnvironment.getApplication().applicationContext,
            prefs = prefs,
        )
        every { mediaScratchRepository.deleteExpiredUnreferencedFiles(any()) } returns flowOf(Unit)
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun invokeKeepsFilesForADay() {
        val expiryTimeMillis = slot<Long>()
        every {
            mediaScratchRepository.deleteExpiredUnreferencedFiles(capture(expiryTimeMillis))
        } returns flowOf(Unit)
        val earliestExpiryTimeMillis = System.currentTimeMillis() - 1.days.inWholeMilliseconds

        runTest {
            deleteOrphanedScratchFiles()
        }

        val latestExpiryTimeMillis = System.currentTimeMillis() - 1.days.inWholeMilliseconds
        assertTrue(expiryTimeMillis.captured in earliestExpiryTimeMillis..latestExpiryTimeMillis)
    }

    @Test
    fun invokeCleansUpAtMostOncePerDay() {
        runTest {
            deleteOrphanedScratchFiles()
            deleteOrphanedScratchFiles()
        }

        verifyCleanupCount(count = 1)
    }

    @Test
    fun invokeSkipsTheCleanupWithinADayOfTheLastOne() {
        recordLastCleanup(timeMillis = System.currentTimeMillis() - 23.hours.inWholeMilliseconds)

        runTest {
            deleteOrphanedScratchFiles()
        }

        verifyCleanupCount(count = 0)
    }

    @Test
    fun invokeCleansUpAgainADayAfterTheLastCleanup() {
        recordLastCleanup(timeMillis = System.currentTimeMillis() - 25.hours.inWholeMilliseconds)

        runTest {
            deleteOrphanedScratchFiles()
        }

        verifyCleanupCount(count = 1)
    }

    @Test
    fun invokeCleansUpWhenTheLastCleanupIsInTheFuture() {
        recordLastCleanup(timeMillis = System.currentTimeMillis() + 2.days.inWholeMilliseconds)

        runTest {
            deleteOrphanedScratchFiles()
        }

        verifyCleanupCount(count = 1)
    }

    @Test
    fun invokeRetriesOnTheNextRunAfterAFailedCleanup() {
        every { mediaScratchRepository.deleteExpiredUnreferencedFiles(any()) } returns flow {
            throw SQLiteException("no such table: parts")
        }

        runTest {
            deleteOrphanedScratchFiles()
            deleteOrphanedScratchFiles()
        }

        verifyCleanupCount(count = 2)
    }

    private suspend fun TestScope.deleteOrphanedScratchFiles() {
        DeleteOrphanedScratchFilesImpl(
            mediaScratchRepository = mediaScratchRepository,
            ioDispatcher = StandardTestDispatcher(testScheduler),
        ).invoke().collect()
    }

    private fun recordLastCleanup(timeMillis: Long) {
        prefs.putLong(BuglePrefsKeys.LAST_SCRATCH_FILE_CLEANUP_TIME, timeMillis)
    }

    private fun verifyCleanupCount(count: Int) {
        verify(exactly = count) {
            mediaScratchRepository.deleteExpiredUnreferencedFiles(any())
        }
    }
}

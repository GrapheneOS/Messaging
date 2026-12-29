package com.android.messaging

import android.content.Context
import com.android.messaging.testutil.FakeBuglePrefs
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.util.BuglePrefsKeys
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
internal class BugleApplicationTest {

    private val completedCleanups = mutableListOf<String>()
    private lateinit var application: TestBugleApplication

    @Before
    fun setUp() {
        val context = RuntimeEnvironment.getApplication().applicationContext
        val prefs = FakeBuglePrefs().apply {
            putInt(
                BuglePrefsKeys.SHARED_PREFERENCES_VERSION,
                context.getString(R.string.pref_version).toInt(),
            )
        }
        installTestFactory(context = context, prefs = prefs)
        application = TestBugleApplication(context = context).apply {
            deleteUnlistedConversationChannels = mockk {
                every { this@mockk.invoke() } returns recordCleanup(name = "channels")
            }
            deleteOrphanedScratchFiles = mockk {
                every { this@mockk.invoke() } returns recordCleanup(name = "scratch files")
            }
        }
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun initializeAsync_runsTheStartupCleanups() {
        application.initializeAsync(factory = Factory.get())

        assertEquals(listOf("channels", "scratch files"), completedCleanups)
    }

    private fun recordCleanup(name: String): Flow<Unit> {
        return flow {
            completedCleanups += name
            emit(Unit)
        }
    }

    private class TestBugleApplication(
        context: Context,
    ) : BugleApplication() {
        init {
            attachBaseContext(context)
        }
    }
}

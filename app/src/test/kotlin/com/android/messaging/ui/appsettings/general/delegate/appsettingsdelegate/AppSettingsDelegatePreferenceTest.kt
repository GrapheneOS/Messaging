package com.android.messaging.ui.appsettings.general.delegate.appsettingsdelegate

import com.android.messaging.data.appsettings.model.AppBooleanPref
import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention
import com.android.messaging.ui.appsettings.general.model.MessageRetentionConfirmation
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.every
import io.mockk.just
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
internal class AppSettingsDelegatePreferenceTest : BaseAppSettingsDelegateTest() {

    @Test
    fun onSendSoundChanged_writesSendSoundPref() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            val delegate = createBoundDelegate()

            delegate.onSendSoundChanged(enabled = false)
            runCurrent()

            coVerify(exactly = 1) {
                repository.setBooleanPref(
                    pref = AppBooleanPref.SEND_SOUND,
                    enabled = false,
                )
            }
        }
    }

    @Test
    fun onDumpSmsChanged_writesDumpSmsPref() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            val delegate = createBoundDelegate()

            delegate.onDumpSmsChanged(enabled = true)
            runCurrent()

            coVerify(exactly = 1) {
                repository.setBooleanPref(
                    pref = AppBooleanPref.DUMP_SMS,
                    enabled = true,
                )
            }
        }
    }

    @Test
    fun onDumpMmsChanged_writesDumpMmsPref() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            val delegate = createBoundDelegate()

            delegate.onDumpMmsChanged(enabled = false)
            runCurrent()

            coVerify(exactly = 1) {
                repository.setBooleanPref(
                    pref = AppBooleanPref.DUMP_MMS,
                    enabled = false,
                )
            }
        }
    }

    @Test
    fun booleanPrefChange_writesPrefThenRefreshesState() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenSecondLoadProducesReloadedState()
            val delegate = createBoundDelegate()

            delegate.onDumpSmsChanged(enabled = true)
            runCurrent()

            coVerifyOrder {
                repository.setBooleanPref(
                    pref = AppBooleanPref.DUMP_SMS,
                    enabled = true,
                )
                repository.getAppSettings()
            }
            assertEquals(reloadedState, delegate.state.value)
        }
    }

    @Test
    fun onLinkOpeningModeChanged_writesModeThenRefreshesState() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenSecondLoadProducesReloadedState()
            val delegate = createBoundDelegate()

            delegate.onLinkOpeningModeChanged(mode = LinkOpeningMode.DoNotOpen)
            runCurrent()

            coVerifyOrder {
                repository.setLinkOpeningMode(mode = LinkOpeningMode.DoNotOpen)
                repository.getAppSettings()
            }
            assertEquals(reloadedState, delegate.state.value)
        }
    }

    @Test
    fun booleanPrefChange_beforeBind_doesNotWriteOrLoad() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            val delegate = createDelegate()

            delegate.onSendSoundChanged(enabled = false)
            delegate.onDumpSmsChanged(enabled = true)
            delegate.onDumpMmsChanged(enabled = true)
            delegate.onLinkOpeningModeChanged(mode = LinkOpeningMode.OpenOnTap)
            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            coVerify(exactly = 0) {
                repository.setBooleanPref(
                    pref = any(),
                    enabled = any(),
                )
            }
            coVerify(exactly = 0) { repository.setLinkOpeningMode(mode = any()) }
            coVerify(exactly = 0) { repository.countMessagesOlderThan(retention = any()) }
            coVerify(exactly = 0) {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            }
            coVerify(exactly = 0) { repository.getAppSettings() }
        }
    }

    @Test
    fun onMessageRetentionSelected_whenShortening_countsMessagesAndAsksBeforeApplying() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.Off)
            coEvery {
                repository.countMessagesOlderThan(retention = MessageRetention.ThirtyDays)
            } returns 5
            val delegate = createBoundDelegate()

            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            assertEquals(
                MessageRetentionConfirmation(
                    retention = MessageRetention.ThirtyDays,
                    affectedMessageCount = 5,
                ),
                delegate.state.value.messageRetentionConfirmation,
            )
            assertEquals(MessageRetention.Off, delegate.state.value.messageRetention)
            coVerify(exactly = 0) {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            }
        }
    }

    @Test
    fun onMessageRetentionSelected_whenLengthening_writesWithoutAsking() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.ThirtyDays)
            coEvery {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            } just Runs
            val delegate = createBoundDelegate()

            delegate.onMessageRetentionSelected(retention = MessageRetention.NinetyDays)
            runCurrent()

            coVerify(exactly = 0) { repository.countMessagesOlderThan(retention = any()) }
            coVerifyOrder {
                repository.setMessageRetention(
                    retention = MessageRetention.NinetyDays,
                    deleteOldMessagesNow = false,
                )
                repository.getAppSettings()
            }
            assertNull(delegate.state.value.messageRetentionConfirmation)
        }
    }

    @Test
    fun onMessageRetentionSelected_whenTurningOff_writesWithoutAsking() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.ThirtyDays)
            coEvery {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            } just Runs
            val delegate = createBoundDelegate()

            delegate.onMessageRetentionSelected(retention = MessageRetention.Off)
            runCurrent()

            coVerify(exactly = 0) { repository.countMessagesOlderThan(retention = any()) }
            coVerify(exactly = 1) {
                repository.setMessageRetention(
                    retention = MessageRetention.Off,
                    deleteOldMessagesNow = false,
                )
            }
        }
    }

    @Test
    fun onMessageRetentionSelected_whenUnchanged_doesNothing() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.ThirtyDays)
            val delegate = createBoundDelegate()

            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            coVerify(exactly = 0) { repository.countMessagesOlderThan(retention = any()) }
            coVerify(exactly = 0) {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            }
        }
    }

    @Test
    fun onMessageRetentionChangeConfirmed_deletesNowThenRefreshesState() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.Off)
            coEvery { repository.countMessagesOlderThan(retention = any()) } returns 5
            coEvery {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            } just Runs
            val delegate = createBoundDelegate()
            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            delegate.onMessageRetentionChangeConfirmed()
            runCurrent()

            coVerifyOrder {
                repository.setMessageRetention(
                    retention = MessageRetention.ThirtyDays,
                    deleteOldMessagesNow = true,
                )
                repository.getAppSettings()
            }
            assertNull(delegate.state.value.messageRetentionConfirmation)
        }
    }

    @Test
    fun onMessageRetentionChangeConfirmed_withoutPendingConfirmation_doesNothing() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            val delegate = createBoundDelegate()

            delegate.onMessageRetentionChangeConfirmed()
            runCurrent()

            coVerify(exactly = 0) {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            }
        }
    }

    @Test
    fun onMessageRetentionChangeDismissed_clearsConfirmationWithoutWriting() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.Off)
            coEvery { repository.countMessagesOlderThan(retention = any()) } returns 5
            val delegate = createBoundDelegate()
            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            delegate.onMessageRetentionChangeDismissed()
            runCurrent()

            assertNull(delegate.state.value.messageRetentionConfirmation)
            coVerify(exactly = 0) {
                repository.setMessageRetention(retention = any(), deleteOldMessagesNow = any())
            }
        }
    }

    @Test
    fun refresh_whileConfirmationIsPending_keepsTheConfirmation() {
        runTest(
            context = mainDispatcherRule.testDispatcher,
        ) {
            givenLoadedRetention(MessageRetention.Off)
            coEvery { repository.countMessagesOlderThan(retention = any()) } returns 5
            val delegate = createBoundDelegate()
            delegate.onMessageRetentionSelected(retention = MessageRetention.ThirtyDays)
            runCurrent()

            delegate.refresh()
            runCurrent()

            assertEquals(
                MessageRetentionConfirmation(
                    retention = MessageRetention.ThirtyDays,
                    affectedMessageCount = 5,
                ),
                delegate.state.value.messageRetentionConfirmation,
            )
        }
    }

    private fun givenLoadedRetention(retention: MessageRetention) {
        every { mapper.map(appSettings = settingsData) } returns
            loadedState.copy(messageRetention = retention)
    }
}

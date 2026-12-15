package com.android.messaging.data.appsettings.repository.appsettingsrepository

import android.content.Context
import android.content.res.Resources
import com.android.messaging.Factory
import com.android.messaging.R
import com.android.messaging.data.appsettings.model.AppBooleanPref
import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention
import com.android.messaging.data.appsettings.repository.AppSettingsRepositoryImpl
import com.android.messaging.data.debug.DebugFeaturesProvider
import com.android.messaging.datamodel.BugleDatabaseOperations
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseWrapper
import com.android.messaging.datamodel.action.DeleteOldMessagesAction
import com.android.messaging.datamodel.action.MessageRetentionScheduler
import com.android.messaging.datamodel.data.ParticipantData
import com.android.messaging.util.BugleGservices
import com.android.messaging.util.BuglePrefs
import com.android.messaging.util.PhoneUtils
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.mockkStatic
import io.mockk.runs
import io.mockk.slot
import io.mockk.unmockkAll
import io.mockk.verify
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
internal class AppSettingsRepositoryImplTest {

    private lateinit var factory: Factory
    private lateinit var appPrefs: BuglePrefs
    private lateinit var bugleGservices: BugleGservices
    private lateinit var context: Context
    private lateinit var dataModel: DataModel
    private lateinit var database: DatabaseWrapper
    private lateinit var debugFeaturesProvider: DebugFeaturesProvider
    private lateinit var phoneUtils: PhoneUtils
    private lateinit var resources: Resources

    @Before
    fun setUp() {
        factory = mockk()
        appPrefs = mockk()
        bugleGservices = mockk()
        context = mockk()
        dataModel = mockk()
        database = mockk()
        debugFeaturesProvider = mockk()
        phoneUtils = mockk()
        resources = mockk()

        mockkStatic(Factory::class)

        every { Factory.get() } returns factory
        every { factory.applicationPrefs } returns appPrefs
        every { factory.bugleGservices } returns bugleGservices
        every { factory.dataModel } returns dataModel
        every { dataModel.database } returns database
        every { factory.getPhoneUtils(ParticipantData.DEFAULT_SELF_SUB_ID) } returns phoneUtils
        every { context.resources } returns resources
        every { context.getString(R.string.send_sound_pref_key) } returns SEND_SOUND_PREF_KEY
        every {
            context.getString(R.string.in_conversation_sound_pref_key)
        } returns IN_CONVERSATION_SOUND_PREF_KEY
        every { context.getString(R.string.dump_sms_pref_key) } returns DUMP_SMS_PREF_KEY
        every { context.getString(R.string.dump_mms_pref_key) } returns DUMP_MMS_PREF_KEY
        every {
            context.getString(R.string.youtube_link_previews_pref_key)
        } returns YOUTUBE_LINK_PREVIEWS_PREF_KEY
        every {
            resources.getBoolean(R.bool.youtube_link_previews_pref_default)
        } returns YOUTUBE_LINK_PREVIEWS_DEFAULT
        every { context.getString(R.string.link_opening_pref_key) } returns LINK_OPENING_PREF_KEY
        every {
            context.getString(R.string.link_opening_pref_default)
        } returns LINK_OPENING_DEFAULT
        every { context.getString(R.string.message_retention_pref_key) } returns
            MESSAGE_RETENTION_PREF_KEY
        every {
            resources.getInteger(R.integer.message_retention_pref_default)
        } returns MESSAGE_RETENTION_DEFAULT
        every { resources.getBoolean(R.bool.send_sound_pref_default) } returns
            SEND_SOUND_DEFAULT
        every {
            resources.getBoolean(R.bool.in_conversation_sound_pref_default)
        } returns IN_CONVERSATION_SOUND_DEFAULT
        every { resources.getBoolean(R.bool.dump_sms_pref_default) } returns DUMP_SMS_DEFAULT
        every { resources.getBoolean(R.bool.dump_mms_pref_default) } returns DUMP_MMS_DEFAULT
        mockkObject(MessageRetentionScheduler)
        every { MessageRetentionScheduler.schedule(context) } just Runs
        mockkStatic(DeleteOldMessagesAction::class)
        every { DeleteOldMessagesAction.deleteOldMessagesNow() } just runs
        mockkStatic(BugleDatabaseOperations::class)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun getAppSettings_readsPhoneStateDebugStateAndBooleanPrefsWithResourceDefaults() {
        runTest {
            every { phoneUtils.isDefaultSmsApp } returns true
            every { phoneUtils.defaultSmsAppLabel } returns DEFAULT_SMS_APP_LABEL
            every { debugFeaturesProvider.isEnabled() } returns true
            every { appPrefs.getBoolean(SEND_SOUND_PREF_KEY, SEND_SOUND_DEFAULT) } returns false
            every {
                appPrefs.getBoolean(
                    IN_CONVERSATION_SOUND_PREF_KEY,
                    IN_CONVERSATION_SOUND_DEFAULT,
                )
            } returns true
            every { appPrefs.getBoolean(DUMP_SMS_PREF_KEY, DUMP_SMS_DEFAULT) } returns true
            every { appPrefs.getBoolean(DUMP_MMS_PREF_KEY, DUMP_MMS_DEFAULT) } returns false
            every {
                appPrefs.getBoolean(
                    YOUTUBE_LINK_PREVIEWS_PREF_KEY,
                    YOUTUBE_LINK_PREVIEWS_DEFAULT,
                )
            } returns true
            every {
                appPrefs.getString(LINK_OPENING_PREF_KEY, LINK_OPENING_DEFAULT)
            } returns LinkOpeningMode.OpenOnTap.prefValue
            every {
                appPrefs.getInt(MESSAGE_RETENTION_PREF_KEY, MESSAGE_RETENTION_DEFAULT)
            } returns MessageRetention.ThirtyDays.days

            val result = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).getAppSettings()

            assertTrue(result.isDefaultSmsApp)
            assertEquals(DEFAULT_SMS_APP_LABEL, result.defaultSmsAppLabel)
            assertFalse(result.sendSoundEnabled)
            assertTrue(result.inConversationSoundEnabled)
            assertTrue(result.youTubeLinkPreviewsEnabled)
            assertEquals(LinkOpeningMode.OpenOnTap, result.linkOpeningMode)
            assertEquals(MessageRetention.ThirtyDays, result.messageRetention)
            assertTrue(result.isDebugEnabled)
            assertTrue(result.dumpSmsEnabled)
            assertFalse(result.dumpMmsEnabled)
            verify(exactly = 1) {
                appPrefs.getBoolean(SEND_SOUND_PREF_KEY, SEND_SOUND_DEFAULT)
                appPrefs.getBoolean(
                    IN_CONVERSATION_SOUND_PREF_KEY,
                    IN_CONVERSATION_SOUND_DEFAULT,
                )
                appPrefs.getBoolean(
                    YOUTUBE_LINK_PREVIEWS_PREF_KEY,
                    YOUTUBE_LINK_PREVIEWS_DEFAULT,
                )
                appPrefs.getBoolean(DUMP_SMS_PREF_KEY, DUMP_SMS_DEFAULT)
                appPrefs.getBoolean(DUMP_MMS_PREF_KEY, DUMP_MMS_DEFAULT)
            }
        }
    }

    @Test
    fun setBooleanPref_writesEveryApplicationBooleanPreferenceKey() {
        runTest {
            every { appPrefs.putBoolean(any(), any()) } just runs
            val repository = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            )

            repository.setBooleanPref(
                pref = AppBooleanPref.SEND_SOUND,
                enabled = true,
            )
            repository.setBooleanPref(
                pref = AppBooleanPref.IN_CONVERSATION_SOUND,
                enabled = true,
            )
            repository.setBooleanPref(
                pref = AppBooleanPref.DUMP_SMS,
                enabled = false,
            )
            repository.setBooleanPref(
                pref = AppBooleanPref.DUMP_MMS,
                enabled = true,
            )
            repository.setBooleanPref(
                pref = AppBooleanPref.YOUTUBE_LINK_PREVIEWS,
                enabled = true,
            )

            verify(exactly = 1) {
                appPrefs.putBoolean(
                    SEND_SOUND_PREF_KEY,
                    true,
                )
                appPrefs.putBoolean(
                    IN_CONVERSATION_SOUND_PREF_KEY,
                    true,
                )
                appPrefs.putBoolean(
                    DUMP_SMS_PREF_KEY,
                    false,
                )
                appPrefs.putBoolean(
                    DUMP_MMS_PREF_KEY,
                    true,
                )
                appPrefs.putBoolean(
                    YOUTUBE_LINK_PREVIEWS_PREF_KEY,
                    true,
                )
            }
        }
    }

    @Test
    fun isYouTubeLinkPreviewsEnabled_readsPreferenceWithResourceDefault() {
        runTest {
            every {
                appPrefs.getBoolean(
                    YOUTUBE_LINK_PREVIEWS_PREF_KEY,
                    YOUTUBE_LINK_PREVIEWS_DEFAULT,
                )
            } returns true

            val result = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).isYouTubeLinkPreviewsEnabled()

            assertTrue(result)
        }
    }

    @Test
    fun isYouTubeLinkPreviewsEnabled_defaultsToDisabledFromResources() {
        runTest {
            every { appPrefs.getBoolean(any(), any()) } answers { secondArg() }

            val result = AppSettingsRepositoryImpl(
                context = RuntimeEnvironment.getApplication().applicationContext,
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
                messagingDbDispatcher = UnconfinedTestDispatcher(testScheduler),
                debugFeaturesProvider = debugFeaturesProvider,
            ).isYouTubeLinkPreviewsEnabled()

            assertFalse(result)
        }
    }

    @Test
    fun getLinkOpeningMode_readsEveryStoredMode() {
        runTest {
            val repository = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            )

            LinkOpeningMode.entries.forEach { mode ->
                every {
                    appPrefs.getString(LINK_OPENING_PREF_KEY, LINK_OPENING_DEFAULT)
                } returns mode.prefValue

                assertEquals(mode, repository.getLinkOpeningMode())
            }
        }
    }

    @Test
    fun getLinkOpeningMode_fallsBackToAskBeforeOpeningForUnknownStoredValue() {
        runTest {
            every {
                appPrefs.getString(LINK_OPENING_PREF_KEY, LINK_OPENING_DEFAULT)
            } returns "unknown"

            val result = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).getLinkOpeningMode()

            assertEquals(LinkOpeningMode.AskBeforeOpening, result)
        }
    }

    @Test
    fun getLinkOpeningMode_defaultsToAskBeforeOpeningFromResources() {
        runTest {
            every { appPrefs.getString(any(), any()) } answers { secondArg() }

            val result = AppSettingsRepositoryImpl(
                context = RuntimeEnvironment.getApplication().applicationContext,
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
                messagingDbDispatcher = UnconfinedTestDispatcher(testScheduler),
                debugFeaturesProvider = debugFeaturesProvider,
            ).getLinkOpeningMode()

            assertEquals(LinkOpeningMode.AskBeforeOpening, result)
        }
    }

    @Test
    fun setLinkOpeningMode_writesModePreferenceValue() {
        runTest {
            every { appPrefs.putString(any(), any()) } just runs

            createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).setLinkOpeningMode(mode = LinkOpeningMode.DoNotOpen)

            verify(exactly = 1) {
                appPrefs.putString(LINK_OPENING_PREF_KEY, LinkOpeningMode.DoNotOpen.prefValue)
            }
        }
    }

    @Test
    fun getAppSettings_keepsEverythingForAnUnknownRetentionValue() {
        runTest {
            givenUnrelatedSettingsAtDefaults()
            every {
                appPrefs.getInt(MESSAGE_RETENTION_PREF_KEY, MESSAGE_RETENTION_DEFAULT)
            } returns 60

            val result = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).getAppSettings()

            assertEquals(MessageRetention.Off, result.messageRetention)
        }
    }

    @Test
    fun getAppSettings_defaultsRetentionToOffFromResources() {
        runTest {
            givenUnrelatedSettingsAtDefaults()
            every { appPrefs.getInt(any(), any()) } answers { secondArg() }

            val result = AppSettingsRepositoryImpl(
                context = RuntimeEnvironment.getApplication().applicationContext,
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
                messagingDbDispatcher = UnconfinedTestDispatcher(testScheduler),
                debugFeaturesProvider = debugFeaturesProvider,
            ).getAppSettings()

            assertEquals(MessageRetention.Off, result.messageRetention)
        }
    }

    @Test
    fun setMessageRetention_writesDaysAndSchedulesThePeriodicJob() {
        runTest {
            every { appPrefs.putInt(any(), any()) } just runs

            createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).setMessageRetention(
                retention = MessageRetention.NinetyDays,
                deleteOldMessagesNow = false,
            )

            verify(exactly = 1) {
                appPrefs.putInt(MESSAGE_RETENTION_PREF_KEY, 90)
                MessageRetentionScheduler.schedule(context)
            }
            verify(exactly = 0) { DeleteOldMessagesAction.deleteOldMessagesNow() }
        }
    }

    @Test
    fun setMessageRetention_withDeleteNow_alsoRunsAPass() {
        runTest {
            every { appPrefs.putInt(any(), any()) } just runs

            createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).setMessageRetention(
                retention = MessageRetention.ThirtyDays,
                deleteOldMessagesNow = true,
            )

            verify(exactly = 1) {
                appPrefs.putInt(MESSAGE_RETENTION_PREF_KEY, 30)
                DeleteOldMessagesAction.deleteOldMessagesNow()
            }
        }
    }

    @Test
    fun countMessagesOlderThan_countsMessagesBeforeTheCutoff() {
        runTest {
            val before = System.currentTimeMillis() - MessageRetention.ThirtyDays.days * DAY_MILLIS
            val cutoff = slot<Long>()
            every {
                BugleDatabaseOperations.countMessagesOlderThan(database, capture(cutoff))
            } returns 5

            val count = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).countMessagesOlderThan(retention = MessageRetention.ThirtyDays)

            assertEquals(5, count)
            verify(exactly = 1) {
                BugleDatabaseOperations.countMessagesOlderThan(database, cutoff.captured)
            }
            assertTrue(cutoff.captured in before..(before + MINUTE_MILLIS))
        }
    }

    @Test
    fun countMessagesOlderThan_forOff_countsNothingWithoutTouchingTheDatabase() {
        runTest {
            val count = createRepository(
                ioDispatcher = UnconfinedTestDispatcher(testScheduler),
            ).countMessagesOlderThan(retention = MessageRetention.Off)

            assertEquals(0, count)
            verify(exactly = 0) {
                BugleDatabaseOperations.countMessagesOlderThan(any(), any())
            }
        }
    }

    /** The settings read by [getAppSettings] other than the one under test keep their defaults. */
    private fun givenUnrelatedSettingsAtDefaults() {
        every { phoneUtils.isDefaultSmsApp } returns false
        every { phoneUtils.defaultSmsAppLabel } returns DEFAULT_SMS_APP_LABEL
        every { debugFeaturesProvider.isEnabled() } returns false
        every { appPrefs.getBoolean(any(), any()) } answers { secondArg() }
        every { appPrefs.getString(any(), any()) } answers { secondArg() }
    }

    private fun createRepository(ioDispatcher: CoroutineDispatcher): AppSettingsRepositoryImpl {
        return AppSettingsRepositoryImpl(
            context = context,
            ioDispatcher = ioDispatcher,
            messagingDbDispatcher = ioDispatcher,
            debugFeaturesProvider = debugFeaturesProvider,
        )
    }

    private companion object {
        private const val DAY_MILLIS = 24L * 60 * 60 * 1000
        private const val DEFAULT_SMS_APP_LABEL = "Messaging"
        private const val DUMP_MMS_DEFAULT = false
        private const val DUMP_MMS_PREF_KEY = "dump_mms"
        private const val DUMP_SMS_DEFAULT = true
        private const val DUMP_SMS_PREF_KEY = "dump_sms"
        private const val IN_CONVERSATION_SOUND_DEFAULT = false
        private const val IN_CONVERSATION_SOUND_PREF_KEY = "in_conversation_sound"
        private const val LINK_OPENING_DEFAULT = "ask"
        private const val LINK_OPENING_PREF_KEY = "link_opening"
        private const val MESSAGE_RETENTION_DEFAULT = 0
        private const val MESSAGE_RETENTION_PREF_KEY = "message_retention_days"
        private const val MINUTE_MILLIS = 60L * 1000
        private const val SEND_SOUND_DEFAULT = true
        private const val SEND_SOUND_PREF_KEY = "send_sound"
        private const val YOUTUBE_LINK_PREVIEWS_DEFAULT = false
        private const val YOUTUBE_LINK_PREVIEWS_PREF_KEY = "youtube_link_previews"
    }
}

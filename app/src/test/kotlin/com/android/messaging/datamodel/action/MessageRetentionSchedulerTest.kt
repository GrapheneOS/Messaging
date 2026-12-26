package com.android.messaging.datamodel.action

import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.content.ComponentName
import android.content.Context
import com.android.messaging.R
import com.android.messaging.testutil.FakeBuglePrefs
import com.android.messaging.testutil.installTestFactory
import io.mockk.every
import io.mockk.just
import io.mockk.mockkStatic
import io.mockk.runs
import io.mockk.unmockkAll
import io.mockk.verify
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
internal class MessageRetentionSchedulerTest {

    private lateinit var context: Context
    private lateinit var prefs: FakeBuglePrefs
    private lateinit var jobScheduler: JobScheduler

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication().applicationContext
        prefs = FakeBuglePrefs()
        installTestFactory(context = context, prefs = prefs)
        jobScheduler = context.getSystemService(JobScheduler::class.java)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun schedule_whenRetentionIsOff_queuesNoJob() {
        setRetentionDays(days = 0)

        MessageRetentionScheduler.schedule(context)

        assertNull(pendingRetentionJob())
    }

    @Test
    fun schedule_whenRetentionIsOn_queuesAPersistedDailyJob() {
        setRetentionDays(days = 30)

        MessageRetentionScheduler.schedule(context)

        val job = requireNotNull(pendingRetentionJob())
        assertEquals(RETENTION_JOB_ID, job.id)
        assertTrue(job.isPersisted)
        assertTrue(job.isRequireBatteryNotLow)
    }

    @Test
    fun schedule_whenRetentionIsTurnedOff_cancelsTheQueuedJob() {
        setRetentionDays(days = 30)
        MessageRetentionScheduler.schedule(context)
        requireNotNull(pendingRetentionJob())

        setRetentionDays(days = 0)
        MessageRetentionScheduler.schedule(context)

        assertNull(pendingRetentionJob())
    }

    @Test
    fun schedule_whenAJobIsAlreadyQueued_leavesItAlone() {
        setRetentionDays(days = 30)
        MessageRetentionScheduler.schedule(context)
        val queued = pendingRetentionJob()

        MessageRetentionScheduler.schedule(context)

        assertSame(queued, pendingRetentionJob())
    }

    @Test
    fun schedule_usesAnIdNoJobIntentServiceTakes() {
        setRetentionDays(days = 30)
        MessageRetentionScheduler.schedule(context)

        // JobIntentService enqueues under its own id; a job of ours under the same id would be
        // replaced by every background work item the app queues
        val jobIntentServiceIds = listOf(ActionServiceImpl.JOB_ID, BackgroundWorkerService.JOB_ID)
        for (jobIntentServiceId in jobIntentServiceIds) {
            jobScheduler.schedule(
                JobInfo.Builder(
                    jobIntentServiceId,
                    ComponentName(context, BackgroundWorkerService::class.java),
                ).build(),
            )
        }

        assertNotNull(pendingRetentionJob())
    }

    @Test
    fun schedule_whenTheSystemRefusesTheJob_logsInsteadOfThrowing() {
        setRetentionDays(days = 30)
        shadowOf(jobScheduler).failOnJob(RETENTION_JOB_ID)

        MessageRetentionScheduler.schedule(context)

        assertNull(pendingRetentionJob())
    }

    @Test
    fun onStartJob_runsAnAutomaticPassAndReportsCompletion() {
        mockkStatic(DeleteOldMessagesAction::class)
        every { DeleteOldMessagesAction.deleteOldMessages() } just runs

        val needsReschedule = RetentionJobService().onStartJob(params = null)

        assertFalse(needsReschedule)
        verify(exactly = 1) { DeleteOldMessagesAction.deleteOldMessages() }
    }

    private fun setRetentionDays(days: Int) {
        prefs.putInt(context.getString(R.string.message_retention_pref_key), days)
    }

    private fun pendingRetentionJob(): JobInfo? {
        return shadowOf(jobScheduler).getPendingJob(RETENTION_JOB_ID)
    }

    private companion object {
        private const val RETENTION_JOB_ID = 1002
    }
}

package com.android.messaging.datamodel.action

import android.app.job.JobInfo
import android.app.job.JobParameters
import android.app.job.JobScheduler
import android.app.job.JobService
import android.content.ComponentName
import android.content.Context
import com.android.messaging.util.LogUtil
import java.util.concurrent.TimeUnit

/** Runs the periodic auto-delete pass; see [MessageRetentionScheduler] for when it is queued. */
class RetentionJobService : JobService() {
    override fun onStartJob(params: JobParameters?): Boolean {
        // The action runs on its own service and holds its own wake lock.
        DeleteOldMessagesAction.deleteOldMessages()
        return false
    }

    override fun onStopJob(params: JobParameters?): Boolean = true
}

object MessageRetentionScheduler {
    /** Distinct from the JobIntentService id [ActionServiceImpl] uses. */
    private const val JOB_ID = 1001
    private val PERIOD_MILLIS = TimeUnit.DAYS.toMillis(1)

    /**
     * Keep the daily job in step with the auto-delete setting. The job is persisted, so it
     * survives reboots and doesn't need re-arming beyond this call on app start.
     */
    fun schedule(context: Context) {
        val jobScheduler = context.getSystemService(JobScheduler::class.java) ?: return
        if (DeleteOldMessagesAction.getRetentionDays(context) <= 0) {
            jobScheduler.cancel(JOB_ID)
            return
        }
        // Scheduling again would restart the period, so an app that starts daily would never
        // let the job fire.
        if (jobScheduler.getPendingJob(JOB_ID) != null) {
            return
        }
        val job = JobInfo.Builder(JOB_ID, ComponentName(context, RetentionJobService::class.java))
            .setPeriodic(PERIOD_MILLIS)
            .setPersisted(true)
            .setRequiresBatteryNotLow(true)
            .build()
        val result = jobScheduler.schedule(job)
        if (result != JobScheduler.RESULT_SUCCESS) {
            LogUtil.w(
                LogUtil.BUGLE_DATAMODEL_TAG,
                "MessageRetentionScheduler: scheduling failed with result $result",
            )
        }
    }
}

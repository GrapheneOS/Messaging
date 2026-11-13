package com.android.messaging.domain.media.usecase

import com.android.messaging.data.media.repository.MediaScratchRepository
import com.android.messaging.di.core.IoDispatcher
import com.android.messaging.util.BuglePrefs
import com.android.messaging.util.BuglePrefsKeys
import com.android.messaging.util.LogUtil
import com.android.messaging.util.core.extension.unitFlow
import javax.inject.Inject
import kotlin.time.Duration.Companion.days
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flowOn

internal interface DeleteOrphanedScratchFiles {
    operator fun invoke(): Flow<Unit>
}

internal class DeleteOrphanedScratchFilesImpl @Inject constructor(
    private val mediaScratchRepository: MediaScratchRepository,
    @param:IoDispatcher
    private val ioDispatcher: CoroutineDispatcher,
) : DeleteOrphanedScratchFiles {

    override operator fun invoke(): Flow<Unit> {
        return unitFlow {
            val prefs = BuglePrefs.getApplicationPrefs()
            val nowMillis = System.currentTimeMillis()

            if (isCleanupDue(prefs = prefs, nowMillis = nowMillis)) {
                mediaScratchRepository
                    .deleteExpiredUnreferencedFiles(
                        expiryTimeMillis = nowMillis - GRACE_PERIOD.inWholeMilliseconds,
                    )
                    .collect()
                prefs.putLong(BuglePrefsKeys.LAST_SCRATCH_FILE_CLEANUP_TIME, nowMillis)
            }
        }.catch { exception ->
            LogUtil.w(TAG, "Could not delete orphaned scratch files", exception)
        }.flowOn(ioDispatcher)
    }

    private fun isCleanupDue(prefs: BuglePrefs, nowMillis: Long): Boolean {
        val lastCleanupMillis = prefs.getLong(
            BuglePrefsKeys.LAST_SCRATCH_FILE_CLEANUP_TIME,
            BuglePrefsKeys.LAST_SCRATCH_FILE_CLEANUP_TIME_DEFAULT,
        )
        val elapsedMillis = nowMillis - lastCleanupMillis
        val isClockMovedBack = elapsedMillis < 0

        return isClockMovedBack || elapsedMillis >= CLEANUP_INTERVAL.inWholeMilliseconds
    }

    private companion object {
        private const val TAG = "OrphanedScratchFiles"

        private val CLEANUP_INTERVAL = 1.days

        private val GRACE_PERIOD = 1.days
    }
}

package com.android.messaging.data.media.repository

import android.content.Context
import androidx.core.net.toUri
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseHelper
import com.android.messaging.datamodel.DatabaseHelper.ConversationColumns
import com.android.messaging.datamodel.DatabaseHelper.PartColumns
import com.android.messaging.datamodel.MediaScratchFileProvider
import com.android.messaging.di.core.MessagingDbDispatcher
import com.android.messaging.util.LogUtil
import com.android.messaging.util.core.extension.unitFlow
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

internal interface MediaScratchRepository {
    fun deleteExpiredUnreferencedFiles(expiryTimeMillis: Long): Flow<Unit>
}

internal class MediaScratchRepositoryImpl @Inject constructor(
    @param:ApplicationContext
    private val context: Context,
    @param:MessagingDbDispatcher
    private val messagingDbDispatcher: CoroutineDispatcher,
) : MediaScratchRepository {

    override fun deleteExpiredUnreferencedFiles(expiryTimeMillis: Long): Flow<Unit> {
        return unitFlow {
            val expiredFiles = listExpiredFiles(expiryTimeMillis = expiryTimeMillis)

            if (expiredFiles.isNotEmpty()) {
                deleteUnreferencedFiles(files = expiredFiles)
            }
        }.flowOn(messagingDbDispatcher)
    }

    private fun listExpiredFiles(expiryTimeMillis: Long): List<File> {
        return MediaScratchFileProvider
            .getDirectory(context)
            .listFiles()
            .orEmpty()
            .filter { file -> file.lastModified() <= expiryTimeMillis }
    }

    private fun deleteUnreferencedFiles(files: List<File>) {
        val referencedFiles = queryReferencedFiles()
        val deletedFileCount = files
            .filterNot(referencedFiles::contains)
            .count(File::delete)

        if (deletedFileCount > 0) {
            LogUtil.i(TAG, "Deleted $deletedFileCount orphaned scratch files")
        }
    }

    private fun queryReferencedFiles(): Set<File> {
        val scratchUriPattern = "${MediaScratchFileProvider.getUriBuilder().build()}/%"

        return REFERENCING_COLUMNS.flatMapTo(mutableSetOf()) { (table, column) ->
            queryScratchFiles(
                table = table,
                column = column,
                scratchUriPattern = scratchUriPattern,
            )
        }
    }

    private fun queryScratchFiles(
        table: String,
        column: String,
        scratchUriPattern: String,
    ): List<File> {
        return DataModel.get().database.query(
            table,
            arrayOf(column),
            "$column LIKE ?",
            arrayOf(scratchUriPattern),
            null,
            null,
            null,
        ).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    MediaScratchFileProvider
                        .getFileFromUri(cursor.getString(0).toUri())
                        ?.let(::add)
                }
            }
        }
    }

    private companion object {
        private const val TAG = "MediaScratchRepository"

        private val REFERENCING_COLUMNS = listOf(
            DatabaseHelper.PARTS_TABLE to PartColumns.CONTENT_URI,
            DatabaseHelper.CONVERSATIONS_TABLE to ConversationColumns.PREVIEW_URI,
            DatabaseHelper.CONVERSATIONS_TABLE to ConversationColumns.DRAFT_PREVIEW_URI,
        )
    }
}

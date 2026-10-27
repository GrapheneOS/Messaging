package com.android.messaging.data.extension

import android.content.ContentResolver
import android.database.ContentObserver
import android.net.Uri
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

internal fun ContentResolver.observeChanges(uris: List<Uri>): Flow<Unit> {
    return callbackFlow {
        val observer = object : ContentObserver(null) {
            override fun onChange(selfChange: Boolean) {
                trySend(Unit)
            }
        }

        uris.forEach { uri ->
            registerContentObserver(uri, true, observer)
        }

        trySend(Unit)

        awaitClose {
            unregisterContentObserver(observer)
        }
    }
}

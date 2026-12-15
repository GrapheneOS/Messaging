/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.messaging.datamodel.action;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.android.messaging.Factory;
import com.android.messaging.R;
import com.android.messaging.data.appsettings.model.MessageRetention;
import com.android.messaging.datamodel.BugleDatabaseOperations;
import com.android.messaging.datamodel.BugleDatabaseOperations.OldMessageDeletion;
import com.android.messaging.datamodel.BugleNotifications;
import com.android.messaging.datamodel.DataModel;
import com.android.messaging.datamodel.DatabaseWrapper;
import com.android.messaging.datamodel.MessagingContentProvider;
import com.android.messaging.sms.MmsUtils;
import com.android.messaging.util.BuglePrefs;
import com.android.messaging.util.BuglePrefsKeys;
import com.android.messaging.util.LogUtil;
import com.android.messaging.util.NotificationChannelUtil;
import com.android.messaging.util.PhoneUtils;
import com.android.messaging.widget.WidgetConversationProvider;
import com.google.common.annotations.VisibleForTesting;

/**
 * Action that deletes the messages older than the age chosen in the auto-delete setting, both
 * locally and in telephony.
 */
public class DeleteOldMessagesAction extends Action implements Parcelable {
    private static final String TAG = LogUtil.BUGLE_DATAMODEL_TAG;
    private static final long DAY_MILLIS = 24L * 60L * 60L * 1000L;
    /** Automatic passes run at most this often; an explicit request always runs. */
    @VisibleForTesting
    static final long MIN_AUTOMATIC_RUN_INTERVAL_MILLIS = DAY_MILLIS;
    private static final String KEY_RUN_NOW = "run_now";

    /**
     * Run an automatic pass: unless auto-delete is off, this isn't the default SMS app, or a pass
     * ran recently.
     */
    public static void deleteOldMessages() {
        new DeleteOldMessagesAction(false).start();
    }

    /**
     * Run a pass now (as long as auto-delete is on), e.g. after the setting was shortened.
     */
    public static void deleteOldMessagesNow() {
        new DeleteOldMessagesAction(true).start();
    }

    /** The auto-delete setting in days; 0 keeps every message. */
    public static int getRetentionDays(final Context context) {
        return MessageRetention.fromDays(BuglePrefs.getApplicationPrefs().getInt(
                context.getString(R.string.message_retention_pref_key),
                context.getResources().getInteger(R.integer.message_retention_pref_default)))
                .getDays();
    }

    private DeleteOldMessagesAction(final boolean runNow) {
        super();
        actionParameters.putBoolean(KEY_RUN_NOW, runNow);
    }

    @Override
    protected Object executeAction() {
        final Context context = Factory.get().getApplicationContext();
        if (getRetentionDays(context) <= 0) {
            LogUtil.i(TAG, "DeleteOldMessagesAction: auto-delete is off; nothing to do");
            return null;
        }
        if (!PhoneUtils.getDefault().isDefaultSmsApp()) {
            // Only the default SMS app may delete from telephony. A local-only deletion would be
            // undone by the next sync.
            LogUtil.w(TAG, "DeleteOldMessagesAction: not the default SMS app; nothing to do");
            return null;
        }
        if (!actionParameters.getBoolean(KEY_RUN_NOW, false) && ranRecently()) {
            LogUtil.i(TAG, "DeleteOldMessagesAction: a pass ran recently; skipping");
            return null;
        }
        requestBackgroundWork();
        return null;
    }

    private static boolean ranRecently() {
        final long lastRunTime = BuglePrefs.getApplicationPrefs().getLong(
                BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME,
                BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME_DEFAULT);
        return lastRunTime >= 0
                && System.currentTimeMillis() - lastRunTime < MIN_AUTOMATIC_RUN_INTERVAL_MILLIS;
    }

    @Override
    protected Bundle doBackgroundWork() {
        final Context context = Factory.get().getApplicationContext();
        final long now = System.currentTimeMillis();
        final int retentionDays = getRetentionDays(context);
        if (retentionDays <= 0) {
            // The setting was turned off between queuing this action and running it
            LogUtil.i(TAG, "DeleteOldMessagesAction: auto-delete is off; nothing to do");
            return null;
        }
        final long cutoffTimestamp = now - retentionDays * DAY_MILLIS;
        // Stamped before the pass so that a crash midway can't turn every process start into
        // another attempt.
        BuglePrefs.getApplicationPrefs().putLong(
                BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME, now);

        // Delete locally first so that sync, which runs on this same worker, can't bring the
        // messages back between the two deletions.
        final DatabaseWrapper db = DataModel.get().getDatabase();
        final int messageCount = (int) BugleDatabaseOperations.countMessagesOlderThan(
                db, cutoffTimestamp);
        final OldMessageDeletion deletion =
                BugleDatabaseOperations.deleteOldMessages(db, cutoffTimestamp);
        for (final String conversationId : deletion.deletedConversationIds) {
            NotificationChannelUtil.INSTANCE.deleteChannel(conversationId);
        }

        final int telephonyCount = MmsUtils.deleteOldMessages(cutoffTimestamp);

        if (messageCount > 0) {
            for (final String conversationId : deletion.affectedConversationIds) {
                MessagingContentProvider.notifyMessagesChanged(conversationId);
            }
            MessagingContentProvider.notifyConversationListChanged();
            for (final String conversationId : deletion.deletedConversationIds) {
                WidgetConversationProvider.notifyConversationDeleted(context, conversationId);
            }
            BugleNotifications.update(null /* conversationId */, BugleNotifications.UPDATE_MESSAGES);
        }
        LogUtil.i(TAG, "DeleteOldMessagesAction: deleted " + messageCount + " messages and "
                + telephonyCount + " telephony rows older than " + cutoffTimestamp
                + "; removed " + deletion.deletedConversationIds.size() + " empty conversations");
        return null;
    }

    private DeleteOldMessagesAction(final Parcel in) {
        super(in);
    }

    public static final Parcelable.Creator<DeleteOldMessagesAction> CREATOR
            = new Parcelable.Creator<DeleteOldMessagesAction>() {
        @Override
        public DeleteOldMessagesAction createFromParcel(final Parcel in) {
            return new DeleteOldMessagesAction(in);
        }

        @Override
        public DeleteOldMessagesAction[] newArray(final int size) {
            return new DeleteOldMessagesAction[size];
        }
    };

    @Override
    public void writeToParcel(@NonNull final Parcel parcel, final int flags) {
        writeActionToParcel(parcel, flags);
    }
}

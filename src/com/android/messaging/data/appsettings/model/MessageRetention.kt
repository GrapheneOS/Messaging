package com.android.messaging.data.appsettings.model

import androidx.annotation.StringRes
import com.android.messaging.R

/** Age past which messages are deleted automatically; [Off] keeps every message. */
internal enum class MessageRetention(
    val days: Int,
    @param:StringRes val labelResId: Int,
) {
    Off(days = 0, labelResId = R.string.message_retention_off),
    ThirtyDays(days = 30, labelResId = R.string.message_retention_30_days),
    NinetyDays(days = 90, labelResId = R.string.message_retention_90_days),
    OneYear(days = 365, labelResId = R.string.message_retention_1_year),
    ;

    /**
     * Whether switching from [current] to this policy deletes messages that [current] still
     * keeps, i.e. whether the change needs to be confirmed before it is applied.
     */
    fun deletesMessagesKeptBy(current: MessageRetention): Boolean {
        return days > 0 && (current.days == 0 || days < current.days)
    }

    companion object {
        /** The policy stored as a number of days; a value this version doesn't know keeps everything. */
        @JvmStatic
        fun fromDays(days: Int): MessageRetention = entries.firstOrNull { it.days == days } ?: Off
    }
}

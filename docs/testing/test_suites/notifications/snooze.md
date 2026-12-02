# Snooze

## Disabling notifications for several conversations using Snooze

### Preconditions

- Several unblocked conversations have notifications enabled.

### Steps

1. Select several conversations, leaving others unselected, and set `Snooze chat` to `Always`.
2. Minimize Messaging and receive one SMS in each conversation.
3. In settings for one snoozed conversation, select `Unsnooze chat`.
4. Minimize the app and receive an SMS in the unsnoozed conversation and another still-snoozed conversation.

### Expected Result

- While Snooze is active, notifications appear only for conversations that are not snoozed.
- After unsnoozing, a new SMS in that conversation triggers a notification. Still-snoozed conversations do not show notifications.
- All messages are saved in their respective conversations.

---

## Snoozing one conversation

### Preconditions

- Several unblocked conversations have notifications enabled.

### Steps

1. In settings for one conversation, select `Snooze chat > 1 hour`.
2. Put Messaging in the background.
3. Receive SMS messages in this and other conversations.
4. Check notifications and open the snoozed conversation.

### Expected Result

- Notifications appear only for the other conversations.
- The received SMS in the snoozed conversation is preserved.
- Snooze remains active.

---

## Preserving Snooze Always after restarting

### Preconditions

- Notifications are enabled; the conversation is neither blocked nor snoozed.

### Steps

1. Select `Snooze chat > Always`.
2. Close and relaunch Messaging.
3. Minimize the app and receive an SMS.
4. Open conversation settings and select `Unsnooze chat`.
5. Minimize the app and receive a new SMS.

### Expected Result

- After restart, Snooze remains active and the first SMS does not trigger a notification.
- After unsnoozing, a notification appears for the next SMS.

---

## Receiving notifications after Snooze expires

### Preconditions

- Notifications are enabled.
- The conversation is not blocked.

### Steps

1. Set `Snooze chat > 1 hour`.
2. Minimize Messaging and receive an SMS before the hour expires.
3. Receive another SMS after the hour expires.
4. Check notifications and conversation settings.

### Expected Result

- Before the hour expires, the SMS is saved without a notification.
- After Snooze expires, the new SMS triggers a notification.
- Snooze is no longer active.

---

## Preserving the Snooze expiry time after app restart and device reboot

### Preconditions

- Notifications are enabled.
- The conversation is not blocked.
- Automatic time is enabled.

### Steps

1. Set `Snooze chat > 1 hour` and note the time.
2. Close and reopen Messaging, then reboot the device before the hour expires.
3. Unlock the device, minimize Messaging and receive an SMS.
4. Receive another SMS shortly before the hour expires.
5. Receive a new SMS after the original hour expires.

### Expected Result

- Before the hour expires, messages are saved without notifications.
- After the original expiry time, a notification appears.
- The period does not restart after app restart or device reboot.
- All messages are preserved.

---

## Incoming message sound in an open snoozed conversation

### Preconditions

- Device sound is enabled.
- `In-conversation message sounds` is enabled in Settings.
- The conversation is open.

### Steps

1. Receive an SMS in the open conversation and check the sound.
2. Set `Snooze chat > Always`.
3. Return to the conversation and receive a new SMS.

### Expected Result

- Before Snooze, the incoming message sound plays.
- While Snooze is active, the new SMS appears without that sound.

---

## Replacing temporary Snooze with indefinite Snooze

### Preconditions

- There is a conversation with notifications enabled and another conversation for comparison.

### Steps

1. Enable `Snooze chat` for 1 hour.
2. Before the hour expires, cancel Snooze and enable it with `Always`.
3. Wait for the original hour to expire.
4. Receive SMS messages in both conversations.

### Expected Result

- The conversation set to `Always` does not show a notification even after the original period expires.
- A notification appears for the other conversation.
- Both messages are preserved.

---

## Independence of Snooze and in-conversation sound

### Preconditions

- `Snooze chat > Always` is enabled for one conversation, while notifications are enabled for another.
- `In-conversation message sounds` is enabled in Messaging settings.

### Steps

1. Disable `In-conversation message sounds`.
2. Minimize the app and receive SMS messages in both conversations.
3. Enable in-conversation sound again.
4. Check Snooze status.

### Expected Result

- Changing in-conversation sound does not cancel Snooze.
- While the app is minimized, a notification appears only for the conversation without Snooze.

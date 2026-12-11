# Notification Settings

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Disabling and re-enabling notifications for one conversation

### Preconditions

- Android notifications for Messaging are enabled. Two unblocked conversations have notifications enabled and Snooze off.

### Steps

1. Open the first conversation's settings, tap `Notifications`, and turn off its notifications in Android settings.
2. Put Messaging in the background and receive one SMS in each conversation.
3. Verify that only the second conversation produces a notification.
4. Open the first conversation and verify that its SMS was saved.
5. Tap `Notifications` in the first conversation's settings and enable its notifications again.
6. Put Messaging in the background and receive another SMS in the first conversation.
7. Verify that a notification appears for the new SMS.
8. Tap it and verify that it opens the first conversation containing both incoming SMS messages.
9. Open the second conversation and verify that its message remains.

### Expected Result

- Disabling notifications for one conversation does not affect the other.
- After re-enabling notifications, new messages generate notifications that open the corresponding conversation.
- All SMS messages are retained without duplicates.

---

## Notifications with sounds disabled in an open conversation

### Preconditions

- Two unblocked, unsnoozed conversations produce audible notifications. Device sound is on and Do Not Disturb is off. Record channel and volume settings. Select an identifiable sound and eliminate unrelated sounds.
- Record the original `In-conversation message sounds` setting and disable it in Messaging.
- Open the first conversation and clear previous notifications.

### Steps

1. Receive an SMS with text in the open conversation. Verify receipt and check the sound and notification shade before receiving the next SMS.
2. While the first conversation remains open, receive an SMS with different text in the second conversation. Check sound and the shade separately.
3. Verify in the conversation list that the second conversation is unread. Open it and compare both message histories.
4. Restore the original sound setting, notification channel settings, and volume.

### Expected Result

- An SMS in the open conversation appears without an incoming message sound or a separate notification.
- The second conversation produces an ordinary notification and its message remains unread.

---

## Preserving custom notification settings for a conversation

### Preconditions

- A conversation has a custom notification sound and vibration is disabled.
- The general incoming messages channel has different sound and vibration settings.

### Steps

1. Open the conversation's settings and tap `Notifications`.
2. Record the conversation name and its channel's sound and vibration settings.
3. Return to Messaging from Android settings and put the app in the background.
4. Receive an SMS in the conversation.
5. Open the conversation to verify the new SMS, then reopen notification settings and compare them with the recorded values.

### Expected Result

- The custom sound and disabled vibration are preserved.
- General channel settings do not override the custom settings.
- The received SMS remains in the history.

---

## Removing the notification channel when deleting a conversation

### Preconditions

- A separate test profile contains at least two conversations with their own notification channels. Record the contact names or numbers and each channel's settings before deletion.

### Steps

1. Delete one test conversation and confirm. Wait within the agreed period for the list to update.
2. Verify that only the intended conversation disappears and its notification channel is removed.
3. Open Android notification settings for Messaging.
4. Verify that the deleted conversation's channel is no longer active and the other channel retains its original settings.
5. Close Android settings. With Messaging in the background, receive a text SMS in the remaining conversation and check its notification and channel settings.

### Expected Result

- The deleted conversation's channel is no longer active.
- The remaining conversation's channel and settings are preserved.
- The new SMS notification belongs to the remaining conversation.

---

## Preserving notification settings when archiving a conversation

### Preconditions

- An unblocked conversation with Snooze off contains SMS messages and uses a custom notification sound. Verify that notifications work and record the channel settings and history.
- Other conversations are available for comparison.

### Steps

1. Archive the conversation with custom notification settings.
2. Close and relaunch Messaging.
3. Open the conversation from `Archived` and check its notification settings.
4. Return to Messaging from Android settings and put it in the background. Receive an SMS with text, check the notification, then reopen the conversation and compare its history and channel settings.

### Expected Result

- The custom sound remains after archiving and restarting.
- Old and new messages appear in the same history.
- Other conversations remain unchanged.

---

## Extra Coverage

### Inheriting sound and vibration in new conversation notification channels

#### Preconditions

- App notifications are allowed. In a test profile, prepare unblocked, unsnoozed conversations A and B without individual channels. For example, leave a draft in each without opening `Notifications` or receiving messages in either. A can receive an SMS.
- Conversation C already has a custom channel. Record the sound and vibration settings for C and the general `Incoming messages` channel. Choose available values for the general channel that differ from C.
- Verify that Android settings exposes the channels and parameters. A heard sound or vibration alone does not establish the settings.

#### Steps

1. Change the sound and vibration of the general `Incoming messages` channel in Android settings and verify the new values.
2. Put Messaging in the background and receive an SMS with text in A. Verify that a notification appears. From the notification or the channel list in Android settings, find A's channel and inspect sound and vibration before opening `Notifications` from A's conversation settings.
3. Without receiving a message in B, open it from the list and tap `Notifications` in its conversation settings.
4. Verify that Android opens B's settings. Compare both values with the general channel.
5. Open C's settings and compare them with the original values.
6. Record results and restore the general channel settings even if the test ends early.

#### Expected Result

- A's channel is created when its first notification appears and inherits the updated sound and vibration from the general channel.
- Opening `Notifications` for B creates its own channel before a message arrives. Android displays the updated sound and vibration inherited from the general channel.
- C's sound and vibration remain unchanged.

---

### Removing a notification channel after clearing the only draft

#### Preconditions

- A test number has no sent or received messages, saved drafts, or dedicated notification channel.
- Another conversation has an existing notification channel.
- Use a separate recipient without important data. Do not clear drafts or change the channel in the other conversation.

#### Steps

1. Open a new conversation, enter text, and return to the conversation list.
2. Reopen the new conversation and create its channel via `Notifications` in conversation settings.
3. Return to the composer, clear the draft completely, and return to the list without sending.
4. Wait for the list to update, then check channels in Android notification settings. If that screen is already open, leave it and reopen it.

#### Expected Result

- The empty conversation disappears from the list and its channel is removed.
- The other conversation and channel remain unchanged.

---

# Notification Settings

## Disabling notifications for one conversation

### Preconditions

- Messaging notifications are allowed in system settings.
- Several unblocked conversations have notifications enabled.

### Steps

1. Open settings for the first conversation and disable its notifications.
2. Put Messaging in the background.
3. Receive an SMS in the conversation with notifications disabled and in other conversations with notifications enabled.
4. Check the notifications.
5. Enable notifications for the first conversation again.
6. Minimize Messaging and receive a new SMS in the first conversation.

### Expected Result

- While the first conversation's notifications are disabled, notifications appear only for conversations with notifications enabled.
- After enabling notifications for the first conversation, a notification appears for the new SMS.
- All received messages are saved in their respective conversations.

---

## Notifications when in-conversation sound is disabled

### Preconditions

- Notifications with sound are allowed.
- `In-conversation message sounds` is disabled in Messaging settings.
- A conversation is open.

### Steps

1. Receive an SMS in the open conversation.
2. Without closing it, receive an SMS in another conversation.
3. Check the sound and notification shade.

### Expected Result

- The message in the open conversation appears without an in-conversation sound or separate notification.
- A normal notification appears for the other conversation, and the message remains unread.

---

## Receiving an SMS after re-enabling a notification channel

### Preconditions

- Messaging notifications are allowed at the app level.
- An unblocked conversation with notifications enabled exists.

### Steps

1. Open `Settings > Apps > Messaging > Notifications` and disable the channel used for this conversation's notifications.
2. Put Messaging in the background and receive an SMS.
3. Check the notification shade and conversation history.
4. Enable the channel again in the same system settings.
5. Put Messaging in the background and receive another SMS.
6. Tap the new notification.

### Expected Result

- The first SMS is saved in the history but no notification appears while the channel is disabled.
- After enabling the channel, a notification appears for the next SMS.
- Tapping opens the correct conversation containing both messages.

---

## A new conversation notification channel inherits sound and vibration

### Preconditions

- There is a conversation without its own notification channel and another with an existing configured channel.
- Different notification sounds are available.

### Steps

1. In Messaging system settings, change the sound and vibration of the `Incoming messages` channel.
2. Minimize Messaging and receive an SMS in the conversation without its own channel.
3. Open its notification settings.
4. Compare with the other conversation's settings.

### Expected Result

- The new channel inherits the common channel's sound and vibration.
- The other conversation's previously configured channel retains its own settings.

---

## Preserving individual conversation notification settings

### Preconditions

- A custom sound is set for the conversation and vibration is disabled.
- The common Incoming messages channel has different settings.

### Steps

1. Open system notification settings from conversation settings.
2. Check the individual settings.
3. Return to Messaging and close the app.
4. Receive an SMS in this conversation.
5. Reopen notification settings.

### Expected Result

- The custom sound and disabled vibration are preserved.
- Common channel settings do not replace individual settings.
- The SMS is saved in the history.

---

## Deleting a notification channel along with a conversation

### Preconditions

- Several conversations have individual notification channels.

### Steps

1. Delete one conversation.
2. Open Messaging system notification settings.
3. Check the channel list.
4. Receive an SMS in the remaining conversation.

### Expected Result

- The deleted conversation's channel is no longer active.
- The remaining conversation's channel and settings are preserved.
- The new SMS notification belongs to the correct conversation.

---

## Deleting a notification channel after clearing the only draft

### Preconditions

- There is a new conversation with no sent or received messages.
- Another conversation has a configured notification channel.

### Steps

1. Enter text in the new conversation and return to the list.
2. Open the new conversation and create its individual channel through notification settings.
3. Return to the composer, delete all text and exit.
4. Check the conversation list and system notification channels.

### Expected Result

- The empty conversation disappears from the list and its channel is deleted.
- The other conversation and its channel are preserved.

---

## Preserving notification settings for an archived conversation

### Preconditions

- A conversation contains an SMS and has a custom notification sound.
- Other conversations exist.

### Steps

1. Archive the configured conversation.
2. Close and relaunch Messaging.
3. Open the conversation from `Archived` and check notification settings.
4. Receive a new SMS.

### Expected Result

- The custom sound is preserved after archiving and restarting.
- Old and new messages appear in the same history.
- Other conversations remain unchanged.

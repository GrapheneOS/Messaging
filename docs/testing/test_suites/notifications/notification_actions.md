# Notification Actions

## Opening one conversation from a notification

### Preconditions

- Several read conversations exist and notifications are enabled.
- Messaging is in the background.

### Steps

1. Receive SMS messages in several conversations.
2. Open the notification shade.
3. Tap one notification.
4. Return to the conversation list.

### Expected Result

- The corresponding conversation opens and the received message is marked read.
- The other conversations remain unread and their histories are preserved.

---

## Marking one conversation as read from a notification

### Preconditions

- Several read conversations exist and notifications are enabled.
- Messaging is in the background.

### Steps

1. Receive SMS messages in several conversations.
2. Expand one notification and tap `Mark as read`.
3. Open the conversation list.
4. Check the notification shade.

### Expected Result

- The selected conversation becomes read and its notification disappears.
- Other conversations remain unread and their notifications remain.
- All SMS messages remain in the history.

---

## Replying from notifications for different conversations

### Preconditions

- One SIM is active.
- SMS notifications from different senders have been received.

### Steps

1. Reply using `Reply` in one notification.
2. Reply using `Reply` in another notification, using different text with an emoji.
3. Check the recipients' devices and conversation histories.

### Expected Result

- Each recipient receives only their intended reply.
- In Messaging, replies appear in the correct conversations without duplicates, and the emoji is preserved.

---

## Downloading an MMS from a notification

### Preconditions

- The owner profile is in use.
- A SIM is active, notifications are enabled and `Auto-retrieve` is disabled.

### Steps

1. Minimize Messaging and receive an MMS with a photo.
2. Expand the notification and tap `Download`.
3. Wait for the download.
4. Open the conversation and the photo.

### Expected Result

- The MMS downloads without opening the conversation first.
- The history displays one message containing the original text and photo.
- The pending download entry is not duplicated.

---

## Dismissing a notification by swiping without deleting SMS messages

### Preconditions

- Two SMS messages from one contact and one SMS from another have been received.
- Notifications for these conversations are displayed.

### Steps

1. Swipe away the first conversation's notification.
2. Check the second conversation's notification.
3. Receive another SMS from the first contact.
4. Open the first conversation.

### Expected Result

- The second conversation's notification does not disappear.
- After receiving the new SMS, the first conversation's notification appears again.
- All three SMS messages are preserved in the first conversation. Dismissing a notification does not delete messages.

---

## Replying to a group MMS from a notification

### Preconditions

- The carrier supports group MMS.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected (with multiple SIMs, open settings for the relevant SIM).
- A group conversation exists and notifications are allowed.

### Steps

1. Put Messaging in the background.
2. Receive a group MMS.
3. Expand the notification and reply using `Reply`.
4. Check the history and participants' devices.

### Expected Result

- The reply appears in the group conversation.
- All group participants receive it, not just the sender of the incoming message.

---

## Retrying a notification reply after a connectivity error

### Preconditions

- Notifications are allowed.
- An SMS recipient is available.

### Steps

1. Receive an SMS while Messaging is in the background.
2. Enable airplane mode and disable Wi-Fi if it is used for SMS.
3. Reply using `Reply` in the notification.
4. Wait for a sending error.
5. Restore connectivity, open the conversation and retry sending.

### Expected Result

- The failed reply appears in the conversation with an error.
- After retrying, the recipient receives the reply once.

---

## Clearing notifications when reading individual conversations

### Preconditions

- Several conversations contain unread SMS messages and corresponding notifications.

### Steps

1. Open one conversation and return to the list.
2. Check the notification shade.
3. Mark another conversation's notification as read using `Mark as read`.
4. Open the remaining unread conversations.

### Expected Result

- After reading or marking as read, only the corresponding conversation's notification disappears.
- Other notifications remain until read.
- All messages remain in the history.

---

## Replying from a notification after changing the default SIM

### Preconditions

- Two SIMs with different numbers are active on the device.
- Notifications are allowed.

### Steps

1. Receive an SMS on one SIM and leave its notification available.
2. In `Settings > Network & internet > SIMs`, select the other SIM as the default for SMS.
3. Reply using `Reply` in the retained notification.
4. Check the sender's number on the recipient's device.

### Expected Result

- The reply is sent from the SIM that received the SMS.
- Changing the system default SIM does not redirect this reply to another number.

# Notification Actions

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Replying to the correct conversation from a notification

### Preconditions

- Two conversations exist. The second contains a saved text draft. One SIM is active and notifications are enabled.

### Steps

1. Put Messaging in the background and receive an SMS in the first conversation.
2. Tap `Reply` in the notification, enter text, and send.
3. Check the first sender's device, then open both conversations and compare their histories and the second conversation's draft.

### Expected Result

- The first sender receives the reply exactly once.
- The first conversation contains the incoming SMS and outgoing reply.
- The second conversation's draft is unchanged.

---

## Opening the correct conversation from a notification

### Preconditions

- Several read conversations exist and notifications are enabled.
- Open a separate conversation with a saved draft and put Messaging in the background without closing it. This conversation is not with any of the three senders.

### Steps

1. Receive three SMS messages with distinct text, one from each sender. Record which sender sent each text.
2. Open the notification shade. Expand the Messaging group if notifications are grouped. Compare the sender and visible text of each card.
3. Tap one notification.
4. Check the message in the open conversation. Check the notification shade before opening another conversation. Then go to the list and compare histories and read states. Reopen the separate conversation and check its draft.

### Expected Result

- The notification opens its own conversation rather than the conversation left in the background. The selected message is marked as read.
- The other conversations remain unread with their notifications and histories intact. Texts and senders are not mixed up. The draft remains in the separate conversation and does not appear in the one opened from the notification.

---

## Marking one conversation as read from a notification

### Preconditions

- At least three read, unblocked conversations exist. Notifications are enabled and Snooze is off.
- Messaging is in the background.

### Steps

1. Receive an SMS with distinct text in each conversation.
2. Open the notification shade and verify that each received SMS has a notification.
3. Expand the first conversation's notification and tap `Mark as read`.
4. Without opening Messaging, verify that only the first conversation's notification disappears.
5. Open the main conversation list. Without opening a conversation, verify that the first is read and the others remain unread.
6. Open the second conversation and return to the list.
7. Open the shade and verify that the first and second notifications are gone, while notifications for the other unread conversations remain.
8. Open the remaining conversations one at a time and verify that each corresponding notification disappears.
9. Verify that all received messages remain in their conversations.

### Expected Result

- `Mark as read` marks only the corresponding conversation read and dismisses its notification.
- Opening a conversation dismisses its notification. Notifications for other unread conversations remain until they are read.
- All received SMS messages are preserved.

---

## Replying from notifications in different conversations

### Preconditions

- One SIM is active.
- SMS notifications from different senders are present.

### Steps

1. Use `Reply` to reply through one notification.
2. Use `Reply` on another notification with different text containing emoji.
3. Verify that each recipient received only their intended reply and both replies appear once in their respective conversations with the original emoji.

### Expected Result

- Each recipient receives only their intended reply.
- In Messaging, replies appear in the corresponding conversations without duplicates. Emoji are preserved.

---

## Downloading an MMS from its notification

### Preconditions

- Use the Owner profile.
- One MMS-capable SIM is active. The conversation is unblocked, notifications are enabled, and Snooze is off. Record and disable `Auto-retrieve` for that SIM and restore it after recording the outcome, even if the test ends early. The sender can send an MMS with known text and a photo.

### Steps

1. Put Messaging in the background and receive an MMS containing a photo and text.
2. Expand the notification and tap `Download` without tapping the notification itself.
3. Observe the notification within the agreed download observation period without opening the conversation. Then continue checking the MMS and history.
4. Open the conversation and the photo.

### Expected Result

- The MMS downloads without first opening the conversation.
- The history shows one message with the original text and photo.
- No duplicate undownloaded MMS entry appears.

---

## Dismissing a notification without deleting SMS messages

### Preconditions

- While Messaging is in the background, two unread SMS messages arrive from one contact and one arrives from another.
- Notifications for both conversations appear in the shade.

### Steps

1. Swipe away the first conversation's notification.
2. Verify that the second conversation's notification remains.
3. Receive another SMS from the first contact.
4. Verify that the first conversation's notification reappears.
5. Open the conversation list and verify that both conversations are unread.
6. Open both conversations and verify that the received messages appear in their respective histories.

### Expected Result

- The second conversation's notification remains.
- A new notification appears for the first conversation when the next SMS arrives.
- All three messages remain in the first conversation and the control message remains in the second. Dismissing a notification does not delete messages or mark them as read.

---

## Replying to a group conversation from its notification

### Preconditions

- The carrier supports group MMS.
- Use one active MMS-capable SIM. Record the original group messaging setting and select `Send a single MMS to all recipients`. Verify the SIM's own number and that every other participant can receive group MMS. Restore the setting afterward.
- A group conversation has notifications enabled.

### Steps

1. Put Messaging in the background.
2. Receive a group MMS.
3. Expand the group's notification, tap `Reply`, enter short text, and send.
4. Verify the exact reply and sender number on each other participant's device. Compare the group conversation history.

### Expected Result

- The reply appears in the group conversation.
- Every other participant, not just the incoming sender, receives exactly one reply with the expected text and number. The original group history has no duplicate reply.

---

## Retrying a notification reply after a connection failure

### Preconditions

- Notifications are enabled.
- Record the original airplane mode and Wi-Fi settings and restore them after testing. Agree on an observation period for changes in send status.

### Steps

1. Receive an SMS while Messaging is in the background.
2. Turn on airplane mode and disable Wi-Fi if it can carry SMS on this device.
3. Tap `Reply` in the notification, enter text, and send.
4. Open the conversation. Wait for a final failure that allows manual retry or until the observation period ends.
5. Restore connectivity and check the message status. If retry is still available, long-press the original reply and tap `Send` on the top bar. Check the received text and count on the recipient's device.

### Expected Result

- The unsuccessful reply appears in the conversation with a send error.
- After manual retry, the recipient receives the reply exactly once.

---

## Extra Coverage

### Replying from a notification when the same conversation has a saved draft

#### Preconditions

- A separate test conversation has a saved text draft. Reopen it to verify the draft remains. Do not use important drafts. One SIM is active and notifications work. Clear old notifications and record the original history, draft text, and planned reply text.
- Run two independent variants: A, a text-only draft; B, a draft with different text, a subject, and one ready photo. For B, reopen the conversation and verify that the draft photo opens before receiving SMS. Use a test copy of the photo.

#### Steps

1. Return to the home screen and receive an SMS with distinctive text from the test contact.
2. Tap `Reply` in its notification and send a reply with different distinctive text.
3. Verify on the other device that the reply arrives once and the draft text is not sent. Open the conversation from the list, not the notification. Compare the incoming text and outgoing reply. Record whether the original draft text remains in the composer. Return to the list, reopen the conversation, and check the draft text again.
4. For B, compare the subject and open the draft photo if it remains. Record whether it is missing, visible but cannot be opened, or opens and matches the source. Do not send the draft.

#### Expected Result

- The recipient receives only the notification reply, once. The original conversation shows the incoming SMS and reply.
- Check draft text, subject, and whether the original attachment still opens independently of reply delivery. The notification reply does not include draft content. Partial or total draft loss is a separate finding for product review.

---

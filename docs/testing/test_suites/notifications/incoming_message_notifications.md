# Incoming Message Notifications

## Receiving notifications after restoring Notifications permission

### Preconditions

- Messaging is set as the default SMS app.
- Notifications are allowed; the conversation is neither blocked nor snoozed.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Notifications` and disable notifications.
2. Close and relaunch Messaging.
3. Send an SMS, verify delivery and minimize the app.
4. Receive a reply SMS and check the notification shade.
5. Allow notifications again through system settings.
6. Receive another SMS without opening the conversation.
7. Open the conversation and check its history.

### Expected Result

- With notifications disabled, SMS messages can be sent and received, and onboarding does not appear.
- No notification appears for an SMS received while notifications are disabled.
- After restoring permission, a notification appears for the new SMS.
- All sent and received messages appear in the conversation without duplicates.

---

## Updating a notification when several SMS messages arrive

### Preconditions

- Notifications are enabled.
- The conversation with a saved contact is not open.
- There are no Messaging notifications in the notification shade.

### Steps

1. Put Messaging in the background and receive an SMS.
2. Expand the notification.
3. Receive several more SMS messages from the same contact.
4. Expand the updated notification.
5. Open the conversation from it.

### Expected Result

- The notification shade contains one notification for this conversation, showing received messages in arrival order.
- All SMS messages appear in the history.
- The notification disappears after opening the conversation.

---

## Checking the notification limit for different conversations

### Preconditions

- 41 different test numbers are available to send SMS messages.
- Messaging notifications are allowed and previous notifications are cleared.
- The numbers are not blocked or snoozed.
- Android does not impose a notification limit below the Messaging limit being tested.

### Steps

1. Receive SMS messages from 40 different numbers without opening Messaging.
2. Check the notifications.
3. Receive an SMS from one more number.
4. Tap the notification for additional conversations.
5. Check the list.

### Expected Result

- With 40 conversations, the additional-conversations notification does not appear.
- After receiving an SMS from the 41st number, no more than 40 individual notifications and a notification for the remaining conversation appear.
- Tapping the notification for additional conversations opens the list with all received SMS messages.

---

## Replying from a notification when a saved draft exists

### Preconditions

- The conversation contains a saved text draft.
- One SIM is active on the device.
- Notifications are enabled.

### Steps

1. Minimize Messaging and receive an SMS in this conversation.
2. Tap `Reply` in the notification, enter different text and send.
3. Open the conversation.

### Expected Result

- The recipient receives the reply text, not the draft text.
- The history contains the incoming message and sent reply.
- The previous draft remains in the input field.

---

## Preserving the selected SIM after closing the notification shade

### Preconditions

- Two SIMs are active on the device.
- The second SIM is selected in the first conversation and message text has been entered.
- An SMS can be received on the first SIM in another conversation.

### Steps

1. Open the first conversation with the draft.
2. Receive an SMS in the second conversation on the first SIM.
3. Swipe down from the top edge to open the notification shade. Do not tap the notification.
4. Swipe up to close the notification shade.
5. Check the draft and selected SIM, then send the message.

### Expected Result

- After closing the shade, the original conversation is open, and the draft text and second SIM selection are preserved.
- The message is sent using the second SIM.
- The received SMS is saved in the second conversation.

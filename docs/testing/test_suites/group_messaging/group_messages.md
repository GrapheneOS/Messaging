# Group Messages

## Sending individual SMS messages versus a group MMS

### Preconditions

- One SIM card is active, and SMS and group MMS are available.
- A valid number is entered under `Settings > Advanced > Your phone number`.
- Recipients can send and receive SMS and group MMS.

### Steps

1. Open `Settings > Advanced > Group messaging`.
2. Select `Send individual SMS messages to all recipients. Only you will get any replies`.
3. Create a conversation with several recipients and send a short text.
4. Ask one recipient to reply to the message.
5. Open `Settings > Advanced > Group messaging` and select `Send a single MMS to all recipients`.
6. Send a new message to the same recipients and ask one of them to reply to everyone.
7. Check the messages on all devices.

### Expected Result

- In the first mode, each recipient receives a separate SMS, and the reply arrives in an individual conversation.
- In the second mode, all recipients receive a group MMS, and the reply to everyone appears in the group conversation.
- Changing the mode does not change previously sent or received messages.

---

## Selecting different numbers of the same contact for sending individual SMS messages

### Preconditions

- Contacts contains a contact with several valid phone numbers.
- SMS is available for all selected numbers.
- In `Settings > Advanced > Group messaging`, `Send individual SMS messages to all recipients. Only you will get any replies` is selected (with multiple active SIMs, select the relevant SIM in `Settings`).

### Steps

1. Open the new conversation screen.
2. Select several different numbers of the same contact.
3. Check the selected recipients and open the conversation.
4. Enter a short text and send the message.
5. Check the SMS messages on the devices with the selected numbers.

### Expected Result

- All selected numbers appear in the recipient list.
- Each selected number receives a separate SMS.

---

## Attempting to send a group MMS without the device's own phone number

### Preconditions

- One SIM card is active, and the carrier supports group MMS.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected.
- `Settings > Advanced > Your phone number` displays `Unknown`.

### Steps

1. Create a group conversation.
2. Enter text and tap the send button.
3. Dismiss the error and check the draft.
4. Attach a photo and try to send the message again.

### Expected Result

- `Group messages need your phone number. Add it in Settings.` appears on each attempt.
- The messages are not sent.
- The text and attached photo remain in the draft.

---

## Sending a group MMS after entering the device's own phone number

### Preconditions

- One SIM card is active, and the carrier supports group MMS.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected.
- `Settings > Advanced > Your phone number` displays `Unknown`; the valid SIM number is known.

### Steps

1. Create a group conversation, enter text, and tap the send button.
2. Dismiss the error.
3. Open `Settings > Advanced > Your phone number`.
4. Enter the valid SIM number in international format and tap `OK`.
5. Return to the group conversation and send the saved text.
6. Check that the participants receive the message.

### Expected Result

- Without the device's own phone number, the message is not sent and the draft is preserved.
- After saving the number, it appears under `Your phone number`.
- After retrying, all participants receive the group MMS.

---

## Displaying reply senders in a group conversation

### Preconditions

- A group conversation exists.
- All participants can send and receive group MMS.

### Steps

1. Ask several participants to reply to everyone in turn, using different texts.
2. Open the group and check the name or number next to each reply.

### Expected Result

- All replies appear in the same group conversation.
- Each reply is labeled with the corresponding sender's name or number.
- No separate individual conversations are created for group replies.

---

## Canceling a Group messaging mode change in the dialog

### Preconditions

- One SIM card is active on the device.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected.

### Steps

1. Open `Settings > Advanced > Group messaging`.
2. Select `Send individual SMS messages to all recipients. Only you will get any replies` without confirming the change.
3. Tap `Cancel`.
4. Check the description under `Group messaging` and reopen the dialog.

### Expected Result

- After canceling, `Send a single MMS to all recipients` remains selected.
- The previous mode is selected when the dialog is reopened.

---

## Changing the group message type when switching settings and attaching a photo

### Preconditions

- One SIM card is active, and SMS and MMS are available.
- A group conversation with an empty message field is open.

### Steps

1. In `Settings > Advanced > Group messaging`, select `Send individual SMS messages to all recipients. Only you will get any replies`.
2. Return to the group, enter a short text, and check the message type.
3. Attach a photo and check the type.
4. Select `Send a single MMS to all recipients` in settings. Return to the draft and check the type.
5. Select individual SMS sending again. Return to the draft, check its type, and remove the photo.
6. Enable group MMS mode and check the draft type again.

### Expected Result

- In individual sending mode, short text without attachments has the SMS type.
- After attaching a photo, the type changes to MMS and remains MMS when switching modes.
- After removing the photo in individual sending mode, the type returns to SMS.
- In group MMS mode, even short text has the MMS type.
- The draft is not sent automatically.

---

## Preserving individual conversation history when creating a group

### Preconditions

- Individual conversations with different contacts contain saved messages.
- Group MMS is available, and the device's own number is entered.

### Steps

1. Open the individual conversation.
2. Tap `Add people` and add a contact who already has a separate conversation.
3. Confirm group creation and send a message.
4. Check the new group conversation and the original individual conversations.

### Expected Result

- The new message appears in the new group conversation; previous individual messages are not copied into it.
- The history of each individual conversation is preserved.

---

## Sending MMS to an individual contact and a group when the device's own number is unknown

### Preconditions

- One SIM card is active on the device.
- Individual MMS sending works.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected, and `Your phone number` displays `Unknown`.
- An individual conversation and a group conversation exist.

### Steps

1. Select a photo in Files, tap `Share`, and select Messaging.
2. Select the individual and group conversations and open `Review`.
3. Tap `Send`.
4. Check both conversations and the recipients' devices.

### Expected Result

- The individual recipient receives an MMS with the photo.
- The group MMS is not sent because the device's own number is unknown.
- The `Message could not be sent` error appears.
- The group contains no message marked as successfully sent.

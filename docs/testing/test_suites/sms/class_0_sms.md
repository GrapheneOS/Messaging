# Class 0 Sms

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Saving a Class 0 SMS

### Preconditions

- Messaging is the default SMS app in the Owner profile. A sending device or test setup can send a Class 0 SMS with known nonempty text that is not already in the history.
- The device is unlocked and the sender's conversation is closed, with no other unread messages from that sender. Record the number of SMS messages with the chosen text (zero for new text).

### Steps

1. Record whether a conversation with the sender already exists and whether it is marked read. Receive a Class 0 SMS.
2. Verify that the `Class 0 message` dialog opens with the exact text sent.
3. Tap `Save`.
4. Wait for the dialog to close and the conversation row to refresh within the established observation period. Before opening the conversation, verify that it is not marked unread. Open it and verify that one new SMS with the exact text appears. Compare the sender number with the test sender's number.

### Expected Result

- The dialog closes.
- The received SMS is saved once in the actual sender's conversation and is marked read. The sender number matches the test sender's number.

---

## Dismissing a Class 0 SMS without saving it

### Preconditions

- Messaging is the default SMS app in the Owner profile. The sender can send a Class 0 SMS with unique text.
- The sender's conversation contains a regular SMS. Record its exact text and the initial count of messages with the Class 0 SMS text.

### Steps

1. Receive the Class 0 SMS.
2. Tap `Cancel`.
3. After the dialog closes, open the sender's conversation. Verify that the history is unchanged and the new text is absent.
4. Close and reopen Messaging, return to the same conversation, and verify that the original SMS remains and the Class 0 SMS has not appeared.

### Expected Result

- The Class 0 SMS is not saved to the conversation history.
- The previously received regular SMS remains in the history.

---

## Automatically saving a Class 0 SMS

### Preconditions

- Messaging is the default SMS app in the Owner profile. A sending device or test setup can send a Class 0 SMS with unique nonempty text.
- The screen stays on. The sender's conversation is closed and has no other unread messages. Use text that does not already appear in the history.

### Steps

1. Receive the Class 0 SMS, verify the sent text in the dialog, and record when the dialog appears.
2. Leave the dialog open without tapping `Save` or `Cancel`.
3. Verify that the dialog closes approximately five minutes after it appeared, within the agreed tolerance.
4. Wait for the conversation list to refresh after the dialog closes.
5. Verify that the conversation is marked unread. Open it and verify that the SMS with the test text appears once.

### Expected Result

- The dialog closes after approximately five minutes.
- The message is saved as unread.

---

## Saving and canceling consecutive Class 0 SMS messages

### Preconditions

- Messaging is the default SMS app in the Owner profile. Three Class 0 SMS messages with distinct text can be sent from at least two numbers. Record the initial histories of both conversations.

### Steps

1. Receive the first Class 0 SMS and verify that the dialog displays its text.
2. While the first dialog is still open and before it times out, send two more Class 0 SMS messages with different text from the sending devices. Verify that the first text remains visible. If the setup permits, confirm the order in which the messages were received independently.
3. Tap `Save` for the first SMS.
4. Record the next SMS text and tap `Cancel`. Record the last SMS text and tap `Save`. If the receipt order is known, compare it with the order in which the dialogs appeared.
5. After the dialogs close, wait for the messages to be saved and compare both histories with their initial states.
6. Verify that each saved SMS appears once and the canceled SMS was not added.

### Expected Result

- Dialogs appear in the order in which the messages were received.
- Only the two saved SMS messages are added, once each, to their respective conversations. The canceled SMS is not added. If receipt order is confirmed, the saved messages are the first and third.

---

## Receiving a Class 0 SMS while editing a draft

### Preconditions

- Messaging is the default SMS app in the Owner profile. A sender can send a Class 0 SMS with known unique text.
- A conversation with a different recipient is open.

### Steps

1. Enter draft text. Record the text and the last message in the open conversation.
2. Receive a Class 0 SMS from the other sender.
3. Tap `Save`.
4. Return to the original conversation if necessary after the dialog closes.
5. Verify that the draft is unchanged and no outgoing message was added.
6. After the list refreshes, open the Class 0 SMS sender's conversation and compare the saved text with the text that was sent.

### Expected Result

- The Class 0 SMS is saved in its sender's conversation.
- The draft remains unchanged and is not sent automatically.

---

## Saving only one of two identical Class 0 SMS messages

### Preconditions

- Messaging is the default SMS app in the Owner profile. The same sender can send a Class 0 SMS twice with identical nonempty text. Record the initial count of messages with that text.

### Steps

1. Receive the first Class 0 SMS. Verify its text, tap `Save`, and wait for the dialog to close.
2. Have the same sender send the same SMS again. Verify that a new dialog appears, tap `Cancel`, and wait for it to close.
3. Wait for the first SMS to be saved. Open the conversation and verify that the count of messages with that text increased by one.

### Expected Result

- Only the first SMS is saved to the conversation history.
- The second SMS is not added.

---

## Extra Coverage

### Automatically saving a Class 0 SMS after screen rotation

#### Preconditions

- Messaging is the default SMS app in the Owner profile. A sender can send a Class 0 SMS with unique text. The sender's conversation is closed and has no other unread SMS messages.
- Auto-rotate is enabled. Use a configuration that supports both orientations, and keep the screen on for at least five minutes.

#### Steps

1. Receive a Class 0 SMS and record when its dialog appears.
2. Rotate the device after approximately two minutes.
3. Verify that the dialog shows the same text. Rotate back to the original orientation and verify the text again. Record the time of each rotation.
4. Do not tap `Save` or `Cancel`.
5. Record when the dialog closes.
6. Wait for the conversation list to refresh. Verify the unread status before opening the conversation, then check that the SMS with the test text appears once.

#### Expected Result

- The same text remains visible after each rotation.
- The SMS is saved automatically approximately five minutes after the dialog first appeared, not five minutes after rotation.
- The new SMS is marked unread before the conversation is opened and is saved once.

---

### Automatically saving a Class 0 SMS while another one is queued

#### Preconditions

- Messaging is the default SMS app in the Owner profile. Two Class 0 SMS messages with different text can be sent. The senders' conversations are closed and contain no other unread SMS messages.
- The screen stays on.

#### Steps

1. Receive the first Class 0 SMS. Verify its text and record when its dialog appears.
2. Receive the second Class 0 SMS 30 seconds later without closing the first dialog.
3. Do not tap either dialog button. Wait for five minutes from the time the first dialog appeared, within the agreed tolerance. Record when each dialog appears and verify that the first closes at the expected timeout.
4. After the second dialog appears, verify that it remains open for approximately 30 seconds, then tap `Cancel`.
5. Wait for the first SMS to be saved.
6. Check the unread status in the conversation list before opening the conversation.
7. Verify that the first SMS was saved once and that the second is absent from all conversation histories.

#### Expected Result

- The first SMS is saved automatically as unread approximately five minutes after its dialog appeared.
- The second dialog does not close at the same time as the first.
- The second SMS is not saved after cancellation.

---

### Automatically saving a Class 0 SMS after putting the dialog in the background

#### Preconditions

- Messaging is the default SMS app in the Owner profile. A sender can send a Class 0 SMS with unique text. The sender's conversation is closed with no other unread SMS messages.
- The screen stays on. Using a separate test Class 0 SMS, establish a reliable way to put the dialog in the background and return to it without another SMS arriving.

#### Steps

1. Receive the Class 0 SMS and record when its dialog appears.
2. After approximately one minute, put the dialog in the background using the verified method. Do not tap `Save` or `Cancel`.
3. After approximately one more minute, return to the same dialog using the verified method, without sending another SMS.
4. Do not tap any dialog buttons. Record when the dialog closes, wait for the conversation list to refresh, and check its unread status. Open it and verify that the SMS with the test text was saved once.

#### Expected Result

- The same message is displayed on return.
- The SMS is saved automatically approximately five minutes after the dialog first appeared.
- The new SMS is marked unread before the conversation is opened and is saved once.

---

### Returning to a Class 0 SMS dialog after it times out in the background

#### Preconditions

- Messaging is the default SMS app in the Owner profile. A sender can send a Class 0 SMS with unique text. Keep the screen on. Close the sender's conversation and record its initial unread state.
- Using a separate Class 0 SMS, verify that the dialog can be put in the background and reopened without receiving another SMS.

#### Steps

1. Receive a Class 0 SMS and record when its dialog appears.
2. Before five minutes elapse, put the dialog in the background using the verified method without tapping `Save` or `Cancel`.
3. After the original five minutes have elapsed, with the screen still on, record the elapsed time and return to the same dialog without receiving another SMS.
4. Verify that the dialog closes within the agreed short period after returning instead of starting another five-minute wait.
5. Wait for the list to refresh. Verify that the conversation is marked unread before opening it, then check that the SMS with the test text was saved once.

#### Expected Result

- The elapsed time in the background counts toward the original five-minute timeout. Returning to the dialog does not restart the timer.
- The message is saved once as unread.

---

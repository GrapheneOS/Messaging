# Class 0 Sms

## Saving Class 0 SMS

### Preconditions

- A test sender of Class 0 SMS (a message displayed immediately on the screen) is available.
- The device is unlocked.

### Steps

1. Receive a Class 0 SMS.
2. Check the message text on the screen.
3. Tap `Save`.
4. Open the conversation list and the conversation with the sender.

### Expected Result

- The dialog closes.
- The received message is saved in the conversation and marked as read.

---

## Dismissing Class 0 SMS without saving

### Preconditions

- A test sender of Class 0 SMS is available.
- The conversation with the sender contains a standard SMS.

### Steps

1. Receive a Class 0 SMS.
2. Tap `Cancel`.
3. Open the conversation with the sender.
4. Close and reopen Messaging.

### Expected Result

- The Class 0 SMS is not saved in the history.
- The previously received standard SMS remains accessible.

---

## Automatically saving Class 0 SMS

### Preconditions

- A test sender of Class 0 SMS is available.
- The device screen remains on for at least five minutes.

### Steps

1. Receive a Class 0 SMS.
2. Do not tap `Save` or `Cancel` for five minutes.
3. Check the conversation list without opening the conversation with the sender.

### Expected Result

- The dialog closes after approximately five minutes.
- The message is saved as unread.

---

## Saving and dismissing several consecutive Class 0 SMS messages

### Preconditions

- Test senders of Class 0 SMS are available.

### Steps

1. Receive a Class 0 SMS.
2. Without closing the dialog, receive two more Class 0 SMS messages with different text, including one from a different sender.
3. Save the first message, cancel the second, and save the third.
4. Check the conversations with the senders.

### Expected Result

- The dialogs appear in the order the messages were received.
- Only the first and third messages are saved, each in its corresponding conversation, without duplicates.

---

## Receiving Class 0 SMS while editing a draft

### Preconditions

- A test sender of Class 0 SMS is available.
- A conversation with a different contact is open.

### Steps

1. Enter draft text.
2. Receive a Class 0 SMS from another sender.
3. Tap `Save`.
4. Return to the draft.
5. Open the conversation with the Class 0 SMS sender.

### Expected Result

- The Class 0 SMS is saved in the corresponding conversation.
- The draft is unchanged and is not sent automatically.

---

## Saving one of two identical Class 0 SMS messages

### Preconditions

- A test sender of Class 0 SMS is available.

### Steps

1. Receive a Class 0 SMS and tap `Save`.
2. Receive another Class 0 SMS with the same text and tap `Cancel`.
3. Open the conversation with the sender.

### Expected Result

- Only the first message is saved in the history.
- The second message is not added.

---

## Class 0 SMS auto-save after screen rotation

### Preconditions

- A test sender of Class 0 SMS is available.
- Auto-rotate is enabled.
- The screen remains on for at least five minutes.

### Steps

1. Receive a Class 0 SMS and note the time it appears.
2. After two minutes, rotate the device and return it to the original orientation.
3. Do not tap `Save` or `Cancel`.
4. Five minutes after receiving the message, check the conversation list.

### Expected Result

- The same text is displayed after rotation.
- Auto-save occurs approximately five minutes after the dialog appeared, not after rotation.
- The history contains one unread message.

---

## Class 0 SMS auto-save when another message is received

### Preconditions

- Test senders of Class 0 SMS are available.
- The screen remains on.

### Steps

1. Receive a Class 0 SMS.
2. After 30 seconds, receive another Class 0 SMS without dismissing the first.
3. Wait for the first message to be saved automatically.
4. After the second dialog appears, wait 30 seconds and tap `Cancel`.
5. Check the conversation list.

### Expected Result

- The first SMS is automatically saved as unread after five minutes.
- The second dialog does not close at the same time as the first.
- The second message is not saved after canceling.

---

## Class 0 SMS auto-save after putting the app in the background

### Preconditions

- A test sender of Class 0 SMS is available.
- The screen remains on.

### Steps

1. Receive a Class 0 SMS and note the time it appears.
2. After one minute, go to the home screen.
3. After another minute, return to Messaging through Recent Apps.
4. Do not tap `Save` or `Cancel`; wait until five minutes have elapsed since the dialog appeared.

### Expected Result

- The same message is displayed after returning.
- It is saved automatically approximately five minutes after it first appeared.
- The history contains one unread SMS.

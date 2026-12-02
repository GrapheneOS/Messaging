# Delete

## Selecting several messages and canceling deletion

### Preconditions

- The conversation contains several SMS messages.

### Steps

1. Long-press a message to select it.
2. Select another message and check the counter.
3. Deselect one of the messages.
4. Tap `Delete` and cancel deletion.
5. Select the message to delete again, tap `Delete` and confirm.

### Expected Result

- The counter shows the actual number of selected messages.
- After cancellation, all messages remain in the conversation.
- After confirmation, only the selected message is deleted; the others are preserved.

---

## Receiving a new SMS after deleting the last message

### Preconditions

- A conversation contains only one remaining message.

### Steps

1. Delete the last message in the conversation.
2. Return to the list and select the same recipient by creating a conversation.
3. Send a new SMS from that number on another device.
4. Open the history.

### Expected Result

- The deleted message is not restored.
- The new SMS appears in the conversation.
- Other conversations remain unchanged.

---

## Deleting one MMS among other messages

### Preconditions

- The conversation contains SMS messages and several downloaded MMS messages with different photos.

### Steps

1. Select one MMS.
2. Tap `Delete` and confirm deletion.
3. Open a photo from another MMS.
4. Close and relaunch Messaging, then check the history.

### Expected Result

- Only the selected MMS is deleted.
- The other messages remain in their original positions.
- Photos from the remaining MMS messages open.

---

## Preserving a photo after deleting its message

### Preconditions

- An MMS with a photo has been received.
- The device has enough free storage space.

### Steps

1. Select the MMS and tap `Save attachment`.
2. Find and open the saved photo in Files.
3. Delete the original MMS.
4. Close and relaunch Messaging.
5. Open the photo in Files again.

### Expected Result

- The MMS is deleted from the conversation.
- The previously saved photo remains in Files and can be opened.

---

## Changing message selection after canceling deletion

### Preconditions

- The conversation contains several messages.

### Steps

1. Select several messages and tap `Delete`.
2. Cancel deletion.
3. Check that all messages remain.
4. Clear the previous selection and select a different set of messages.
5. Tap `Delete` and confirm.
6. Open the conversation again.

### Expected Result

- Nothing is deleted after cancellation.
- After confirmation, only messages in the latest selection are deleted.
- The remaining messages are preserved.

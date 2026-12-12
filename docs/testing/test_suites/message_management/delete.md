# Delete

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Selecting multiple messages and canceling deletion

### Preconditions

- Use a separate test profile with Messaging set as the default SMS app and the required permissions granted. Prepare one conversation with at least three SMS messages with different text and another conversation with known messages. Record both histories. No new messages arrive during the test.

### Steps

1. Long-press a blank area beside a message, outside the selectable text, to select the whole message.
2. Verify that the selection count is 1. Tap another SMS and verify that the count changes to 2.
3. Tap one of the two selected messages. Verify that only the other message remains selected and the count returns to 1.
4. Tap `Delete` and cancel in the dialog.
5. Verify that all original messages remain and the same message is still selected. Tap `Delete` again, confirm deletion, and wait for the history to update. Verify that only the selected message was deleted and that the other messages and the other conversation are unchanged.

### Expected Result

- The selection count matches the number of messages selected.
- Canceling preserves all messages and does not clear the selection from step 3.
- Confirming deletes only that message. The remaining messages and the other conversation are unchanged.

---

## Receiving a new SMS after deleting the last message

### Preconditions

- In a separate test profile, Messaging is the default SMS app and has the required permissions. A one-to-one conversation contains one SMS with recorded text; another conversation contains known messages. Record the other conversation's history.
- The active SIM can receive SMS. A second device can send an SMS from the number used in the conversation under test.

### Steps

1. Long-press a blank area beside the last message, tap `Delete`, confirm, and wait for the SMS to disappear.
2. Return to the conversation list and open or create a conversation with the same number. Verify that the deleted message is absent.
3. From the second device, send a new SMS from that number to the device under test. Use text that you can recognize.
4. Within the established delivery observation period, verify that the new SMS arrives with the expected text. Reopen the conversation if needed. Verify that the new message is visible, the deleted message is absent, and the other conversation is unchanged.

### Expected Result

- The deleted message does not reappear.
- The new SMS appears in the conversation with its sender.
- The histories of other conversations do not change.

---

## Deleting one MMS without affecting the other messages

### Preconditions

- Use a separate test profile with Messaging set as the default SMS app and the required permissions granted. A conversation contains an SMS with known text and at least two fully downloaded MMS messages with different photos. Record the contents and order of the messages.

### Steps

1. Long-press a blank area beside one MMS, outside its attachment and text, and verify that only that MMS is selected.
2. Tap `Delete` and confirm deletion.
3. Verify that the selected MMS disappears. Open each remaining photo and return to the conversation after viewing it.
4. Swipe Messaging out of Android's recent apps and relaunch it.
5. Reopen the same conversation. Verify that the remaining messages are unchanged and in their original order, and open each remaining photo again.

### Expected Result

- Only the selected MMS is deleted.
- The other messages keep their original relative order and contents.
- Photos in the remaining MMS messages can still be opened.

---

## Keeping a saved photo after deleting its MMS

### Preconditions

- In a separate test profile, Messaging is the default SMS app and has the required permissions. A fully downloaded MMS contains one recognizable photo that has not yet been saved to the device. The Files app is available. Record the files in `Pictures/Messaging`, or record that the folder does not exist yet.
- The device has enough free storage.

### Steps

1. Long-press a blank area beside the MMS to select it, open the selection overflow menu, and tap `Save attachment`.
2. Wait for the save to finish within the established observation period.
3. In Files, find the saved photo in `Pictures/Messaging`, open it, and note its filename. Verify that it matches the photo in the MMS.
4. Return to Messaging, select the original MMS, tap `Delete`, confirm, and wait for the message to disappear.
5. Swipe Messaging out of Android's recent apps and relaunch it. Reopen the same conversation if needed and verify that the deleted MMS is absent.
6. Reopen Files, find the photo by filename, and verify that the complete image still opens.

### Expected Result

- The MMS is deleted from the conversation.
- The saved photo remains accessible in Files and can be opened.

---

## Canceling and confirming deletion of two nonconsecutive messages of different types

### Preconditions

- Use a separate test profile with Messaging set as the default SMS app. A conversation contains five messages with different text, including an incoming SMS, an outgoing SMS, and a fully downloaded MMS. The second and fourth messages are of different types. Record the original message order and the history of another conversation. No new messages arrive during the test.

### Steps

1. Long-press a blank area beside the second message to select it, then tap the fourth message.
2. Verify that only the second and fourth messages are selected and the count is 2.
3. Tap `Delete` and cancel in the dialog. Verify that all five messages remain in their original order and that the second and fourth messages are still selected.
4. Without changing the selection, tap `Delete` again and confirm. Verify that only the second and fourth messages are deleted. Return to the list and reopen the conversation. Verify that the same messages remain. Return to the list, open the other conversation, and verify that its history is unchanged.

### Expected Result

- Canceling preserves all five messages and both selections.
- Confirming deletes exactly the second and fourth messages. The others keep their relative order, and the other conversation is unchanged.

---

## Extra Coverage

### Changing the selection after canceling message deletion

#### Preconditions

- In a separate test profile, Messaging is the default SMS app and has the required permissions. The conversation contains at least four distinguishable messages. Record the history. No new messages arrive during the test.

#### Steps

1. Long-press a blank area beside the first message, then tap the second message.
2. Note the two selected messages and tap `Delete`.
3. Cancel deletion.
4. Verify that all messages remain and that the same two are still selected.
5. Tap `Close selection`. Long-press a blank area beside one previously unselected message, then tap another previously unselected message.
6. Verify that the selection contains only those two messages.
7. Tap `Delete` and confirm deletion.
8. Return to the list and reopen the conversation. Verify that only the two most recently selected messages were deleted and that the others remain.

#### Expected Result

- Canceling does not delete any messages.
- Confirming deletes only the messages in the final selection.
- All other messages remain.

---

# Screen And Layout

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Rotating the screen while editing an MMS

### Preconditions

- The device supports portrait and landscape orientations; auto-rotate is enabled.
- A recipient's conversation is open with an empty composer. MMS sending is available.

### Steps

1. Enter text, add a subject, and attach a photo.
2. Rotate the device to landscape.
3. Verify that the recipient, original text, subject, and photo are unchanged. Add more text.
4. Return to portrait orientation.
5. Verify that the final text, original subject, and photo are preserved. Record the draft contents, send the MMS once, and compare the received text, subject, and photo with the recorded draft.

### Expected Result

- The recipient, text, subject, and photo are preserved through both rotations.
- The recipient receives one MMS with the final text, original subject, and photo.

---

## Rotating the screen in conversation settings

### Preconditions

- Prepare two conversations with different notification settings. Record their names or numbers and exact setting values.
- The device supports screen rotation.

### Steps

1. Open the first conversation's settings.
2. Rotate the device and verify that the first conversation's settings remain open.
3. Return to the conversation list and open the second conversation's settings.
4. Rotate the device back and verify that the second conversation's settings remain open.
5. Reopen the first conversation's settings and compare both conversations' notification settings with their original values.

### Expected Result

- Each screen displays the settings of the selected conversation.
- Rotating the screen does not change notification settings.

---

## Rotating the screen while reviewing a captured photo

### Preconditions

- Messaging has camera permission.
- The open conversation contains a saved draft with a previously attached photo. Auto-rotate is enabled.

### Steps

1. Confirm Camera permission and that the camera works. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video`, and take a new photo. If no photo is captured, record this separately from the rotation check.
2. When the captured photo review opens, rotate the device.
3. Verify that the captured photo remains displayed.
4. In the attachment review, remove only the new photo, close the media picker, and compare the remaining draft photo with the original.

### Expected Result

- The captured photo remains displayed after rotation and photo mode is preserved.
- After removing the new photo, the previous photo remains in the draft.
- No message is sent automatically.

---

## Checking selected messages after a window layout change

### Preconditions

- The test conversation contains at least four messages with distinct texts, and another conversation has separate history for comparison. The device supports rotation or window resizing. Record all message texts in both conversations. Choose two nonconsecutive messages to delete.

### Steps

1. Select the two chosen messages. Resize the window or rotate the device. Check the selection before taking any action. If the selection was cleared, select the same two messages again. If it was preserved, verify that only these two messages are selected.
2. Tap `Delete`, then `Cancel`.
3. Verify that the same two messages are selected.
4. Tap `Delete` again and confirm deletion.
5. Verify that only the two selected messages were deleted. Compare the remaining messages and the other conversation with the recorded histories.

### Expected Result

- No different messages become selected after the layout change. If selection is preserved, it contains the same two messages. No other messages are selected or deleted. Only the two chosen messages are deleted after explicit confirmation.

---

## Extra Coverage

### Resizing the window with drafts in different conversations

#### Preconditions

- The device supports split screen or window resizing.

#### Steps

1. Save drafts with different texts in several conversations. Reopen each in turn and record its draft text.
2. Resize the Messaging window.
3. Open the conversations in turn and compare the drafts with the recorded texts. Add text to only one draft and record it before leaving.
4. Restore the original window size and reopen the same conversations.
5. Verify that the edited draft retains the added text and the other drafts are unchanged.
6. Verify that the composer and Send button are available.

#### Expected Result

- Each draft remains in its own conversation; the added text appears only in the edited draft.
- The composer and Send button remain available.
- No messages are sent automatically.

---

### Switching conversations in two-pane mode

#### Preconditions

- Single-pane and two-pane modes are available when the Messaging window is resized. Prepare conversations A and B. A can receive an SMS.
- The list contains several conversations with different messages.

#### Steps

1. Select A in the left pane and enter a draft in the right pane.
2. Select B. While B is open, receive a text SMS in A. Verify that B remains displayed in the right pane.
3. Select A in the left pane. Verify that its draft and received SMS appear in the right pane.
4. Resize the window to single-pane mode, reopen A, and compare the draft and new SMS. Return to two-pane mode. Verify that the right pane matches the selected conversation. Open A and B in turn and verify that the new draft and received SMS exist only in A and B's history is unchanged.

#### Expected Result

- The right pane matches the selected conversation.
- The draft does not appear in other conversations.
- The draft is preserved when switching to single-pane mode and back; the new SMS appears only in A.

---

### Resizing the window while viewing a photo

#### Preconditions

- The device supports window resizing.
- The test conversation contains several distinct photos. Another conversation contains a different photo.

#### Steps

1. Open a photo.
2. Resize the window and verify that the selected photo is still displayed.
3. Close the photo viewer.
4. Open the other conversation and its photo. Verify that the displayed photo belongs to that conversation, then close the viewer.
5. Return to the original conversation, open another photo, and verify that it is the selected photo.

#### Expected Result

- The same selected photo is displayed after resizing the window.
- Closing the photo viewer returns to the original conversation.
- A photo from one conversation does not appear in another.
- Reopening displays the selected photo.

---

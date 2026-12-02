# Screen And Layout

## Screen rotation while editing an MMS

### Preconditions

- The device supports screen rotation.
- A conversation is open and MMS sending is available.

### Steps

1. Enter text and attach a photo.
2. Rotate the device to landscape orientation.
3. Add more text.
4. Return to portrait orientation.
5. Send the MMS.

### Expected Result

- The recipient, text, and photo are preserved through screen rotations.
- The recipient receives an MMS containing the final text and photo.

---

## Resizing the window with drafts in different conversations

### Preconditions

- The device supports split screen or window resizing.

### Steps

1. Save different drafts in several conversations.
2. Resize the Messaging window.
3. Open the conversations in turn.
4. Restore the original window size.

### Expected Result

- Each draft remains in its own conversation.
- The message field and send button are available.
- Messages are not sent automatically.

---

## Switching conversations in two-pane mode

### Preconditions

- A two-pane layout is available on a wide screen.
- Several conversations with different messages exist.

### Steps

1. Select a conversation in the left pane and enter a draft in the right pane.
2. Select another conversation.
3. Return to the conversation containing the draft.
4. Resize the window to single-pane mode and open the conversation again.

### Expected Result

- The right pane corresponds to the selected conversation.
- The draft does not appear in other conversations.
- The draft is preserved after switching to single-pane mode.

---

## Screen rotation in conversation settings

### Preconditions

- One conversation has notifications enabled, and another has them disabled.
- The device supports screen rotation.

### Steps

1. Open the settings of the first conversation.
2. Rotate the device.
3. Return to the list and open the settings of the other conversation.
4. Rotate the device back.
5. Check the settings of the first conversation.

### Expected Result

- Each screen displays the settings of the selected conversation.
- Rotation does not change the notification settings.

---

## Resizing the window while viewing a photo

### Preconditions

- The device supports window resizing.
- A conversation contains several photos, and other conversations exist.

### Steps

1. Open the photo.
2. Resize the window.
3. Close the viewer.
4. Open another conversation.
5. Return to the original conversation and open a different photo.

### Expected Result

- Closing the viewer returns to the original conversation.
- The selected photo does not appear in other conversations.
- The intended image is displayed when reopening the viewer.

---

## Screen rotation while viewing a captured photo

### Preconditions

- The Camera permission has been granted.
- The draft already contains a photo.

### Steps

1. Open the built-in camera and take a new photo.
2. Rotate the device on the captured photo preview screen.
3. Check the captured photo.
4. Remove only the new photo and close the camera.

### Expected Result

- The captured photo remains displayed during rotation, and photo mode is preserved.
- After removing the new photo, the previous photo remains in the draft.
- The message is not sent automatically.

# Attachment Picker

## Canceling file selection while preserving a draft

### Preconditions

- The conversation contains a draft with text and a photo.
- Another photo is available on the device.

### Steps

1. Open the attachment panel and the system photo picker.
2. Select another photo without confirming its addition.
3. Go back to cancel selection.
4. Check the draft.

### Expected Result

- The previous text and photo are preserved.
- The photo whose selection was canceled is not added.

---

## Removing a saved attachment after restart

### Preconditions

- The conversation contains a saved draft with text and several photos.

### Steps

1. Close and relaunch Messaging.
2. Open the draft and remove one photo.
3. Open any remaining photo and close the preview.
4. Return to the conversation list and reopen the conversation.

### Expected Result

- The text and all remaining photos are preserved.
- The removed photo does not reappear.

---

## Removing and adding the same photo again

### Preconditions

- A conversation containing a text draft is open.
- Several different photos are available.

### Steps

1. Add several photos.
2. Remove one from the middle of the attachment list.
3. Add a different photo.
4. Add the previously removed photo again.
5. Return to the conversation list and reopen the conversation.

### Expected Result

- Only the selected photo is removed.
- Both the new and previously removed photos can be added.
- All remaining photos and text are preserved after reopening.

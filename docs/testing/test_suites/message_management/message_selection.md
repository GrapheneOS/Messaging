# Message Selection

## Available actions when selecting one or several messages

### Preconditions

- The conversation contains several received SMS messages and a downloaded MMS with text and a photo.

### Steps

1. Select one SMS and check the top bar actions.
2. Select another SMS and check the actions.
3. Deselect the second SMS and select the MMS.
4. Deselect the first SMS, leaving only the MMS selected.
5. Clear the remaining selection.

### Expected Result

- For one SMS, `Copy text`, `Delete`, `Share`, `Forward` and `View details` are available. Downloading, resending and saving attachments are unavailable.
- With several messages selected, only deletion is available.
- With only the downloaded MMS selected, `Save attachment` is also available.
- When nothing is selected, the action bar closes.

---

## Clearing selection when opening another conversation

### Preconditions

- The list contains several conversations with messages.

### Steps

1. Select a message in one conversation.
2. Return to the list and open another conversation.
3. Select a message there, tap `Delete` and cancel deletion.
4. Reopen the first conversation.

### Expected Result

- Selection from the first conversation does not carry over to the second.
- The deletion dialog applies only to the current conversation's selected message.
- After cancellation, no messages are deleted.

---

## Available MMS actions before and after downloading

### Preconditions

- A SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced` (with multiple active SIMs, select the relevant SIM in `Settings`).
- The conversation contains a downloaded photo-only MMS and an undownloaded MMS with text and a photo.

### Steps

1. Select the undownloaded MMS and check available actions.
2. Clear selection, select the downloaded MMS and check available actions.
3. Clear selection and tap `Download` on the undownloaded MMS.
4. After downloading, select the message and check available actions.
5. Copy the downloaded MMS text and check it in a text editor.

### Expected Result

- Before downloading, `Download`, `Delete` and `View details` are available; content actions are unavailable.
- For the downloaded MMS without text, forwarding and saving the photo are available; `Copy text` is absent.
- After downloading the MMS with text, `Copy text`, `Forward`, `Share` and `Save attachment` are available; `Download` is no longer needed.
- The copied text matches the received message and the history contains no duplicate.

---

## Updating actions when the selected messages change

### Preconditions

- The conversation contains an SMS and a downloaded MMS with a photo and no text.

### Steps

1. Select the SMS and MMS together.
2. Check the top bar actions.
3. Deselect the SMS, leaving only the MMS selected.
4. Tap `Save attachment` and open the saved photo in Files.

### Expected Result

- With several messages selected, only `Delete` is available.
- With one MMS selected, its photo actions are available.
- The photo from the selected MMS is saved.

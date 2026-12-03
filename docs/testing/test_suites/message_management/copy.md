# Copy

## Copying text from SMS and MMS

### Preconditions

- The conversation contains a multiline SMS with emoji, an MMS with a subject, multiline text with emoji and a photo, and an MMS without text.
- A text editor is available for pasting text.

### Steps

1. Select the SMS, tap `Copy text` and paste the text into the editor.
2. Repeat for the MMS with text.
3. Select the MMS without text and check the available actions.

### Expected Result

- The entire SMS is copied, including line breaks and emoji.
- Only the MMS text is copied, including line breaks and emoji, without the subject or photo.
- `Copy text` is unavailable for the MMS without text.
- The messages remain unchanged.

---

## Copying part of a message's text

### Preconditions

- The conversation contains an SMS with several words.
- A text editor is available.

### Steps

1. Long-press a word in the middle of the message to select it.
2. Adjust the selection boundaries if necessary.
3. Tap `Copy` in the text selection menu.
4. Paste the copied text into the editor.

### Expected Result

- Only the selected word is pasted, without neighboring words.
- The original message text is unchanged.

---

## Switching from text selection to message selection

### Preconditions

- The conversation contains an SMS with several words.
- A text editor is available.

### Steps

1. Long-press to select part of the text.
2. Tap `Select message`.
3. Check the selected message and action bar.
4. Tap `Copy text` and paste the text into the editor.

### Expected Result

- The individual word selection disappears and the entire message is selected.
- The full text is copied, not just the previously selected fragment.
- Selection is cleared after copying.

---

## Clearing text selection when selecting another message

### Preconditions

- The conversation contains several SMS messages with distinguishable text.

### Steps

1. Select part of the text in one SMS.
2. Select part of the text in another SMS.
3. Tap `Copy` and paste the result into the text editor.

### Expected Result

- Selecting text in another message clears the previous selection.
- Only the last selected fragment is copied.
- The original messages remain unchanged.

---

## Closing text selection using Back

### Preconditions

- The conversation contains an SMS with several words.

### Steps

1. Select part of the message text.
2. Press Back.
3. Check the screen.
4. Press Back again.

### Expected Result

- The first press clears selection and leaves the conversation open.
- The second returns to the conversation list.
- The message is preserved.

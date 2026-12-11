# Copy

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Copying SMS and MMS text with Chinese characters

### Preconditions

- The conversation contains a received multiline SMS and a fully downloaded MMS with the subject, text, and photo specified in Test Data. It also contains a fully downloaded photo-only MMS. Save the original text in a local editor. Either Russian or English Android UI is suitable; a Chinese keyboard is not required.
- Use distinguishable messages. If you first need to send the samples, send them only to the test recipient and verify that the SMS was not converted to MMS. If the received text differs from the sample, record it separately as a delivery issue.

### Test Data

- SMS text, three lines in order: `Сегодня QA 🙂`, `你好，世界！`, `https://example.org/`.
- MMS subject: `图像检查`. MMS text, two lines in order: `图片已收到。`, `Строка 2 🙂`. Attach one prepared photo with a recognizable marker.

### Steps

1. Open the conversation and verify that the SMS and MMS texts match the samples, including Chinese characters. Long-press a blank area beside the SMS, outside the selectable text, to select the message. Tap `Copy text`, verify that selection mode closes, and paste into an empty editor field. Verify that every character and line break matches the original SMS. Return to the conversation and verify that nothing is selected.
2. Long-press a blank area beside the MMS with text. Tap `Copy text`, verify that selection mode closes, and paste into an empty editor field. Verify that the pasted text matches the MMS body without the subject. Return to the conversation and verify that nothing is selected.
3. Long-press a blank area beside the photo-only MMS to select it.
4. Verify that `Copy text` is not available, including in the overflow menu. Clear the selection. Verify that all three messages are unchanged and no new outgoing message has appeared.

### Expected Result

- The full SMS text is copied. Chinese characters and punctuation, Cyrillic letters, the emoji, the link, and line breaks match the source.
- Only the MMS body is copied, including the Chinese characters, punctuation, Cyrillic letters, emoji, and line break. Neither the subject nor the photo is copied.
- `Copy text` is unavailable for an MMS with no text.
- The messages remain unchanged.

---

## Copying part of a message

### Preconditions

- A conversation is open and shows an SMS with known text containing several words and no links. No text or messages are selected. TalkBack touch exploration is off.

### Steps

1. Long-press a word in the middle of the SMS. Note the selected word. Tap `Copy` without changing the selection, then paste into an empty editor field. Verify that only the selected word was copied. Return to the conversation.
2. Long-press the same word again. Drag a selection handle to include part or all of a neighboring word. Note the selected text.
3. Tap `Copy` in the text selection menu.
4. Paste into an empty editor field and verify that the result matches the selected text. Return to the conversation.

### Expected Result

- The first copy contains only the selected word. The second contains exactly the selected text, with no extra characters.
- The original SMS text remains unchanged.

---

## Switching from text selection to whole-message selection

### Preconditions

- An SMS with known text containing several words and no links is visible. No text or messages are selected. TalkBack touch exploration is off.

### Steps

1. Long-press a word to select part of the message text.
2. Select `Select message` in the text selection menu.
3. Verify that the entire message is selected, the partial selection is gone, and the message action bar is visible.
4. Tap `Copy text`, verify that message selection mode closes, and paste into an editor. Verify that the entire SMS text was copied.

### Expected Result

- The partial text selection is cleared and the entire message is selected.
- The entire SMS text is copied, not just the previously selected part.
- The selection clears after copying.

---

## Clearing text selection when selecting text in another message

### Preconditions

- Two SMS messages with different known text and no links are visible at the same time. No text or messages are selected. TalkBack touch exploration is off.

### Steps

1. Long-press a word in the first SMS.
2. Long-press a word in the second SMS. Verify that the selection in the first SMS clears and note the text now selected.
3. Tap `Copy` and paste into an empty editor field. Verify that only the selected part of the second SMS was copied. Return to the conversation.

### Expected Result

- Selecting text in another message clears the previous text selection.
- Only the latest selection is copied.
- The original messages remain unchanged.

---

## Clearing text selection with Android Back

### Preconditions

- Open a conversation from the conversation list with a plain-text SMS visible. The keyboard is hidden, no messages are selected, and no dialogs are open.
- Use a layout that opens the conversation on its own screen, not beside the conversation list.

### Steps

1. Long-press a word to select text.
2. Use Android Back.
3. Verify that the text selection and its menu are cleared and that the same conversation remains open.
4. Use Android Back again. Verify that the conversation list opens. Reopen the same conversation and verify that the original SMS is unchanged.

### Expected Result

- The first Back action clears text selection without closing the conversation.
- The second Back action opens the conversation list.
- The original SMS is unchanged when reopened.

---

## Copying an MMS subject and body using text selection

### Preconditions

- A fully downloaded MMS with a short subject and known body text without links is visible in the open conversation. The full subject and body fit on the screen.

### Steps

1. Long-press a word in the message body.
2. Move the selection handles to select the entire subject and body.
3. Tap `Copy` in the text selection menu and paste the clipboard contents into an empty editor field.
4. Verify that the copied text contains the subject, a line break, and the entire message body.
5. Return to the MMS and verify that its subject and body are unchanged.

### Expected Result

- The copied text contains the subject, followed by a line break and the full body.
- The sender's name, time, and message status are not copied.
- The original MMS remains unchanged.

---

## Copying only the body of an MMS with a subject

### Preconditions

- A fully downloaded MMS in an open conversation has a visible nonempty subject and a short known body with no links or leading line break.

### Steps

1. Long-press the first word of the body. Adjust the selection handles to select the full body without selecting the subject.
2. Tap `Copy` in the text selection menu and paste into an empty editor field.
3. Verify that the pasted text matches the MMS body from its first character, with no subject or extra line break at the beginning.

### Expected Result

- Only the selected body is pasted, with no subject or extra leading line break.

---

## Double-tapping message text with and without an active selection

### Preconditions

- A conversation is open with an SMS containing several words and no links. No text or messages are selected.

### Steps

1. Long-press a word to select it.
2. Double-tap a word in the same message.
3. Verify that neither the text nor the whole message is selected. Double-tap a word again and verify that the text is selected.

### Expected Result

- The first double-tap clears text selection without selecting the message or another word.
- The second double-tap selects text.

---

## Extra Coverage

### Clearing text selection when scrolling the message off screen

#### Preconditions

- The conversation has enough messages with different text to scroll several screens away from the SMS under test. The SMS is visible and contains plain text. No text or messages are selected.

#### Steps

1. Select part of the visible SMS text.
2. Scroll several screens through the conversation until that SMS is off screen. Verify that the selection menu disappears.
3. Scroll back to the same SMS and verify that the previous text selection and its menu do not reappear.

#### Expected Result

- The text selection menu is no longer active after scrolling well past the selected SMS.
- Returning to the message does not restore its previous selection.

---

### Keeping a text or link selection when rotating the device

#### Preconditions

- Record the original auto-rotate setting, then enable auto-rotate. The conversation has two distinct incoming messages near the end of its history, one with plain text and the other with a known link. Use messages that stay visible after rotation.
- TalkBack touch exploration is off. Use a local text editor to check the clipboard. Do not send any message.

#### Steps

1. Select part of the plain text and note the selection. Rotate the device while keeping the message visible. Without reselecting, verify that the original text remains selected. Copy it, paste into the editor, and verify that it matches the noted selection.
2. Return to the original orientation. Long-press the link and verify that it is selected in full. Rotate again without opening it. Without reselecting, tap `Copy link` and paste into the editor. Verify that the full original URL was copied.

#### Expected Result

- If the message remains visible, its original selection is preserved. Copying text gives the exact selection; copying the link gives the full original URL. The browser does not open and the entire message is not selected.

---

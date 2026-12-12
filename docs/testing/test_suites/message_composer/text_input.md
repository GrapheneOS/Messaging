# Text Input

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Editing text with Cyrillic characters, an emoji, and a line break

### Preconditions

- A conversation is open with an empty compose field. The keyboard supports Cyrillic, emoji, and line breaks.

### Steps

1. Enter `Start Ж🙂`, insert a line break, and enter `End`.
2. Insert a space and `QA` after `Start`.
3. Select `End` and replace it with `Finish`.
4. Return to the list and reopen the conversation.
5. Compare both lines with Expected Result, including spaces, Cyrillic text, the emoji, and the line break.

### Expected Result

- The first line reads `Start QA Ж🙂` and the second reads `Finish`.
- The Cyrillic characters, emoji, and line break are unchanged.

---

## Replacing selected text with an emoji

### Preconditions

- A one-to-one conversation with a phone number contains one read message with known text, and the compose field is empty. The selected SIM sends short text with an emoji as SMS.
- Copy a single 🙂 emoji to the clipboard.

### Steps

1. Enter `Alpha beta Gamma`.
2. Select only `beta`.
3. Paste 🙂 from the clipboard.
4. Hide the keyboard, return to the list, and reopen the conversation. Verify that the draft reads `Alpha 🙂 Gamma`.
5. Send the SMS.
6. On the recipient's device, verify that the text matches the final edit, including the emoji. On the device under test, verify that the original SMS is unchanged.

### Expected Result

- After replacement and reopening, the compose field reads `Alpha 🙂 Gamma` with two single spaces.
- The recipient receives the exact text.
- The original history is unchanged.

---

## Keeping the subject after deleting the body and relaunching Messaging

### Preconditions

- A one-to-one conversation is open with an empty compose field and no attachments. MMS sending is available.

### Steps

1. Enter text and add a subject.
2. Delete only the message body, leaving the subject.
3. Return to the list and reopen the conversation. Verify that the draft contains only the subject.
4. Return to the list. Swipe Messaging out of Android's recent apps and relaunch it.
5. Open the conversation. Verify that the subject is preserved, the body is empty, the `MMS` indicator is visible, and the send button is available.
6. Tap the X on the subject chip (`Delete subject`).
7. Verify that the microphone button replaces the send button. Do not tap the microphone button.

### Expected Result

- After relaunching, the message body is empty and the subject is preserved.
- With the subject-only draft loaded, the `MMS` indicator and send button are available.
- Removing the subject leaves an empty draft and replaces the send button with the microphone button.

---

## Cutting and pasting text with a blank line

### Preconditions

- A one-to-one conversation is open with an SMS recipient and an empty compose field. Sending and delivery work. The selected SIM sends short multiline text with an emoji as SMS. Use the clipboard only for test data.
- No recording is in progress. The keyboard and system text selection menu support `Cut` and `Paste`.

### Test Data

- First line: `first`. Second line: blank. Third line: `third 🙂`.

### Steps

1. Enter the three lines in Test Data.
2. Select all the text and tap `Cut`.
3. Verify that the compose field is empty and the microphone button replaces the send button.
4. Paste from the clipboard and verify that all three lines, including the blank line, are restored.
5. Send the SMS. On the recipient's device, verify that it contains the final text, including the blank line.

### Expected Result

- Cutting leaves the compose field empty and replaces the send button with the microphone button.
- Pasting restores all three lines, including the blank line and emoji.
- The recipient receives the exact text.

---

## Keeping separate captions for two photos

### Preconditions

- A one-to-one conversation is open with an empty compose field. Prepare two different photos that can be attached together.

### Steps

1. Enter message text. Tap the attachment button (plus icon), select `Choose media`, add both photos, and wait for processing to finish.
2. If the attachment review screen is not already visible, open it with the attachment button and `Choose media`. Verify that both photos are present.
3. Enter a different caption for each photo in `Write a caption`.
4. Switch between the photos and verify that each keeps its own caption.
5. Close the attachment review screen.
6. Verify that the message text is unchanged.
7. Tap the attachment button again and select `Choose media`. Verify that each photo's caption is preserved.

### Expected Result

- Each photo retains only its own caption.
- Captions stay unchanged when switching photos and reopening the review screen.
- Message text is preserved separately.

---

## Order of photo captions and message text in a sent MMS

### Preconditions

- A one-to-one conversation is open with an empty, editable compose field.
- Prepare two different photos that can fit in one MMS.

### Steps

1. Use the attachment button (plus icon) and `Choose media` to add both photos. Wait for processing and record their order in the draft, regardless of the selection order.
2. On the attachment review screen, enter `A: it's | first` in `Write a caption` for the first photo and `B: O'Brien | second` for the second.
3. Close the review screen and enter `Body | don't change` as the message text. Verify that the text and both photos are present in the draft.
4. Send the MMS once.
5. Wait for the recipient's device to download the MMS and verify its text and photos. In the original conversation, verify that the sent MMS contains both photos and the text in the expected order.

### Expected Result

- The recipient receives both photos.
- Both sent and received MMS contain the exact lines `A: it's | first`, `B: O'Brien | second`, and `Body | don't change`, in that order with line breaks between them. Apostrophes and vertical bars are unchanged. Neither photo is missing or duplicated.

---

## Removing a captioned photo before sending an MMS

### Preconditions

- A one-to-one conversation contains a saved draft with two different photos, two different nonempty captions, and separate message text. The recipient's device is available and MMS can be sent and received. Record the photo order, each caption, and the message text.

### Steps

1. Use the attachment button (plus icon) and `Choose media` to open attachment review. Go to the first photo and tap its remove button.
2. Close the review screen and reopen it with the attachment button and `Choose media`.
3. Verify that only the second photo remains with its original caption.
4. Close the review screen and verify that the message text is unchanged.
5. Send the MMS.
6. On the recipient's device, verify that the remaining photo, its caption, and the message text are present. Verify that the deleted photo and its caption are absent.

### Expected Result

- The second photo keeps its caption.
- The recipient receives the second photo, its caption, and the message text.
- The first photo and its caption are absent.

---

## Removing a caption without removing its photo

### Preconditions

- A one-to-one conversation contains a saved draft with one photo, a nonempty caption, and separate nonempty message text that differs from the caption. There are no other attachments. The recipient's device is available and MMS can be sent and received. Record the original caption and message text.

### Steps

1. Use the attachment button (plus icon) and `Choose media` to open attachment review. Verify that the original photo caption appears.
2. Clear `Write a caption`.
3. Close attachment review and return to the compose field, then tap the attachment button and select `Choose media` again.
4. Verify that the photo remains and `Write a caption` is empty.
5. Close attachment review and send the MMS.
6. On the recipient's device, verify that the original photo and message text arrived without the deleted caption.

### Expected Result

- The photo remains and the caption field is empty.
- The recipient receives the photo and original message text without the deleted caption.

---

## Sending a captioned photo without a message body

### Preconditions

- A one-to-one conversation is open with an empty compose field. The recipient's device is available and MMS can be sent and received. Prepare a suitable photo and unique caption text.

### Steps

1. Add the photo using the attachment button (plus icon) and `Choose media`.
2. On the attachment review screen, enter the caption in `Write a caption`.
3. Close the review screen. Verify that the message body is empty and the photo remains, then tap the send button once.
4. On the recipient's device, verify that one MMS arrives with the photo and entered caption, with no separate SMS.

### Expected Result

- The recipient receives an MMS with the photo and its caption.
- No separate SMS is created.

---

## Scrolling a long draft without moving the cursor

### Preconditions

- Open a separate one-to-one test conversation with an empty compose field. Use a keyboard that supports line breaks. Prepare enough numbered lines to make the compose field scrollable. Do not send the message.

### Steps

1. Enter the lines, move the cursor to the end, and quickly add two more lines. Verify that the last line and the cursor are visible.
2. Scroll within the compose field to the first line without tapping text. Scroll again in the same direction at the start of the text. Verify that the first lines are visible.
3. Hide the keyboard without choosing a different cursor position. If the field width is unchanged, verify that its scroll position is preserved. Reopen the keyboard without changing the cursor position, for example with a shortcut if available. If this is not possible, repeat step 2 with the keyboard open before continuing.
4. Enter recognizable new text without tapping the message to move the cursor. Verify that the new text appears at the end and the cursor is visible.
5. Scroll to the beginning again, tap a word on the first line, and insert different recognizable text.
6. Verify that the first insertion is at the original end, the second is where you tapped on the first line, and the other lines remain unchanged.
7. Discard the draft without sending.

### Expected Result

- During rapid input, the cursor remains visible. Scrolling alone does not change the text or cursor position, including at the scroll limit.
- If resizing does not change the field width, the scroll position is preserved. This does not apply if the width changes.
- The first insertion goes at the original end and the cursor returns into view. Tapping the first line moves the cursor there, and the second insertion goes at the chosen position.
- No text is lost, duplicated, or sent.

---

## Extra Coverage

### Keeping draft text after removing one attachment

#### Preconditions

- A one-to-one conversation is open with an empty compose field. Prepare two different photos that can be attached together.

#### Steps

1. Enter text, add both photos, and wait for processing to finish. Note their order.
2. Remove the first photo.
3. Return to the conversation list.
4. Reopen the conversation. Verify that the original text is preserved, the first photo is gone, the second opens, and the `MMS` indicator is visible.

#### Expected Result

- The text and second photo are preserved.
- The first photo is absent from the draft.
- The message remains MMS.

---

### Returning to the compose field after viewing draft photos

#### Preconditions

- A conversation contains a saved draft with text and two different photos. Record the text and photo order.

#### Steps

1. Tap the first photo in the draft to open it.
2. Use Android Back to close the viewer. Verify that the text is unchanged and open the second photo.
3. Use Android Back to close the viewer. Verify that the text remains and remove the first photo.
4. Return to the list and reopen the conversation. Verify that the text remains, the first photo is absent, and the second photo opens.

#### Expected Result

- Tapping a draft photo opens that photo in the viewer.
- The draft text remains unchanged.
- After removing the first photo and reopening, the text and second photo are preserved.

---

### Pasting formatted text without styling

#### Preconditions

- Open a test conversation with an empty compose field. Prepare a local HTML page with a centered paragraph reading `Hello link`, where `link` is a hyperlink. Use a browser or other source that copies both HTML and plain text. In a separate rich-text editor, verify that the source transfers formatting as well as plain text.

#### Steps

1. Copy the paragraph with its link and paste normally into Messaging.
2. Verify that `Hello link` appears without the original alignment or hyperlink styling. Replace `link` with `world` and add `!`.
3. Return to the list and reopen the draft. Verify that `Hello world!` is preserved. Discard the draft without sending.

#### Expected Result

- The pasted text reads `Hello link`, ignoring surrounding spaces from the source. Alignment and hyperlink styling from the source are not carried over.
- The edited draft reads `Hello world!` without the original styling. The hidden URL is not added to the text.
- The text is preserved when reopening and no message is sent.

---

### Spell-checking a restored draft

#### Preconditions

- Turn on English system spell check and verify that it marks misspellings in another text field. Use a separate test conversation. Turn off autocorrect if needed so that `Helo wrold` stays unchanged.

#### Steps

1. Enter `Helo wrold`, wait for spell check markers, and leave the conversation without sending.
2. Reopen the conversation and wait for the draft to load and spelling to be checked without editing the text.
3. Verify that the original text is restored and system spell check marks the misspellings again. If a correction is available, apply it to one word and leave the other unchanged.
4. Return to the list and reopen the conversation.
5. Verify that the text is preserved with the applied correction, or unchanged if no correction was available.
6. Discard the draft without sending.

#### Expected Result

- System spell check checks restored text without re-entry. If it marks these misspellings in the control field, the draft shows the corresponding markers.
- Loading a draft does not alter its text. Applying a correction changes only the selected word.
- The corrected draft is preserved and no message is sent.

---

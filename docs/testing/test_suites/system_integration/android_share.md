# Android Share

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sharing a photo and text with multiple individual recipients

### Preconditions

- Prepare a photo and text in an app that can share both together. Record the conversation history for each MMS recipient.

### Steps

1. Use Share in the source app to share the photo and text with Messaging.
2. Long-press the first recipient, select the others, and tap `Next` (the arrow). Verify the recipients, photo, and text on the preview screen.
3. Tap the send button.
4. On each selected recipient's device, compare the text and photo with the source. Count the received MMS messages and open the attachment.
5. Compare the conversation histories.

### Expected Result

- Each selected recipient receives one MMS in their one-to-one conversation with the exact text and the correct photo.
- The photo opens on each recipient's device.

---

## Sharing several photos and text into a new draft

### Preconditions

- The source app can share photos with accompanying text. The recipient can receive MMS and their conversation has no draft. A SIM is active.

### Steps

1. In the source app, select exactly three different photos and accompanying text.
2. Tap `Share > Messaging`, select the conversation, and wait for the attachments to finish preparing.
3. Compare all three photos and the exact text with the source. If the source app shows a photo order, record it.
4. Return to the conversation list and reopen the same conversation. Verify that all three photos and the text remain in the draft.
5. Send the MMS. Compare all three photos and the exact text on the recipient's device.

### Expected Result

- The three photos and text remain in the draft.
- The recipient receives one MMS with the exact text and all three photos, with no photos missing or duplicated.

---

## Sharing only the text of an MMS

### Preconditions

- A conversation contains a received MMS with a subject, text, and photos. Record them.
- Another app can receive shared text and photos and show everything it receives.

### Steps

1. Long-press the area next to the MMS to select the entire message. Open its menu and choose `Share`.
2. Choose the receiving app and compare the text it receives with the original.
3. Check all received items to see whether the subject or photos were included. Do not send or publish anything.
4. Return to Messaging. Verify that the message is no longer selected and that its original subject, text, and all photos remain.

### Expected Result

- Only the message text is shared. The subject and photos are not passed to the other app.
- The original MMS remains intact and is no longer selected.

---

## Sharing MMS attachments when the message has no text

### Preconditions

- A received MMS has no text and contains several different photos.
- An app can display all photos it receives through Share. Record the original photos and their order.

### Steps

1. Long-press the area next to the MMS to select the whole message. Open its menu and tap `Share`.
2. Dismiss the Android share sheet without selecting an app. Verify that the same conversation remains open and the message is no longer selected.
3. Select the same MMS again, open its menu, and tap `Share`. Choose the receiving app. Check how many photos it receives and which ones they are. Do not send or publish them.
4. Return to Messaging. Verify that the MMS is not selected. Open each original photo and compare it with the recorded data.

### Expected Result

- Dismissing the share sheet leaves the same conversation open, clears the selection, and does not change the MMS. Sharing again requires selecting the message again.
- The receiving app gets only the first available attachment.
- The remaining photos are not shared. The original MMS still contains all photos.

---

## Sharing plain multiline text with Messaging

### Preconditions

- A source app can share plain multiline text through Android Share. Do not use a recipient with an important draft.

### Steps

1. Select multiline text in the source app and tap `Share > Messaging`.
2. Choose the recipient.
3. Verify that the compose field contains the original text and line breaks. Do not tap Send. Within the agreed observation period, verify that no outgoing SMS appears in the conversation or reaches the recipient.
4. Send the message and check it on the recipient's device.

### Expected Result

- Nothing is delivered before Send is tapped.
- The recipient receives the original text, including all line breaks.

---

## Sharing text with a subject through Android Share

### Preconditions

- A test app can set the text, subject, and title independently and can omit a field or set it to an empty value. No recipient is preselected, and the target conversation has no important draft.
- SMS and MMS sending are available. The text is short enough to remain an SMS when there is no nonempty subject or other condition that converts it to MMS.

### Test Data

- A nonempty subject and a different nonempty title.
- A title with the subject omitted.
- A title with an explicitly empty subject.
- Neither a subject nor a title.

### Steps

1. Send the first data set through `Share > Messaging`.
2. Choose the recipient.
3. Verify the text, whether a subject chip appears, and the message type. Within the agreed observation period, verify that the conversation has no new outgoing message and the recipient has received none.
4. Tap the send button once. Verify the exact text and, when present, the subject on the recipient's device.
5. Repeat for the remaining data sets, using a distinct text in each run.

### Expected Result

- A nonempty subject takes precedence over the title. If the subject is omitted, the title is used. The `MMS` indicator appears in both cases.
- An explicitly empty subject is not replaced with the title. If both fields are omitted, no subject chip appears. In these two cases, short text remains SMS unless another condition converts it.
- The recipient receives the exact text and applicable subject once, only after Send is tapped.

---

## Sharing photos with an unsupported file

### Preconditions

- Files or a test app can share several different photos and a PDF together. If the source supports accompanying text, prepare distinct text for that variant.
- Messaging is available in Android Share for the file set, and MMS sending is available.

### Steps

1. Select the photos and PDF in the source app. For the text variant, add the prepared text.
2. Tap `Share > Messaging`.
3. Verify that `Some shared content couldn't be added` appears, then select the target conversation.
4. Verify that the draft contains only the selected photos and any accompanying text. Send the MMS and compare its contents on the recipient's device.

### Expected Result

- The photos are attached. The PDF is not attached.
- The recipient gets the selected photos and any accompanying text, without the PDF.

---

## Sharing multiple text files

### Preconditions

- A file manager can share several readable text files with distinct nonempty, non-whitespace-only content. The source does not add separate text or a subject.

### Steps

1. Select the files and tap `Share > Messaging`.
2. Select a recipient whose conversation has no important draft. Compare the compose field with the contents of all files and check the line breaks between them. If the source app displays an order for the shared files, record it. Do not assume an order that the source does not specify.
3. Close the draft without sending.

### Expected Result

- The compose field contains the contents of all files, separated by line breaks.
- No message is sent.

---

## Sharing text from a file

### Preconditions

- A file manager can share a readable text file with a short multiline message without adding separate text or a subject.

### Steps

1. Select the file and tap `Share > Messaging`.
2. Choose the recipient.
3. Compare the compose field with the source file, send the message, and check it on the recipient's device.

### Expected Result

- The compose field contains the file contents, including the line breaks.
- The recipient receives the original text.

---

## Sharing an unsupported file

### Preconditions

- A PDF is available in the file manager. The source shares it without additional text, a subject, or a title.
- Messaging is available in the share sheet for this file. Record the conversation list before sharing.

### Steps

1. Share the PDF with Messaging.
2. Verify that no recipient picker or compose field ready to send stays open. Return to Messaging and compare its conversation list with the original state.

### Expected Result

- `Couldn't share content` appears.
- No outgoing message is created.

---

## Canceling Android Share after choosing a recipient

### Preconditions

- There are separate conversations for the SMS and MMS recipients, with no important drafts. Record both histories.
- Another conversation contains a saved draft with known content.
- A source app can share text or a photo.

### Steps

1. Share text with Messaging.
2. Choose the recipient.
3. Leave the compose screen and exit Messaging without tapping Send.
4. Compare the conversation history and verify that no new message arrived on the recipient's device.
5. If a draft was created, delete only that draft. Repeat steps 1-4 with a photo. Compare the target histories, the unrelated draft, and the recipient-side results.
6. After recording the results, delete only the drafts created for the test. Do the same if the test ends early.

### Expected Result

- Neither the text nor the photo is sent when the flow is canceled.
- The source app remains available, and the draft in the other conversation is unchanged.

---

## Opening Messaging through Share when another app is the default SMS app

### Preconditions

- Messaging was previously set up, but another app is now the default SMS app.
- A source app can share text.

### Steps

1. Select text in the source app and tap `Share > Messaging`.
2. If Messaging opens initial setup, proceed to the Android prompt to set it as the default SMS app and decline. If initial setup does not open under these conditions, record what Messaging displays instead.
3. If initial setup opened, leave it without setting Messaging as the default. Return to the source app.
4. Open `Settings > Apps > Default apps > SMS app` and verify that the previous default app remains selected.

### Expected Result

- Messaging opens initial setup rather than a compose screen that can send the shared text.
- The default SMS app does not change.
- No SMS is sent with the shared text.
- The source app remains available.

---

## Editing text and removing the subject in the share preview

### Preconditions

- A source app can share text and a subject. There are multiple recipients and an active SIM.
- Prepare different short texts for the original and edited messages.

### Steps

1. Share the original text and subject with Messaging.
2. Long-press the first recipient, select the others, and tap `Next` (the arrow) to open the preview.
3. Replace the text and remove the subject. Verify that the preview shows only the edited text, with no subject.
4. Send the message and check what each selected recipient receives.

### Expected Result

- Each selected recipient receives the edited text without the previous subject.
- The original text is not sent.

---

## Sharing a whitespace-only text file

### Preconditions

- Two readable text files are available: one contains only spaces and line breaks, and the other contains a short nonempty message. The file manager shares each file without separate text, a subject, or a title. Messaging is available in Android Share for these files.

### Steps

1. Share the whitespace-only file with Messaging.
2. Verify that `Couldn't share content` appears and that no recipient picker or compose field ready to send stays open.
3. Repeat with the nonempty text file.
4. Select a recipient and verify that the imported text matches the file. Do not send the message.

### Expected Result

- Sharing the whitespace-only file shows `Couldn't share content` and leaves no recipient picker or compose field ready to send.
- The nonempty file is shared successfully and its text appears in the compose field.

---

## Sharing an external audio or video file into a one-to-one conversation

### Preconditions

- The source app can share a short playable audio file and a short playable video file. Both are supported and within the carrier's MMS size limit.
- Use a separate conversation or an empty draft for each variant. If the source includes accompanying text, use known text and record it.

### Steps

1. Share one file through `Share > Messaging`. Choose the recipient and wait for the attachment to finish preparing. Verify its type and any accompanying text. Within the agreed observation period, verify on the recipient's device that the message has not arrived.
2. Tap `Send Message` once.
3. On the recipient's device, open or play the attachment in a compatible app and compare it with the source file.
4. Repeat for the other file type.

### Expected Result

- The selected file appears in the draft and is not sent before confirmation.
- The recipient receives one MMS with the correct attachment and any shared text. Playback in an external app requires a compatible handler.

---

## Canceling a multi-recipient send from the Android Share preview

### Preconditions

- Record the histories and draft states of two target conversations. Each draft may be empty or saved. A third conversation has a saved draft.
- The source app can share text and photos. Run the test separately for text and a photo.

### Steps

1. Share the text or photo through `Share > Messaging`. Long-press the first conversation and select the second recipient.
2. Tap `Next` and verify that the preview shows both selected recipients and the shared content.
3. Use Android Back to return to the recipient picker. If selection or search is still active, use Back to close it. Then exit Messaging without sending.
4. Within the agreed observation period, verify that neither selected recipient receives a new message. Compare both conversation histories and drafts, and check the draft in the third conversation. Return to the source app.

### Expected Result

- No selected or unselected recipient receives a message.
- Leaving the preview does not send the content or change any of the recorded drafts.

---

## Opening Messaging through Share before completing initial setup

### Preconditions

- Use a separate test profile with Messaging data cleared. The privacy warning has not been accepted and another app is the default SMS app.
- A source app can share text. An active SIM and a recipient with no saved draft are available. Prepare distinct texts A and B and verify that neither has reached the recipient.

### Steps

1. Without launching Messaging from its icon, share text A from the source app through `Share > Messaging`.
2. Complete initial setup. Accept the privacy warning, set Messaging as the default SMS app, and grant the required permissions. Respond to the optional phone number access prompt if it appears.
3. Verify that the conversation list opens instead of reopening the recipient picker. Verify that no draft or message with text A was created for the recipient.
4. Return to the source app and share text B through `Share > Messaging`.
5. Choose the recipient and check the draft. Send it once and verify the text on the recipient's device.

### Expected Result

- If setup is incomplete, it opens instead of the recipient picker. Completing setup neither sends text A nor resumes the first share request.
- After setup is complete, a new share request opens the recipient picker. The draft contains text B, not A. The recipient receives text B once, after it is sent.

---

## Extra Coverage

### Limiting imported text length when sharing a text file

#### Preconditions

- Prepare three text files with the specified counts of Latin letters. Share each file separately without a subject or accompanying text. The one-to-one conversation has no draft.

#### Test Data

| Characters in the file | Characters in the compose field |
|---:|---:|
| 99,999 | 99,999 |
| 100,000 | 100,000 |
| 100,001 | 100,000 |

#### Steps

1. Select the first file in the file manager.
2. Tap `Share` and choose Messaging.
3. Choose the recipient.
4. Select all text in the compose field and copy it.
5. Count the characters and compare the text with the beginning of the source file.
6. Clear the compose field and close the conversation without sending.
7. Repeat for the other files.

#### Expected Result

- Files containing up to and including 100,000 characters are imported in full.
- Only the first 100,000 characters are imported from the 100,001-character file.
- All imported characters are unchanged. No message is sent.

---

### Sharing an empty text file with a photo

#### Preconditions

- A file manager can share a 0-byte text file and a supported photo together through Android Share without a separate subject or accompanying text.

#### Steps

1. Select both files and tap `Share > Messaging`.
2. Choose a recipient.
3. Verify that the compose field is empty and that the selected photo is the only attachment.
4. Verify that no warning about skipped content appears. Exit without sending.

#### Expected Result

- The photo is attached.
- The empty file adds no text or blank lines and does not trigger a skipped-content warning.

---

### Sharing new content into a conversation with a saved draft

#### Preconditions

- A test MMS conversation has a disposable draft with text, a subject, and a photo. Record its contents.
- A source app can share a new photo and new text.

#### Steps

1. Share the new photo and text through `Share > Messaging`.
2. Tap the conversation that contains the saved draft.
3. Verify that the draft shows the new text and photo instead of the original draft.
4. Return to the conversation list and reopen the conversation. Record the text, subject, and photo now present in the draft.
5. Send the MMS. Verify on the recipient's device that it contains only the new text and photo.

#### Expected Result

- Choosing the conversation displays the shared text and photo. Check what remains in the draft after reopening it.
- The old subject and photo are not added to the new content.
- The recipient receives only the new content.

---

### Leaving Android Share before and after choosing a conversation with a draft

#### Preconditions

- Two SIMs are active. A one-to-one conversation has a draft with text, a subject, and a photo, and a SIM was selected manually.
- Prepare different text and a different photo.

#### Steps

1. Share the new text and photo through `Share > Messaging`.
2. Dismiss the recipient picker without choosing a conversation.
3. Open Messaging and the conversation with the saved draft. Verify that the original text, subject, photo, and selected SIM are unchanged.
4. Share the new text and photo again through `Share > Messaging`.
5. Choose the conversation with the saved draft. Verify that it shows the shared text and photo. Check the subject and selected SIM.
6. Leave the conversation without sending, then reopen it.
7. Check which text, subject, photo, and SIM remain.
8. Verify that the conversation history is unchanged and the recipient has not received a new message.

#### Expected Result

- Exiting before picking the conversation leaves the original draft and selected SIM unchanged.
- Choosing the conversation displays the shared content.
- Nothing is sent automatically, and the conversation history is unchanged.

---

### Choosing between separately shared text and text from a single file

#### Preconditions

- A test source app can share one readable text file with known multiline content and a separate text value. Prepare three values: nonempty, explicitly empty, and containing only spaces and line breaks.
- Share one file per run.

#### Steps

1. Share the file with nonempty separate text and choose a recipient.
2. Compare the compose field with both the separate text and the file. Send the SMS and verify the received text.
3. Repeat with an explicitly empty separate text value. Compare the compose field with the multiline file content. Send once and verify the exact text and number of new messages on the recipient's device.
4. Repeat with separate text containing only spaces and line breaks.
5. Compare the draft with the file, send the message, and verify the received text.

#### Expected Result

- With nonempty separate text, only that text is imported. If the separate text is empty or whitespace-only, the file's contents are imported with line breaks intact.
- The recipient receives the expected text once in each run.

---

### Sharing separate text and two readable text files together

#### Preconditions

- A test source app can share short separate text and two readable text files with distinct content in a known order, all in the same operation. Use a recipient whose conversation has no important draft.

#### Steps

1. Share the separate text and both files together. Choose the recipient and compare the entire compose field with the source, including line breaks.
2. Send the message and verify the received text.

#### Expected Result

- The separate text appears first, followed by the contents of both files in source order. Line breaks separate all three parts.
- The recipient receives one message containing the same combined text.

---

### Sharing a photo with a preselected recipient through Android Share

#### Preconditions

- A test source app can share a recipient number and text with Messaging, and can optionally include a readable photo in the same request. Verify the data sent in both variants. A normal SMS link or a share that omits the number does not meet these conditions.
- In a separate test profile, Messaging is set up and there is no saved draft for the number.

#### Steps

1. Share only the number and text with Messaging.
2. Verify that the conversation for that number opens immediately and its draft contains the shared text. Exit without sending. Before the second variant, reopen the conversation, delete only the new test draft, and return to the source app.
3. Share the same number and text together with the photo.
4. Verify that the recipient picker opens.
5. Choose the same number.
6. Verify that the draft contains the shared text and photo.
7. Exit without sending and check that neither variant added an outgoing message.

#### Expected Result

- Sharing a recipient and text without an attachment opens the conversation with that text immediately.
- Including a photo opens the recipient picker rather than opening a text-only draft. Choosing the recipient opens a draft with both the photo and text.
- Neither variant sends a message automatically.

---

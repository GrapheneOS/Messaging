# Android Share

## Sharing text from an MMS using Share

### Preconditions

- An MMS with a subject, text and photos has been received.
- An app that accepts text through `Share` is installed, such as a compatible text editor.

### Steps

1. Select the MMS and tap `Share`.
2. Select the app and check the received content.
3. Return to Messaging and open the original MMS.

### Expected Result

- Only the message text is shared to the other app, without the subject or photos.
- The original MMS is preserved in full and selection is cleared.

---

## Sharing an attachment from an MMS without text

### Preconditions

- An MMS without text containing several different photos has been received.
- An app that accepts photos through `Share` is installed.

### Steps

1. Select the entire MMS and tap `Share`.
2. Select the app and check the shared photo.
3. Return to Messaging.

### Expected Result

- One photo is shared: the first available attachment.
- The other photos are not shared; the original MMS still contains all photos.

---

## Sharing text to Messaging

### Preconditions

- An app that can share text and an available recipient exist.

### Steps

1. In the source app, select multiline text and tap `Share > Messaging`.
2. Select a recipient.
3. Check the text before sending.
4. Send the message and check it on the recipient's device.

### Expected Result

- Nothing is delivered before sending is confirmed.
- The recipient receives the original text, including the line break.

---

## Sharing text with a subject

### Preconditions

- An app that supports sharing text and a subject together is installed.
- MMS sending is available.

### Steps

1. Share text with a subject using `Share > Messaging`.
2. Select a recipient.
3. Check the text and subject in the composer.
4. Send the MMS.

### Expected Result

- The shared subject and text appear in the composer and the received MMS.
- The message is not delivered before sending.

---

## Sharing photos together with an unsupported file

### Preconditions

- Several photos and a PDF are available in Files.
- MMS sending is available.
- The system Share menu allows Messaging to be selected for this set of files.

### Steps

1. Select the photos and PDF in Files.
2. Tap `Share > Messaging`.
3. Check the warning and select a recipient.
4. Check the draft and send the MMS.

### Expected Result

- The supported photos are added; the PDF is not added as an attachment.
- The recipient receives the photos without the PDF.

---

## Sharing several text files

### Preconditions

- Several text files with distinguishable content are available in Files.
- Messaging is available in the Share menu.

### Steps

1. Select the text files and share them using `Share > Messaging`.
2. Select a recipient and check the text.
3. Close the draft without sending.

### Expected Result

- The contents of the files are added to the input field, separated by line breaks.
- Nothing is sent without confirmation.

---

## Sharing text from a file

### Preconditions

- A text file with several lines is available in Files.
- Messaging is available in the Share menu.

### Steps

1. Select the file and tap `Share > Messaging`.
2. Select a recipient.
3. Check the text and send the message.

### Expected Result

- The composer displays the file contents, including line breaks.
- The recipient receives the original text.

---

## Sharing an unsupported file

### Preconditions

- A PDF is available in Files.
- Messaging is available in the Share menu for this file.

### Steps

1. Share the PDF to Messaging.
2. Check the app's response.

### Expected Result

- The warning `Couldn't share content` is displayed.
- No outgoing message is created.

---

## Canceling Share after selecting a recipient

### Preconditions

- SMS and MMS recipients are available.
- An app that can share text or a photo is available.

### Steps

1. Share text to Messaging.
2. Select a recipient.
3. Go back and close the screen before sending.
4. Check the conversation and the recipient's device.
5. Repeat with a photo.

### Expected Result

- Neither the text nor the photo is sent when canceled.
- The source app remains accessible.

---

## Opening Messaging through Share when it is not the default SMS app

### Preconditions

- Messaging was previously set up, but another app is set as the default SMS app.
- An app that can share text is available.

### Steps

1. Select text in another app and tap `Share > Messaging`.
2. Decline the request to set Messaging as the default SMS app.
3. Return to the source app.
4. Check the selected SMS app in `Settings > Apps > Default apps > SMS app`.

### Expected Result

- The default SMS app remains unchanged.
- The shared text is not sent as an SMS.
- The source app remains accessible.

---

## Editing text and removing the subject on the Review screen

### Preconditions

- An app that supports sharing text with a subject and several available recipients exist.

### Steps

1. Share text with a subject to Messaging.
2. Select several recipients and open `Review`.
3. Edit the text and remove the subject.
4. Send the message.

### Expected Result

- Each selected recipient receives the edited text without the previous subject.
- The original content is not sent instead of the edited version.

---

## Sharing new content to a conversation with a draft

### Preconditions

- The conversation contains a saved draft with text, subject, and photo.
- A different photo and text are available to share from another app.

### Steps

1. Share the new photo and text using `Share > Messaging`.
2. Tap the conversation row with a draft.
3. Check the input field, return to the list and reopen the conversation.
4. Send the MMS.

### Expected Result

- The composer displays the shared text and photo instead of the previous draft.
- The old subject and photo are not added.
- The recipient receives only the new content.

---

## Sharing a text file containing only whitespace

### Preconditions

- A text file containing spaces and line breaks is available in Files.
- Messaging is available in the Share menu.

### Steps

1. Share the file to Messaging.
2. Check whether sending is available.
3. Repeat with a normal text file.

### Expected Result

- A whitespace-only file does not create a sendable message.
- A normal text file can be shared.

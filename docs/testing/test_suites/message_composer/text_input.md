# Text Input

## Changing message type when removing a subject and photo

### Preconditions

- An individual conversation with a phone number is open; short text does not require MMS.

### Steps

1. Enter short text and add a subject.
2. Attach a photo.
3. Remove the subject and check the message type.
4. Remove the photo and check the message type.
5. Add the subject again.

### Expected Result

- With a photo present, removing the subject leaves the type as MMS.
- After removing the photo, the type is SMS.
- Adding the subject again changes the type to MMS.

---

## Preserving text after removing one attachment

### Preconditions

- An individual conversation is open. Two different photos are available.

### Steps

1. Enter message text and add both photos.
2. Remove the first photo.
3. Return to the conversation list.
4. Open the conversation again.

### Expected Result

- The text and second photo are preserved.
- The first photo is absent from the draft.
- The message type remains MMS.

---

## Editing text containing Cyrillic, emoji and a line break

### Preconditions

- A conversation with an empty composer is open.

### Steps

1. Enter `Start Ж🙂`, add a line break and enter `End`.
2. Insert a space and QA after the word Start.
3. Select End and replace it with Finish.
4. Return to the conversation list and reopen the conversation.

### Expected Result

- The first line contains `Start QA Ж🙂`, and the second contains `Finish`.
- Cyrillic characters, emoji and the line break are preserved unchanged.

---

## Replacing part of the text with an emoji

### Preconditions

- A conversation contains a read message. The composer is empty and SMS sending is available.

### Steps

1. Enter `Alpha beta Gamma`.
2. Select only the word beta.
3. Paste the 🙂 emoji from the clipboard.
4. Close the keyboard, return to the list and reopen the conversation.
5. Send the SMS and check the received text.

### Expected Result

- After replacement and reopening, the composer displays `Alpha 🙂 Gamma` with two single spaces.
- The recipient receives this text unchanged.
- The original history is preserved.

---

## Preserving a subject after deleting text and restarting the app

### Preconditions

- There is an individual conversation with an empty composer.

### Steps

1. Enter message text and a subject.
2. Delete only the message text.
3. Return to the list, close Messaging and launch it again.
4. Open the conversation and check the subject and send button.
5. Clear the subject and close the field.

### Expected Result

- After restarting, the message body is empty and the subject is preserved.
- Sending an MMS containing only a subject is available.
- After removing the subject, sending is unavailable with empty text and no attachments.

---

## Preserving MMS type in a group after removing the subject and photo

### Preconditions

- One SIM is active and group MMS is available.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected and the number is set in `Your phone number`.
- Two group MMS recipients are available.

### Steps

1. Create a group with two recipients.
2. Enter short text and add a subject and photo.
3. Remove the photo and subject.
4. Send the remaining text.
5. Check the received messages on both devices.

### Expected Result

- After removing the subject and photo, the type remains MMS because of group mode.
- Both recipients receive a group MMS with text and no subject or attachments.

---

## Returning to the composer after viewing draft photos

### Preconditions

- A conversation has a saved draft with text and two different photos.

### Steps

1. Open the first photo from the composer.
2. Go back and open the second photo.
3. Return to the composer and remove the first photo.
4. Close and reopen the conversation.

### Expected Result

- The selected photo opens in the viewer.
- The draft text remains unchanged.
- After removal and reopening, the text and second photo remain.

---

## Cutting and pasting a message containing an empty line

### Preconditions

- A conversation with an empty composer is open and SMS sending is available.

### Test Data

- First line: `first`. Second line: empty. Third line: `third 🙂`.

### Steps

1. Enter the three lines from Test Data.
2. Select all text and tap `Cut`.
3. Check the send button.
4. Paste the text from the clipboard.
5. Send an SMS and check receipt.

### Expected Result

- After cutting, the composer is empty and sending is unavailable.
- After pasting, all three lines are restored, including the empty line and emoji.
- The recipient receives the exact text.

---

## Preserving separate captions for two photos

### Preconditions

- An individual conversation is open and two different photos can be added.

### Steps

1. Add two photos and enter the message body.
2. Open the selected attachment preview.
3. Enter different captions in `Write a caption` for each photo.
4. Switch between the photos.
5. Close and reopen the preview.

### Expected Result

- Each photo retains only its own caption.
- Captions remain unchanged when switching and reopening.
- The message body is preserved separately.

---

## Order of photo captions and message body in a sent MMS

### Preconditions

- MMS sending and receiving are available.
- Two different photos that can be sent in one MMS are prepared.

### Steps

1. Add both photos to the message.
2. In the attachment preview, enter different captions for each photo.
3. Enter a message body that differs from the captions.
4. Send the MMS and check it on another device.

### Expected Result

- The recipient receives both photos.
- The MMS text contains the first photo's caption, then the second photo's caption and the message body. All three parts are separated by line breaks.

---

## Removing a photo with a caption before sending an MMS

### Preconditions

- A draft contains two different photos with different captions and a message body. The recipient supports MMS.

### Steps

1. Open the attachment preview and remove the first photo.
2. Return to the composer and reopen the attachment preview.
3. Send the MMS and check the received content.

### Expected Result

- The second photo retains its caption.
- The recipient receives the second photo, its caption and the message body.
- The first photo and its caption are absent.

---

## Removing a caption without removing the photo

### Preconditions

- A draft contains one photo with a caption and a message body. MMS sending is available.

### Steps

1. Open the attachment preview.
2. Clear `Write a caption`.
3. Return to the composer and reopen the preview.
4. Send the MMS and verify receipt.

### Expected Result

- The photo is preserved and its caption field is empty.
- The recipient receives the photo and message body without the removed caption.

---

## Sending a photo with a caption and no message body

### Preconditions

- A conversation with an MMS recipient is open. One photo is available.

### Steps

1. Add the photo.
2. Enter a caption in the attachment preview.
3. Leave the message body empty and send.
4. Check the received message.

### Expected Result

- An MMS containing the photo and caption text is received.
- No separate SMS is created.

---

## Changing recipients after editing a forwarded message

### Preconditions

- There is a conversation with an SMS to forward and several conversations with possible recipients.

### Steps

1. Select the original SMS and tap `Forward`.
2. Select several recipients and open `Review`.
3. Edit the forwarded message text.
4. Return to the recipient list and deselect everyone.
5. Select one previously selected recipient and reopen `Review`.
6. Send the message and check the devices of the selected and excluded recipients.

### Expected Result

- With no selected recipients, Review closes and sending is unavailable.
- After selecting a recipient again, the edited text is preserved.
- Only the selected recipient receives one copy of the edited message.
- The original SMS remains unchanged.

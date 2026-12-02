# Mms Limits

## MMS attachment count limit

### Preconditions

- A conversation containing a text draft is open.
- At least 11 different small photos are available.
- With the standard Messaging limit, up to 10 attachments can be added to one message.

### Steps

1. Add 10 photos.
2. Try to add one more photo.
3. Tap `OK` in the `Attachment limit reached` warning.
4. Check the draft text and photos.
5. Remove any attached photo and add a different one.

### Expected Result

- The first 10 photos are added without a warning.
- A warning appears when trying to add the 11th photo. The extra photo is not added.
- The text and previously added photos are preserved. The message is not sent.
- After removing one photo, another can be added. The draft contains 10 photos again.

---

## Adding the same photo twice

### Preconditions

- MMS sending and receiving are available.
- A conversation with an empty message field is open.
- Two different photos are available in the same folder.

### Steps

1. Attach a photo to the message.
2. Use the same attachment picker to select the same photo from the same folder again.
3. Add a different photo.
4. Check the attachments in the draft.
5. Send the message and open it on the recipient's device.

### Expected Result

- The photo selected twice is not added a second time.
- The other photo is added separately.
- The draft displays two different photos.
- The recipient receives one MMS containing both photos.

---

## Attempting to send multiple videos in one MMS

### Preconditions

- MMS sending and receiving are available.
- Two different short videos are available whose combined size does not exceed the MMS size limit.

### Steps

1. Open a conversation, enter text, and attach both videos.
2. Tap the send button.
3. Dismiss the warning by tapping `OK`.
4. Remove one video and send the message.
5. Open the received MMS on the other device.

### Expected Result

- When attempting to send two videos, a warning explains that only one video can be sent per message.
- The message is not sent. The text and both videos remain in the draft.
- After removing one video, the MMS is sent. The recipient sees the text and can play the remaining video.

---

## Reducing the MMS size after a warning

### Preconditions

- MMS sending and receiving are available.
- Two audio files are available: each can be sent separately, but together they trigger the MMS size warning. Prepare them by trying files of different sizes on a test recipient's device.

### Steps

1. Open a conversation, enter text, and attach both audio files.
2. Tap the send button.
3. Tap `OK` in the `Attachment limit reached` warning.
4. Check the draft.
5. Remove one audio file and edit the text.
6. Send the message and open it on the recipient's device.

### Expected Result

- A warning indicates that the MMS size limit has been exceeded.
- After dismissing the warning, the message is not sent; the text and both files remain in the draft.
- After reducing its size, the MMS is sent without a warning.
- The recipient receives one message with the edited text and remaining audio file.

---

## Sending an oversized MMS using Send anyway

### Preconditions

- A SIM card is active on the device, and MMS sending is available.
- An audio file is available that triggers a size warning with a `Send anyway` button when sending is attempted.

### Steps

1. Open a conversation, enter text, and attach the audio file.
2. Tap the send button.
3. Tap `Send anyway` in the warning.
4. Check the sending status.
5. If the message is delivered, open it on the recipient's device.

### Expected Result

- After confirmation, the app starts sending the message with the text and audio file.
- Successful sending is indicated by the corresponding status. If the carrier rejects the message, a sending error is displayed.
- If the MMS is delivered, the recipient sees the original text and audio file.

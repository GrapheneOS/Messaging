# Sending

## Sending an MMS with a subject, text, and photo

### Preconditions

- A SIM card is active on the device, and MMS sending and receiving are available.
- An individual conversation is open, and a photo is available to send.

### Steps

1. Select `Show subject field` in the conversation menu and enter a subject.
2. Enter message text and attach a photo.
3. Send the MMS.
4. Open the message on the recipient's device.

### Expected Result

- The recipient receives one MMS with the entered subject, text, and photo.
- The subject and text are displayed separately, and the photo opens.

---

## Sending an MMS with only a subject

### Preconditions

- MMS sending and receiving are available.
- A conversation with an empty message field is open.

### Steps

1. Select `Show subject field` and enter a subject.
2. Do not enter any message text or add attachments.
3. Tap the send button.
4. Check the message on the recipient's device.

### Expected Result

- The message can be sent without message text or attachments.
- The recipient receives an MMS with the entered subject.

---

## Retrying MMS sending after an error

### Preconditions

- A SIM card is active on the device, and MMS sending and receiving are available.
- A conversation is open.
- An MMS sending attempt fails without mobile service; manual retry is available after connectivity returns.

### Steps

1. Enter message text and attach a photo.
2. Enable airplane mode and turn off Wi-Fi.
3. Tap the send button and wait for an error.
4. Disable airplane mode and wait for mobile service to return.
5. Retry sending the unsent message.
6. Check the received MMS on the other device.

### Expected Result

- The first attempt displays a sending error, and the message is not delivered.
- After retrying, the recipient receives one MMS with the text and photo.

---

## Sending a standard SMS after an MMS

### Preconditions

- SMS and MMS sending are available.
- An individual conversation with an empty message field and no subject is open.

### Steps

1. Attach a photo and send an MMS without message text or a subject.
2. Check the sent message and the message field.
3. Enter a short text and send a new message.
4. Check both messages on the recipient's device.

### Expected Result

- The first message contains the photo without user-entered text or a subject.
- After sending, the message field and attachments are cleared.
- The next message is sent as a standard SMS without the photo from the previous message.

---

## Viewing a previously downloaded MMS offline

### Preconditions

- The conversation contains a fully downloaded MMS with text and a photo.

### Steps

1. Open the photo and return to the conversation list.
2. Enable airplane mode and turn off Wi-Fi.
3. Close and relaunch Messaging.
4. Open the conversation and the photo.

### Expected Result

- The text and photo are accessible without mobile or Wi-Fi connectivity.
- The MMS does not need to be downloaded again. No new message appears.

---

## Sending an MMS with a subject, text, photo, and audio recording

### Preconditions

- MMS sending and receiving are available.
- Messaging has the Camera and Microphone permissions.
- The photo and audio recording are small enough to be sent in one MMS.

### Steps

1. Open a conversation and enter message text.
2. Add a message subject.
3. Open the built-in camera, take a photo, and attach it to the message.
4. Record audio and stop recording.
5. Check the text, subject, and attachments in the draft.
6. Send the message and open it on the other device.
7. Open the photo and play the audio recording.

### Expected Result

- The recipient receives one MMS with the entered subject, text, photo, and audio recording.
- The photo opens, the audio plays, and there are no extra attachments.

---

## MMS with a subject after removing the photo

### Preconditions

- An individual conversation is open.
- MMS sending is available.

### Steps

1. Enter a short message.
2. Add a subject and photo.
3. Remove the photo, leaving the subject and text.
4. Check the message type and send it.
5. Open the message on the recipient's device.

### Expected Result

- After removing the photo, the message type remains MMS.
- The recipient sees the subject and text, with no photo in the message.

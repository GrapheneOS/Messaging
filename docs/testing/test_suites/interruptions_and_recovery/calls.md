# Calls

## Receiving SMS during a call with a saved MMS draft

### Preconditions

- The carrier supports receiving SMS during a call.
- The conversation contains a saved draft with text and a photo.

### Steps

1. Answer an incoming call from another contact.
2. During the call, receive an SMS in the conversation containing the draft.
3. End the call and open that conversation.

### Expected Result

- The received SMS appears in the history.
- The draft containing text and a photo is preserved.
- The MMS is not sent automatically.

---

## Incoming call while editing an SMS

### Preconditions

- A conversation is open.
- The device can receive calls.

### Steps

1. Enter message text.
2. Answer an incoming call.
3. End the call and return to Messaging.

### Expected Result

- The entered text is preserved.
- The message is not sent automatically.

---

## Preserving an audio attachment after a phone call

### Preconditions

- A conversation containing a photo in the draft is open.
- The Microphone permission has been granted.

### Steps

1. Record audio, stop recording, and check playback.
2. Answer and end a phone call.
3. Return to the draft and play the audio.
4. Send the MMS.

### Expected Result

- The photo and audio are preserved after the call.
- The recipient receives both attachments; the message is not sent to other contacts.

---

## Incoming call during manual MMS download

### Preconditions

- Receiving MMS and phone calls are available.
- An undownloaded MMS with a photo is available.
- A second phone is available for calling. Choose an MMS that does not download instantly.

### Steps

1. Tap `Download` and immediately call the test device from the other phone.
2. Answer the call before the MMS finishes downloading.
3. End the call and check the message.
4. If an error occurs, tap `Download` again. Open the photo.

### Expected Result

- After downloading, the photo opens in the original message.
- No duplicate MMS messages appear.

# Images And Video

## Returning to SMS after removing the last photo

### Preconditions

- An individual conversation is open.
- SMS and MMS sending are available; no subject is set.

### Steps

1. Enter short text and add a photo.
2. Check the message type.
3. Open the photo and return to the draft.
4. Remove the photo, check the type and send the message.
5. Check the message on the recipient's device.

### Expected Result

- With the photo present, the message type is MMS.
- After removing the last photo, the type changes to SMS.
- The recipient receives only text without an attachment.

---

## Finishing audio recording when the app is minimized

### Preconditions

- The Microphone permission has been granted.
- A conversation containing a text draft is open.

### Steps

1. Start recording audio and swipe up to lock recording without holding the button.
2. Continue speaking for a few seconds.
3. Go to the device home screen without tapping the stop recording button.
4. Check that the system microphone indicator disappears.
5. Return to Messaging, open the conversation and play the added audio.

### Expected Result

- Recording finishes when the app is minimized.
- After recording finishes, the microphone indicator disappears.
- The draft retains its previous text and the recorded audio, which can be played.

---

## Viewing photos, video and audio from one MMS

### Preconditions

- An MMS sender can send photos, video and audio in a single message.
- The attachment sizes are within the allowed limit.

### Steps

1. Receive and download the MMS.
2. Open one photo and swipe through the others.
3. Return to the conversation and open the video.
4. Play the audio.

### Expected Result

- Photos open in Photo Viewer and can be swiped through.
- The video opens separately and audio plays as audio.
- All attachments remain in one message.

---

## Details of the same photo received in different MMS messages

### Preconditions

- One conversation contains two MMS messages with the same photo, received at different times.
- The receipt time of each MMS is known.

### Steps

1. Open the photo from the later MMS and `Image details`; check the time.
2. Close the viewer and open the photo from the earlier MMS.
3. Open the details again and compare the time.

### Expected Result

- In each case, `Received` displays the receipt time of the selected message.
- Identical photo content does not cause the other message's time to appear.

# Audio Recording

## Canceling an audio recording and recording again

### Preconditions

- The Microphone permission has been granted.
- The conversation contains a text draft.

### Steps

1. Start recording audio, say a few words and cancel the recording.
2. Check the draft.
3. Start a new recording, say something different and finish recording.
4. Play the added audio.

### Expected Result

- After canceling the first recording, no audio attachment appears.
- After completing the second recording, one audio attachment with the recorded speech is added.
- The previous draft text is preserved.

---

## Several audio recordings in one draft

### Preconditions

- The Microphone permission has been granted.
- A conversation is open and there is room for several attachments.

### Steps

1. Record audio, say a few words and finish recording.
2. Record another audio clip with different speech.
3. Play both recordings.
4. Remove one recording.
5. Return to the conversation list and reopen the draft.
6. Play the remaining recording.

### Expected Result

- Each recording plays its own speech.
- Only the selected recording is removed.
- The remaining recording is preserved and plays after reopening.

---

## Recording audio after granting Microphone permission

### Preconditions

- Initial setup is complete.
- The Microphone permission has not been granted.
- A conversation is open.

### Steps

1. Try to start an audio recording and deny the permission request.
2. Open `Settings > Apps > Messaging > Permissions > Microphone` and grant the permission.
3. Return to Messaging, open the conversation and record audio.
4. Play the recording.

### Expected Result

- After denial, audio recording is unavailable and no attachment is added.
- After granting the permission, audio can be recorded and played.

---

## Continuing audio recording without holding the microphone button

### Preconditions

- The Microphone permission has been granted.
- A conversation is open.

### Steps

1. Press and hold the microphone button to start recording.
2. Without releasing your finger, swipe up towards the lock icon.
3. Release your finger and continue speaking for a few seconds.
4. Stop recording and play the audio attachment.

### Expected Result

- After swiping up, recording continues without holding the microphone button.
- After stopping, one audio attachment appears in the composer containing speech from before and after releasing the button.
- Audio is not sent automatically.

---

## Discarding an audio recording that is too short

### Preconditions

- The Microphone permission has been granted.
- A conversation containing a text draft is open.

### Steps

1. Tap and immediately release the microphone button to make the recording as short as possible.
2. Check the draft.
3. Start recording again, hold the button for about one second and release it.
4. Play the added audio.

### Expected Result

- A recording shorter than 300 ms is not added.
- A recording of about one second is added and plays.
- The draft text is preserved.

---

## Opening another conversation after finishing an audio recording

### Preconditions

- The Microphone permission has been granted.
- Two conversations exist, one with a saved text draft.

### Steps

1. Record audio in the conversation without a draft and finish recording.
2. Immediately return to the list and open the conversation with the text draft.
3. Check the text and attachments.
4. Return to the conversation where the audio was recorded and play it.

### Expected Result

- Audio appears only in the conversation where it was recorded and can be played.
- The other conversation's text draft is unchanged and no audio is added to it.

# Audio Recording

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Canceling the first audio recording and adding a second recording

### Preconditions

- Messaging has microphone permission. A conversation contains a saved text draft without audio recordings. MMS limits allow one recording. Prepare two different phrases for the two recordings.

### Steps

1. Tap the attachment button (plus icon) and select `Record audio`. Wait for the timer to start, speak a phrase, and tap `Cancel`.
2. Verify that the original text remains and no audio is added.
3. Tap the attachment button (plus icon), select `Record audio` again, speak a different phrase for several seconds, and tap `Stop recording and attach audio`.
4. Wait for the attachment to be ready.
5. Play the recording and verify that the second phrase can be heard.

### Expected Result

- Canceling the first recording adds no audio. After the second attempt, the draft contains exactly one recording with the second phrase.
- The original draft text is preserved.

---

## Multiple audio recordings in one draft

### Preconditions

- Messaging has microphone permission.
- A conversation without audio attachments is open. The MMS attachment count and size limits allow two recordings. Record the initial attachments and prepare three different phrases.

### Steps

1. Tap the attachment button (plus icon), select `Record audio`, speak the first phrase for several seconds, stop recording, and wait for the attachment to be ready.
2. Tap the attachment button (plus icon), select `Record audio` again, speak the second phrase, stop recording, and wait for both recordings to be ready.
3. Play both recordings and verify that each contains the corresponding phrase.
4. Remove the first recording. Verify that only the second remains. Use the attachment button (plus icon) and `Record audio` to record the third phrase. Stop recording, wait for it to be ready, and play both remaining recordings.
5. Return to the conversation list and reopen the draft.
6. Play both remaining recordings. Verify that the second and third phrases can be heard.

### Expected Result

- Each recording contains its corresponding phrase.
- Only the selected recording is removed.
- After reopening the draft, the second and third recordings are available and playable. The first recording does not reappear.

---

## Continuing audio recording without holding the microphone button

### Preconditions

- Messaging has microphone permission.
- A conversation with an empty draft is open: no text, subject, or attachments.

### Steps

1. Press and hold the microphone button. Wait for the timer to start and begin speaking without releasing the button.
2. Without lifting your finger, swipe upward toward the lock icon until hands-free recording is enabled.
3. Lift your finger and continue speaking for several seconds.
4. Tap `Stop recording and attach audio`, wait for the audio attachment to be ready, and play it.

### Expected Result

- Swiping upward allows recording to continue without holding the microphone button.
- Stopping adds one audio recording containing speech from before and after the button was released.
- The audio is not sent automatically.

---

## Tapping and long-pressing the microphone button

### Preconditions

- Messaging has microphone permission.
- A conversation with an empty draft is open: no text, subject, or attachments.

### Steps

1. Briefly tap the microphone button. Immediately verify that a hint to hold the button appears.
2. Verify that no audio attachment is added.
3. Press and hold the microphone button, wait for the timer to start, speak for at least one second, and release the button.
4. Wait for the audio attachment to be ready and play it.

### Expected Result

- A brief tap does not add an audio attachment. The hint `Tap & hold to record audio` appears.
- The completed recording is added and can be played.
- No message is sent automatically.

---

## Preserving a recording in the correct draft after switching conversations and restarting

### Preconditions

- Messaging has microphone permission. Prepare conversation A with an empty draft and conversation B with saved text and no attachments. Speak a phrase for several seconds when recording. Do not send a message.

### Steps

1. In conversation A, tap the attachment button (plus icon), select `Record audio`, speak the phrase, and tap the stop recording button.
2. Immediately return to the conversation list and open B.
3. Verify that the text in B is unchanged and no audio has appeared there.
4. Reopen A, wait for the recording to be ready, record the duration shown on the attachment card, and listen to the phrase.
5. Return to the conversation list. In Android, open `Settings > Apps > Messaging` and tap `Force stop` without clearing data. Launch Messaging and open A. Before playing the recording, compare the displayed duration with the recorded value, then listen to the phrase. Open B and verify that its draft is unchanged.

### Expected Result

- Audio exists only in A and contains the phrase. The several-second recording has a nonzero duration on its attachment card. After restarting, the card displays the same duration as before the force stop, rather than the recording timer value.
- The text draft in B is unchanged and no audio is added there. No messages are sent.

---

## Canceling audio recording by swiping left, before and after locking

### Preconditions

- Messaging has microphone permission. A separate conversation with an empty draft is open and audio can be attached. Do not send or receive other messages during the test. Record the last message in the history.

### Steps

1. Press and hold the microphone button, wait for the timer, and speak for at least two seconds. Without lifting your finger, swipe left until the delete icon appears, avoiding an upward movement toward the lock. Release your finger. Verify that no audio is in the draft and the conversation history is unchanged.
2. Start a new recording by holding the microphone button. Swipe upward toward the lock icon and release your finger. Verify that the timer continues. Press the stop recording button and, without lifting your finger, swipe left until the delete icon appears. Release your finger. Verify that no audio is added and the history is unchanged.
3. Start another recording, speak a different phrase for several seconds, and release the microphone button without swiping. Wait for one audio attachment to be ready and play it. Remove only that attachment without sending the message.

### Expected Result

- Swiping left cancels recording both before and after locking it. In the second variant, releasing the stop button does not save the recording.
- Neither canceled recording is added or sent. After each cancellation, the recording panel closes and a new recording can be started.
- The subsequent recording is added as one playable attachment containing only the new phrase. No message is sent.

---

## Finishing audio recording when returning to the home screen

### Preconditions

- Messaging has microphone permission. A conversation contains a text draft without audio. One audio recording can be added.

### Steps

1. Tap the attachment button (plus icon), select `Record audio`, and wait for the timer to start.
2. Speak for several seconds.
3. Return to the Android home screen without stopping the recording manually.
4. Wait for recording to finish. Use the Android microphone indicator to verify that Messaging is no longer using the microphone. Confirm the active app in the system indicator. An entry in access history does not mean the microphone is currently in use.
5. Return to Messaging. If necessary, open the same conversation, wait for the audio to be ready, and play it. Verify that the original text is preserved.

### Expected Result

- Recording finishes after returning to the home screen. Android no longer indicates active microphone use by Messaging. An access history entry or microphone use by another app is not continued recording by Messaging.
- The draft retains the original text and a playable recording.

---

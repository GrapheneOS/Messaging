# Calls

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving an SMS during a call with a saved MMS draft

### Preconditions

- The carrier supports SMS reception during calls. A conversation contains a saved draft with text and a photo. Reopen it to verify both are saved. Devices are available to send the SMS and place the incoming call.

### Steps

1. Answer an incoming call from another contact.
2. While on the call, receive an SMS in the conversation with the saved draft.
3. End the call, return to Messaging, and open the conversation with the draft.
4. Verify that the new SMS appears in the history and the original text and photo remain in the draft.

### Expected Result

- The received SMS appears in the history.
- The draft text and photo are preserved.
- The MMS is not sent automatically.

---

## Answering an incoming call while editing an SMS

### Preconditions

- A one-to-one conversation with the SMS recipient is open and the composer is empty. The test device can send SMS and receive calls. A second phone is available to place the incoming call, and the recipient's device is available.

### Steps

1. Enter the message text.
2. Answer the incoming call.
3. End the call and return to Messaging. Verify that the recipient and text are unchanged and no new SMS appears on the recipient's device. Send the preserved text once and compare it with the received message.

### Expected Result

- The entered text is preserved.
- No SMS is sent automatically. The recipient receives it exactly once after it is sent.

---

## Preserving an audio attachment after a phone call

### Preconditions

- A conversation with a photo in the draft is open. The recipient's device is available to verify MMS reception. Messaging can use the microphone, and a second phone is available to place the incoming call. Record the original photo and prepare a test phrase to record.

### Steps

1. Tap the attachment button (plus icon) and select `Record audio`.
2. Record audio and tap `Stop recording and attach audio`.
3. Wait for the recording to be ready and play it before the call.
4. If the recording does not finish preparing or cannot be played, record the error and do not proceed with checks that require a ready recording.
5. Answer the incoming call and end it.
6. Return to the draft. Verify that the original photo remains and play the recording to check the test phrase.
7. Send the MMS once. Open the photo and play the audio on the recipient's device.

### Expected Result

- The photo and recording survive the call.
- The recipient receives both attachments. The message is not sent to other contacts.

---

## Answering an incoming call during a manual MMS download

### Preconditions

- The test device can receive MMS and calls. An incoming photo MMS has not been downloaded yet. A second phone is available to call the test device. Use an MMS that takes long enough to download to answer the call while it is still loading.

### Steps

1. Tap `Tap to download` and immediately call the test device from the second phone.
2. Answer the call before the MMS finishes downloading.
3. End the call, return to Messaging and open the original conversation. Record the MMS download status.
4. Within the agreed download window, distinguish pending, automatic retry and final failure. If `Tap to download` becomes available again and the MMS has not expired, tap it. Open the photo after a successful download.

### Expected Result

- After a successful download, the photo opens in the original message.
- No duplicate MMS appears.

---

## Extra Coverage

### Recovering after a call or screen lock during audio recording

#### Preconditions

- The test conversation has a saved draft with text and a photo, and room for at least two more attachments. Messaging has the `Microphone` permission. A second phone is available. Run the incoming-call and screen-lock variants separately.

#### Steps

1. Start a recording long enough to play back. While recording, answer an incoming call or lock the screen. Record whether the conversation stopped being active and whether the recording ended. For the screen-lock variant, record Messaging's microphone indicator before locking and after unlocking. Do not infer locked-screen microphone use from the existence of a saved recording alone.
2. End the call or unlock the screen. Return to the same conversation and check the original draft and any recording shown as ready. Play the recording if one appears. Record any error that prevented the recording from finishing. If no attachment appears, distinguish a recording that never started or was too short from a sufficiently long recording that failed to finish.
3. Start and stop a new recording, then play it. Verify that no message has been sent without tapping the send button.

#### Expected Result

- The original text and photo are preserved. If the conversation screen becomes inactive while a sufficiently long recording is active and the recording finishes successfully, one playable audio attachment appears. An incomplete or damaged recording is not shown as ready.
- After returning, a new recording can be made. Record any app error when starting or continuing a recording separately.

---

### Answering a call while an MMS is still sending

#### Preconditions

- An MMS recipient and a second phone to place the call are available. Prepare a supported MMS with text and a photo. Record the draft and history before sending. Sending on the test network must take long enough to answer the call before it finishes.

#### Steps

1. Send the MMS and verify that it is still sending. Answer the incoming call from the other device.
2. End the call and return to the original conversation.
3. Record the MMS status. Compare the composer and history with the original data.
4. On the recipient's device, check whether this MMS arrived and how many copies arrived. Wait for pending sending or an automatic retry to end. Retry manually only if non-delivery is confirmed and the retry action is available.

#### Expected Result

- The status in Messaging matches the actual send result. If delivery is confirmed, the history contains one entry with the original text and photo. Ending the call does not itself start a new send.

---

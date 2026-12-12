# Application Lifecycle

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving drafts after closing Messaging from Recents

### Preconditions

- Conversation A has a saved draft with text and a photo. Return to the list and reopen A to verify it is saved. Record the text, photo and recipient. Record the contents of a separate saved draft in conversation B, then reopen A.

### Steps

1. Leave the saved draft open in conversation A.
2. Open Android Recents and swipe away the Messaging card.
3. Launch Messaging, open conversation A, and verify that its text, photo and recipient are unchanged.
4. Return to the conversation list, open B and verify that its draft is also preserved.
5. Return to the conversation list, open Recents and swipe away the Messaging card again.
6. Launch Messaging and open A and B in turn. Compare both drafts with their original contents.

### Expected Result

- After closing Messaging from Recents in either variant, both original drafts remain in their respective conversations.
- No message is sent automatically.

---

## Putting Messaging in the background immediately after sending an SMS

### Preconditions

- The test device can send SMS. Use a short text SMS in a conversation with no other messages waiting to be sent.

### Steps

1. Send the SMS and immediately go to the Android home screen.
2. Within the agreed delivery window, check whether the SMS arrives on the other device without reopening Messaging on the test device. Record whether it arrives.
3. Return to Messaging.
4. Verify that the SMS status matches the actual send result. Compare the text and number of copies in the original conversation and on the recipient's device.

### Expected Result

- The recipient receives the SMS once.
- The original conversation shows one successfully sent message.

---

## Leaving Messaging in the background during a manual MMS download

### Preconditions

- The test device can receive MMS. Turn off `Auto-retrieve` under `Settings > Advanced`. If multiple SIMs are active, open `Settings` and select the applicable SIM.
- An incoming photo MMS has not been downloaded yet. The original photo is available for comparison.

### Steps

1. Tap `Tap to download` and immediately go to the Android home screen.
2. Leave Messaging in the background for the agreed download window. If a completion notification appears, record it without opening Messaging. Check the MMS content separately.
3. Return to Messaging and open the conversation if it did not reopen automatically.
4. Record the MMS status and verify that the conversation contains one entry for that MMS. If the download succeeds, open the photo and compare it with the original. Otherwise, record whether the download is incomplete or failed.

### Expected Result

- The photo opens after a successful download.
- The conversation contains one MMS entry. A successful download does not need to be repeated just because Messaging moved to the background.

---

## Sending an MMS while Messaging is in the background

### Preconditions

- Prepare text and a photo. The recipient's device is available and can receive MMS. Open a conversation with that recipient and prepare an MMS draft with the text and photo. In the test configuration, sending takes long enough to leave Messaging before it completes.

### Steps

1. Send the MMS and immediately use Android Home while it is still sending.
2. Check the recipient's device within the agreed delivery window without returning to Messaging. Then open the original conversation and compare the text, photo, send status and number of entries. If sending fails or remains pending, record that outcome separately.

### Expected Result

- If sending succeeds, the recipient receives exactly one MMS with the original text and photo. The history contains one successfully sent entry. Returning to the app does not send the MMS again.

---

## Extra Coverage

### Closing Messaging from Recents while an attachment is being prepared

#### Preconditions

- A dedicated test conversation contains a saved text draft. Reopen it to confirm the draft is saved. Prepare a supported, recognizable photo that takes long enough to prepare for Messaging to be closed from Recents while preparation is active.

#### Steps

1. Attach the photo and check that preparation is still in progress. Open Android Recents and swipe away the Messaging card before preparation ends. Record the state immediately before closing the app. Use an attempt where preparation is still in progress when the card is removed.
2. Launch Messaging and reopen the same conversation.
3. Verify that the original text remains in the draft.
4. Record whether the photo appears as a ready attachment. If it is ready, open it and compare it with the original. If it is missing, record that and attach it again. If it appears ready but does not open, record the error, remove that attachment and attach the photo again.
5. Verify that the attachment opens, the original text remains, and no outgoing message was created.

#### Expected Result

- The saved text stays in the draft, and the draft remains editable. A photo shown as ready opens without corruption. An incomplete or failed preparation is not shown as a ready attachment.

---

### Returning to a draft after using Home while a photo is being prepared

#### Preconditions

- Conversations A and B have different saved text drafts. Record both texts. A has no attachments; record any existing attachments in B. Prepare a supported local photo with a recognizable marker. Verify there is enough storage and that photo preparation is observable. Do not send or receive messages during the check. Use a run where preparation is still visible at Home and Android keeps the original task.

#### Steps

1. Select the photo in A. Use Android Home while preparation is still visible and record what was on screen before leaving.
2. Return through the original Messaging card in Android Recents. Do not swipe the card away or use `Force stop`. Keep the original task for this check; do not substitute a fresh launch.
3. Allow preparation to finish within the normal time for this configuration. If a preview is open, close it. Check the text and attachment in A, then open the photo and verify the marker.
4. Return to the list, open B and compare its draft with its original state.
5. Reopen A and verify that its original text and exactly one copy of the selected photo are present.

#### Expected Result

- If the original task remains open and the local photo is available, A retains its draft text. Once the photo is ready, it opens and appears exactly once in the draft. This check does not establish whether preparation completed in the background or after returning to Messaging.
- Text and attachments in B are unchanged. Only A's text and photo appear in A.
- No outgoing messages are created.

---

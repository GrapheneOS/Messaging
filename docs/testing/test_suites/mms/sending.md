# Sending

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending an MMS with a subject, text, and a photo

### Preconditions

- An active SIM can send and receive MMS.
- An individual conversation with an empty composer is open. A small photo and the recipient's device are available.

### Steps

1. Choose `Show subject field` from the conversation menu, enter a subject, and tap `OK`.
2. Enter text, attach the photo, and wait until it is ready within the agreed period. Compare the subject, text, and photo with the originals.
3. Tap `Send Message` once.
4. On the recipient's device, wait for the MMS to download, compare the subject and text, and open the photo.
5. On the sender's device, open the sent MMS and compare the subject, text, and photo.

### Expected Result

- The recipient receives one MMS with the entered subject and text and the selected photo.
- The subject and text appear separately, and the photo opens.

---

## Sending subject-only MMS messages and preserving conversation history

### Preconditions

- The carrier supports subject-only MMS. If support is unknown, verify it separately.
- An individual conversation with known history and no draft text, subject, or attachments is open. Prepare distinct nonempty subjects and record an old message's text. For the pagination variant, use sufficient history to require more messages to load as you scroll.

### Steps

1. Choose `Show subject field`, enter the first subject, and tap `OK`. Do not enter text or add attachments.
2. Verify that `MMS` appears and the send button is available. Tap it once and check the result on the recipient's device.
3. Send a subject-only MMS for each remaining subject, without entering text or adding attachments. Check each message in the sender's history and on the recipient's device.
4. Dismiss Messaging from Android Recents, then reopen it.
5. Open the same conversation, compare the messages with the prepared subjects, and scroll to the recorded old message. In the pagination variant, continue scrolling until that old message loads.

### Expected Result

- Each MMS is sent without entered text or attachments. If the carrier supports this format, the recipient receives a separate MMS for each subject. Record carrier rejection separately.
- In the sender's history, all subject-only MMS messages remain separate after reopening, without being combined, duplicated, or shown as drafts.
- The recorded older messages remain available. Subject-only MMS messages do not stop older messages from loading.

---

## Retrying an MMS after a send failure

### Preconditions

- An active SIM can send and receive MMS.
- An individual conversation with an empty composer is open. Record the number of existing messages. Prepare text and a small photo.
- The test setup can force a final MMS send failure by disabling all available MMS transports.
- Record the original airplane mode, Wi-Fi, and other MMS connectivity settings. Restore them after recording the result, even if the test ends early.

### Steps

1. Enter message text and attach the photo.
2. Turn on airplane mode and disable Wi-Fi and other available MMS transports.
3. Tap the send button. Wait for the final send failure and verify that the recipient did not receive the MMS.
4. Turn off airplane mode and wait for mobile service to return.
5. If the MMS is still unsent and manual retry is available, long-press it and tap `Send` on the top bar.
6. On the recipient's device, open the MMS and compare its text and photo. Verify that only one such MMS was received. Compare the sender's conversation count with the initial count to verify that the original message was retried and a second successful copy was not added.

### Expected Result

- The first attempt shows a send failure and the message is not delivered.
- After manual retry, the recipient receives one MMS with the original text and photo.

---

## Sending a standard SMS after an MMS

### Preconditions

- An individual conversation is open with no draft text, subject, or attachments.

### Steps

1. Attach a photo and send an MMS without text or a subject.
2. Wait for it to send. Verify that the outgoing MMS contains only the photo, and that the composer, subject, and attachments clear. Within the agreed observation period, verify that the recipient received that MMS with the photo.
3. Enter short text without a subject or attachments. Verify that `MMS` is absent and tap the send button.
4. On the recipient's device, verify that the first message contains the photo without entered text or subject and that the second is an SMS with the new text and no photo.

### Expected Result

- The first message contains a photo without user-entered text or subject.
- After sending, the composer and attachments clear.
- The next message is sent as a standard SMS without the photo from the previous message.

---

## Sending an MMS with a subject, text, a photo, and an audio recording

### Preconditions

- Both test devices can send and receive MMS.
- Messaging has Camera and Microphone permissions.
- The selected SIM can send a small photo and short audio recording in one MMS. The composer is empty and there are no existing attachments.

### Steps

1. Open a conversation and enter text.
2. Choose `Show subject field`, enter a subject, and tap `OK`.
3. Open the built-in camera through the attachment button (plus icon) and `Choose media`. Photograph the selected object, wait for attachment review, and close it without sending. Verify that the photo appears in the draft.
4. Tap the attachment button (plus icon), choose `Record audio`, say the test phrase, and tap `Stop recording and attach audio`. Wait for processing within the agreed period. Verify that the original photo and completed recording are both in the draft.
5. Compare the draft text, subject, and photo with the originals. Play the audio and verify the recorded phrase.
6. Tap the send button once. Wait for MMS download on the recipient's device and compare its subject and text.
7. Open the photo and play the audio on the recipient's device. Compare both with the originals.

### Expected Result

- The recipient receives one MMS with the entered subject and text, photo, and audio recording.
- The photo opens and the audio plays. No extra attachments appear.

---

## Keeping a message as MMS when removing a photo from a draft with a subject

### Preconditions

- An individual conversation with an empty composer is open. Prepare short text that remains SMS without a subject or attachments.
- MMS sending is available.

### Steps

1. Enter the short text.
2. Choose `Show subject field` from the conversation menu, enter a subject, and tap `OK`. Add a photo.
3. Remove the photo with the attachment removal button. Verify that the subject and text remain, with no attachments.
4. Verify that `MMS` is still visible. Tap the send button once.
5. Open the received message on the recipient's device.

### Expected Result

- The message remains an MMS after removing the photo.
- The recipient sees the subject and text with no photo.

---

## Sending MMS with different combinations of subject, text, and photos

### Preconditions

- The selected SIM supports all prepared combinations, including a subject without text, and can attach two photos. Confirm carrier support independently of this test. Start each variant with an empty composer. Record the original histories on both devices and prepare distinct short texts, subjects, and two photos.

### Test Data

- Text and one photo, without a subject.
- Subject and text, without attachments.
- Subject and one photo, without text.
- Subject, text, and two distinct photos.

### Steps

1. Prepare the first variant. Verify that the subject, text, and photos match that variant, then tap the send button once.
2. On both devices, compare the new message with that variant and open each attached photo.
3. Verify that there is no extra subject, text, or attachment.
4. Repeat for each remaining variant with an empty composer. Check both histories after each successful send and download.

### Expected Result

- For each supported combination, the MMS contains the expected subject, text, and photos on both devices without extra content. Photos remain recognizable and open even if resized or re-encoded for MMS.
- Each tap produces one corresponding received message. Record unsupported carrier combinations separately; do not count them as verified.

---

## Extra Coverage

### Opening a downloaded MMS offline

#### Preconditions

- A fully downloaded MMS with known text and a photo is available in a conversation. Verify that the photo opens and record the message count before disconnecting.
- Record original airplane mode, Wi-Fi, and other network settings. Restore them after recording the outcome, even if the photo fails to open.

#### Steps

1. Open the photo and return to the conversation list.
2. Turn on airplane mode and disable Wi-Fi and any other network connections. Verify that the device is offline.
3. Close and relaunch Messaging.
4. Open the conversation, compare the text and message count with the originals, then open the photo.

#### Expected Result

- The text and photo are available without cellular connectivity or Wi-Fi.
- No repeat download is required and no duplicate message appears.

---

### Removing one of two videos before sending the MMS

#### Preconditions

- Prepare two distinct playable short videos. The attachment count limit allows both, and the second video alone fits the selected SIM's MMS size limit. The composer is empty.

#### Steps

1. Attach both videos and wait for them to be ready. Remove the first video before tapping send.
2. Enter text and verify that the draft contains only the second video and the text.
3. Tap the send button once.
4. Verify that the warning about sending two videos does not appear.
5. Wait for the recipient's MMS to download, compare the text, and play the video.

#### Expected Result

- After removing the first video, the draft contains the second playable video and entered text. The two-video limit does not prevent sending.
- The recipient receives one corresponding MMS with the correct text and second video. The removed video is absent.

---

### Preserving JPEG orientation when sending an MMS photo

#### Preconditions

- Prepare a small nonsquare JPEG with an arrow and short readable text near the edges. Its stored pixels are sideways and EXIF orientation specifies a quarter turn. Verify both properties locally and save a correctly oriented reference. A normally upright image is not sufficient.
- Use a recipient and a working MMS setup. The selected SIM can send one small photo with short text. Attach the original JPEG, not a screenshot or a copy with rotation already applied.

#### Steps

1. Create a draft for the recipient and enter short text.
2. Attach the original JPEG.
3. Open the preview and compare the arrow, text, and orientation with the reference.
4. Return to the draft and verify that it contains one photo and the entered text.
5. Send the MMS once. After the attachment downloads on the recipient's device, open it at full size from the conversation.
6. Compare the arrow and text orientation with the reference. Verify that the received MMS contains the original text and exactly one photo.

#### Expected Result

- The expected photo is selected and shown correctly in the preview. The draft retains one attachment and the original text.
- The recipient receives one MMS with the correct text and one photo. The arrow and writing have the reference orientation without an extra rotation or reflection. Compression and resizing are acceptable. Matching bytes and retaining the original EXIF tag are not required.
- If the source app rotates the photo before handing it to Messaging, record the visible outcome without counting the original EXIF handling as verified.

---

### Preserving horizontal EXIF reflection when sending an MMS photo

#### Preconditions

- Use `Mirror_EXIF2.jpg` and `Mirror_reference.png`. The JPEG metadata specifies a horizontal reflection without rotation, and the stored pixels are asymmetric. The reference shows how the image should appear when its metadata is honored. Use the original, not a screenshot or editor export.
- Use two test devices with working MMS. For the primary variant, use a small photo whose dimensions are within the MMS limit; separately test a photo requiring resizing. The sender can send one photo with short text, and the recipient can open the downloaded photo at full size.

#### Steps

1. Open the original JPEG in a local EXIF-aware viewer and compare the left and right markers with the reference.
2. Attach the original JPEG to a new MMS with text. Compare the preview with the reference.
3. Send the MMS once.
4. Wait for download on the recipient's device and open the full attachment.
5. Compare both marker positions and the arrow's direction with the reference.
6. Check the message text and attachment count on the recipient's device.
7. Repeat with the fixture that requires resizing and record both variants separately.

#### Expected Result

- The preview and received photo match the reference, not the unreflected pixels. The markers do not swap between preview and receipt.
- One MMS arrives with the correct text and one photo. The image retains the correct orientation even if the file is re-encoded and the EXIF tag removed.
- If the source app applies reflection before passing the image to Messaging, record the visible outcome without counting the original EXIF handling as verified.

---

### Preserving GIF animation when sending an MMS

#### Preconditions

- Use `Animation_AB.gif`, a small looping GIF with two visibly different frames A and B and large light gray and white areas. Before sending, verify playback and colors in a compatible local viewer.
- Use a recipient and a working MMS setup that supports a small GIF with text. A GIF viewer is available on the recipient's device.
- Separately repeat with a known animation that has transparent areas and partial frames with changing image positions. Verify the reference playback first. To check re-encoding, first independently verify that this fixture is re-encoded when sent. Otherwise record only playback of the received file.

#### Steps

1. Attach the original GIF to a new draft with text. Verify that there is one attachment.
2. Send the MMS once and wait for the attachment to download fully on the recipient's device.
3. Open the received GIF in a compatible viewer. If the Messaging preview is static, save the received attachment and open the saved file, not the source file.
4. Check both frames. When possible, compare the light gray and white areas with the original using the same viewer and display settings. Compare the message text with what was sent and check the attachment count.

#### Expected Result

- One MMS arrives with the correct text and one attachment. The received file plays both A and B instead of a single static frame. Light gray and white remain distinct and light without obvious darkening or inversion. Small compression differences are acceptable.
- The partial-frame fixture matches the reference sequence, including transparent areas and retained parts of earlier frames. Nothing is added or missing. Pixel-for-pixel matching after resizing is not required.
- A static thumbnail by itself does not show that animation was lost. Successful playback does not show that the app resized or re-encoded the GIF.

---

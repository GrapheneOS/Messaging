# Mms Limits

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## MMS attachment count limit

### Preconditions

- An individual conversation is open with a short text draft and no attachments.
- At least 11 distinct small photos are available.
- Use the default limit of 10 attachments. If the build has a different known limit N, prepare N + 1 distinct small photos and replace 9, 10, and 11 with N - 1, N, and N + 1. Use photos small enough not to trigger the size limit.

### Steps

1. Add nine photos and wait until all are ready. Verify that all nine appear and the send button is available. Add a tenth distinct photo, wait until ready, and verify that all ten appear and the send button is still available. Do not send the draft.
2. In the same media picker, select another distinct photo and wait for the attachment limit warning.
3. Verify that `Attachment limit reached` offers `OK` but not `Send anyway`. Tap `OK`.
4. Verify that the original text and photos remain and the extra photo was not added.
5. Remove one attached photo and add the photo rejected in step 2. Record which was removed and which was added. Wait within the agreed observation period and verify that the draft again contains the expected 10 photos (N for a different limit).

### Expected Result

- Nine and then ten photos can be added without a count warning. The send button remains available.
- The 11th photo triggers the warning and is not added.
- The original text and previously added photos remain in the draft. No message is sent.
- Removing a photo makes room for another. The draft again contains 10 photos (N for a different limit).

---

## Adding the same photo twice

### Preconditions

- An individual conversation with an MMS recipient is open. The draft has no text, subject, or attachments.
- Two distinct small photos are available in the system photo picker. Use the same photo, not a copy of the file, when trying to add it twice.

### Steps

1. Attach one photo.
2. Reopen the same picker and try to add that photo again without removing it from the draft. If the picker shows it as selected and won't let you add it again, record that the repeat-import variant is unavailable. Verify that the draft still contains one photo.
3. Add the other photo.
4. Verify that exactly two distinct photos appear in the draft.
5. Send the message and open it on the recipient's device. Verify that one MMS is received and both photos open.

### Expected Result

- If the picker returns the same photo with the same URI, it is not added twice. If the picker cannot return it again, verify only that the original selection remains.
- The second, distinct photo is added separately.
- The draft shows two distinct photos.
- The recipient receives one MMS containing both photos.

---

## Attempting to send multiple videos in one MMS

### Preconditions

- Two distinct short videos can each be played and sent individually. Their combined size after import is within the attachment size limit for the selected SIM.

### Steps

1. Open an individual conversation with an MMS recipient and an empty draft. Enter text, attach both videos, and wait until both are ready.
2. Tap the send button.
3. Verify that the warning says only one video can be sent per message and does not offer `Send anyway`.
4. Tap `OK` and verify that both videos and the text remain in the draft.
5. Remove one video. Verify that the other video and the original text remain, then send the message.
6. Open the MMS on the recipient's device. Verify that the text matches the original and play the remaining video.

### Expected Result

- Attempting to send two videos shows a warning that only one video can be sent per message.
- No message is sent. The draft retains both videos and the text.
- After one video is removed, the MMS is sent. The recipient can see the text and play the remaining video.

---

## Reducing MMS size after the attachment warning

### Preconditions

- The test device can send and receive MMS.
- For the in-app recording variant, grant `Microphone` permission. Prepare two distinct recordings that each fit the selected SIM's attachment size limit on their own but exceed it together. Record the duration of each.
- For the external-file variant, prepare two playable audio files that each fit the limit after import but exceed it together. Use an app that can share both files to Messaging at once.

### Steps

1. Open the test conversation with an empty draft and record the latest outgoing messages. Enter text and a subject, then create two recordings using the attachment button (plus icon) and `Record audio`. For external files, instead share both via Android Share > Messaging, tap the intended individual conversation with an empty draft, and enter text and a subject. If multiple SIMs are active, explicitly select the test SIM. Wait until both recordings are ready, play each, and verify that nothing was sent automatically.
2. Tap the send button.
3. Verify that `Attachment limit reached` offers `OK` and `Send anyway`. Tap `OK` without sending.
4. Verify that the original text, subject, and both audio recordings remain in the draft, and no new outgoing message appears.
5. Remove one recording and replace the text. Verify that the other recording remains, the subject is unchanged, and the new text appears.
6. Send the MMS without confirming the size warning again.
7. On the recipient's device, verify that one MMS was received with the revised text, original subject, and remaining recording. Play the recording.

### Expected Result

- The warning indicates that the MMS exceeds the size limit.
- Dismissing the warning does not send the message. The text, subject, and both files remain in the draft.
- Once its size is reduced, the MMS is sent without a warning.
- The recipient receives one MMS with the revised text, original subject, and remaining audio.

---

## Sending an MMS above the size limit with Send anyway

### Preconditions

- An active SIM can send MMS.
- Prepare a playable local video that can be imported through the media picker and exceeds the selected SIM's known size limit after import without triggering other limits. For a separate variant, prepare a supported playable external audio file that exceeds the limit after import, and an app that can share it to Messaging.

### Steps

1. Open a conversation with an empty draft, enter text, and add the video through the attachment button (plus icon) and `Choose media`. Wait until it is ready. For audio, instead use Android Share > Messaging, tap an individual conversation with an empty draft, enter text, wait until the audio is ready, and play it. For multiple active SIMs, explicitly select the test SIM. Verify that the message was not sent automatically.
2. Tap the send button.
3. Verify that `Attachment limit reached` offers `Send anyway`. Tap it once.
4. Verify that exactly one outgoing MMS appears with the original text and selected file. Within the agreed observation period, record whether the MMS is pending, sent, or failed. If no outgoing message appears, record it as a failure to start sending, separately from delivery failure.
5. If delivered, open the MMS on the recipient's device.

### Expected Result

- Confirming the warning starts sending the message with the text and selected media.
- The warning closes and exactly one outgoing MMS appears. Record whether it is sending, pending, retrying, or has failed permanently. Starting the send does not establish delivery.
- If delivered, the recipient can see the original text and play the selected file.

---

## Extra Coverage

### Selecting multiple photos with only one attachment slot left

#### Preconditions

- The attachment count limit N is known and is at least two. A draft contains text and N - 1 ready, distinct small photos.
- Two more distinct small photos are available and will not exceed the size limit. The system picker allows selecting both in one operation.

#### Steps

1. Record the draft text and identify the N - 1 existing attachments. Open the media picker.
2. In one operation, select both new photos and confirm. Wait for processing, record whether the count warning appears, and verify that there are no more than N attachments.
3. If a warning appears, dismiss it with `OK`. If both photos reached Messaging, verify that the warning appeared. Verify that the original photos and text remain, count the attachments, and identify which new photo was added. Remove that photo, add the other new photo, and verify that the draft again contains the expected N photos.

#### Expected Result

- The draft contains at most N attachments. If both new photos are passed to Messaging together, only one is added and the attachment count warning appears. No message is sent.
- All previous attachments and text remain. Removing one photo makes room for another.

---

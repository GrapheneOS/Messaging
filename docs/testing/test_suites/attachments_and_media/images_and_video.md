# Images And Video

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Converting an MMS back to SMS after removing the last photo

### Preconditions

- A one-to-one conversation is open.
- The draft is empty: no text, subject, or attachments. Prepare short text that can be sent as SMS and a photo of a suitable size.

### Steps

1. Enter the short text, tap the attachment button (plus icon), select `Choose media`, add one photo, wait for it to be ready, and close the media picker.
2. Verify that the `MMS` indicator is displayed next to the Send button.
3. Open the photo and return to the draft.
4. Remove the photo and wait for the `MMS` indicator to disappear. Verify that the original text is unchanged and send it.
5. On the recipient's device, verify that an SMS is received with the original text and no attachment.

### Expected Result

- The message type is MMS while the photo is attached.
- Removing the last photo changes the message type to SMS.
- The recipient receives only the text, without an attachment.

---

## Viewing photos, video, and audio from one MMS

### Preconditions

- Prepare two MMS messages with different subjects and texts: one with two photos, a video, and an audio recording, and another with three photos, a video, and an audio recording if the size limit permits. All files must be distinguishable. Use a conversation with no other photos and record the content of each attachment. Run the scenario separately for each MMS; step 3 applies only to the three-photo variant.

### Steps

1. Receive and download the MMS. Compare its subject, text, and all attachments with the original message. Locate the group of photo thumbnails and the separate video and audio attachments. Verify that the subject and text are displayed in the correct message.
2. Tap each photo thumbnail in turn. Verify that the selected photo is displayed when opened. Swipe through the other photos and return to the original MMS after each opening.
3. For the three-photo variant, tap the third thumbnail, return to the conversation, and tap the empty area next to it in the thumbnail group. Verify that no other attachment or duplicate photo opens.
4. Open the video and compare it with the original file, then return to the conversation and play the audio. Verify that all attachments remain in the original MMS.

### Expected Result

- The subject appears above the attachments and the text below them. Each thumbnail opens the corresponding photo. The empty area next to the thumbnails does not open an image.
- The video opens separately and the audio can be played. Video and audio are not displayed as photos in the gallery. All attachments remain in the original MMS without duplicates.

---

## Viewing photos from different messages in one conversation

### Preconditions

- Conversation A contains two downloaded MMS messages, each with one photo. Conversation B contains an MMS with a different photo. A contains no other sent or received photos. Save a draft in A with photo D, which differs from all received photos. Do not send the draft.

### Steps

1. In A, open the photo from the first MMS and verify that it is the selected photo.
2. Swipe to the photo from the other MMS in A, then swipe back to the first and verify its identity.
3. On the first and last photos, try to swipe beyond the gallery boundaries. Return to the conversation and open the photo from the second MMS directly.
4. Close the viewer and verify that A is open and both MMS messages and draft D are preserved. Open D from the composer, verify that it is photo D, and try swiping in both directions. Return to A, reopen the first received photo, and verify that only the two received photos from A are available.

### Expected Result

- Opening each attachment displays the selected photo.
- The received-message gallery contains only the two photos from A. Opening the draft photo displays only D. The photo from B is absent from both galleries.
- Closing either viewer returns to A. Both MMS messages and the draft remain unchanged. Reopening a received photo shows only the two received photos.

---

## Extra Coverage

### Showing when each MMS was received for identical photos

#### Preconditions

- A conversation contains two MMS messages with the same photo, received at different times.
- Open `Message details` for each MMS and record the time the message was received. The values must differ.

#### Steps

1. Open the photo from the later MMS, open the photo viewer menu > `Image details`, and record `Received`.
2. Close the viewer and open the photo from the earlier MMS.
3. Open `Image details` and compare `Received` with the recorded time for the earlier MMS. Close the details. If both photos are available in the same gallery, swipe to the other photo, check when its MMS was received, and swipe back.

#### Expected Result

- `Received` shows when the selected message was received.
- Identical photo content does not cause the time of the other message to be displayed. If both copies are in the same gallery, the displayed time matches the MMS for the current photo when swiping in either direction.

---

# Media Viewer

## Saving an MMS photo and viewing it offline

### Preconditions

- The conversation contains a downloaded MMS with a photo.
- The device has enough storage space to save the file.

### Steps

1. Open the photo and tap `Save`.
2. Find the saved photo in Files.
3. Enable airplane mode and turn off Wi-Fi.
4. Open the saved photo in Files, then the original photo in Messaging.

### Expected Result

- The saved photo matches the original and opens offline.
- The original MMS and its photo remain accessible.

---

## Double-tap zoom and swiping between images

### Preconditions

- The conversation contains several downloaded photos that are easy to distinguish.

### Steps

1. Open the photo.
2. Double-tap its center.
3. Swipe left or right on the enlarged photo.
4. Double-tap the photo again.
5. Swipe to the next photo.
6. Swipe back to the original photo.

### Expected Result

- After double-tapping, the photo is enlarged (2.5× zoom).
- Swiping pans the enlarged photo without switching to the next photo.
- After the second double-tap, the photo returns to its original size.
- At the original zoom level, photos can be swiped through; when returning, the original size is displayed.

---

## Maximum image zoom and return to original size

### Preconditions

- The conversation contains a downloaded photo with clearly visible details.

### Steps

1. Open the photo.
2. Zoom in by spreading two fingers until the maximum size is reached.
3. Try zooming in further.
4. Pan the enlarged photo to view its edges.
5. Pinch to return the photo to its original size.
6. Close and reopen the photo.

### Expected Result

- The photo enlarges to the maximum zoom (5×); further enlargement is unavailable.
- The enlarged photo can be panned within its edges.
- After zooming out, the photo returns to its original size and is centered.
- When reopened, the photo is not enlarged.

---

## Pausing, resuming and replaying audio

### Preconditions

- The conversation contains a downloaded audio recording with distinguishable beginning, middle and end.

### Steps

1. Start playback.
2. Pause the recording after a few seconds.
3. Wait a few seconds and resume playback.
4. Wait for the recording to finish.
5. Tap the play button again.

### Expected Result

- While paused, no audio plays and the position does not change.
- Playback resumes from the paused position.
- After completion, the next playback starts from the beginning of the recording.

---

## Details of the selected photo

### Preconditions

- The conversation contains different photos from MMS messages received at different times.
- The sender, photo format and receipt time of each MMS are known.

### Steps

1. Open a photo and tap `Image details`.
2. Check the `From`, `Received` and `Type` fields.
3. Close the details and swipe to another photo.
4. Open `Image details` again.

### Expected Result

- Each photo shows the correct sender, message receipt time and format.
- When swiping between photos, details update for the selected photo.
- Closing the details does not close the viewer.

---

## Forwarding the selected photo from Photo Viewer

### Preconditions

- An MMS with a subject, text and several different photos has been received.
- Another MMS recipient is available.

### Steps

1. Open one photo in full-screen view.
2. Tap `Forward` in Photo Viewer.
3. Select the recipient and check the draft.
4. Send the MMS and open it on the recipient's device.
5. Check the original MMS.

### Expected Result

- The recipient sees only the selected photo, without other photos, the subject or text of the original MMS.
- The original MMS is preserved in full.

---

## Sharing the current photo after swiping

### Preconditions

- The conversation contains several different photos.
- An app that accepts images through `Share` is available.

### Steps

1. Open one photo.
2. Swipe to the next photo.
3. Tap `Share` and select the app.
4. Check the shared photo.
5. Return to Messaging.

### Expected Result

- Only the photo open when `Share` was tapped is shared.
- The previous photo is not shared.
- The original message remains unchanged.

---

## Saving several photos from one MMS

### Preconditions

- An MMS with several different photos has been received.
- The photos have not yet been saved to the device; there is enough free storage space.

### Steps

1. Select the MMS and tap `Save attachment`.
2. Open Files.
3. Find and open each saved photo.
4. Return to Messaging and open the original MMS.

### Expected Result

- All photos are saved as separate files and open successfully.
- The original MMS content remains unchanged.

---

## Saving audio outside Messaging

### Preconditions

- An MMS with an audio recording has been received.
- The device has enough free storage space.

### Steps

1. Select the MMS and tap `Save attachment`.
2. Open the saved audio in Files and play it.
3. Delete the original MMS from the conversation.
4. Open the audio in Files again.

### Expected Result

- The saved audio matches the original recording and plays.
- Deleting the MMS does not delete the saved file.

---

## Hiding and showing Photo Viewer controls

### Preconditions

- The conversation contains several photos.
- One is open in Photo Viewer.

### Steps

1. Tap the photo once to hide the controls.
2. Tap again to show the controls.
3. Open `Image details`.

### Expected Result

- The controls hide and reappear without changing the photo.
- The details correspond to the open photo.

---

## Closing Image details without leaving Photo Viewer

### Preconditions

- The conversation contains several photos.
- One of them is open.

### Steps

1. Tap `Image details`.
2. Press the system Back button or perform the Back gesture.
3. Check which photo is open.
4. Swipe to another photo and open `Image details` again.

### Expected Result

- Only the details close; the viewer remains open on the same photo.
- After swiping, details correspond to the new photo.

---

## Saving the selected photo from Photo Viewer

### Preconditions

- An MMS with several different photos not yet saved to the device has been received.

### Steps

1. Open a photo and swipe to another one.
2. Tap `Save` in Photo Viewer.
3. Open Files and check the new files.
4. Return to the conversation and check the original MMS.

### Expected Result

- Only the photo open when `Save` was tapped appears in Files.
- Other photos are not saved by this action.
- The original MMS contains all attachments.

---

## Canceling Share from Photo Viewer

### Preconditions

- The conversation contains an MMS with several photos; one photo is open.

### Steps

1. Tap `Share`.
2. Close the system menu using Back without selecting an app.
3. Check the open photo and open `Image details`.

### Expected Result

- After canceling, the same photo remains open.
- The details correspond to that photo.
- The photo is not shared with another app.

# Camera

## Adding a photo and canceling a second capture

### Preconditions

- The Camera permission has been granted.
- The conversation contains a text draft.

### Steps

1. Open the built-in camera and take a photo.
2. Confirm adding the photo.
3. Open the camera again and photograph another object.
4. Cancel adding the second photo.
5. Open the photo in the draft.

### Expected Result

- The draft retains the original text and first photo.
- The second photo is not added.

---

## Using the built-in camera after denying Camera permission

### Preconditions

- Initial setup is complete.
- Camera permission is not granted.
- The conversation contains a saved text draft.

### Steps

1. Open the attachment panel and built-in camera.
2. Tap `Allow camera` and deny the system request.
3. Close the camera.
4. Open `Settings > Apps > Messaging > Permissions > Camera` and grant permission.
5. Return to the conversation, open the camera, take a photo and add it to the message.

### Expected Result

- After denial, the camera is unavailable and a photo cannot be taken.
- After granting permission, the camera preview appears and a photo can be added to the message.
- The draft text is preserved; the message is not sent automatically.

---

## Taking photos and videos when microphone access is denied

### Preconditions

- Camera permission is granted; Microphone permission is not.
- The conversation contains a text draft.

### Steps

1. Open the built-in camera, switch to video mode and try to start recording.
2. Deny the Microphone request.
3. Switch to photo mode and take a photo.
4. Open `Settings > Apps > Messaging > Permissions > Microphone` and grant the permission.
5. Return to the conversation, remove the test photo, open video mode and record a short video with sound.
6. Play the video.

### Expected Result

- Without Microphone permission, video recording does not start, but photos can be taken.
- After granting Microphone permission, video can be recorded and played with sound.
- The draft text is preserved.

---

## Switching flash modes in the built-in camera

### Preconditions

- The rear camera has a flash.
- The Camera permission has been granted.
- The conversation contains a saved draft with text and a photo.

### Steps

1. Open the built-in camera in photo mode and select the rear camera.
2. Tap the flash button repeatedly until the original mode returns.
3. Switch to video mode and back.
4. Close the camera without taking a photo.

### Expected Result

- Flash modes cycle through `Off`, `Auto`, `On`.
- The photo flash control is absent in video mode.
- The draft is preserved after closing the camera.

---

## Switching between front and rear cameras

### Preconditions

- The device has front and rear cameras.
- The Camera permission has been granted.
- Several photos can be added.

### Steps

1. Open the built-in camera.
2. Switch cameras and take a photo.
3. Return to capture, switch cameras back and take another photo.
4. Open the preview of both photos.

### Expected Result

- Both photos correspond to the selected cameras and do not replace each other.
- If the front camera has no flash, flash control is unavailable when selected.

---

## Camera and mode switching unavailable during video recording

### Preconditions

- The Camera and Microphone permissions have been granted.
- The conversation contains a text draft.

### Steps

1. Open the built-in camera in video mode and start recording.
2. While recording, try to switch the mode and camera.
3. Stop recording after a few seconds.
4. Play the video in the preview.

### Expected Result

- Camera and mode switching are unavailable during recording; the timer continues.
- After stopping, one playable video is added.
- The draft text is preserved.

---

## Canceling video recording without adding the video

### Preconditions

- The Camera and Microphone permissions have been granted.
- The draft contains text and a photo.

### Steps

1. Open the built-in camera in video mode and start recording.
2. After a few seconds, close the capture screen without saving the recording.
3. Check the draft.
4. Open the camera again, record and save a short video.

### Expected Result

- The canceled recording is not added to the draft.
- The previous text and photo are preserved.
- After completing recording normally, one playable video is added.

---

## Opening the built-in camera after revoking Camera permission

### Preconditions

- The Camera permission has been granted.
- The conversation contains a saved draft with text and a photo.

### Steps

1. Open the built-in camera.
2. Go to `Settings > Apps > Messaging > Permissions > Camera` and select `Don't allow`.
3. Return to Messaging and open the camera without granting permission.
4. Grant Camera permission again through system settings.
5. Open the camera, take a photo and add it to the message.

### Expected Result

- After revoking permission, the camera preview is unavailable and a photo cannot be taken.
- After granting permission, the camera works again.
- The original text and photo are preserved in the draft, and the new photo is added.

---

## Flash availability when switching camera and mode

### Preconditions

- The rear camera has a flash; the front camera does not.
- The Camera permission has been granted.

### Steps

1. Open the built-in camera in photo mode using the rear camera.
2. Check the flash control.
3. Switch to the front camera.
4. Switch back to the rear camera.
5. Switch to video mode and back to photo mode.

### Expected Result

- Flash control is available in photo mode on a camera with flash.
- The control is absent on the front camera without flash and in video mode.
- It is available again when returning to photo mode on the rear camera.
- Attachments are not added automatically.

---

## Using the camera after reaching the attachment limit

### Preconditions

- The draft contains text and the maximum number of photos (10 with the standard Messaging limit).
- The Camera and Microphone permissions have been granted.

### Steps

1. Try to add a photo using the built-in camera.
2. Tap `OK` in the `Attachment limit reached` warning.
3. Check the draft.
4. Remove one photo and add a new photo using the camera.
5. Repeat using a video recording instead of a photo.

### Expected Result

- When the limit is reached, no new photo or video is added.
- After removing one attachment, a new photo or video can be added.
- The text and other attachments are preserved.

---

## Repeatedly tapping the capture button while a photo is being saved

### Preconditions

- The Camera permission has been granted.
- A conversation with an empty draft is open.

### Steps

1. Open the built-in camera in photo mode and take a photo.
2. Immediately try tapping the capture button again and switching the mode or camera while the photo is being saved.
3. Wait for the preview and return to the draft.

### Expected Result

- While saving the photo, repeated capture and switching mode or camera are unavailable.
- One photo is added to the draft; video recording does not start.

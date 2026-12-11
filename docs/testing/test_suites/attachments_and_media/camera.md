# Camera

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Removing the second captured photo while keeping the first

### Preconditions

- Messaging has camera permission. The built-in camera preview works. A conversation with a text draft and no attachments is open. The MMS limits allow two photos.

### Steps

1. Tap the attachment button (plus icon) and select `Choose media`.
2. Wait for the camera preview, select photo mode if necessary, and photograph a chosen subject.
3. Wait for the first photo to appear in the attachment review.
4. Tap `Add another photo or video`, wait for the camera preview, and photograph a different subject.
5. Verify that both photos are in the attachment review. Navigate to the second photo, tap `Remove attachment`, and wait for it to be removed.
6. Close the media picker, open the remaining photo in the draft, and verify that it is the first photo.

### Expected Result

- Each successful capture is added without a separate confirmation.
- After removing the second photo, the first photo and original text remain.

---

## Using the built-in camera after denying and granting camera permission

### Preconditions

- Initial setup is complete. Messaging has no camera permission. Android can still display the permission request; if it can no longer be displayed, use a new test profile.
- The conversation contains a saved text draft. Record the original Camera permission state.

### Steps

1. Tap the attachment button (plus icon) and select `Choose media`.
2. Tap `Allow camera` and deny the system request. Verify that Messaging still shows its camera-permission prompt and no camera preview.
3. Close the media picker.
4. In Android, open `Settings > Apps > Messaging > Permissions > Camera` and grant permission.
5. Return to the same conversation, tap the attachment button (plus icon), select `Choose media`, wait for the camera preview, and take a photo. Close the attachment review. Verify that the captured photo and original text are in the draft.
6. After testing, remove only the photo created for this test and restore the original Camera permission, even if the test was unsuccessful.

### Expected Result

- No photo can be taken after denying permission. Once permission is granted, the camera preview is displayed and a photo can be added.
- The draft text is preserved and no message is sent automatically.

---

## Taking photos and recording video when microphone permission is denied

### Preconditions

- Messaging has camera permission but not microphone permission. Android can still display the Microphone permission request.
- A conversation contains a text draft and allows a small photo or short video to be attached. Record the original Microphone permission state.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, select `Video`, and tap the video recording button.
2. Deny the microphone request. Verify that recording does not start and no timer is displayed.
3. Select `Photo` and take a photo.
4. Open `Settings > Apps > Messaging > Permissions > Microphone` and grant permission.
5. Return to the same conversation, remove the photo taken for this test, open the built-in camera, and select `Video`.
6. Record a short video with speech, stop recording, and wait for the video to appear in the attachment review.
7. Play the video. Verify that the recorded speech can be heard and the original draft text is unchanged.
8. After recording the result, remove only the test attachment and restore the original Microphone permission, even if the test was unsuccessful.

### Expected Result

- Video recording does not start without Microphone permission, but photos can still be taken.
- After granting permission, video can be recorded and played with sound.
- The original draft text is preserved.

---

## Switching flash modes in the built-in camera

### Preconditions

- The rear camera has a flash.
- Messaging has camera permission.
- A conversation contains a saved draft with text and a photo. Record the text and identify the photo.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video` in the attachment review, select `Photo`, and switch to the rear camera.
2. Wait for the camera preview.
3. Record the initial flash icon. Tap `Change flash mode` one time per change, recording each mode. Verify that the initial flash mode is restored after three changes.
4. Select `Video` and verify that the flash button is absent. Return to `Photo` and verify that the button reappears.
5. Close the built-in camera without capturing media. Verify that the original draft text and photo are unchanged.

### Expected Result

- The flash icon cycles through flash off, automatic flash, and flash on. The initial icon returns after a complete cycle. The TalkBack label is `Change flash mode`.
- The photo flash button is absent in Video mode.
- Closing the camera preserves the original text and photo; no new attachments are added.

---

## Switching between front and rear cameras

### Preconditions

- The device has front and rear cameras. Messaging has camera permission. The conversation has no photos or videos. MMS limits allow two photos.

### Steps

1. Tap the attachment button (plus icon) and select `Choose media`.
2. If the rear camera is selected, tap `Switch between front and back camera`. Wait for the front camera preview, record whether the flash button is displayed, and take a photo.
3. Tap `Add another photo or video`. Tap `Switch between front and back camera` if necessary.
4. Wait for the rear camera preview and photograph a different subject.
5. Open both photos in turn. Verify that the first was captured with the front camera and the second with the rear camera.

### Expected Result

- Both photos correspond to the selected cameras and do not replace each other.
- If the front camera has no flash, the flash control is unavailable when it is selected.

---

## Camera and mode switching are unavailable during video recording

### Preconditions

- Messaging has camera and microphone permissions.
- The conversation contains a text draft without attachments. One video can be added.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, select `Video`, and start recording.
2. While recording, try to select `Photo` and tap the camera switching button. Verify that the mode and camera do not change and the timer continues.
3. Stop recording after several seconds.
4. Play the video in the attachment review. Close the review and verify that the original text remains in the draft and only one video has been added.

### Expected Result

- Camera and mode switching are unavailable during recording, and the timer continues.
- Stopping adds one playable video.
- The draft text is preserved.

---

## Canceling video recording without adding a video

### Preconditions

- Messaging has camera and microphone permissions.
- The draft contains text and a photo. One more attachment can be added; a short video fits within the MMS limits.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video`, select `Video`, start recording, and wait for the timer to start.
2. While recording, tap `Close media picker` without tapping the stop button. Wait for the draft to update.
3. Verify that the original text and photo are preserved and no video is added.
4. Tap the attachment button (plus icon), select `Choose media`, and tap `Add another photo or video` again.
5. Select `Video`, record a different subject or phrase, stop using the video stop button, and play the new video in the attachment review.

### Expected Result

- The canceled video is not added to the draft.
- The original text and photo are preserved.
- Completing the recording normally adds one playable video.

---

## Opening the built-in camera after revoking Camera permission

### Preconditions

- Messaging has camera permission.
- The conversation contains a saved draft with text and a photo. One more photo can be added. Record the original Camera permission state.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video` in the attachment review, and wait for the camera preview.
2. Open `Settings > Apps > Messaging > Permissions > Camera` and select `Don't allow`.
3. Return to Messaging or relaunch it if Android closed the app.
4. Open the same conversation, tap the attachment button (plus icon), select `Choose media`, and tap `Add another photo or video` if necessary.
5. Verify that the camera preview is unavailable without granting permission.
6. Open `Settings > Apps > Messaging > Permissions > Camera` again and grant permission.
7. Return to the same conversation.
8. Tap the attachment button (plus icon), select `Choose media`, and tap `Add another photo or video` if necessary. Take a new photo, close the attachment review, and verify that the draft contains the new photo, the original photo, and the text.
9. After testing, remove only the new photo and restore the original Camera permission, even if the test was unsuccessful.

### Expected Result

- After revoking permission, the camera preview is unavailable and photos cannot be taken.
- Granting permission makes the camera work again.
- The original text and photo are preserved, and the new photo is added.

---

## Flash availability when switching cameras and modes

### Preconditions

- The rear camera has a flash and the front camera does not. Messaging has camera permission.

### Steps

1. Tap the attachment button (plus icon) and select `Choose media`. If the attachment review is open, tap the button to add another photo or video.
2. Select `Photo` and verify that the rear camera is in use.
3. Verify that the flash button is available.
4. Tap `Switch between front and back camera`, wait for the front camera preview, and verify that the flash button is absent.
5. Tap `Switch between front and back camera` again, wait for the preview, and verify that the flash button reappears.
6. Select `Video` and verify that the flash button is absent. Return to `Photo`, verify that the button reappears, and close the media picker without capturing media.

### Expected Result

- The flash button is available in photo mode on a camera with a flash. It is absent on the front camera without a flash and in video mode.
- Returning to photo mode on the rear camera restores the flash button. No attachments are added automatically.

---

## Using the camera when the attachment limit is reached

### Preconditions

- The draft contains text and L distinct photos, where L is the confirmed MMS attachment count limit for the build. Use small photos so the MMS size limit is not exceeded.
- Messaging has camera and microphone permissions.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video`, select `Photo`, and try to take a photo with the limit already reached.
2. Verify that the warning `Attachment limit reached` appears. Tap `OK` and close the media picker.
3. Verify that the text and the same L photos remain in the draft.
4. Remove one photo.
5. Open the built-in camera using the attachment button (plus icon) and `Choose media`. Tap `Add another photo or video` if necessary. Take a new photo and verify that the draft contains L photos again.
6. With the limit reached, open the media picker, tap the button to add another photo or video, select `Video`, and try to start recording. Verify that the warning appears and the timer does not start. Tap `OK`, close the media picker, and remove one photo from the draft. Reopen the media picker, tap the button to add another photo or video if necessary, select `Video`, record a video, and stop recording. Verify that the text and remaining photos are preserved and the new video can be played.

### Expected Result

- New photos and videos cannot be added when the attachment limit is reached.
- Removing one attachment allows a new photo or video to be added.
- The original text and all attachments that were not removed are preserved.

---

## Tapping the capture button again while a photo is being saved

### Preconditions

- Messaging has camera permission.
- A conversation with an empty draft is open.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, select `Photo`, and take a photo.
2. While the photo is still being saved and the attachment review has not opened, try to tap the capture button again, then `Video` and the camera switching button. Verify that these actions are unavailable while the photo is being saved.
3. Wait for the attachment review to open and return to the draft. Verify that only one photo has been added and it is the captured photo.

### Expected Result

- While the photo is being saved, you cannot take another photo, change camera mode, or switch cameras.
- One photo is added to the draft; video recording does not start.

---

## Extra Coverage

### Removing the first captured photo and taking a new photo

#### Preconditions

- Messaging has camera permission and the built-in camera works. A one-to-one conversation contains a text draft without attachments.

#### Steps

1. Tap the attachment button (plus icon), select `Choose media`, photograph subject A, and wait for the attachment review.
2. Tap `Remove attachment`.
3. Wait for the camera or media selection screen and verify that the first photo is removed before taking a new one.
4. Photograph subject B, which is visibly different from A. Wait for the attachment review and close the media picker.
5. Open the remaining photo and verify that it shows subject B. Return to the conversation list, reopen the draft, and verify that the photo and text are preserved.

#### Expected Result

- The first photo is removed before taking the second. Only the second photo and original text remain, including after reopening. No message is sent automatically.

---

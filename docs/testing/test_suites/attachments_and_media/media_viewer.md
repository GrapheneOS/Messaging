# Media Viewer

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Saving an MMS photo and viewing it offline

### Preconditions

- A conversation contains a downloaded MMS with a photo.
- Record the files in `Pictures/Messaging` or note that the folder does not exist yet. Record the original airplane mode and Wi-Fi settings.

### Steps

1. Open the photo, show the viewer controls if necessary, and tap `Save`. Wait for the photo to be saved.
2. Open Files, find the newly saved photo in `Pictures/Messaging`, and compare it with the original.
3. Enable airplane mode and turn off Wi-Fi.
4. Open the saved photo in Files, then the original photo in Messaging. Verify that both photos open without internet access.
5. Restore the original airplane mode and Wi-Fi settings, even if either check was unsuccessful.

### Expected Result

- The saved photo matches the original and opens without internet access.
- The original MMS and its photo remain available.

---

## Double-tap zoom and swiping between photos

### Preconditions

- The conversation contains several distinct downloaded photos. Choose a photo with two clearly visible marks near the center and details near the edges. Do not change the orientation or window size.

### Steps

1. Open the photo at its original scale, take a screenshot, and measure the distance between the central marks.
2. Double-tap the center of the photo. After the animation finishes, take another screenshot and measure the distance between the same marks with the same tool.
3. Drag the zoomed photo left or right within the available image area. Verify that the same photo is selected.
4. Double-tap the photo again and verify that it returns to its original scale.
5. Swipe horizontally to the next photo.
6. Swipe back to the original photo.

### Expected Result

- After double-tapping, the distance between the marks is 2.5 times the original distance, allowing for screenshot measurement rounding.
- Swiping moves the zoomed photo without changing pages.
- The second double-tap returns the photo to its original scale.
- At the original scale, swiping switches between photos. The original photo is displayed at its original scale when revisited.

---

## Pausing, resuming, and replaying audio

### Preconditions

- The conversation contains a downloaded recording with recognizable beginning, middle, and end.

### Steps

1. Start playback.
2. Pause the recording, note its current position, and verify that sound stops.
3. Wait several seconds, verify that the position is unchanged, and resume playback.
4. Let the recording finish without touching the controls.
5. Verify that the play button is displayed again and the progress indicator returns to the beginning.
6. Tap the play button again and verify that playback starts at the beginning.

### Expected Result

- While paused, there is no sound and the playback position does not change.
- Playback resumes from the paused position.
- When the recording ends, the play button appears and the indicator returns to the beginning before it is tapped again. The next playback starts at the beginning.

---

## Viewing details of the selected photo

### Preconditions

- A conversation contains two distinct photos in known formats from MMS messages received at different times. Record the sender and receipt time from each message's details.

### Steps

1. Open a photo, then open the photo viewer menu > `Image details`.
2. Compare `From`, `Received`, and `Type` with the original MMS details and the photo format.
3. Close the details and swipe to the other photo.
4. Open `Image details` again and verify that the sender, receipt time, and format correspond to the second photo and its MMS.

### Expected Result

- The details for each photo show the sender, when the MMS was received, and the photo format. Swiping updates the details to the current photo.
- Closing the details does not close the viewer.

---

## Forwarding the selected photo from the photo viewer

### Preconditions

- An MMS with a subject, text, and several distinct photos has been received.
- The recipient's conversation has no draft.

### Steps

1. Open one photo from the received MMS.
2. Show the controls if necessary, open the photo viewer menu, and tap `Forward`.
3. Select a recipient. In the opened conversation, verify that the draft contains only the selected photo, without the original subject, text, or other attachments.
4. Send the MMS and open it on the recipient's device.
5. Return to the original conversation and verify that all photos, the subject, and the text of the original MMS are preserved.

### Expected Result

- The recipient receives only the selected photo, without the other photos, subject, or text of the original MMS.
- The original MMS remains intact.

---

## Sharing the selected photo with another app after swiping

### Preconditions

- The conversation contains several distinct photos.
- An app is available that can open a photo through the system `Share` menu.

### Steps

1. Open one photo.
2. Swipe to the next photo, wait for the transition to finish, and record which photo is displayed. If the controls are hidden, tap the photo to show them.
3. Tap `Share` and select the app.
4. Verify that the selected app receives one image matching the photo displayed after swiping. Do not publish or send it to external recipients.
5. Return to Messaging.

### Expected Result

- Only the photo displayed when `Share` is tapped is shared.
- The previous photo is not shared.
- The original message remains unchanged.

---

## Saving multiple photos from one MMS

### Preconditions

- An MMS with several distinct photos has been received.
- The photos have not yet been saved to the device. Record the files in `Pictures/Messaging`.

### Steps

1. Long-press the MMS to select it, open the selection menu, and choose `Save attachment`.
2. Wait for the result within the established observation period.
3. Open Files.
4. Open `Pictures/Messaging`, locate all new files, open each, and compare it with the original photos.
5. Verify that one new file exists for each original photo.
6. Return to Messaging, open the original MMS, and verify that its content is unchanged.

### Expected Result

- All photos are saved as separate new files, can be opened, and match the originals.
- The original MMS content is unchanged.

---

## Saving an audio recording outside Messaging

### Preconditions

- A separate test conversation contains a received MMS with a recognizable audio recording. Record the files in `Music/Messaging` or note that the folder does not exist yet.

### Steps

1. Long-press the MMS to select it, open the selection menu, and choose `Save attachment`. Record the text of the save result message.
2. Find the new audio file in Files in `Music/Messaging` in shared internal storage.
3. Compare the recording with the original and verify that it can be played.
4. Return to the test conversation, delete the original MMS, confirm deletion, and wait for the message to disappear.
5. Reopen the saved audio in Files. Verify that it is still available and plays unchanged after the MMS is deleted.

### Expected Result

- The saved audio is in `Music/Messaging`, matches the original recording, and can be played.
- Deleting the MMS does not delete the saved file.

---

## Hiding and showing viewer controls and system bars

### Preconditions

- A one-to-one conversation contains several distinct photos. Before opening a photo, record the appearance of the status and navigation bars.
- A photo is open in the normal viewer mode with Messaging controls visible. Prepare a separate conversation containing exactly one downloaded photo.

### Steps

1. Tap the photo once to enter full-screen mode.
2. After the transition, verify that the viewer controls and page indicator are hidden.
3. Verify that the status and system navigation bars are hidden unless revealed by a system gesture.
4. Tap the photo again. Open the photo viewer menu > `Image details`, compare the details with the MMS containing the photo, and close the details.
5. Enter full-screen mode again and use Back. If Android first reveals the system bars, use Back again. Do not exit full-screen mode by tapping the photo.
6. In the original conversation, compare the system bars with their appearance before viewing. Reopen the same photo and verify that the viewer controls are visible.
7. Close the viewer and return to the conversation list.
8. Open the conversation with one photo and tap it.
9. Verify that the page indicator is absent in both normal and full-screen modes.

### Expected Result

- The controls hide and reappear without changing the photo.
- The details correspond to the displayed photo.
- After exiting, the system bars in the conversation return to their normal appearance without restarting Messaging. The same photo reopens in normal mode with the controls visible.

---

## Closing image details without leaving the viewer

### Preconditions

- The conversation contains several photos, one of which is open in the viewer.

### Steps

1. Open the photo viewer menu and select `Image details`.
2. Use the system Back button or Back gesture.
3. Verify that the same photo remains open.
4. Swipe to another photo, wait for the transition, and open `Image details` again.

### Expected Result

- Back closes only the details; the same photo remains open. After swiping, the details correspond to the photo currently displayed.

---

## Saving the selected photo from the photo viewer

### Preconditions

- A downloaded MMS contains several distinct photos. Record the files in `Pictures/Messaging` and confirm that copies of the photos are not already there.

### Steps

1. Open a photo, swipe to another, and wait for it to be displayed. Record which photo is open.
2. Show the controls if hidden. Tap `Save` in the viewer and wait for the photo to be saved.
3. Open `Pictures/Messaging` in Files. Find the new file, open it, and compare its image with the selected photo.
4. Verify that files for the other photos have not appeared.
5. Return to the conversation and verify that the original MMS contains all its previous attachments.

### Expected Result

- Only the photo displayed when `Save` is tapped is saved. The new file opens and contains the selected image.
- Other photos are not saved by this action.
- The original MMS retains all attachments.

---

## Opening and playing the correct video from an MMS

### Preconditions

- The conversation contains two fully downloaded MMS messages with different short videos in a supported format. The beginning and end of each video are visibly distinct. If the videos include sound, prepare different audio tracks.
- A compatible video player is installed. Check the source videos in it and record the available controls. The conversation contains a text draft without new attachments. Record the history and draft text.

### Steps

1. Open the first video from its MMS, compare it with the first sample, and play it to the end.
2. Test the available player features: pause, resume, seek, and restart playback.
3. Verify that playback resumes from the paused position, seeking changes the position, and restarting begins from the start of the video, for features supported by the player.
4. Return to Messaging using Back. Open and play the second video, compare it with the second sample, and return.
5. Compare the conversation, both MMS messages, and draft text with their initial state. Reopen the first video.

### Expected Result

- Each attachment opens the corresponding video with the expected image and sound, if present. The videos are not substituted for each other.
- Available playback controls work. A missing feature in an external player is not a Messaging defect.
- Back returns to the same conversation. Both MMS messages and the draft text remain unchanged, and no additional message is sent.

---

## Stopping audio playback when leaving a conversation

### Preconditions

- Two conversations each contain a downloaded MMS audio recording. The recordings begin with different phrases. The first is long enough to leave the conversation before it ends. Neither recording is playing.

### Steps

1. Open the first conversation and start playback. Verify that the expected phrase is heard and the playback indicator moves.
2. While the first recording is playing, return to the conversation list. Verify that sound stops before the recording ends, then open the second conversation.
3. Start the second recording and check its phrase. Pause it and return to the first conversation.
4. Verify that the first recording has not resumed automatically. Start it once, verify that it plays from the beginning, and pause it.

### Expected Result

- Leaving the first conversation stops its recording. Only the second conversation's own recording plays there.
- On returning to the first conversation, the recording is not playing. Starting it manually plays it from the beginning.

---

## Dismissing the photo viewer with a downward swipe and canceling a short gesture

### Preconditions

- A conversation contains an MMS with two fully downloaded, easily distinguishable photos. Identify the conversation and the second photo.
- The device is in portrait orientation. Start gestures on the photo away from the screen edges.

### Steps

1. Open the second photo at its original scale. Verify that the viewer controls are visible.
2. Drag the photo downward from the middle until it starts moving, then release before completing a long swipe.
3. Zoom into the same photo enough to move it downward. Drag it down and release, then use a two-finger gesture to restore the original scale.
4. At the original scale, perform a long downward swipe on the photo and release. Verify that the original conversation opens.
5. Tap the same attachment and verify that the second photo opens again.

### Expected Result

- After a short gesture, the photo returns to its position. The second photo remains open.
- Dragging a zoomed photo downward moves it without closing the viewer or changing photos.
- A long downward swipe at the original scale closes the viewer and returns to the same conversation.
- Reopening the second attachment displays the same photo. Both attachments remain unchanged.

---

## Matching the blurred background to the displayed photo when swiping

### Preconditions

- A conversation contains several consecutive downloaded photos with clearly different colors. At the original scale, a blurred background is visible around the photo. Do not change screen orientation.

### Steps

1. Open the first photo and wait for the background transition to finish. Record the photo and background color.
2. Begin a horizontal swipe toward the next photo and move your finger back before the page changes. Verify that the original photo and its background are restored.
3. Swipe between adjacent photos in both directions, waiting for each transition to finish. Compare the displayed photo, background, and active page indicator dot if visible.
4. Swipe rapidly through several photos, stop on a chosen image, and wait for the transition within the established observation period.
5. Verify that the background matches the last photo, not an earlier one.

### Expected Result

- Canceling a swipe leaves the original photo displayed and restores its background. The active page indicator dot corresponds to the displayed photo when visible.
- After normal or rapid swiping finishes and loading completes, the background matches the selected photo. While a thumbnail is unavailable, a transitional blended background, temporary previous background, or theme background is acceptable.
- After closing the viewer, messages and photos remain available.

---

## Extra Coverage

### Maximum photo zoom and returning to the original scale

#### Preconditions

- A conversation contains a downloaded photo with two distinct marks near the center that remain visible when zoomed in. Do not change the orientation or display area size.

#### Steps

1. Open the photo at its original scale, take a screenshot, and measure the distance between the central marks.
2. Spread two fingers near the center of the photo until maximum zoom is reached. Take a screenshot and measure the distance between the same marks.
3. Try to zoom in further. Measure the distance again and verify that it no longer increases.
4. Pan the zoomed photo to the boundary in each direction and verify that it cannot move farther.
5. Pinch with two fingers to restore the original scale.
6. Close and reopen the photo.

#### Expected Result

- At maximum zoom, the distance between the marks is five times the original distance, allowing for measurement rounding. Spreading fingers further does not increase it.
- The zoomed photo can be panned within the allowed boundaries.
- Zooming out returns the photo to its original scale and centers it.
- Reopening the photo displays it without zoom.

---

### Canceling photo sharing without leaving the viewer

#### Preconditions

- A downloaded MMS contains several distinct photos. One is open in the viewer with its controls visible and the `Share` action available.

#### Steps

1. Tap `Share`.
2. Dismiss the system share menu using Back without selecting an app.
3. Verify that the same photo is open. Open `Image details` from the photo viewer menu and verify that the details correspond to the original photo.

#### Expected Result

- After canceling, the same photo remains open.
- The details correspond to the selected photo.
- Canceling does not share the photo with another app. The original photo remains available in Messaging.

---

### Zooming around an off-center detail in a photo

#### Preconditions

- A conversation contains at least two downloaded photos. The test photo has clearly visible details near its center and edges, with enough space to zoom around an off-center detail.

#### Steps

1. Open the photo at its original scale. Place two fingers around the chosen off-center detail. Spread them while keeping the detail approximately midway between the fingers.
2. On the zoomed photo, repeat the zoom gesture around another visible detail.
3. Pinch to return to the original scale.
4. Repeat zooming: first move one finger slightly over the photo, then place the second finger and spread both without substantially shifting their midpoint.
5. Return to the original scale and swipe to the next photo.

#### Expected Result

- Unless movement is constrained by an image boundary, the chosen detail remains approximately between the fingers while zooming.
- The photo does not move toward the center solely because the fingers are off-center. Both gesture variants zoom the photo, hide the viewer controls, and leave the viewer open.
- At the original scale, the photo is centered again and swiping changes photos.

---

### Panning and zooming a photo in one gesture

#### Preconditions

- A downloaded photo contains clearly visible details throughout the image.

#### Steps

1. Open the photo and zoom in.
2. Move both fingers in the same direction while increasing or decreasing the distance between them.
3. Verify that the selected detail grows or shrinks and moves with the fingers.
4. Pan the photo toward an edge until it cannot move farther.
5. Restore the original scale.

#### Expected Result

- The detail changes size and moves with the fingers within the permitted pan range.
- Panning stops at the boundary rather than continuing indefinitely.
- At the original scale, the pan offset is reset.

---

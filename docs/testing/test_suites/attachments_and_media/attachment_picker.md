# Attachment Picker

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Removing a newly selected photo while preserving a draft

### Preconditions

- The conversation contains a draft with text and a photo. Prepare two more distinct photos. All three fit within the MMS limits.
- The media picker and `Add another photo or video` action are available.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video`, and select the second photo.
2. Wait for the attachment review to open. Without swiping, verify that the second photo is displayed.
3. Confirm that the second photo is displayed. Tap `Remove attachment` and verify that the first photo is displayed.
4. Tap `Add another photo or video`, select the third photo, and verify that it opens without swiping. Confirm that it is the third photo, tap `Remove attachment`, and verify that the first photo is displayed again. Close the media picker, return to the conversation list, and reopen the draft.

### Expected Result

- The second photo is added without a separate confirmation. Each new selection opens the selected photo.
- After each removal, the first photo is displayed. Only that photo and the original text remain in the reopened draft. No message is sent.

---

## Removing a saved attachment after restarting Messaging

### Preconditions

- A conversation contains a saved draft with recorded text and at least two easily distinguishable photos.

### Steps

1. Close and relaunch Messaging.
2. Open the conversation with the draft.
3. Verify that the original text and all photos are preserved.
4. Choose one photo, note which one it is, and remove it.
5. Wait for its thumbnail to disappear.
6. Open one of the remaining photos and close the viewer.
7. Return to the conversation list and reopen the conversation. Verify that the removed photo has not reappeared and the other attachments and text are preserved.

### Expected Result

- The text and all other photos are preserved.
- The removed photo does not reappear when the conversation is reopened.

---

## Removing and adding the same photo again

### Preconditions

- A conversation is open with text and a subject but no attachments.
- Prepare four distinct photos available in the same media picker. The MMS limits allow all four photos to be attached.

### Steps

1. Add three distinct photos using `Choose media`. Wait for them to be added and verify that all three are displayed in the attachment review.
2. Record the order of the three photos in the attachment review.
3. Open the middle photo, tap `Remove attachment`, and verify that only the two intended photos remain in their original order.
4. Tap `Add another photo or video`, select a different unused photo, and wait for it to appear alongside the remaining two photos.
5. Tap `Add another photo or video` again and select the previously removed photo.
6. Verify that each of the four photos appears once.
7. Record the order of the four photos. Close the media picker, return to the conversation list, and reopen the conversation. Verify that all four photos, their order, the text, and the subject are preserved.

### Expected Result

- Only the selected photo is removed.
- Both new and previously removed photos can be added.
- Each of the four photos appears once after reopening. Their order, the text, and the subject are preserved.

---

## Closing the attachment review without removing the selected photo

### Preconditions

- The conversation contains a text draft. A photo is available. If Android supports both gesture and three-button navigation, test Back in both modes. Restore the original navigation mode afterward.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, choose the photo in the built-in picker, and wait for it to appear in the attachment review.
2. Tap `Close media picker`. Do not remove the attachment or tap Send.
3. Verify that the original text and photo remain in the draft. Reopen the attachment review for this draft. Dismiss the keyboard if it is open. Do not open the full-screen photo viewer. Use Back once.
4. Verify that the same conversation is open and the text and photo are preserved.

### Expected Result

- The close button and Back dismiss the attachment review, not the conversation. The selected photo and original text remain in the draft.
- No message is sent.

---

## Removing the only photo from the attachment review

### Preconditions

- The conversation contains a text draft without attachments. An easily recognizable photo is available.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, choose the photo in the built-in picker, and wait for the attachment review to open.
2. Tap `Remove attachment` in the attachment review.
3. Wait for the review to close and the camera or media selection screen to reopen.
4. Tap `Close media picker`.
5. Verify that the draft text is preserved and the photo has been removed.

### Expected Result

- The only photo is removed and its review closes.
- The draft text is preserved. The removed photo is no longer part of the message.

---

## Closing the media picker before selecting another file

### Preconditions

- A conversation contains a saved draft with text, a subject, and one photo. Another photo is available in the built-in media picker.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, and verify that the original photo is displayed in the attachment review.
2. Tap `Add another photo or video`.
3. Browse the available photos without selecting any. Tap the button to close the media picker.
4. Verify that the text, subject, and original photo remain in the draft. Return to the conversation list and reopen the conversation.

### Expected Result

- No new photo is added and no message is sent. The original text, subject, and photo remain unchanged after reopening.

---

## Sending a gallery photo, a camera photo, and recorded audio in one MMS

### Preconditions

- Camera and microphone permissions are granted. The MMS limits allow two small photos and a short audio recording.
- A one-to-one conversation contains a text draft without attachments. Prepare a photo available in the media picker.

### Steps

1. Tap the attachment button (plus icon), select `Choose media`, select the prepared photo, and wait for the attachment review to open.
2. Tap `Add another photo or video`, photograph a different subject, and wait for both photos to appear in the attachment review.
3. Tap `Close media picker`.
4. Tap the attachment button (plus icon) and select `Record audio`.
5. Wait for the timer to start, speak a phrase, stop recording, and wait for the audio attachment to appear.
6. Verify that the text is preserved. Open both photos and play the recording. Return to the conversation list and reopen the conversation. Verify that the text and all three attachments are preserved.
7. Tap Send once. On the recipient's device, wait for the MMS to download, compare the text, open both photos, and play the audio.

### Expected Result

- The gallery photo, camera photo, playable audio recording, and original text remain in the draft, including after reopening the conversation.
- The recipient receives one MMS containing the original text, both photos, and the recording of the spoken phrase. No attachments are missing or added unexpectedly.

---

## Extra Coverage

### Recovering a draft after selecting a damaged or unreadable image

#### Preconditions

- A saved draft contains text, a subject, and a valid photo. Prepare a second valid photo.
- Establish an observation period based on the preparation time of valid photos of similar size. Prepare separate variants: an empty file, a truncated JPEG, an inaccessible URI, and a JPEG with valid pixels but damaged EXIF data that has not been normalized by the provider. Also prepare an unsupported file format and a photo whose extension does not match its MIME type or content. Confirm each file's properties.

#### Steps

1. Tap the attachment button (plus icon), select `Choose media`, tap `Add another photo or video`, and select the prepared file.
2. Wait for the file to be added or an error to appear within the established observation period. Verify that Messaging does not freeze. If an attachment appears, try to open it. For unsupported formats and mismatched extensions, record separately whether the file is filtered out, rejected, or decoded successfully.
3. Close the picker. Remove the damaged file if it was added.
4. Verify that the original text, subject, and valid photo remain in the draft.
5. Add the second valid photo in the same way, wait for it to be ready, and open it. Return to the conversation list and reopen the draft.

#### Expected Result

- Messaging does not crash or freeze. The original draft is preserved. A file that could not be prepared is not presented as a successfully prepared attachment.
- A JPEG with valid pixels may open despite damaged EXIF data; a mismatched extension alone does not establish corruption.
- An added damaged file can be removed. Both valid photos open after reopening, and the original text and subject are preserved.

---

### Reaching the independently configured media selection limit

#### Preconditions

- Use a system media picker with a known limit P (at least two files). P is the maximum number of files that can be selected at once. The picker allows multiple items to be selected before they are passed to Messaging. The Messaging attachment limit is tested separately.
- The conversation contains a text draft without attachments. Prepare at least P + 1 distinct small images. The Messaging attachment limit allows at least P + 1 images and does not interfere with this test.

#### Steps

1. Open the media picker.
2. Select P - 1 images without confirming the selection.
3. Verify that the intended images are selected and their count is P - 1.
4. Select the Pth image.
5. Try to select one more image.
6. Verify that the number of selected images does not exceed P.
7. Record whether the additional image is rejected or replaces an earlier selection.
8. If the additional image is rejected, deselect one selected image and select the previously rejected image. If a replacement occurred, keep the resulting selection. Confirm the selection and verify that the attachment review displays the final set of selected images.
9. Verify that only the selected images appear in the draft and the text is unchanged.
10. Return to the conversation list and reopen the draft.
11. Verify that the text and attachments are preserved.

#### Expected Result

- The picker does not exceed its documented limit. The final selection can be identified before confirmation. Behavior at the limit matches the documentation of the picker under test.
- Messaging receives the final permitted set without extra attachments. The original text is preserved after reopening.

---

# Drafts

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Attempting to send an empty or whitespace-only message

### Preconditions

- Open a one-to-one conversation where messages can be sent. Record the message count and text. The draft has no subject or attachments, and no attachment processing or audio recording is in progress.

### Steps

1. Clear the compose field and verify that the microphone button appears beside it.
2. Enter three spaces and verify that the send button does not appear.
3. Clear the field, press the line break key twice, and verify that the microphone button is still displayed.
4. Return to the list and reopen the conversation. Verify that the send button has not appeared and the history is unchanged. Do not tap the microphone.

### Expected Result

- An empty field or a field containing only spaces or line breaks shows the microphone button instead of the send button. The message cannot be sent.
- The history is unchanged and no new outgoing message appears.

---

## Moving a draft to a group conversation

### Preconditions

- There is a one-to-one conversation and an existing group conversation with the same recipient and one additional contact. Neither conversation has a draft.

### Steps

1. In the one-to-one conversation, enter text, add a subject, and attach a photo.
2. Open the conversation overflow menu and select `Add people`.
3. Select the second participant and confirm with `Add people`.
4. Verify that the existing group opens with the expected participants and that its draft contains the transferred text, subject, and photo.
5. Return to the conversation list and open the one-to-one conversation. Verify that its draft is gone and its messages remain.
6. Open the group conversation and open the draft photo.

### Expected Result

- The entire draft moves to the group conversation.
- The one-to-one conversation history is unchanged.
- The photo can be opened. No messages are sent automatically.

---

## Merging drafts when adding a participant to an existing group

### Preconditions

- Use a one-to-one conversation and a group with two recipients: the same recipient and one other contact. Neither has a draft. Prepare two different photos that can fit in one MMS. Record each conversation's history.

### Steps

1. Create a group draft with text, a subject, and one photo. Return to the list, reopen the group to verify that the draft is saved, and return to the list again.
2. Create a draft in the one-to-one conversation with different text, subject, and photo.
3. Replace the one-to-one draft's text and subject with distinguishable new values. Without leaving the conversation, open the overflow menu, select `Add people`, select the missing participant, and confirm with `Add people`.
4. Wait for the existing group to open.
5. Verify that the group draft contains the merged text and subject and both photos in the expected order. Do not send it. Return to the list and open the one-to-one conversation. Verify that its draft is gone and its history is unchanged.
6. Return to the list and reopen the group. Verify that the text and subject are preserved in the same order. Open each photo in turn, returning to the draft between photos.
7. Return to the list, open the one-to-one conversation, and verify that its old draft has not returned.

### Expected Result

- The previous group text appears first, followed on a new line by the final text from the one-to-one draft, without its intermediate version.
- The previous group subject appears first, followed by a space and the final subject from the one-to-one draft, without its intermediate version.
- The group draft's original photo appears first and the one-to-one draft's photo appears second.
- Both photos can be opened after reopening. The merged draft exists only in the group. The old draft does not reappear, and neither history has a new outgoing message.

---

## Merging drafts with the same text and subject

### Preconditions

- Use a one-to-one conversation and a group with two recipients: the same recipient and another contact. Both have saved drafts with identical text and subject and no attachments.

### Steps

1. In the one-to-one conversation, open the overflow menu, select `Add people`, select the second participant, and confirm with `Add people`.
2. Wait for the existing group to open.
3. Verify that the group draft contains the text and subject once each.
4. Return to the list and open the one-to-one conversation. Verify that the draft is gone.

### Expected Result

- The text and subject appear once each in the group draft, without duplication.
- The one-to-one conversation no longer has a draft.

---

## Editing one draft without changing another

### Preconditions

- Use two conversations with existing histories and empty, editable compose fields. Record each conversation's history.

### Steps

1. Enter text in the first conversation and return to the list.
2. Open the second conversation, enter different text, and return to the list.
3. Reopen the first conversation and replace its draft with text that differs from both original drafts.
4. Return to the list and reopen the second conversation. Verify that its original draft and history are unchanged. Return to the list and reopen the first conversation. Verify that the new text is saved in the draft and the history is unchanged.

### Expected Result

- The second conversation retains its original draft.
- The first conversation retains the edited draft.
- Neither draft is sent.

---

## Keeping a draft when receiving SMS and MMS

### Preconditions

- In the device Owner profile, a one-to-one conversation with an unblocked number is open and has an empty compose field. Record the history. Prepare different photos for the draft and incoming MMS. SMS and MMS reception work and `Auto-retrieve` is on. No unrelated messages arrive during the test.

### Steps

1. Create a draft with text, a subject, and one photo.
2. Return to the list and note the text and label shown for the conversation with the draft.
3. From the other participant's device, send an SMS to the test device without opening the conversation in Messaging.
4. From the same device, send an MMS with the other photo. Do not open the conversation until downloading finishes within the established observation period.
5. Before opening the conversation, verify that its row still shows the recorded draft text and is marked unread.
6. Open it and verify that the draft text, subject, and photo are unchanged and both new messages appear in the history.
7. Remove the draft text, subject, and photo. Return to the list and wait for the row to update.
8. Verify that the row now shows the latest incoming MMS. Reopen the conversation and verify that both incoming messages remain and the compose field is empty.

### Expected Result

- The original draft text, subject, and photo are preserved.
- Both new messages appear in the conversation history.
- While the draft exists, the list shows its preview and incoming messages mark the conversation unread until it is opened. The incoming MMS photo does not replace the draft photo.
- Clearing the draft makes the preview show the latest incoming MMS. Both incoming messages remain in the history.

---

## Tapping the send button repeatedly

### Preconditions

- A one-to-one conversation is open with an empty compose field. Record its history. Prepare short text that can be sent as an SMS.

### Steps

1. Enter the message text once.
2. Quickly tap the send button up to three times without entering the text again. If the microphone button replaces it, do not tap the microphone.
3. Verify that the history contains only one new outgoing SMS, the compose field is empty, and the recipient receives exactly one SMS with the entered text within the established observation period.

### Expected Result

- The history contains one new outgoing SMS.
- The recipient receives it once.
- The compose field is empty.


---

## Creating, editing, clearing, and sending a draft

### Preconditions

- A one-to-one conversation contains an incoming SMS and no draft. No new messages arrive during the test.

### Steps

1. Enter text and return to the main conversation list. Verify that the row shows the draft text and `Draft` instead of the time.
2. Open the conversation and verify that the text is preserved.
3. Edit the text and return to the list. Verify that the updated draft text is displayed.
4. Open the conversation, clear the text, and return to the list. Verify that it shows the original SMS and its time.
5. Open the conversation and verify that the compose field is empty.
6. Enter different text and send it as SMS.
7. Verify that the recipient receives one SMS with that text, the original SMS remains in the conversation, and one outgoing reply has appeared.

### Expected Result

- The draft is saved and updates after editing.
- Clearing the text removes the `Draft` indicator.
- After sending, the compose field is empty and the message is not duplicated.

---

## Restoring drafts with text, a subject, and photos after relaunch

### Preconditions

- A conversation is open with saved history and an empty compose field. MMS sending works. Record its history before each variant. Prepare two different photos, short text that stays SMS without a subject or attachments, and a nonempty subject.

### Test Data

- Run each combination: text only; subject only; photo only; text and subject; text and two photos; text, subject, and two photos.

### Steps

1. Create a draft with the selected combination. Record its text, subject, attachments, and whether the `MMS` indicator is visible.
2. Return to the list, reopen the conversation to verify the saved draft, then return to the list again.
3. Open Android's recent apps, swipe away the Messaging card, and relaunch Messaging.
4. Open the conversation. Compare its text, subject, attachments, and history with the recorded data. Verify that the `MMS` indicator is absent for text only and visible with a subject or photo. Open each attached photo in turn. Clear the draft before the next variant.

### Expected Result

- Each draft is restored with the exact combination of text, subject, and photos, with no extra contents.
- Each added photo opens. A text-only draft remains SMS; a nonempty subject or photo makes the `MMS` indicator appear.
- No new outgoing message from the draft appears in the history.

---

## Sending one draft while keeping another

### Preconditions

- Use two one-to-one conversations with empty compose fields and access to both recipients' devices. Record both histories. Prepare short SMS text for the first, and different text and a suitable MMS photo for the second.

### Steps

1. Create a short text draft in the first conversation and return to the list. Create a draft with the other text and the photo in the second conversation, then return to the list.
2. Open the first conversation and send the SMS.
3. Verify that the SMS arrives once, the first conversation's compose field is empty, and the outgoing message appears in its history.
4. Return to the list and open the second conversation. Verify that its draft text and photo are unchanged.
5. Remove the photo, return to the list, and reopen the second conversation. Verify that only the text remains, no new outgoing message appears, and the second recipient receives nothing.

### Expected Result

- The first recipient receives one SMS and the first compose field is empty.
- The second draft retains the text and photo until the photo is removed. The text remains after removal.
- Nothing is sent to the second recipient.

---

## Canceling participant addition with a draft present

### Preconditions

- A one-to-one conversation is open with an empty compose field. Both recipients' devices are available. Prepare a photo within the selected SIM's MMS size limit. Record both recipient numbers and verify that MMS can be sent and received.

### Steps

1. Create a draft with text, a subject, and a photo.
2. Select `Add people` from the overflow menu and choose another recipient.
3. Use Android Back without confirming recipient selection.
4. Return to the original one-to-one conversation if needed. Verify that the recipient, draft text, subject, and photo are unchanged.
5. Send the MMS. On both recipient devices, verify that only the original recipient receives it.

### Expected Result

- Without recipient selection confirmation, the draft does not move to the group.
- Its text, subject, and photo remain in the original one-to-one conversation.
- Only the original recipient receives the message.

---

## Editing a photo caption after restoring a draft

### Preconditions

- A one-to-one conversation has a saved draft with message text and two different photos with different nonempty captions. The recipient's device is available and MMS sending and receiving work. Record the text, photo order, and captions.

### Steps

1. Return to the list. Swipe Messaging out of Android's recent apps and relaunch it.
2. Open the conversation and verify that both photos are preserved. Use the attachment button (plus icon) and `Choose media` to open attachment review, and verify that each photo has its original caption.
3. Swipe to the second photo and replace its `Write a caption` text with a new caption different from both originals.
4. Close attachment review, return to the list, reopen the conversation, and reopen attachment review.
5. Verify that the first caption is unchanged and the second photo has the new caption.
6. Close attachment review and send the MMS from the conversation.
7. On the recipient's device, wait for the download. Verify that both original photos arrive and that the text contains the first caption, the new second caption, and the original message body, in order.

### Expected Result

- The first caption is unchanged.
- The second photo retains its new caption.
- The received MMS contains both photos and the first caption, new second caption, and original message text in order, separated by line breaks. The old second caption is absent.

---

## Removing an audio recording after it finishes processing

### Preconditions

- A one-to-one conversation allows composition and has a short draft that stays SMS. Messaging has microphone access and sufficient storage for recording. Establish the maximum observation period for audio processing. The draft has no subject or other attachments.

### Steps

1. Tap the attachment button (plus icon), select `Record audio`, speak for several seconds, and tap `Stop recording and attach audio`.
2. If `Finalizing audio` appears, verify that the recording has no remove button while processing.
3. Wait for the processed recording to appear among the attachments within the established observation period. Remove it with the attachment remove button, return to the list, and reopen the conversation. Verify that the recording is absent and the text is preserved.
4. Send the remaining text. On the recipient's device, verify that an SMS with that text and no audio arrives.

### Expected Result

- If `Finalizing audio` is visible, the processing recording has no remove button.
- The finished recording can be removed and does not reappear after reopening.
- The original text remains and is sent as SMS without audio.

---

## Keeping the compose field open while receiving SMS and MMS in the same conversation

### Preconditions

- In the device Owner profile, an unblocked one-to-one conversation is open and can send and receive messages. SMS and MMS reception work and `Auto-retrieve` is on. The other participant's device can send a text SMS and a photo MMS. Prepare a different photo for the draft.

### Steps

1. Create a draft with text, a nonempty subject, and the prepared photo. Leave the conversation open.
2. Send an SMS from the other device. Verify that it appears in the open conversation and that the draft's text, subject, and photo are unchanged.
3. Send an MMS with a different photo from the same other device. Do not close the conversation. Wait for download within the established observation period. Verify that both incoming messages appear and that the draft's text, subject, and photo do not change.
4. Return to the list and reopen the conversation. Verify that both received messages and the original draft remain. Do not send the draft.

### Expected Result

- Both incoming messages appear in the same history. They do not close the compose field or change the draft.
- The saved draft restores its original text, subject, and photo. The photo from the incoming MMS remains a separate attachment in the history.

---

## Extra Coverage

### Attempting to send while an audio recording is processing

#### Preconditions

- A one-to-one conversation is open with an empty compose field. Messaging has microphone permission and the device has sufficient space to record audio.
- The selected SIM and recipient support MMS. The recording must fit within the MMS size limit. Establish the maximum observation period for processing before testing.
- The processing state may be brief. Use a recording of normal length.

#### Steps

1. Enter text, tap `Add an attachment`, select `Record audio`, and speak for several seconds.
2. Tap `Stop recording and attach audio`. Verify that the send button is unavailable during `Finalizing audio`. Do not artificially slow down the app.
3. Wait for the attachment to finish processing within the established observation period. Verify that the send button becomes available and send the MMS.
4. Open the MMS on the recipient's device. Verify that the text matches what was entered and play the recording.

#### Expected Result

- The send button is unavailable while `Finalizing audio` is displayed, even if the draft contains text.
- After the recording is ready, the send button becomes available. The recipient receives an MMS with the entered text and playable audio.

---

### Keeping new draft text while the previous SMS is sending

#### Preconditions

- A separate one-to-one test conversation has an empty compose field and can send SMS. The recipient's device is available to check exact text and message count. Prepare two different short texts and copy the second for pasting.
- The test requires the send preparation state: after tapping send, the original text is still visible and the send button is temporarily unavailable, but the compose field remains editable. Carrier delivery delay alone does not establish this state.

#### Steps

1. Enter the first text and tap the send button once. Before the field clears, verify that the original text is still visible and the send button is temporarily unavailable.
2. While that state is visible, replace the compose text with the second text. Do not tap send again.
3. When sending finishes, verify that the history shows the first SMS and the compose field still contains the second text. Within the established observation period, verify that the recipient receives only the first SMS.
4. Return to the list and reopen the conversation. Verify that the draft contains the second text. Discard only this draft without sending it.

#### Expected Result

- The history contains one outgoing SMS with the first text and the recipient receives it once. The second text is not sent.
- The new text remains when the first SMS finishes sending and is preserved unchanged as a draft after reopening.

---

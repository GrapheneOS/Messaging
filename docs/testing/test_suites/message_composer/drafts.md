# Drafts

## Sending an empty or whitespace-only message

### Preconditions

- An individual conversation with existing history is open. The composer contains no subject or attachments.

### Steps

1. Clear the composer and check the send button.
2. Enter three spaces and check the send button.
3. Clear the composer and enter only two line breaks.
4. Return to the conversation list and reopen the conversation.

### Expected Result

- Sending is unavailable in all three cases.
- The history remains unchanged; no outgoing messages appear.

---

## Moving a draft to a group when adding a participant

### Preconditions

- There is an individual conversation with saved messages and an existing group with this recipient and another contact. The group has no draft.

### Steps

1. Create a draft with text, a subject and a photo in the individual conversation.
2. Tap `Add people` and add the second participant to open the existing group.
3. Check the group composer.
4. Open the original individual conversation.
5. Return to the group and open the photo.

### Expected Result

- The text, subject and photo have moved to the group draft.
- The original conversation no longer has a draft; its message history is preserved.
- The photo opens in the group.

---

## Merging drafts when adding a participant to an existing group

### Preconditions

- There is an individual conversation and a group containing this recipient and another contact.

### Steps

1. Create a draft with text, a subject and a photo in the existing group.
2. Create another draft with different text, subject and photo in the individual conversation.
3. In the individual conversation, tap `Add people` and add the missing participant of the existing group.
4. Check the merged group draft and reopen the individual conversation.

### Expected Result

- The previous group draft text appears first, followed by the individual conversation text on a new line.
- Both subjects are joined with a space.
- The group photo appears first, followed by the individual conversation photo.
- The individual conversation no longer has a draft.

---

## Merging drafts with identical text and subject

### Preconditions

- There is an individual conversation and a group with this recipient and another contact. Both contain a saved draft with identical text and subject and no attachments.

### Steps

1. In the individual conversation, tap `Add people` and add the second participant of the existing group.
2. Check the group composer.
3. Reopen the individual conversation.

### Expected Result

- The group draft displays the text and subject once, without duplicates.
- The individual conversation no longer has a draft.

---

## Editing a draft without changing another draft

### Preconditions

- Several conversations have message history but no drafts.

### Steps

1. Enter text in the first conversation and return to the list.
2. Enter different text in the second conversation and return to the list.
3. Open the first conversation and replace its text.
4. Open the second conversation, then the first.

### Expected Result

- The second conversation retains its original text.
- The first conversation retains the edited text.
- Neither draft is sent.

---

## Preserving a draft when receiving SMS and MMS

### Preconditions

- A conversation is open, and SMS and MMS reception is available.

### Steps

1. Create a draft with text, a subject and one photo.
2. Receive an SMS from the conversation participant.
3. Receive an MMS with a different photo from the same sender.
4. Return to the list and reopen the conversation.

### Expected Result

- The draft retains its original text, subject and photo.
- Both new incoming messages appear in the history.
- The incoming MMS photo does not replace the draft attachment.

---

## Repeated taps on the send button

### Preconditions

- A conversation with an available SMS recipient is open.

### Steps

1. Enter the message text once.
2. Quickly tap the send button three times without re-entering text.
3. Check the history and the received SMS on the second device.

### Expected Result

- The history contains one outgoing SMS.
- The recipient receives it once.
- The composer is cleared.

---

## Creating, editing, deleting and sending a draft

### Preconditions

- A conversation contains one incoming SMS and an empty composer. The recipient can receive SMS.

### Steps

1. Enter text and return to the list. Check the conversation preview and reopen it.
2. Replace the text, return to the list and reopen the conversation.
3. Delete all text and return to the list.
4. Open the conversation, check the composer, enter new text and send it.
5. Check the history and receipt on the second device.

### Expected Result

- After the first and second saves, the conversation preview and composer show the corresponding draft text; the history remains unchanged.
- After clearing, the composer is empty and the conversation preview shows the original SMS.
- After sending, the history contains the original SMS and one sent reply. The recipient receives it once and the draft is cleared.

---

## Restoring a draft with text, subject and photos after restart

### Preconditions

- A conversation has message history. MMS sending is available.

### Steps

1. Create a draft with text, a subject and two photos.
2. Return to the list.
3. Close Messaging from Recent Apps and launch it again.
4. Open the conversation, check the text and subject, and open both photos.

### Expected Result

- The text, subject and both photos are preserved.
- The photos open and the message type is MMS.
- No outgoing message from the draft appears in the history.

---

## Sending one draft while another exists

### Preconditions

- Several conversations have available recipients. SMS and MMS sending are available.

### Steps

1. Create a text draft in the first conversation and a draft with different text and a photo in the second.
2. Open the first conversation and send the SMS.
3. Check that the SMS is received.
4. Open the second conversation, check its draft, remove the photo and return to the list.

### Expected Result

- The first recipient receives one SMS; the first conversation's composer is empty.
- The second draft retains the text and photo until the photo is removed; the text remains afterward.
- No message is sent to the second recipient.

---

## Replacing a line in long multiline text

### Preconditions

- A conversation with an empty composer and no attachments is open.

### Test Data

- 20 lines: line 01, line 02, …, line 20 (each on a separate line). Replace the tenth line with `middle 🙂`.

### Steps

1. Paste the 20 lines from Test Data.
2. Scroll to the tenth line and replace its text.
3. Return to the conversation list and reopen the conversation.
4. Copy the entire text into a local text editor for comparison.

### Expected Result

- Exactly 20 lines are preserved.
- The tenth line contains middle 🙂.
- The other lines match the original content and order.

---

## Canceling addition of a participant when a draft exists

### Preconditions

- There is an individual conversation with a valid number and another available recipient.

### Steps

1. Create a draft with text, subject and photo.
2. Open `Add people` and select another recipient.
3. Press Back before confirming the recipient list.
4. Open the original conversation and check the draft.
5. Send the message and check both devices.

### Expected Result

- The draft does not move to the group before confirmation.
- Text, subject and photo are preserved in the original conversation.
- Only the original recipient receives the message.

---

## Editing a caption after restoring a draft

### Preconditions

- A conversation has a draft with two photos and different captions.

### Steps

1. Return to the list, close Messaging and launch it again.
2. Open the conversation and attachment preview.
3. Edit the caption of the second photo.
4. Return to the list and reopen the conversation.
5. Send the MMS and check the message text.

### Expected Result

- The first photo's caption remains unchanged.
- The second photo retains its new caption.
- The old caption of the second photo is absent from the sent MMS text.

---

## Attempting to send a message while an audio recording is being prepared

### Preconditions

- A conversation is open.
- Audio recording and MMS sending are available.
- After recording, the device displays `Finalizing audio` while preparing the attachment.

### Steps

1. Enter text and record audio.
2. Finish recording and check the send button while `Finalizing audio` is displayed.
3. Wait until the audio is ready and send the message.
4. Open the MMS on the recipient's device and play the audio.

### Expected Result

- Sending the audio is unavailable while it is being prepared.
- Once ready, the message with text and audio is sent, and the recipient can play the recording.

---

## Removing an audio recording while it is being prepared

### Preconditions

- A conversation containing a text draft is open.
- Audio recording is available. After recording, `Finalizing audio` is visible while the attachment is prepared.

### Steps

1. Record audio and stop recording.
2. Remove the audio attachment while `Finalizing audio` is displayed.
3. Wait until preparation finishes and check the draft.
4. Send the remaining text and check the received message.

### Expected Result

- The removed recording does not reappear.
- The text is preserved and sent without audio.

# Forward

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Forwarding an MMS with a subject and photo

### Preconditions

- A conversation contains a downloaded MMS with text, a subject, and a photo. The recent conversations list contains another recipient without a draft.

### Steps

1. Long-press a blank area beside the MMS to select it.
2. Open the selection overflow menu and choose `Forward`.
3. Long-press the recipient and tap `Next`.
4. Verify that the text and photo are unchanged and the subject starts with `Fwd:`.
5. Tap `Send Message` and check the subject, text, and photo on the recipient's device.
6. Verify that the original MMS is unchanged.
7. Repeat with an MMS whose subject is `Fwd: Photo`. Verify that the preview and received MMS both show `Fwd: Fwd: Photo`.

### Expected Result

- Forwarding adds `Fwd:` to the MMS subject. A subject of `Fwd: Photo` becomes `Fwd: Fwd: Photo`.
- The text and photo are preserved.
- The recipient receives the MMS with the expected subject. The original MMS is unchanged.

---

## Forwarding an SMS to multiple recipients

### Preconditions

- There is an incoming SMS with text short enough for one segment on the selected SIM.
- Use at least two recipient devices with different numbers and the original sender's device. Each recipient has a one-to-one conversation in the recent list, and their numbers differ from the sender's. SMS sending and receiving work. Record the latest messages in those conversations.

### Steps

1. Long-press beside the SMS outside the selectable text, then choose `Forward` from the selection overflow menu.
2. Long-press the first recipient in `Recent conversations`, then tap the second one-to-one conversation. Do not select the original sender.
3. Tap `Next`. Verify that the preview shows both recipients and the original text. Tap `Send Message`.
4. Within the established delivery observation period, check the SMS history on both recipients' devices and the original sender's device. Verify that each selected recipient receives exactly one SMS with the original text and the sender does not receive it. Return to the source conversation and verify that the original SMS remains.

### Expected Result

- Each selected recipient receives exactly one SMS with the original text.
- The original sender does not receive the forward unless selected.
- The original SMS is preserved.

---

## Forwarding an MMS with multiple photos to different recipients

### Preconditions

- A conversation contains a fully downloaded incoming MMS with text and several different photos. Each photo opens.
- At least two recipient devices support MMS and have existing one-to-one conversations. MMS sending and receiving work and the message fits the size limit. The original MMS can be deleted.

### Steps

1. Long-press beside the MMS and choose `Forward` from the selection overflow menu. Long-press the first one-to-one conversation and tap the second.
2. Tap `Next`. Verify that the preview shows both recipients, the original text, and all photos.
3. Tap `Send Message`.
4. Wait for the MMS to download on each recipient's device.
5. Compare the received text, photo count, and photo contents with the original MMS. Open all photos in turn.
6. On the test device, open the source conversation, select the original MMS, tap `Delete`, and confirm. Verify that the message disappears.
7. Open the photos again on the recipients' devices.

### Expected Result

- Each recipient gets the original text and all photos.
- The received photos still open after the original MMS is deleted.

---

## Forwarding an MMS without a subject

### Preconditions

- A conversation contains a downloaded MMS with text, a photo, and no subject. The other recipient's conversation has no draft.

### Steps

1. Long-press a blank area beside the original MMS to select it.
2. Choose `Forward` from the selection overflow menu.
3. Tap the recipient once.
4. Verify that the draft contains the original text and photo without a subject.
5. Send the MMS and verify the text, photo, and absence of a subject on the recipient's device.
6. Forward the same MMS again, this time long-pressing the recipient and tapping `Next`.
7. Verify that the preview shows the original text and photo with no subject.
8. Tap `Send Message` and check the received MMS.
9. Verify that the original MMS is unchanged.

### Expected Result

- Both forwarding methods preserve the text and photo.
- Neither a subject nor the `Fwd:` prefix is added.
- The source MMS remains unchanged.

---

## Canceling a forward after selecting multiple recipients

### Preconditions

- A conversation contains a short incoming SMS whose text does not appear in the recipients' histories. Use at least two recipient devices with distinct numbers other than the original sender's, each with an existing one-to-one conversation. SMS delivery works. Record the latest messages in the recipients' conversations.

### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Long-press one one-to-one conversation, tap another, and tap `Next`.
3. Verify that the preview shows both recipients.
4. Return from the preview to recipient selection and deselect both recipients. Use Android Back to return to the source conversation without tapping `Send Message`.
5. Within the established delivery observation period, verify that the source SMS remains, the histories contain no new outgoing messages with its text, and neither recipient receives the SMS.

### Expected Result

- The source message is preserved.
- No new outgoing message is created and the previously selected recipients receive nothing.

---

## Reopening the forwarding preview and canceling after editing text

### Preconditions

- The source conversation contains an SMS to forward. A separate recipient's device is available and has an existing one-to-one conversation. Record the latest messages in both conversations and the source SMS text. Prepare new short text that sends as SMS and has not been received by that recipient.

### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Long-press the recipient's conversation and tap `Next`. Verify that the preview shows the intended recipient.
3. Replace the original text with the short test phrase and verify that the edit is visible.
4. Use Android Back to return to recipient selection without exiting forwarding. Verify that the recipient is still selected. Without changing the selection, tap `Next` again and verify that the preview still shows the edited text.
5. Return to recipient selection, deselect the recipient, and use Back to exit forwarding without sending.
6. Verify that both histories are unchanged and that the recipient does not receive either the original or edited text within the established delivery observation period.

### Expected Result

- Returning to recipient selection keeps the same recipient selected. Reopening the preview shows the edited text.
- Exiting without sending does not add an outgoing message. The recipient receives neither the original nor edited text.
- The source SMS is unchanged. Only edit persistence before fully exiting forwarding is tested.

---

## Forwarding edited text to multiple recipients

### Preconditions

- A conversation contains a received or successfully sent SMS with text. Use at least two recipient devices with different numbers and existing one-to-one conversations. Record the original text and prepare different short text. Both fit in one SMS segment on the selected SIM.

### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Long-press the first one-to-one conversation, tap the other, and tap `Next`. Verify that the preview lists both recipients.
3. Replace the text with the prepared phrase. Verify that it is displayed and tap `Send Message`.
4. Verify that each recipient receives exactly one SMS with the edited text. On the test device, return to the source SMS and compare it with the recorded text.

### Expected Result

- Each recipient receives exactly one SMS with the edited text.
- The original text is not sent instead of the edited text.
- The source SMS is unchanged.

---

## Forwarding an SMS to a conversation with a draft

### Preconditions

- One conversation contains an SMS to forward. A second conversation has a saved draft with different text, a subject, and a photo. Use a draft that can be overwritten.

### Steps

1. Long-press a blank area beside the source SMS to select it.
2. Choose `Forward` from the selection overflow menu.
3. Tap the conversation with the draft once.
4. Verify that the compose field shows the forwarded text and the previous subject and photo are absent.
5. Return to the conversation list without sending and reopen the destination conversation.
6. Verify that the forwarded text remains, the history is unchanged, and the recipient has not received a new SMS.
7. Send the forwarded text and verify that the recipient receives one SMS.
8. Open the source conversation and verify that the source SMS is unchanged.

### Expected Result

- The destination conversation opens with the forwarded text without the old subject or photo.
- Leaving without sending saves the new draft and does not send it automatically.
- Sending explicitly delivers one SMS to the recipient.
- The original message and previous history are unchanged.

---

## Expanding and collapsing Recent conversations without losing the selection

### Preconditions

- The list contains more than 20 unpinned, unarchived conversations with messages. It includes an SMS recipient outside the first five conversations. Keep the list order stable by avoiding new messages or other changes during the test.
- An SMS is available to forward.
- The recipient's conversation is in positions 6 through 20 of the full recent list.

### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Record which conversations appear in the initial `Recent conversations` list and its count. Verify that it shows no more than five rows and offers `Show more`.
3. Tap `Show more` and verify that the list expands. Long-press the prepared recipient from positions 6 through 20.
4. Tap `Show more` until `Show less` appears.
5. After each tap, verify that the list expands and `Show less` does not appear while conversations are still hidden.
6. Tap `Show less` and verify that the list collapses but the recipient remains selected.
7. Expand the list again until the selected conversation appears. Verify that it remains selected, tap `Next`, and verify that it is the only recipient in the preview. Send the SMS and verify that the recipient receives exactly one SMS with the original text.

### Expected Result

- The initial list shows up to five recent conversations. The first expansion shows up to 20 total; each subsequent expansion adds up to 15 rows, limited by the available entries.
- `Show less` restores the initial list.
- The conversation stays selected after collapse, and the recipient receives one SMS.

---

## Keeping forwarding recipients selected when changing and closing search

### Preconditions

- Contacts access is granted. Two test contacts have different names and different working numbers. SMS sending and receiving work on both test numbers.
- An SMS with recorded text is available to forward. Both recipients' devices are available.

### Steps

1. Long-press a blank area beside the message, open the selection overflow menu, and choose `Forward`.
2. Search for the first recipient by name and long-press to select them.
3. Replace the query with the second contact's name. Verify that the first recipient remains selected and tap the second contact's intended number.
4. Close search. Verify that both recipients remain selected in the selection toolbar.
5. Reopen search. Verify that the field is empty and both recipients are still selected. Close search again.
6. Tap `Next`, verify that the preview shows both recipients, and send the SMS. Verify that each device receives exactly one SMS with the original text. Return to the source conversation and verify that the original message remains.

### Expected Result

- Changing the query does not clear the selection. Closing search clears the query but preserves both recipients; reopening does not reapply the old filter.
- Each recipient receives exactly one copy of the SMS.
- The source message is preserved.

---

## Forwarding to an archived conversation through Contacts

### Preconditions

- Messaging has access to Contacts. The archive includes a one-to-one conversation with a saved contact, known history, and no draft. That contact's device is available.
- Another conversation contains an SMS to forward.

### Steps

1. Long-press beside the SMS and select `Forward` in the selection overflow menu.
2. Expand `Recent conversations` until all rows are visible. Verify that the archived conversation is absent.
3. Search for the contact by name and tap their number once. Verify that the existing conversation opens with its previous messages and the forwarded draft.
4. Send the SMS.
5. Verify that the recipient receives an SMS with the source text. On the test device, verify that the existing conversation retains its history and includes the outgoing SMS, with no duplicate conversation.

### Expected Result

- The archived conversation is absent from `Recent conversations`.
- Selecting the contact opens the existing conversation without creating a duplicate.
- The recipient receives the SMS and the existing history is preserved.

---

## Send button availability after clearing the forwarding preview

### Preconditions

- A fully downloaded incoming MMS has a known subject, text, and one prepared photo.
- At least two recipient devices are available and have existing one-to-one conversations. SMS and MMS sending and receiving work. The selected SIM can send short plain text as SMS.

### Steps

1. Long-press beside the MMS and select `Forward` from the selection overflow menu.
2. Long-press one conversation, tap the other, and tap `Next`. Verify that the preview lists both recipients and shows the subject, text, and attachment from the original message.
3. Clear the compose field, remove the subject with `Delete subject`, and remove the photo using its remove button.
4. Verify that `Send Message` is unavailable.
5. Enter different short text. Verify that the send button becomes available and send it. Verify on both devices that the new text arrives as an SMS without a subject or photo. Return to the source conversation and verify that the original MMS subject, text, and photo are unchanged.

### Expected Result

- Removing all content makes the send button unavailable.
- Entering text makes it available again.
- Each recipient receives only the new SMS text.
- The source MMS is preserved in full.

---

## Keeping recipients and edits after viewing an attachment in the forwarding preview

### Preconditions

- A fully downloaded incoming MMS contains known text and several different photos, each of which opens.
- At least two test MMS recipients have existing one-to-one conversations; sending and receiving work, and the message fits the applicable size limits.

### Steps

1. Long-press beside the MMS to select it and choose `Forward` from the selection overflow menu.
2. Long-press the first conversation, tap the other, and tap `Next`. Verify that the preview lists both recipients and shows all original photos.
3. Replace the text with a different test phrase and verify that it is displayed in the compose field.
4. Open one photo and use Android Back to close it. Verify that the forwarding preview reappears.
5. Verify that both recipients remain selected and the edited text is preserved.
6. Choose a different photo in the draft, note its contents, and remove it.
7. Verify that all other photos remain.
8. Tap `Send Message`. Wait for download on each recipient's device, compare the exact edited text, and open each remaining photo. Verify that the removed photo is absent. Return to the source conversation and verify that the original text and all original photos remain.

### Expected Result

- Viewing a photo preserves the selected recipients and edited text.
- Only the intended photo is removed.
- Recipients get the edited text and remaining photos.
- The original MMS is unchanged.

---

## Removing one of three photos before forwarding an MMS to a new recipient

### Preconditions

- A conversation contains a fully downloaded MMS with text and three distinct photos, but no subject. Identify the photo to remove before forwarding. A recipient's device is available and uses a different number with no existing conversation or draft. MMS sending and receiving work and the three photos fit the size limit.

### Steps

1. Select the original MMS and choose `Forward` from the selection overflow menu. Find the recipient by contact name or number. Tap the right number once to open the conversation.
2. Verify that the text and all three photos match the original MMS.
3. Remove the designated photo. Verify that the other two photos and the original text remain.
4. Send the MMS. Verify on the recipient's device that the text and both remaining photos arrived and the removed photo is absent.
5. Return to the source conversation. Verify that the original text and all three photos are preserved, and open each photo in turn.

### Expected Result

- The forwarding draft and received MMS contain only the two remaining photos and the original text.
- The source MMS still contains all three photos and the original text.

---

## Extra Coverage

### Changing recipients after editing a forward

#### Preconditions

- A conversation contains an SMS with known text to forward. At least two separate one-to-one conversations exist, and the recipients' devices can receive SMS. Prepare short edited text that can be sent as SMS.

#### Steps

1. Long-press a blank area beside the source SMS to select it and choose `Forward` from the selection overflow menu.
2. On the recipient selection screen, long-press the first conversation, tap at least one more conversation, and tap the `Next` arrow.
3. Verify that the preview lists the selected recipients.
4. Edit the forwarded text.
5. Return to the recipient list and clear all selections. Verify that no recipients are selected and sending is unavailable.
6. Long-press one previously selected conversation to select it again and tap the `Next` arrow.
7. Verify that the preview shows only the selected recipient and the edited text.
8. Tap `Send Message`.
9. Verify that the selected recipient receives the edited text and the excluded recipients do not receive this SMS.
10. Return to the source conversation and verify that the original SMS text is unchanged.

#### Expected Result

- Clearing all recipients closes the preview and makes sending unavailable.
- Selecting a recipient again preserves the edited text.
- Only the selected recipient receives one copy of the edited message.
- The source SMS is unchanged.

---

### Forwarding a message to a group and to one of its members separately

#### Preconditions

- An active SIM supports SMS and group MMS.
- The SIM selected in the preview is configured to send one group MMS to all participants. Its own phone number is set in Messaging for group MMS.
- `Recent conversations` shows a group with at least two recipients and an existing one-to-one conversation with one group member. A received or successfully sent SMS contains short text to forward. All group members' devices are available.

#### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Long-press the group and then tap the one-to-one conversation with one of its members. Verify that both conversations are selected.
3. Tap `Next`. Verify that the preview shows both conversations, choose the prepared SIM if available, and tap `Send Message`.
4. Verify that one outgoing MMS appears in the group and one outgoing SMS appears in the one-to-one conversation. On each group member's device, check the type and number of received messages.
5. Compare the received text with the original SMS and verify that the source SMS is unchanged.

#### Expected Result

- A group MMS is sent to the group and an SMS is sent in the one-to-one conversation.
- The separately selected member receives both messages. Every other member receives only the group message.
- The source SMS is preserved.

---

### Finding a conversation outside the initial Recent conversations list

#### Preconditions

- Messaging has access to Contacts. There are more than five unpinned, unarchived conversations with saved contacts. The intended recipient's conversation is outside the first five and its history is known.
- An SMS is available to forward.
- The intended recipient's conversation has no draft, or has a recorded draft that can be replaced. Use SMS text the recipients have not already received and devices available for delivery checks.

#### Steps

1. Long-press beside the SMS and choose `Forward` from the selection overflow menu.
2. Verify that the intended conversation is absent from the initial `Recent conversations` list.
3. Open search, enter the contact's unique saved name, and wait for the results without tapping `Show more`.
4. Tap the intended number once. Verify that the existing conversation opens with the forwarding draft. Send the SMS once. Verify within the established delivery observation period that only the selected recipient's device receives the text.

#### Expected Result

- Search finds a saved contact outside the first five conversations. Selecting its number opens the existing conversation.
- Only the selected recipient receives the message.

---

### Pinned conversations at the top of the forwarding recipient list

#### Preconditions

- In a test profile, use an older pinned conversation A and a newer unpinned conversation B. Both are unarchived and visible in `Recent conversations`. Record both histories and which other conversations, if any, are pinned. No new messages arrive during the test.
- A separate conversation contains an SMS to forward. No message needs to be sent.

#### Steps

1. Select the original SMS and choose `Forward` from the selection overflow menu. Without searching, find A and B in `Recent conversations`, expanding the list if needed.
2. Verify that A appears above B.
3. Close recipient selection without selecting anyone, return to the conversation list, select A, and tap `Unpin`.
4. Open the source conversation, select the same SMS, and choose `Forward` from the selection overflow menu again.
5. Verify that the newer conversation B now appears above A.
6. Close recipient selection, return to the conversation list, select A, and tap `Pin`.
7. Verify that the source SMS and both conversation histories remain unchanged.

#### Expected Result

- While A is pinned, it appears above the newer unpinned B.
- After unpinning A, the newer B appears above it. Both remain available in the list.
- No messages are sent, no new drafts are created, and the histories remain unchanged.

---

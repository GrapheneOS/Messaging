# Group Messages

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending individual SMS messages and a group MMS

### Preconditions

- One SIM is active and can send SMS and group MMS. Its valid phone number is set under `Settings > Advanced > Your phone number`.
- The recipients can send and receive SMS and group MMS. Record the original group messaging mode and restore it after the check, even if the check ends early.

### Steps

1. Open `Settings > Advanced > Group messaging`.
2. Select `Send individual SMS messages to all recipients. Only you will get any replies` and tap `OK`.
3. Create a conversation with at least two distinct recipients. Enter short text without a subject or attachments. Verify that the `MMS` indicator is absent, then send the message.
4. Ask one recipient to reply.
5. Return to the conversation list, open `Settings > Advanced > Group messaging`, select `Send a single MMS to all recipients` and tap `OK`.
6. Reopen the same group, enter different short text, verify that the `MMS` indicator appears and send the message. Ask one participant to reply to everyone.
7. Verify on all recipients' devices that they received an individual SMS in the first mode and a group MMS in the second.
8. Verify that the first reply appeared in the one-to-one conversation and the reply to everyone appeared in the group.

### Expected Result

- In individual SMS mode, each recipient receives an individual SMS and the reply arrives in the one-to-one conversation.
- In group MMS mode, each recipient receives a group MMS and the reply to everyone appears in the group.
- Changing the mode does not change messages already sent or received.

---

## Selecting different numbers for the same contact when sending individual SMS messages

### Preconditions

- A contact in Contacts has several valid phone numbers. All selected numbers can receive SMS.
- Open the sending SIM's settings: `Settings > Advanced` with one active SIM, or select the applicable SIM in `Settings` with multiple active SIMs. Under `Group messaging`, select `Send individual SMS messages to all recipients. Only you will get any replies`.

### Steps

1. Open the new conversation screen. Long-press the contact's first number to start creating a group.
2. Select other numbers for the same contact.
3. Verify that all intended numbers are selected and that none appears twice.
4. Tap `Next`, open conversation settings and compare the participant numbers with the selected numbers.
5. Return to the conversation.
6. Enter short text without a subject or attachments. Verify that the `MMS` indicator is absent and send the message.
7. Verify on every device with a selected number that it received an individual SMS with the text.

### Expected Result

- All selected numbers appear in the recipient list.
- Each selected number receives an individual SMS.

---

## Attempting to send a group MMS without the SIM's own number

### Preconditions

- One SIM is active. The carrier supports group MMS and one-to-one SMS works. Use a separate test group and an empty one-to-one conversation with one participant. Agree on a delivery window before testing.
- `Send a single MMS to all recipients` is selected under `Settings > Advanced > Group messaging`.
- `Settings > Advanced > Your phone number` displays `Unknown`. Two test recipients are available. Record their message histories before the check.

### Steps

1. Create a group with those two recipients.
2. Enter short text, tap the send button and capture the warning before it disappears.
3. Wait for the warning to disappear. Verify that the text remains in the draft and that no new outgoing message appears.
4. Attach a small supported photo. Once the attachment is ready, tap the send button again. Capture the warning and verify that the draft is preserved. Verify within the delivery window that neither recipient receives the text or photo.
5. Return to the conversation list without entering the SIM's own number.
6. Open the prepared one-to-one conversation and send different short text without attachments or a subject as an SMS. Verify on the recipient's device that the exact text arrives once. Reopen the group and verify that its original draft is unchanged.

### Expected Result

- `Group messages need your phone number. Add it in Settings.` appears on both attempts.
- Both attempts to send a group MMS are rejected.
- The text and photo remain in the group draft.
- The one-to-one SMS is sent and received once. The missing SIM number does not prevent one-to-one SMS in this configuration.

---

## Sending a group MMS after entering the SIM's own number

### Preconditions

- One SIM is active and the carrier supports group MMS. `Send a single MMS to all recipients` is selected under `Settings > Advanced > Group messaging`.
- `Settings > Advanced > Your phone number` displays `Unknown` and the valid SIM number is known. Two test recipients can receive group MMS. Record their message histories before the check.
- Record the original values of `Your phone number` and `Group messaging`. Restore them after recording the result, even if the check ends early.

### Steps

1. Create a group conversation, enter text and tap the send button.
2. Verify that `Group messages need your phone number. Add it in Settings.` appears and that the original text remains in the draft within the agreed observation window. Capture the brief warning and wait for it to disappear. Verify that no outgoing message appears and that neither recipient receives the text within the agreed delivery window.
3. Return to the conversation list and select `Settings > Advanced > Your phone number` from its menu.
4. Enter the valid SIM number in international format and tap `OK`.
5. Verify that the number is saved in settings.
6. Reopen the same group, verify that the original text is still in the draft and send it as an MMS.
7. Verify on the participants' devices that each receives exactly one group MMS with the original text.

### Expected Result

- Without the SIM's own number, the message is not sent and the draft is preserved.
- The saved number appears under `Your phone number`.
- After saving the number and retrying, each participant receives the group MMS.

---

## Displaying the senders of replies in a group conversation

### Preconditions

- The group contains a saved contact and a participant whose number is not saved. All participants can send and receive group MMS.

### Steps

1. Ask the two participants to reply to everyone in turn using different texts. Record the actual arrival order and confirm each reply has arrived before asking for the next.
2. Open the group and compare the texts, names and numbers with the test data.
3. For the additional variant, receive two consecutive replies with different texts from the saved contact. Independently confirm that they are adjacent incoming messages on the same receiving SIM no more than one minute apart. Then receive a reply from the unsaved participant. Verify that the saved name appears on the first reply but is not repeated on the second, that both texts are visible, and that the next reply shows the unsaved participant's number.
4. Return to the conversation list and verify that no separate one-to-one conversations were created for the group replies.

### Expected Result

- All replies appear in the same group.
- The first message in each run of incoming messages from one sender shows their saved name or unsaved number. In the additional variant, the second grouped reply does not repeat the saved name, both texts are visible, and the different sender's reply shows the correct number.
- No separate one-to-one conversations are created for group replies.

---

## Canceling a change to the group messaging mode

### Preconditions

- One SIM is active, Messaging is the default SMS app, and the carrier supports the `Group messaging` setting and group MMS. The SIM's own number is known. A test group with working group MMS and an empty composer is available.
- `Send a single MMS to all recipients` is selected under `Settings > Advanced > Group messaging`.

### Steps

1. Open `Settings > Advanced > Group messaging`.
2. Select `Send individual SMS messages to all recipients. Only you will get any replies` without confirming the change.
3. Tap `Cancel`.
4. Verify that the `Group messaging` summary still reflects the original mode. Reopen the dialog and verify that the original mode is selected.
5. Close the dialog without changes. Return to the test group, send a short message without a subject or attachments, and verify that every recipient receives a group MMS. Ask a participant to reply to everyone and check the original group for the reply.

### Expected Result

- `Send a single MMS to all recipients` remains selected after canceling.
- The original mode is selected when the dialog reopens. The next message is delivered as a group MMS and the reply appears in the same group.

---

## Changing the group message type by switching modes and attaching a photo

### Preconditions

- One SIM is active and SMS and MMS work.
- A group with at least two distinct phone numbers and no email addresses is open. The draft has no text, subject or attachments. A small supported photo is available. Record the original `Group messaging` setting.

### Steps

1. Return to the conversation list, open `Settings > Advanced > Group messaging`, select `Send individual SMS messages to all recipients. Only you will get any replies` and tap `OK`.
2. Return to the group and enter short GSM-7 text, such as `Group type check`, without a subject or attachments.
3. Wait for the composer to update and verify that the `MMS` indicator is absent.
4. Attach the photo from the attachment menu and wait for it to be ready. Verify that the `MMS` indicator appears in the composer.
5. Return to the conversation list, open `Settings > Advanced > Group messaging`, select `Send a single MMS to all recipients` and tap `OK`.
6. Return to the draft and verify that the `MMS` indicator is still visible.
7. Return to the conversation list, open `Settings > Advanced > Group messaging`, select the individual SMS mode again and tap `OK`.
8. Return to the draft and verify that the `MMS` indicator is still visible.
9. Remove the photo. Wait for the composer to update and verify that the indicator disappears.
10. Return to the conversation list, open `Settings > Advanced > Group messaging`, select `Send a single MMS to all recipients` and tap `OK`.
11. Return to the draft and verify that the `MMS` indicator reappears. Clear only the test draft and restore the original group messaging setting.

### Expected Result

- In individual SMS mode, short text without a subject or attachments does not show the `MMS` indicator.
- Attaching a photo changes the message type to MMS, and switching modes does not change it back while the photo is attached.
- Removing the photo in individual SMS mode changes the type back to SMS.
- In group MMS mode, even short text has the MMS type.
- The draft is not sent automatically.

---

## Preserving one-to-one conversation histories when creating a group

### Preconditions

- One-to-one conversations with two distinct test recipients contain different texts and no drafts. A group with both numbers does not yet exist. Record the histories of both conversations.
- Group MMS is enabled for the active SIM, its own number is set, and both recipients can receive MMS.

### Steps

1. Open a one-to-one conversation.
2. Select `Add people` from its menu and select the number from the other one-to-one conversation.
3. Tap `Add people` on the participant picker and send a message in the group that opens.
4. Open the new group's settings and verify that only the two test recipients are listed. Return to the group and verify that it contains the new message but no messages copied from the original conversations. Return to the list, open each original conversation, and compare its history with the recorded history. Check the new message on both recipients' devices.

### Expected Result

- The new message appears in the new group. Messages from the one-to-one conversations are not copied into it.
- Both one-to-one histories are preserved. Both recipients receive the new group MMS.

---

## Extra Coverage

### Sharing an MMS to one contact and a group when the SIM's own number is unknown

#### Preconditions

- One SIM is active and can send MMS to one recipient. A small supported photo and access to the devices in the one-to-one and group conversations are available.
- `Send a single MMS to all recipients` is selected under `Settings > Advanced > Group messaging`, and `Your phone number` displays `Unknown`.
- The recent conversation list includes a one-to-one conversation and a group with at least two other participants. Neither conversation has a draft.

#### Steps

1. Select a photo in Files and choose Messaging from Android's share menu.
2. In the recipient picker, long-press the one-to-one conversation, then tap the group conversation.
3. Tap `Next`. Verify on the preview screen that both intended conversations are selected and that the original photo appears.
4. Tap `Send Message`.
5. After returning to the conversation list, capture the temporary send result within the agreed observation window.
6. Check the send result for each conversation separately.
7. Open both conversations.
8. Verify that the one-to-one conversation contains a sent MMS and that the group contains no successfully sent message. Check the recipients' devices separately and verify that only the one-to-one recipient received an MMS with the photo.

#### Expected Result

- The one-to-one recipient receives the photo MMS.
- The group MMS is not sent because the SIM's own number is unknown.
- Sharing to multiple conversations shows `Message could not be sent`. Record this overall warning separately: it does not show whether a particular recipient received the MMS.
- The group contains no message marked as successfully sent.

---

### Downloading a group MMS initially shown in a one-to-one conversation

#### Preconditions

- Use a test device or profile without personal data. One SIM is active and supports group MMS, its own number is known, and two test participants, A and B, have different numbers. Prepare a small recognizable photo and unique text for each MMS.
- Record the original `Auto-retrieve` setting, then turn it off for the test SIM. The carrier or test setup must allow a group MMS to appear in the one-to-one conversation with the sender before it downloads.
- Use independent test data with no important drafts or unrelated messages for the variants. Record the starting history and participants. Restore `Auto-retrieve` after the check even if the required state cannot be reproduced.

#### Test Data

| Variant | One-to-one conversation with A before receiving the MMS |
| --- | --- |
| A | No conversation, history or draft |
| B | One sent and one received SMS with different texts, but no draft |

#### Steps

1. Prepare the selected variant. Send a group MMS from A to the test device and B.
2. Find the pending MMS and record the conversation in which it appears.
3. Start downloading the MMS in the one-to-one conversation and wait for it to finish within the agreed download window.
4. Return to the list and open the group with A and B. Check the participants, sender, text and photo. Verify that the group contains exactly one copy.
5. Return to the list. For variant A, verify that the one-to-one conversation disappears. For variant B, open it and compare the SMS history with the recorded history.
6. Reopen the group and verify that the downloaded message is available and has not been duplicated.
7. Repeat for the other variant with independent data and a different text and photo.

#### Expected Result

- The MMS appears in the intended group with A and B. The sender, text and photo match the test data. No copy of the download prompt remains in the one-to-one conversation.
- In variant A, the empty one-to-one conversation disappears from the list. In variant B, it remains with its original SMS history, and the list preview shows an SMS from that history rather than the moved MMS.
- The downloaded group MMS is available after reopening the conversation.

---

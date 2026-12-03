# Forward

## Forwarding an MMS with a subject and photo

### Preconditions

- The conversation contains a received MMS with a subject, text and photo.
- Another MMS recipient is available.

### Steps

1. Select the MMS and tap `Forward`.
2. Select the recipient and check the text, subject and photo before sending.
3. Send the message.
4. Open it on the recipient's device and check the original MMS.

### Expected Result

- The recipient sees the original text and photo, with `Fwd:` added to the subject.
- The original message is preserved unchanged.

---

## Forwarding an SMS to several recipients

### Preconditions

- A received SMS is available to forward.
- Other SMS recipients are available.

### Steps

1. Select the SMS and tap `Forward`.
2. Select several separate conversations without creating a group.
3. Open `Review` and confirm sending.
4. Check messages on the recipients' devices.

### Expected Result

- Each selected recipient receives one SMS with the original text.
- The message is not sent back to the original sender unless selected.
- The original SMS is preserved.

---

## Forwarding an MMS with several photos to different recipients

### Preconditions

- An MMS containing text and several different photos has been received.
- Other MMS recipients are available.

### Steps

1. Select the MMS, tap `Forward` and select several separate recipients.
2. Open `Review` and send the message.
3. Open all photos on the recipients' devices.
4. Delete the original MMS on the test device.
5. Open the photos on the recipients' devices again.

### Expected Result

- Each recipient receives the original text and all photos.
- After deleting the original MMS, the received photos still open.

---

## Forwarding an MMS without a subject

### Preconditions

- An MMS with text and a photo but no subject has been received.
- Another MMS recipient is available.

### Steps

1. Select the message and tap `Forward`.
2. Select the recipient and check the draft before sending.
3. Send and open the MMS on the other device.

### Expected Result

- The text and photo are preserved.
- No subject is added and the `Fwd:` prefix is absent.
- The original MMS remains unchanged.

---

## Forwarding an MMS that already has the Fwd: prefix

### Preconditions

- An MMS with a subject already starting with `Fwd:`, text and a photo has been received.
- Another MMS recipient is available.

### Steps

1. Select the MMS and tap `Forward`.
2. Select the recipient and check the subject before sending.
3. Send the MMS and open it on the recipient's device.

### Expected Result

- `Fwd:` is added before the subject again (for example, `Fwd: Photo` becomes `Fwd: Fwd: Photo`).
- The text and photo are preserved.
- The original subject remains unchanged.

---

## Canceling forwarding after selecting several recipients

### Preconditions

- A received SMS and other available recipients exist.

### Steps

1. Select the SMS and tap `Forward`.
2. Select several recipients and open `Review`.
3. Go back and exit forwarding without tapping `Send`.
4. Check the original message and the selected recipients' conversations.

### Expected Result

- The original message is preserved.
- No new outgoing messages appear; the selected recipients receive nothing.

---

## Canceling forwarding after editing text

### Preconditions

- An SMS is available to forward.
- A recipient is available.

### Steps

1. Select the SMS and tap `Forward`.
2. Select the recipient in multi-selection mode and open `Review`.
3. Edit the text.
4. Go back and exit without sending.
5. Check the original conversation and the recipient's device.

### Expected Result

- The original SMS retains its initial text.
- The recipient receives neither the original nor the edited text.

---

## Forwarding edited text to several recipients

### Preconditions

- An SMS is available to forward and several recipients are available.

### Steps

1. Select the SMS and tap `Forward`.
2. Select several separate recipients and open `Review`.
3. Edit the text and tap `Send`.
4. Check received messages and the original SMS.

### Expected Result

- Each recipient receives one SMS with the edited text.
- The original text is not sent instead of the edited text.
- The original SMS remains unchanged.

---

## Forwarding into a conversation with a saved draft

### Preconditions

- One conversation contains an SMS to forward.
- Another conversation has a saved draft with text, a subject and a photo.

### Steps

1. Select the SMS and tap `Forward`.
2. In the recipient list, tap the conversation with a draft normally, without using multi-selection.
3. Check the input field, return to the list and reopen that conversation.
4. Send the message and check the recipient's device.

### Expected Result

- The input field shows the forwarded text instead of the old draft.
- The previous subject and photo are not added to the forwarded message.
- The recipient receives only the forwarded text; the original SMS is preserved.

---

## Expanding and collapsing Recent conversations without losing selection

### Preconditions

- The main list contains more than 20 unpinned conversations with messages.
- An SMS is available to forward.

### Steps

1. Select the SMS and tap `Forward`.
2. Check the initial `Recent conversations` list.
3. Tap `Show more` and long-press a conversation from the newly displayed rows.
4. Tap `Show more` again, then `Show less`.
5. Expand the list again, check the selection mark, open `Review` and send.

### Expected Result

- Initially, up to five recent conversations appear; after the first expansion, up to 20; after the next, up to 15 more (limited to the number available).
- `Show less` restores the initial list.
- The selected conversation remains selected after collapsing, and its recipient receives one SMS.

---

## Preserving selected recipients when changing the Forward search query

### Preconditions

- Saved contacts with different names and conversations exist.
- An SMS is available to forward.

### Steps

1. Select the SMS and tap `Forward`.
2. Find one recipient by name and select them with a long press.
3. Change the search query and select another recipient.
4. Close search.
5. Open `Review`, check the selected recipients and send.

### Expected Result

- Changing and closing search does not clear the previous selection.
- Both recipients receive one copy of the SMS each.
- The original message is preserved.

---

## Forwarding to an archived conversation through Contacts

### Preconditions

- An archived conversation with a saved contact and messages exists.
- Another conversation contains an SMS to forward.

### Steps

1. Select the SMS and tap `Forward`.
2. Check that the archived conversation is not displayed in `Recent conversations`.
3. Find and select the recipient in `Contacts`.
4. Send the message and check it and the previous history.

### Expected Result

- The archived conversation is absent from recent conversations.
- Selecting the contact opens the existing conversation without creating a duplicate.
- The recipient receives the SMS and the previous history is preserved.

---

## Selecting the same recipient from Recent conversations and Contacts

### Preconditions

- A saved contact appears in both `Recent conversations` and `Contacts`.
- Another recipient and an SMS to forward are available.

### Steps

1. Select the SMS and tap `Forward`.
2. Long-press the relevant contact's conversation in `Recent conversations`, then select another recipient.
3. Find the first contact in `Contacts` and check the selection mark.
4. Tap their row to deselect, then tap it again.
5. Open `Review` and send.
6. Repeat the selection steps when sharing text from another app to Messaging via `Share`.

### Expected Result

- Selecting the same contact is reflected in both lists.
- Deselecting and selecting again does not add the contact twice.
- The other recipient remains selected.
- For both forwarding and sharing text, each selected recipient receives only one message.

---

## Send availability after clearing a message on the Review screen

### Preconditions

- An MMS with a subject, text and photo exists.
- Several recipients are available.

### Steps

1. Select the MMS and tap `Forward`.
2. Select the recipients and open `Review`.
3. Remove all text, the subject and photo.
4. Check the `Send` button.
5. Enter short text and send.

### Expected Result

- When all content is removed, `Send` is unavailable.
- After entering text, the button becomes available again.
- Each recipient receives only the new SMS text.
- The original MMS is preserved in full.

---

## Preserving recipients and edits after viewing an attachment in Review

### Preconditions

- An MMS with text and several different photos exists.
- Several recipients are available.

### Steps

1. Select the MMS and tap `Forward`.
2. Select recipients and open `Review`.
3. Edit the text.
4. Open one photo and return to `Review`.
5. Check the selected recipients and text, and remove another photo.
6. Tap `Send` and check received messages.

### Expected Result

- After viewing the photo, the selected recipients and edited text are preserved.
- Only the selected photo is removed.
- The recipients receive the edited text and remaining photos.
- The original MMS remains unchanged.

---

## Forwarding a message to a group and an individual participant of that group

### Preconditions

- An active SIM is available; SMS and group MMS are available.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected and the device's own number is entered (with multiple active SIMs, select the relevant SIM in `Settings`).
- A group and an individual conversation with one of its participants exist, as well as an SMS to forward.

### Steps

1. Select the SMS and tap `Forward`.
2. Select the group conversation and separately the conversation with one of its participants.
3. On `Review`, check both selected conversations and send.
4. Check outgoing messages and the recipients' devices.

### Expected Result

- A group MMS is sent to the group and an SMS to the individual conversation.
- The participant selected individually receives both group and individual messages; the other participants receive only the group message.
- The original SMS is preserved.

---

## Searching for a conversation outside the initial Recent conversations list

### Preconditions

- Messaging contains more than five unpinned conversations with saved contacts.
- An SMS is available to forward.

### Steps

1. Select the SMS and tap `Forward`.
2. Choose a contact whose conversation is not visible in the initial `Recent conversations` list.
3. Enter the contact's name in search without tapping `Show more`.
4. Select the conversation found and send the message.

### Expected Result

- Search finds the conversation even if it is not among the first five recent conversations.
- Only the selected recipient receives the message.

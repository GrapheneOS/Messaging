# Group Creation

## Opening an existing group by selecting participants in a different order

### Preconditions

- A group conversation contains messages.
- Group MMS sending is available.

### Steps

1. Open the new conversation screen and select all participants of the existing group.
2. Open the conversation and check its history.
3. Return to the conversation list.
4. Create a conversation with the same participants again, selecting them in a different order.
5. Send a new message.

### Expected Result

- The existing group conversation opens regardless of the order in which the same participants are selected.
- The previous history is preserved, and the new message appears in it.
- No duplicate group with the same participants is created.

---

## Canceling the addition of a participant to an individual conversation

### Preconditions

- An individual conversation contains a saved draft.
- Contacts contains another contact who can be added to a group.

### Steps

1. Open the individual conversation.
2. Tap `Add people` and select another contact.
3. Go back without confirming the group creation.
4. Reopen the original conversation.

### Expected Result

- The original conversation remains individual, and its draft is preserved.
- No group conversation is created, and no message is sent to the other contact.

---

## Creating a group with a saved contact and an unknown number

### Preconditions

- A SIM card is active on the device, and group MMS is available.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected and a number is entered under `Your phone number` (with multiple active SIMs, select the relevant SIM in `Settings`).
- A saved contact and a valid number not saved in Contacts are available.

### Steps

1. Open the new conversation screen.
2. Select the saved contact.
3. Enter the unsaved number and add it using `Send to`.
4. Open the group conversation and send a short text.
5. Check the participant list and the messages on the recipients' devices.

### Expected Result

- The saved contact is displayed by name and the unsaved contact by number.
- Both recipients receive one group MMS; no individual SMS messages are sent.

---

## Group participant count limit

### Preconditions

- Use a SIM with a known group message recipient limit. If the limit is unknown, determine it on the recipient selection screen by adding different test numbers until the limit is reached, without sending a message.
- Enough different test numbers are available to exceed the limit.

### Steps

1. Open the group creation screen.
2. Add recipients up to the limit.
3. Try to select one more number.
4. Remove one selected recipient and add a new number.
5. Confirm the selection.

### Expected Result

- Once the maximum count is reached, the extra number is not added.
- After removing one recipient, another can be added.
- The group displays the final selection without exceeding the limit.

---

## Separate group conversations with a common participant

### Preconditions

- Group MMS is available.
- In `Settings > Advanced > Group messaging`, `Send a single MMS to all recipients` is selected and the device's own number is entered (with multiple active SIMs, select the relevant SIM in `Settings`).
- Several recipients are available.

### Steps

1. Create a group conversation and send a message.
2. Create another group with one common participant and different recipients.
3. Send a message with different text.
4. Ask a participant of the first group to reply to everyone.
5. Check both group conversations and the received messages on the other devices.

### Expected Result

- Separate conversations are created for groups with different participants.
- The common participant receives messages from both groups; the others receive only their own group's messages.
- The reply from the first group's participant does not appear in the second group.

---

## Removing a recipient before sending a group message

### Preconditions

- Group MMS is available, and the device's own number is entered.
- Several recipients are available, with at least two remaining after one is removed.

### Steps

1. Select several recipients on the new conversation screen.
2. Remove one recipient from the selected list.
3. Check the remaining participants and open the group.
4. Send a message and check all originally selected recipients' devices.

### Expected Result

- Only the remaining participants are in the group.
- They receive a group MMS.
- The removed recipient does not receive the message.

---

## Creating a new group by adding a participant to an existing group

### Preconditions

- A group conversation contains messages.
- Group MMS is available, and the device's own number is entered.
- An available contact is not yet a group participant.

### Steps

1. Open the group conversation.
2. Tap `Add people` and add a new participant.
3. Confirm the new group participants and send a message.
4. Open the original and new groups and check their histories and participants.
5. Check messages on the new participant's device.

### Expected Result

- The original group and its history remain unchanged.
- A new group is created with the added participant and the new message.
- The new participant receives the new message but not the previous messages.

---

## Creating different groups with contacts sharing the same name

### Preconditions

- Group MMS is available, and the device's own number is entered.
- Contacts contains contacts with the same name but different valid numbers.
- Another contact is available as a common participant of both groups.

### Steps

1. Create a group with one of the contacts sharing the same name and the common participant.
2. Send the message.
3. Create another group with the other contact sharing the same name and the same common participant.
4. Send a message with different text.
5. Check the received messages and select the participants of the first group again.

### Expected Result

- The groups have separate histories.
- Each contact sharing the same name receives only their own group's message; the common participant receives both.
- Selecting the first group's participants again opens its history.

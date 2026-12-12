# Group Creation

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Opening an existing group by selecting its participants in a different order

### Preconditions

- An existing group with three distinct test recipients, A, B and C, contains messages with different texts and no draft. Record the history and participant numbers. Use a single-pane layout for the Back checks.
- Group MMS is enabled for the active SIM, its own number is known, and all recipients can receive MMS.

### Steps

1. Open the new conversation screen. Long-press A's number to start creating a group, then select B and C.
2. Tap `Next` and verify that the group opens with its existing history.
3. Dismiss the keyboard if it is open. Use Android Back once from the conversation and verify that the conversation list opens, not the recipient picker.
4. Open the new conversation screen again. Long-press C's number, then select B and A.
5. Tap `Next`. Before sending anything, compare the history and participant numbers with the original records.
6. Send a short MMS with new text. Verify on each recipient's device that they receive one MMS with the new text. On the test device, dismiss the keyboard if open and use Android Back once. Verify that the conversation list opens and contains no second group with the same participants.

### Expected Result

- The existing group opens regardless of the order in which the same participants are selected.
- The history is preserved and the new message appears in it.
- No duplicate group is created. In a single-pane layout, Back after completing recipient selection returns to the conversation list, not the recipient picker.

---

## Canceling the addition of a participant to a one-to-one conversation

### Preconditions

- A one-to-one conversation contains a saved text draft.
- Another recipient is saved in Contacts and can be added to a group. Their device is available and contains no messages with the draft text.

### Steps

1. Open the one-to-one conversation.
2. Select `Add people` from the conversation menu and select the other contact's number. Do not tap `Add people` on the participant picker.
3. Go back without confirming the addition.
4. Verify that the original one-to-one conversation reopens and its draft is unchanged.
5. Return to the list and verify that no new group appears. Reopen the original conversation. Within the agreed delivery window, verify that no new outgoing message appears and that the other recipient does not receive the draft text.

### Expected Result

- The original conversation remains one-to-one and the draft is preserved.
- No group conversation is created, and no message is sent to the other contact.

---

## Creating a group with a saved contact and an unsaved number

### Preconditions

- The device has an active SIM and can send group MMS.
- Open the sending SIM's settings: `Settings > Advanced` with one active SIM, or select the applicable SIM in `Settings` with multiple active SIMs. Under `Group messaging`, select `Send a single MMS to all recipients`. Set `Your phone number` to that SIM's own number.
- A saved contact and a number not saved in Contacts are available. Both recipients can receive group MMS.

### Steps

1. Open the new conversation screen.
2. Long-press the saved contact's number to start creating a group.
3. Enter the unsaved number and add it using `Send to` for that number.
4. Tap `Next` and send a short text in the group conversation.
5. Tap the group name in the top bar and check the participant list in conversation settings.
6. Verify on both recipients' devices that each receives one group MMS with the text sent.

### Expected Result

- The saved contact appears by name and the unsaved recipient by phone number.
- Each recipient receives one group MMS. No individual SMS messages are sent.

---

## Creating separate groups with a shared participant

### Preconditions

- The test device can send group MMS. Open the sending SIM's settings: `Settings > Advanced` with one active SIM, or select the applicable SIM in `Settings` with multiple active SIMs. Under `Group messaging`, select `Send a single MMS to all recipients` and set the SIM's own number.
- Three test recipients, A, B and C, have distinct numbers that do not match the SIM's own number. All three devices are available and can receive group MMS.

### Steps

1. Create a group with A and B and send the first text.
2. Return to the conversation list. Create a group with A and C.
3. Send a message with different text.
4. Ask a participant in the first group to reply to everyone.
5. Open both groups.
6. Verify that each group contains only its own outgoing text and that the first group's reply appears only there. Check the devices: A receives both outgoing texts, B receives only the first, and C receives only the second.

### Expected Result

- Different participant sets create separate group conversations.
- The shared participant receives messages from both groups; each other participant receives only the message for their group.
- The reply to the first group does not appear in the second group.

---

## Removing a recipient before sending a group message

### Preconditions

- The active SIM has group MMS enabled and its own number set.
- Several distinct test numbers can receive group MMS. At least two recipients will remain after one is removed. Record the message history on the recipients' devices before the check.

### Steps

1. On the new conversation screen, long-press the first recipient, then select the other recipients.
2. Tap one selected number again or remove it from the selected-recipient row.
3. Verify that the removed number is no longer selected.
4. Tap `Next`, open conversation settings and verify that the group contains only the intended participants.
5. Return to the conversation and send a message with unique text. Verify that the remaining recipients receive a group MMS with that text.
6. Verify on the removed recipient's device that the message does not arrive.

### Expected Result

- Only the remaining participants are in the group.
- The remaining participants receive the group MMS.
- The removed recipient does not receive the message.

---

## Creating a new group when adding a participant to an existing group

### Preconditions

- The conversation list is open in a single-pane layout. The original group contains messages with different texts and no draft. Record its history and participants.
- Group MMS is enabled for the active SIM and its own number is set. All recipients can receive MMS.
- A contact outside the group can receive group MMS. No conversation with the expanded set of participants exists.

### Steps

1. Open the original group.
2. Select `Add people` from the conversation menu and select the new participant's number.
3. Tap `Add people` on the participant picker.
4. Open the new group's settings and verify that the participant list matches the expanded set. Return to the group and send a message with new text.
5. Dismiss the keyboard if it is open. Use Android Back from the new group. Verify that the conversation list opens instead of the original group or the participant picker. Open both groups from the list and compare their histories and participants.
6. Verify that all recipients receive the new group MMS and that the new participant does not receive older messages.

### Expected Result

- In a single-pane layout, Back from the new group returns to the conversation list. The original group and its history are unchanged and remain available as a separate conversation.
- The new message appears in a separate conversation with the expanded set of participants. The new participant receives only the new message.

---

## Creating separate groups with contacts that share a name

### Preconditions

- Group MMS is enabled for the active SIM and its own number is set.
- Contacts contains two contacts with the same name and different numbers, not alternative formats of one number. Both contacts and the shared participant can receive group MMS.
- Another contact is available as the shared participant.

### Steps

1. Create a group with the first same-name contact and the shared participant. Verify that the participant list contains exactly those two numbers.
2. Send a message.
3. Return to the conversation list and create a second group with the other same-name contact and the shared participant.
4. Verify that the participant list contains exactly those two numbers.
5. Send a message with different text.
6. On the recipients' devices, verify that each contact with the same name receives only their group's message and that the shared participant receives both.
7. Return to the conversation list. Start a new conversation, select the first group's numbers again and confirm the selection.
8. Verify that the first group's history opens.

### Expected Result

- The groups have separate histories.
- Each same-name contact receives only their group's message, and the shared participant receives both.
- Selecting the first group's participants again opens its history.

---

## Preventing an existing participant from being added twice

### Preconditions

- A group with several participants can accept another participant. Record its participants and history. Group MMS is available.
- Contacts contains an existing participant and a new recipient with different numbers. The existing participant has a second number that is not in the group. Record the national and international formats of the number already in the group.

### Steps

1. Open the group and select `Add people` from its menu.
2. Search for the existing participant by name, then by number in each format.
3. Verify that the number already in the group cannot be selected in either format. When searching by name, verify that the contact's second number can be selected, but do not select it.
4. Find the new recipient and select their number.
5. Tap `Add people` and verify that each original participant and the new number appear exactly once in the new group.
6. Return to the conversation list and open the original group. Verify that its history is preserved.

### Expected Result

- An existing number cannot be added again, even in an equivalent format. The contact's distinct second number remains available; excluding the number already in the group does not hide the contact entirely.
- The new group contains the original participants and the new number without duplicates.
- The original conversation and its history remain available.

---

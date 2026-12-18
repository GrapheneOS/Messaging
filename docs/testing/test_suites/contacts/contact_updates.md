# Contact Updates

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Updating the name and avatar of a saved contact

### Preconditions

- An unblocked individual conversation exists with a saved contact that has a name and photo. It contains an incoming SMS with known text. The contact's device is available.

### Steps

1. In Contacts, change the contact name and set a new photo.
2. Return to Messaging.
3. Wait for contact data to refresh and verify that the new name and avatar appear in the conversation list and open conversation header.
4. Send a new SMS with different text from the contact's device.
5. Open the conversation and verify that both SMS messages are present.
6. Return to the list and verify that no duplicate conversation has appeared.
7. From the conversation list, open the new conversation screen and search for the new name. Verify that the same number is offered.

### Expected Result

- The list and header display the updated name and avatar.
- The contact can be found by its new name.
- Both messages are in the same conversation; no additional conversation is created.

---

## Displaying a name after deleting and recreating a contact

### Preconditions

- In a separate test profile, an individual conversation exists with a saved contact. Record the message history. No other contacts have the same number.

### Steps

1. Delete the contact in Contacts.
2. Return to Messaging. Confirm that the deletion is complete. Before recreating the contact, wait for data to refresh and verify that the conversation list and header display the number instead of the name.
3. Create a contact with the same number and a different name.
4. Return to Messaging, wait for data to refresh, open the conversation from the list, and compare its name and history.

### Expected Result

- After deletion, the number is displayed instead of the name.
- After recreating the contact, the new name is displayed.
- The message history is preserved.

---

## Creating a contact from a conversation with an unknown number

### Preconditions

- An individual conversation contains an SMS from an unsaved number. Contacts is installed and another SMS can be sent from the sender's device.

### Steps

1. Open conversation settings, tap `Add contact`, verify the number, and confirm `Add Contact` in the `Add to Contacts?` dialog.
2. In the contact editor, verify that the phone number matches the number displayed in Messaging. Save the contact with a name and photo.
3. Return to Messaging, wait for data to refresh, and verify that the new name and avatar appear in the header and conversation row.
4. Receive another SMS from the same number.
5. Open the conversation and compare both messages. Return to the list and verify that only the original conversation exists for the number.

### Expected Result

- The existing conversation displays the new contact's name and avatar.
- Both SMS messages appear in one history; no duplicate conversation is created.

---

## Selecting a new number after editing an entered number

### Preconditions

- Prepare two different valid test numbers not saved in Contacts. Both devices are available. The sender's device can send SMS.

### Steps

1. Open the new conversation screen.
2. Enter the first number without confirming selection.
3. Replace it with the full second number, wait for results to refresh, and verify that the second number is offered.
4. Tap the `Send to` row for the second number. Verify that the conversation opens with that number, and send an SMS with text.
5. Verify that the second device receives exactly one SMS with the text and the first device does not receive it.

### Expected Result

- The second number is selected as recipient.
- The second recipient receives exactly one SMS; the first receives none of it.

---

## Replacing and removing a contact photo

### Preconditions

- Two unblocked saved contacts have different numbers and photos, each with a conversation. Record their names and both histories, and keep samples of the original photos.

### Steps

1. Verify that the first contact's original photo is displayed in the conversation list and open conversation.
2. Replace the first contact's photo in Contacts.
3. Return to Messaging, wait for contact data to refresh, and verify that the list, conversation header, and new conversation screen display the updated avatar while the contact name is unchanged.
4. Compare its history and the second contact's avatar with the originals.
5. Remove the first contact's photo in Contacts and save the change. Return to Messaging and wait for the contact data to refresh. Verify that the default avatar appears in the list, the conversation header, and the new conversation screen, and that the name is unchanged.

### Expected Result

- After replacement, all three screens display the new photo.
- After removal and data refresh, all three screens show the default avatar.
- The first contact's name and history, and the second contact's avatar, remain unchanged.

---

## Preserving conversation history after changing a contact number

### Preconditions

- A saved contact has a valid number and an individual conversation. Record its history. Prepare a different valid number not saved in Contacts. Both devices are available.

### Steps

1. Replace the contact's number with the second number in Contacts.
2. Return to Messaging, wait for contact data to refresh, open the conversation with the old number, and check its number and history.
3. Return to the list, open the new conversation screen, search for the contact by name, select the new number, and send an SMS with text.
4. Verify that the SMS arrives on the device with the new number. From the old number, send a reply with different text to the device under test.
5. Open both conversations and verify that the reply is added only to the original history and the new outgoing SMS is in the conversation with the new number.

### Expected Result

- The old history remains associated with the old number and contains its reply.
- The SMS is delivered to the new number and appears in a separate conversation.
- The contact name is displayed in the conversation with the new number; history for the old number is not transferred to it.

---

## Opening contact information after changing a name

### Preconditions

- An unblocked individual conversation exists with an editable saved contact. Record its message history. Messaging has Contacts permission and Contacts is installed.

### Steps

1. Open conversation settings and tap `Contact info`.
2. Change the contact name and save it.
3. Return to Messaging and reopen the same conversation's settings. Within the established refresh period, compare the name with the new contact name and the full number with the original number.
4. Tap `Contact info` again and compare the name and number in Contacts.
5. Return to Messaging, open the original conversation, and verify that its history is unchanged.

### Expected Result

- The same contact opens both times.
- The new name is displayed after editing.
- The number and conversation history are unchanged.

---

## Adding an unknown group participant to Contacts

### Preconditions

- A group conversation contains two other participants and messages with recorded text. One participant is saved in Contacts and has an individual conversation; the other's unique number is unsaved. Before opening the group, verify that the second participant has no individual conversation or saved draft.

### Steps

1. Open the group conversation settings, tap the row for the participant whose number is not saved, and choose `Add contact`.
2. Verify that the `Add to Contacts?` dialog shows the unsaved participant's number and confirm `Add Contact`. In the editor, verify that the unknown participant's number, not the saved participant's number, is prefilled.
3. Save it under a new name.
4. Return to Messaging and wait for data to refresh. In group settings, verify that the added contact shows the saved name and original number and that the other participant is unchanged. Verify that membership and history are preserved. In the conversation list, verify that a separate individual conversation with the added contact has not appeared automatically.
5. Open the individual conversation with the previously saved participant and compare its number and history with the originals.

### Expected Result

- The new contact displays the saved name with the same number.
- The other participant is unchanged.
- Group membership and history are preserved; no individual conversation with the new contact is created automatically.

---

## Extra Coverage

### Selecting a number after deleting the only contact

#### Preconditions

- In a separate test profile, only one contact is visible across all connected accounts. It has an alphabetic name and phone number. Prepare another valid unsaved number.

#### Steps

1. Open the new conversation screen and find the saved contact.
2. Close the screen and delete the contact in Contacts.
3. Reopen the new conversation screen and verify that the contact list is empty. Enter the deleted contact's name, wait for results, and verify that it is not found.
4. Clear the search field, enter the other number, and tap its `Send to` row.
5. Open Contacts and verify that the deleted contact has not reappeared.

#### Expected Result

- The deleted contact no longer appears in the list or search results.
- Another number can be selected manually.
- The deleted contact is absent when Contacts is reopened after selecting another number.

---

### Selecting an unnamed contact and adding a name later

#### Preconditions

- Contacts contains a contact with a unique number but no name. Messaging has a conversation with that number. Record its message history.

#### Steps

1. Find the contact by number and open the conversation.
2. In Contacts, add a name to the unnamed contact and save the change.
3. Return to Messaging and wait for contact data to refresh within the established observation period. Verify that the name replaces the previous number, history is preserved, and no new conversation is created. Open the new conversation screen, search for the new name, and compare the number with the original.

#### Expected Result

- Before adding the name, the contact can be selected by number.
- After saving the name, it is displayed for the same number.
- History is preserved and no new conversation is created.

---

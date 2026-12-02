# Contact Updates

## Updating an existing contact's name and avatar

### Preconditions

- There is a conversation with a saved contact containing a previously received SMS.

### Steps

1. In Contacts, change the contact's name and set a new photo.
2. Return to Messaging and check the conversation list and the open conversation header.
3. Receive a new SMS from this contact.
4. Find the contact by its new name when creating a conversation.

### Expected Result

- The list and header display the updated name and avatar.
- The contact can be found by its new name.
- The old and new messages appear in the same conversation; no additional conversation is created.

---

## Restoring a contact name after deleting and recreating the contact

### Preconditions

- There is a conversation with a saved contact containing messages.

### Steps

1. Delete the contact in Contacts.
2. Open the conversation in Messaging.
3. Create a contact with the same number and a different name.
4. Return to the conversation list and open the conversation.

### Expected Result

- After deletion, the number is displayed instead of the name.
- After recreating the contact, the new name is displayed.
- The message history is preserved.

---

## Creating a contact from a conversation with an unknown number

### Preconditions

- An SMS has been received from a number not saved in Contacts.

### Steps

1. Open the conversation and select the action to add a contact.
2. Save the number with a name and photo.
3. Return to Messaging.
4. Receive another SMS from the same number.

### Expected Result

- The existing conversation displays the new contact's name and avatar.
- The original and new SMS appear in the same history.

---

## Selecting a new number after changing the entered number

### Preconditions

- Two different test numbers not saved in Contacts are available.

### Steps

1. Open the new conversation screen.
2. Enter the first number without confirming the selection.
3. Replace it with the second number.
4. Tap `Send to` and send an SMS.
5. Check the received messages on both devices.

### Expected Result

- The second number is selected as the recipient.
- The second recipient receives one SMS; the first does not receive it.

---

## Selecting a number after deleting the only contact

### Preconditions

- A separate test profile contains one saved contact. Another test number not saved in Contacts is known.

### Steps

1. Find the only contact on the new conversation screen.
2. Close the screen and delete the contact in Contacts.
3. Open the new conversation screen again and search for the deleted contact by name.
4. Clear the search, enter the other number, and tap `Send to`.

### Expected Result

- The deleted contact no longer appears in the list or search results.
- The other number can be selected manually.
- The deleted contact is not restored automatically.

---

## Replacing and removing a contact avatar

### Preconditions

- Two saved contacts have different photos and existing conversations.

### Steps

1. Check the first contact's avatar in the conversation list and open conversation.
2. Replace its photo in Contacts.
3. Check the new avatar in the conversation list, open conversation, and recipient selection screen.
4. Remove the first contact's photo and repeat the checks.

### Expected Result

- All three screens display the new photo after replacement.
- The default avatar is displayed after removing the photo.
- The first contact's name and history, and the second contact's avatar, remain unchanged.

---

## Preserving conversation history when changing a contact's number

### Preconditions

- Contacts contains a contact with a working number and an existing conversation. A second working number is available.

### Steps

1. Replace the contact's number with the second number in Contacts.
2. Return to Messaging and open the previous conversation.
3. Create a conversation by selecting the contact with the new number and send an SMS.
4. Receive a reply from the old number.

### Expected Result

- The previous history remains associated with the old number and contains its reply.
- The SMS is delivered to the new number and appears in a separate conversation.
- The contact name is associated with the new number; the old number's history is not transferred.

---

## Selecting an unnamed contact and adding a name later

### Preconditions

- Contacts contains a contact with a number but no name. Messaging has a conversation with that number. Another named contact exists.

### Steps

1. Find the contact by number and open the conversation.
2. Add a name to the unnamed contact in Contacts.
3. Return to the conversation list and find the contact by its new name.

### Expected Result

- Before adding a name, the contact can be selected by number.
- After saving the name, the new name is displayed for the same number.
- The history is preserved; no new conversation is created.

---

## Opening contact information after changing the name

### Preconditions

- There is a conversation with a saved contact. Contacts permission is granted.

### Steps

1. Open the conversation settings and tap `Contact info`.
2. Change the contact's name and save it.
3. Return to Messaging.
4. Tap `Contact info` again.

### Expected Result

- The same contact opens both times.
- The new name is displayed after the change.
- The number and conversation history remain unchanged.

---

## Adding an unknown group participant to Contacts

### Preconditions

- A group contains two other participants. One is saved in Contacts; the other is displayed by number and has previously sent a group message.

### Steps

1. Open the group settings and select the unknown participant.
2. Add the participant to Contacts under a new name.
3. Return to the group and check the participant list.
4. Open the individual conversation with the previously saved participant.

### Expected Result

- The new contact is displayed under the saved name with the same number.
- The other participant remains unchanged.
- The group membership and history are preserved; an individual conversation is not created automatically for the new contact.

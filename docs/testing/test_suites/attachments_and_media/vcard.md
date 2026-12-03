# Vcard

## Viewing a contact card with several numbers and an email address

### Preconditions

- An MMS containing a contact card (vCard) with a name, several numbers and an email address has been received.
- This contact is not in Contacts.

### Steps

1. Open the contact card.
2. Compare the name, numbers and email address with the sent card.
3. Return to the conversation and reopen the card.
4. Check Contacts.

### Expected Result

- The name, all numbers and email address from the card are displayed.
- The details do not change after reopening.
- The contact is not added automatically.

---

## Canceling saving a contact card

### Preconditions

- An MMS with a contact card for a contact not yet in Contacts has been received.

### Steps

1. Open the contact card.
2. Tap the action to add the contact.
3. Cancel saving on the Contacts screen that opens.
4. Return to Messaging and open the card.
5. Check the contact list.

### Expected Result

- After cancellation, the new contact is absent from Contacts.
- The original card remains in the MMS and can be reopened.

---

## Saving a received card as a new contact

### Preconditions

- An MMS with a contact card for a contact not in Contacts has been received.
- The card contains a name, number and email address.

### Steps

1. Open the contact card.
2. Start adding the contact and confirm saving in Contacts.
3. Find the saved contact and check the details.
4. Start creating a conversation in Messaging and search for the contact by name.

### Expected Result

- One new contact appears in Contacts with the card's name, number and email address.
- The saved contact can be found in Messaging.
- The original MMS remains accessible.

---

## Viewing several contact cards without saving them

### Preconditions

- An MMS with a single vCard file containing cards for several different contacts has been received.
- These contacts are not in Contacts.

### Steps

1. Open `View contact card`.
2. View all cards and check names and numbers.
3. Return to the conversation without saving contacts.
4. Open Contacts.

### Expected Result

- Each contact's name and number are displayed.
- No contact is added to Contacts without user confirmation.

---

## Copying individual contact card fields

### Preconditions

- An MMS containing a contact card with a name, several numbers and an email address has been received.
- The contact is not in Contacts.

### Steps

1. Open the card.
2. Long-press one number to copy it and paste it into a text editor.
3. Repeat for the email address.
4. Check Contacts.

### Expected Result

- Only the selected field is copied, not an adjacent number or another value.
- No contact is created automatically; the MMS is preserved.

---

## Saving a contact card again after canceling

### Preconditions

- An MMS containing a contact card with a name, several numbers and an email address has been received.
- The contact is not in Contacts.

### Steps

1. Open the card and start adding it to Contacts.
2. Cancel saving.
3. Open the same card again and add the contact.
4. Check the saved fields and original MMS.

### Expected Result

- After canceling, the contact is absent.
- Saving again creates one contact with all original details.
- The MMS remains accessible.

---

## Saving a video and contact card from MMS

### Preconditions

- MMS messages with an MP4 video and a vCard contact card have been received.
- The device has enough free storage space.

### Steps

1. Save the video using `Save attachment`.
2. Save the card using `Save attachment`.
3. Find the files in Files.
4. Play the video and open the card without importing it.

### Expected Result

- The video is saved in Pictures/Messaging and the card in Download.
- The saved files open and match the original attachments.
- They remain accessible after leaving Messaging.

---

## Error opening a damaged contact card

### Preconditions

- An MMS with a damaged contact card (vCard) file that could be sent normally has been received.
- The conversation contains an ordinary SMS and another valid contact card.

### Steps

1. Try to open the damaged card.
2. After the error, return to the conversation, check the SMS and open the valid card.
3. Check Contacts.

### Expected Result

- An error appears when opening the damaged card and the details screen closes.
- No new contact is created.
- The valid card and SMS remain accessible.

---

## Opening and copying a number from a contact card

### Preconditions

- An MMS with a card containing different test numbers has been received.
- A phone app is installed.

### Steps

1. Open the card and tap one number.
2. Check the number in Phone and go back without calling.
3. Long-press another number to copy it and paste it into a text editor.

### Expected Result

- A short tap opens Phone with the selected number.
- A long press copies the selected number without starting a call.
- Contacts and messages are not created automatically.

---

## Tapping an address in a contact card without a maps app

### Preconditions

- The test device has no app that opens addresses on a map.
- A contact card containing an address has been received.

### Steps

1. Open the received contact card.
2. Tap the address.
3. Check that the card remains accessible.
4. Long-press to copy the address and return to the conversation.

### Expected Result

- If no maps app is available, the contact card remains open.
- The address can be copied.
- The original MMS is preserved.

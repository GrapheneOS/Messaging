# Sms Mms Conversion

## Changing message type when entering spaces in the subject field

### Preconditions

- An individual conversation is open and a SIM is active. The short text does not exceed SMS limits.

### Steps

1. Enter a short message.
2. Open the subject field using `Show subject field`.
3. Enter three spaces in the subject.
4. Replace the spaces with ordinary subject text.
5. Clear the subject and close the field.

### Expected Result

- A whitespace-only subject does not change the SMS message type.
- Entering a nonempty subject changes the type to MMS.
- Removing the subject changes the type back to SMS.

---

## Sending a short message as MMS by adding a subject

### Preconditions

- An individual conversation with an available MMS recipient is open. The short text alone does not require MMS.

### Steps

1. Enter short text.
2. Open the subject field using `Show subject field` and enter a subject.
3. Remove the subject and check the message type.
4. Add the subject again and send.
5. Check the MMS on the recipient's device.

### Expected Result

- With a subject, the type is MMS; without a subject, it is SMS.
- The recipient receives one MMS with the entered subject and text.

---

## Restoring different draft types after reboot

### Preconditions

- One conversation has message history. Another contains a separate saved text draft.

### Test Data

- Text only; text and subject; photos without text; text, subject and photos.

### Steps

1. Create a draft using the first data set in the conversation with history.
2. Return to the list, reboot and unlock the device.
3. Open Messaging and check both drafts.
4. Send the restored draft.
5. Repeat for the remaining data sets without changing the other conversation's draft.

### Expected Result

- After rebooting, the draft contains the entered text, subject and photos corresponding to the selected data set.
- The other conversation's draft remains unchanged.
- The recipient receives the restored draft.

---

## Preserving the subject when editing text and removing a photo

### Preconditions

- An individual conversation with an available MMS recipient is open. Short text alone does not convert to MMS.

### Steps

1. Enter short text and a subject, then add a photo.
2. Replace the entire message body with different text.
3. Remove the photo.
4. Return to the conversation list and reopen the conversation.
5. Send the message and verify receipt.

### Expected Result

- The subject remains unchanged, the body is edited and there are no attachments.
- The message type is MMS.
- The recipient sees only the new text and original subject.

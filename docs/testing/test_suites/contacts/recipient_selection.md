# Recipient Selection

## Selecting a contact again after removing it from the recipient list

### Preconditions

- Contacts contains two contacts with different numbers.

### Steps

1. Open the new conversation screen and select the first contact.
2. Search for the same contact by name again.
3. Remove the first contact from the selected recipients.
4. Find it again and select both contacts.

### Expected Result

- The first contact cannot be added again while selected.
- After removal from the selected recipients, the contact becomes available again.
- Both contacts appear once in the final list.

---

## Sending SMS to different numbers of the same contact

### Preconditions

- Contacts contains a contact with two working numbers reachable on different test devices.

### Steps

1. Find the contact when creating a conversation and select its first number.
2. Send an SMS.
3. Create a conversation with the second number and send a different SMS.
4. Check the messages on both devices.

### Expected Result

- Each device receives only the intended message.
- Conversation histories for the two numbers are displayed separately.

---

## Selecting two contacts with the same number

### Preconditions

- Contacts contains two contacts with the same number and a third with a different number. Individual SMS delivery to multiple recipients is selected.

### Steps

1. Add the first contact to the recipient list.
2. Find the second contact and attempt to add the same number.
3. Add the third contact.
4. Send an SMS and check receipt on both numbers.

### Expected Result

- The same number is not added twice.
- Each of the two different numbers receives one SMS.

---

## Selecting one of two contacts with identical names

### Preconditions

- Contacts contains two contacts with the same name and different working numbers.

### Steps

1. Find both contacts by name.
2. Compare the displayed numbers and select the second one.
3. Send an SMS and check receipt on both devices.
4. Open the conversation with the first number.

### Expected Result

- Only the second number receives the SMS.
- The message is absent from the first number's conversation history.

---

## Canceling contact creation for an unknown number

### Preconditions

- There is a conversation with a number not saved in Contacts.

### Steps

1. Open the conversation and select `Add contact`.
2. Enter a contact name and cancel saving.
3. Return to Messaging.
4. Receive another SMS from the same number.

### Expected Result

- No new contact is created.
- The conversation still displays the phone number.
- Both SMS appear in the same history.

---

## Removing a selected recipient with Backspace

### Preconditions

- A physical keyboard is connected to the device. Contacts contains two contacts.

### Steps

1. Open the multiple-recipient selection screen and add both contacts.
2. Enter one character in the search field.
3. Press Backspace.
4. With the search field empty, press Backspace again.

### Expected Result

- The first press removes the character from the field; both recipients remain selected.
- The second press removes the last selected recipient.
- The first contact remains selected.

---

## Selecting a second number of an already selected contact

### Preconditions

- Contacts contains a contact with two different numbers.

### Steps

1. Open the multiple-recipient selection screen.
2. Select the contact's first number.
3. Find the contact by name again.
4. Select its second number and confirm the recipient list.

### Expected Result

- The first number cannot be selected again.
- The second number remains available.
- Both different numbers appear once in the final list.

---

## Adding an unknown number to an existing contact

### Preconditions

- There is a contact with one number. An SMS has been received from another number not saved in Contacts.

### Steps

1. Open the conversation with the unknown number and select `Add contact`.
2. Add the number to the existing contact in Contacts.
3. Return to Messaging and find the contact when creating a conversation.
4. Check both numbers and open the conversation with the added number.

### Expected Result

- The contact has two different numbers.
- Selecting the added number opens its existing SMS history.
- Selecting the original number does not open the history of the added number.
- Changing the contact alone does not create an additional conversation.

---

## Selecting a forwarding recipient from contacts with identical names

### Preconditions

- Two contacts have the same name and different numbers. One has an existing conversation; the other does not. A third conversation contains an SMS to forward.

### Steps

1. Select the SMS in the third conversation and tap `Forward`.
2. Find both contacts with the same name.
3. Compare the numbers in `Recent conversations` and `Contacts`.
4. Select only the number of the contact without an existing conversation and send the message.
5. Check both receiving devices and the source conversation.

### Expected Result

- Only the selected number receives the message, once.
- The new conversation is associated with that number.
- The original message is preserved unchanged.

---

## Selecting a contact without a phone number

### Preconditions

- Contacts contains a contact without a number or email and another contact with a working number.

### Steps

1. Open the new conversation screen and search for the contact without a number by name.
2. Attempt to select it as a recipient.
3. Clear the search and select the contact with a number.
4. Send an SMS and check receipt.

### Expected Result

- The contact without a number is not added as an SMS recipient; a conversation cannot be created without a recipient.
- The contact with a number can be selected and receives the SMS.

---

## Sending two contacts as separate vCards

### Preconditions

- Contacts contains two contacts with different names, numbers, and email addresses. The system contact picker supports multiple selection, and the MMS limits allow two contact cards. A separate MMS recipient is available.

### Steps

1. Open the conversation with the MMS recipient.
2. Select both contacts from the attachment panel.
3. Check the contact cards in the draft and send the MMS.
4. On the receiving device, open both cards and compare the names, numbers, and email addresses with the original contacts.

### Expected Result

- The draft and received MMS contain two separate vCards.
- Each card displays the corresponding contact's details.
- The contacts are not merged, and the message is not sent to other recipients.

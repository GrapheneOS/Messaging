# Phone Number Formats

## Selecting the same phone number in different formats

### Preconditions

- The SIM is registered in the test number's country. Contacts contains a number in international format, and its equivalent national format is known. A second test number is available. Individual SMS delivery to multiple recipients is selected.

### Test Data

- National and international formats of the same working test number (for example, +381 and the corresponding national number starting with 0 for Serbia). Include formats with spaces, hyphens, and parentheses. Do not send messages to invented numbers.

### Steps

1. Select the saved contact.
2. Enter the same number in national format and attempt to add it.
3. Add the second number and send an SMS.
4. Repeat for the remaining formats and in reverse selection order, starting with an empty recipient list each time.

### Expected Result

- The same number cannot be added twice, regardless of format or selection order.
- The recipient list contains only two different numbers.
- Each number receives one SMS per run.

---

## Separate conversations for numbers ending with the same digits

### Preconditions

- Two test numbers from different countries end with the same digits. Both are reachable on different devices.

### Steps

1. Save both numbers in Contacts.
2. Create a conversation with the first number and send an SMS.
3. Create a conversation with the second number and send different text.
4. Receive replies from both numbers.

### Expected Result

- Each recipient receives only the intended SMS.
- Separate conversations exist for both numbers.
- Replies are not merged into one history because of matching final digits.

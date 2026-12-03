# Multipart Sms

## Checking the SMS character and segment counter

### Preconditions

- A SIM card is active on the device.
- An individual conversation is open. To check the number of SMS segments, the carrier must support multipart SMS of the required length without converting them to MMS.

### Test Data

- Text consisting of repeated Latin letter `A`: 159, 160, 161, 305, 306, and 307 characters.

### Steps

1. Enter 159 letters A and check the counter.
2. Add one letter and check the counter.
3. Add another letter, check the counter, and remove it. Check the counter again.
4. Clear the message field and enter 305 letters A. Check the counter.
5. Add two letters one at a time, checking the counter after each. Remove the last letter and check the counter again.

### Expected Result

- 159 and 160 letters fit in one SMS segment; 161 letters require two segments.
- 305 and 306 letters fit in two SMS segments; 307 letters require three.
- Removing the 161st or 307th letter reduces the segment count by one.
- The counter updates when letters are added or removed.

---

## Checking the SMS segment counter for Cyrillic text

### Preconditions

- A SIM card is active on the device.
- An individual conversation is open. To check the number of SMS segments, the carrier must support multipart SMS of the required length without converting them to MMS.

### Test Data

- Text consisting of repeated Cyrillic letter `Ж`: 69, 70, 71, 133, 134, and 135 characters.

### Steps

1. Enter 69 letters Ж and check the counter.
2. Add two letters one at a time, checking the counter after each. Remove the last letter and check the counter again.
3. Clear the message field, enter 133 letters Ж, and check the counter.
4. Add two letters one at a time, checking the counter after each. Remove the last letter and check the counter again.

### Expected Result

- 69 and 70 letters fit in one SMS segment; 71 letters require two segments.
- 133 and 134 letters fit in two SMS segments; 135 letters require three.
- Removing the 71st or 135th letter reduces the segment count by one.

---

## SMS counter changes when entering special characters and Cyrillic text

### Preconditions

- A SIM card is active on the device.
- An individual conversation is open. To check the number of SMS segments, the carrier must support multipart SMS of the required length without converting them to MMS.

### Test Data

- 79 `^` characters and two letters `A`; separately, 160 letters `A` and one letter `Ж`.

### Steps

1. Enter 79 `^` characters and two letters A. Check the SMS segment count.
2. Add another `^` and check the counter.
3. Clear the field, enter 160 letters A, and check the counter.
4. Add the letter Ж and check the SMS segment count again.

### Expected Result

- The first text fits in one SMS segment. Adding another `^` increases the count to two segments, because each `^` takes two character positions.
- 160 letters A fit in one SMS segment. Adding Ж increases the count to three segments because Cyrillic text requires a different encoding.

---

## Receiving a long SMS without losing text

### Preconditions

- The sender can send a long SMS without converting it to MMS.

### Steps

1. On another device, compose a long SMS with a distinguishable beginning, middle, and end.
2. Send the message.
3. Open the conversation with the sender.
4. Copy the received text and compare it with the original.

### Expected Result

- One complete SMS appears in the conversation.
- All parts of the text are in the correct order, with no missing characters.

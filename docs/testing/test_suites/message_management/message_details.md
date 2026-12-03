# Message Details

## Details of incoming and outgoing SMS messages

### Preconditions

- The conversation contains a received and a sent SMS.
- The numbers of both devices are known.

### Steps

1. Select the received SMS and open `View details`.
2. Check the sender and type.
3. Open `View details` for the sent SMS.
4. Check the recipient and type.

### Expected Result

- The received message shows the correct sender and the sent message shows the correct recipient.
- Both messages have type SMS.
- The details correspond to the selected message.

---

## Clearing selection after viewing message details

### Preconditions

- The conversation contains several SMS messages.

### Steps

1. Select one message and tap `View details`.
2. Close the message details.
3. Select another message.

### Expected Result

- The first selection is cleared.
- Only the last message is selected and the counter shows 1.

---

## Copying a number and time from SMS details

### Preconditions

- An SMS from a saved contact has been received.
- A text editor is available.

### Steps

1. Select the SMS and open `View details`.
2. Long-press the `From` field to copy its value and paste it into a text editor.
3. Repeat for `Received`.
4. Return to the message.

### Expected Result

- The pasted number and time match the `From` and `Received` values.
- The original SMS remains unchanged.

---

## Details of received SMS and MMS messages

### Preconditions

- The conversation contains a received SMS and a downloaded MMS with a photo.

### Steps

1. Select the SMS and open `View details`.
2. Check the `Type` field.
3. Close the details and open `View details` for the MMS.
4. Check `Type` and the `Size` field if displayed.

### Expected Result

- The SMS has type SMS and the MMS has type MMS.
- If the MMS size is available, `Size` displays it with a unit of measurement.
- The SMS does not display the size of another message.

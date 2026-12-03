# Screen Lock

## Locking the screen while editing an MMS

### Preconditions

- A conversation is open.
- A screen lock is configured.

### Steps

1. Enter message text and add a subject.
2. Lock the device.
3. Unlock the device and return to Messaging.

### Expected Result

- The text and subject are preserved in the message field.
- The message is not sent automatically.

---

## Locking the screen immediately after sending an MMS

### Preconditions

- MMS sending is available.
- A recipient is available.

### Steps

1. Send an MMS with text and a photo.
2. Immediately lock the device.
3. After the MMS arrives on the other device, unlock the phone and open the conversation.

### Expected Result

- The recipient receives one MMS with the original content.
- The message appears as sent in the history.
- The draft is cleared.

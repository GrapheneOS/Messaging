# Receiving

## Receiving identical SMS messages from the same sender

### Preconditions

- An SMS sender is available.

### Steps

1. Receive an SMS.
2. Ask the sender to send another SMS with the same text.
3. Open the conversation, then close and relaunch Messaging.

### Expected Result

- Both received SMS messages appear in the conversation.
- After relaunch, neither message disappears nor appears again as a duplicate.

---

## Sending and receiving SMS concurrently in different conversations

### Preconditions

- Several conversations with available recipients exist.
- Network connectivity is available.

### Steps

1. Send an SMS in one conversation.
2. While sending, receive SMS messages from this recipient and another recipient.
3. Send an SMS in another conversation.
4. Check the history on the test device and the recipients' devices.

### Expected Result

- Each message appears in the corresponding conversation.
- Each recipient receives only the message addressed to them, with no duplicates.

---

## Receiving SMS from saved and unknown contacts

### Preconditions

- Two senders are available: one is saved in Contacts, and the other is not.
- No conversations with these senders exist yet.

### Steps

1. Receive SMS messages from both senders.
2. Check the conversation list.
3. Open each conversation.
4. Reply to the unknown sender.

### Expected Result

- The saved contact is displayed by name and the unknown sender by number.
- The messages appear in separate conversations.
- Only the unknown sender receives the reply.

---

## Receiving an SMS from a sender that does not support replies

### Preconditions

- A test sender with an alphanumeric name instead of a number, which does not support replies, is available.

### Steps

1. Receive an SMS while Messaging is in the background.
2. Open the notification shade.
3. Check the available actions.
4. Open the conversation.

### Expected Result

- The notification and conversation display the sender's name and SMS text.
- The `Reply` action is absent from the notification.

---

## Receiving identical text from different senders

### Preconditions

- Several SMS senders are available.

### Steps

1. Receive identical text from different senders.
2. Open each conversation and send distinguishable replies.
3. Check the recipients' devices.

### Expected Result

- The received SMS messages appear in separate conversations.
- Each recipient receives only their own reply.
- Messages are not merged because they contain identical text.

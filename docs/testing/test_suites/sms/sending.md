# Sending

## Sending several consecutive SMS messages

### Preconditions

- An SMS recipient is available.
- Network connectivity is available.

### Steps

1. Send several SMS messages in succession with distinguishable text.
2. Open the conversation history.
3. Check the received messages on the other device.
4. Compare the message content and count.

### Expected Result

- Both histories contain all sent messages.
- The text of each message is preserved, with no duplicates or missing messages.

---

## Retrying SMS sending after network recovery

### Preconditions

- An SMS recipient is available.
- On the test device, sending SMS without connectivity fails instead of waiting for the network to return.

### Steps

1. Disable cellular service (for example, enable airplane mode and turn off Wi-Fi if it is used for SMS).
2. Try to send an SMS and wait for an error.
3. Restore connectivity.
4. Retry sending the failed message.
5. Check the conversation history and the recipient's device.

### Expected Result

- The failed message is not displayed as successfully sent.
- After retrying, the recipient receives the message once.
- The history contains no extra successfully sent entry.

---

## Sending the same text again

### Preconditions

- A conversation with an available SMS recipient is open.

### Steps

1. Enter and send a text message.
2. After the message field clears, enter the same text again and send it.
3. Check the history on both devices.

### Expected Result

- Two separate outgoing SMS messages appear in the conversation.
- The recipient receives both messages with identical text.

---

## Sending and receiving SMS without internet access

### Preconditions

- A SIM card is active, and SMS is available without mobile data or Wi-Fi.

### Steps

1. Turn off Wi-Fi and mobile data, leaving cellular service enabled.
2. Send an SMS.
3. Receive a reply.
4. Return to the conversation list and reopen the conversation.

### Expected Result

- SMS can be sent and received without internet access.
- Both messages are saved in the history.

---

## Replying to an SMS from a short code

### Preconditions

- A test short code that supports sending and receiving SMS is available.
- Do not use paid or public services.

### Steps

1. Receive an SMS from the short code.
2. Open the conversation and send a reply.
3. Check that the test service receives the reply.
4. Receive another SMS from that number.

### Expected Result

- All messages appear in one conversation with the short code.
- The reply is addressed to the correct number.

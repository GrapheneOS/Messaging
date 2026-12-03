# Sim Configurations

## Using one active SIM and switching to the other after disabling the first

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- A conversation with an available recipient exists.

### Steps

1. Disable one SIM in system settings, leaving the other active.
2. Open a conversation, send an SMS, and receive a reply to the active number.
3. Enable the disabled SIM and disable the previously active SIM.
4. Send an SMS and receive a reply to the new active number.

### Expected Result

- In each state, the SMS is sent using the only active SIM.
- The recipient sees the corresponding sender's number.
- Replies appear in the history and are associated with the SIM to which they were sent.

---

## Receiving SMS on different SIMs at the same time

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Messages can be sent to both device numbers.

### Steps

1. Send SMS messages from different numbers to different SIMs on the test device at nearly the same time.
2. Open the corresponding conversations.
3. Check the content and displayed SIM information for each incoming message.

### Expected Result

- Each SMS appears in the corresponding conversation, without duplicates.
- The receiving SIM information matches the number to which the SMS was sent.

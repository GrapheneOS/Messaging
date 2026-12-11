# Sending

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending several SMS messages in succession

### Steps

1. Check the message count in the conversation on the sender's and recipient's devices.
2. Send several SMS messages with different texts in succession.
3. Verify that the recipient receives every SMS that was sent.
4. Compare the number and text of the new messages on both devices.

### Expected Result

- All SMS messages are sent and received.
- Each new SMS appears once on both devices.
- The texts are unchanged, and no messages are missing.

---

## Sending two separate SMS messages with identical text

### Preconditions

- An individual conversation with the recipient is open. Record the number of SMS messages with the chosen text in both devices' conversation histories before the test.

### Steps

1. Enter and send a text message.
2. After the message field clears, enter the same text again and send a second SMS.
3. Verify that exactly two new SMS messages with that text appear on each device.

### Expected Result

- Two separate outgoing SMS messages appear in the conversation.
- The recipient receives both messages with identical text.

---

## Sending and receiving SMS without internet access

### Preconditions

- An active SIM can send and receive SMS with Wi-Fi and mobile data off.

### Steps

1. Record the original Wi-Fi and mobile data settings.
2. Turn both off while leaving cellular service enabled. Independently confirm that internet access is unavailable and the SIM remains registered for SMS.
3. Send a text SMS and verify that it arrives unchanged on the other device.
4. Have the recipient reply with different known text and compare the received reply with that text.
5. Return to the conversation list and reopen the conversation. Check both messages. Restore the original Wi-Fi and mobile data settings, even if the test ends early.

### Expected Result

- SMS can be sent and received without internet access.
- Both messages are preserved in the conversation history.

---

## Replying to an SMS from a short code

### Preconditions

- A test short code can send and receive SMS. Do not use paid or government services.

### Steps

1. Receive an SMS from the short code.
2. Open the conversation and send a reply.
3. Verify that the test service receives the reply.
4. Receive another SMS from the same code.

### Expected Result

- All messages appear in the same conversation with the short code.
- The reply goes to the correct short code.

---

## Extra Coverage

### Retrying a failed SMS after restoring SIM registration

#### Preconditions

- The SIM is enabled but not registered on the mobile network or any other available SMS transport. Verify this state and the ability to restore registration independently.

#### Steps

1. Send an SMS.
2. Wait for the final `Not sent. Tap to try again.` error. Verify that the recipient did not receive the SMS.
3. Restore SIM registration on the network.
4. If the SMS is still marked as failed, long-press the empty area beside it to select it, then tap `Send`.
5. Verify that the recipient receives one SMS with the original text and that the conversation has no duplicates.

#### Expected Result

- Before registration is restored, the SMS is not shown as successfully sent.
- After a successful retry, the recipient receives one SMS and the error disappears.

---

### Retrying an SMS automatically after a temporary failure

#### Preconditions

- Use a non-emergency recipient, an active test SIM, and Messaging as the default SMS app. No other outgoing messages are queued.
- The test setup can confirm that the first attempt temporarily failed without delivery and can restore connectivity before the automatic retry period ends.
- Establish an observation period for automatic recovery and record the original connectivity settings.

#### Steps

1. Send one short text SMS. Confirm the initial temporary failure using the test setup. While connectivity is unavailable, check the original outgoing entry and verify that the recipient has not received the text.
2. Restore connectivity within the automatic retry period. Do not retry manually or tap `Send` again. Observe the conversation and the recipient's device within the established observation period.
3. Reopen the conversation.
4. On the sending and receiving devices, compare the number of entries with the test text, the text itself, and the final visible status. Restore the original connectivity settings.

#### Expected Result

- While awaiting retry, the outgoing entry is not marked sent or delivered. Waiting or retrying automatically is not a final failure.
- The original message is sent without manual action. The sender's history contains one matching entry, and the recipient receives the exact text once.

---

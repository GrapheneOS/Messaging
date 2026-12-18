# Load And Stability

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving a series of SMS messages in different conversations

### Preconditions

- Three sender devices are available. Run separate series of 10, 50, and 100 SMS messages, plus a 30-message series with ten from each sender. Record the exact text, sending order, and independently confirmed deliveries.
- Messaging is in the background.

### Steps

1. Receive the prepared series of SMS messages with distinct text from the senders over a short period. Record the senders, text, and sending order.
2. Open the conversation list and the corresponding conversations.
3. Close and reopen Messaging.
4. For each SMS with confirmed delivery, compare its text and sender's number with the recorded data. Check that it is in the correct conversation and count the entries. Record the time until all confirmed messages appear. Do not treat the measured time as meeting an SLA without an agreed threshold.

### Expected Result

- Every SMS with confirmed delivery appears in the corresponding conversation without duplicates.
- Message histories are accessible after restarting.

---

## Preserving a draft after an extended period in the background

### Preconditions

- One test conversation has a text draft confirmed by reopening it. Another conversation has known message history. Record both initial states.

### Steps

1. Run separate 30-minute and eight-hour tests with Messaging in the background. Do not clear app data. Record the actual duration of each period.
2. In the 30-minute run, receive an SMS in the other conversation ten minutes after putting Messaging in the background. In the eight-hour run, receive several SMS messages with distinct text during the period. Record the text of every delivered message.
3. Return to Messaging from Recent Apps if its card is still present.
4. Open both conversations. Verify that the draft is preserved and the new SMS messages appear only in the other conversation without duplicates or loss of the original history.

### Expected Result

- The draft is preserved.
- Each confirmed new SMS appears exactly once in the other conversation.
- The original history remains accessible.

---

## Extra Coverage

### Updating widgets during a series of incoming messages

#### Preconditions

- For the first run, add a conversation list widget and two individual conversation widgets for A and B. For the second run, if supported, add five widgets linked to different conversations. Record each widget's initial contents and linked conversation.

#### Steps

1. In the first run, receive 20 SMS messages, alternating between A and B for ten messages in each conversation. In the second run, receive 30 SMS messages with distinct text in the configured conversations and send several replies with distinct text.
2. In the second variant, check the replies on the recipients' devices.
3. Wait for the widgets to update. Compare each widget's latest messages and previews with the recorded incoming and outgoing messages, accounting for its visible row limit. Record the time until the final update without applying a performance threshold that has not been agreed.
4. Open each conversation from its widget and compare the history with the recorded incoming and outgoing messages.
5. Verify that each message with confirmed delivery appears once and the previous history remains accessible.

#### Expected Result

- Widgets update and show messages from the corresponding conversations.
- Tapping a widget opens the corresponding conversation.
- All delivered SMS messages remain in the history.

---

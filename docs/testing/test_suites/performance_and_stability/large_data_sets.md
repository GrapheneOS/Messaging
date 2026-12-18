# Large Data Sets

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Importing a large message history after setting Messaging as the default SMS app

### Preconditions

- Another app is the default SMS app.
- Android message storage contains 1,000 SMS messages across 20 conversations. If the test environment supports MMS, also prepare several MMS messages with different photos. Independently record the sender, direction, text, attachments, and number of messages.

### Steps

1. Go to `Settings > Apps > Default apps > SMS app` and select Messaging.
2. Open Messaging and complete the required setup.
3. Wait for the history to load within the observation period set for this device and data volume. At the end of that period, record any missing conversations or messages and continue the comparison.
4. Compare all 20 conversations with the reference data. Check the messages, their counts, and their direction. If MMS messages were prepared, check each one and open its photo. Record the load time, device, and build.
5. Restart Messaging and compare all 20 conversations with the reference data again. Verify that the message counts have not changed and there are no duplicates.

### Expected Result

- All original messages are available in their respective conversations.
- No duplicate messages appear after restarting.

---

## Scrolling through a large message history

### Preconditions

- Prepare separate histories containing 100, 1,000, and 10,000 SMS messages with unique identifiers in a known order. Use one data volume per run and record the device, build, and data set.
- Record the text and order of the first, several intermediate, and last messages in the test history.

### Steps

1. Open the conversation and check the latest messages. Measure how long it takes for the expected latest messages to appear after opening the conversation.
2. Scroll toward older messages, waiting for more history to load, until the first recorded message appears. Check intermediate messages along the way.
3. Return to the latest message and record the scroll time. Record the history size for each measurement.
4. Receive one text SMS from the same sender. Check the new latest message and the recorded messages from the earlier history.

### Expected Result

- The first and last messages are accessible.
- The new SMS appears once, and previously stored messages remain in the history.

---

## Switching quickly between saved drafts

### Preconditions

- Prepare two separate sets of conversations, one with five and one with ten. Each conversation has a distinct, known history and no draft.

### Steps

1. Create a draft with different text in each conversation.
2. Return to the list and reopen each conversation to verify that its draft was saved.
3. Switch between conversations ten times in the five-conversation set and 50 times in the ten-conversation set. In each run, edit only one predetermined draft. Record its final text, verify that no message was sent, and record the time taken separately.
4. Close and reopen Messaging.
5. Open each conversation.
6. Verify that only the edited draft contains the revised text, all other drafts remain unchanged, and no messages were sent.

### Expected Result

- The revised text is preserved only in the conversation where the draft was edited.
- The other drafts remain unchanged.
- No messages are sent automatically.

---

## Using a large conversation list

### Preconditions

- Prepare separate test profiles or reproducible sets of 100, 500, and 1,000 distinct conversations. The set of 500 contains exactly ten pinned and 20 archived conversations, with no overlap.
- Record the initial conversation list. Identify pinned and archived conversations separately and record the histories of selected other conversations.

### Steps

1. Open the conversation list and scroll from top to bottom. Record how long the list takes to appear. For each data volume, repeat opening and navigating the list ten times and record any freezes or crashes.
2. Open other conversations from the beginning, middle, and end of the list. Open the archive and check several of the archived conversations recorded earlier.
3. Close and reopen Messaging.
4. Compare the list and histories with their initial state. For the set of 500, verify that the main list contains 480 conversations, the archive contains 20, and ten of the 480 are pinned. Record the measured time without applying a performance threshold that has not been agreed.

### Expected Result

- Conversations open, and their pinned and archived states are preserved.
- Each history belongs to the selected conversation.
- Messaging does not freeze or crash.

---

## Receiving a series of SMS messages while viewing older messages

### Preconditions

- The conversation contains 1,000 SMS messages with distinct text in a known chronological order.
- Record older and most recent messages and prepare ten unique SMS messages from the sender.

### Steps

1. Scroll to older messages.
2. Receive the ten SMS messages while still in the older part of the conversation; do not scroll manually as they arrive.
3. Record which messages are visible and how the scroll position changes as SMS messages arrive.
4. Return to the latest message.
5. Verify that every delivered SMS appears once and the previously stored messages remain in the history.

### Expected Result

- All delivered SMS messages are available without duplicates.
- Older messages remain in the history.
- The latest message is accessible by scrolling to the end of the conversation.

---

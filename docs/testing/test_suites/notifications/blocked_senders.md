# Blocked Senders

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving messages while a sender is blocked and after unblocking

### Preconditions

- At least two separate conversations with different test senders have existing messages and working notifications. Neither number is blocked and Snooze is off. Record the initial histories and clear existing notifications.

### Steps

1. Open the first conversation's settings, choose the action to block the number, and confirm.
2. Put Messaging in the background and receive one SMS from each sender.
3. Check the notification shade before reopening Messaging. Then open the archive and inspect the blocked conversation.
4. Return to the main list, open `Blocked contacts`, and unblock the number.
5. Put Messaging in the background and receive another SMS from the same number.
6. Find the new notification by sender and test text. Open the conversation and compare the original history and both received messages with the test data.

### Expected Result

- Blocking moves the first conversation to the archive and adds the number to `Blocked contacts`.
- The blocked sender's message is saved without a notification. The other sender's message triggers a notification.
- Unblocking removes the number from `Blocked contacts` and returns the conversation to the main list.
- The next SMS triggers a notification. All messages from that number remain in one conversation without duplicates.

---

## Receiving MMS from a blocked sender with Auto-retrieve enabled

### Preconditions

- Use a separate test Owner profile with Messaging as the default SMS app, a SIM that supports MMS without roaming, two test senders A and B, and working notifications. Both conversations have known SMS histories, neither number is blocked, Snooze is off, and notifications are allowed. Record the original `Auto-retrieve` setting and enable it for the receiving SIM.
- Prepare two distinct photos. Independently verify automatic retrieval of MMS from an unblocked sender. Agree on a delivery and download observation period and clear existing notifications.

### Steps

1. Block sender A in Messaging. Verify that A appears in `Blocked contacts` and B remains unblocked. Return to the home screen.
2. From devices A and B, send one photo MMS each, using different photos. Check notifications throughout the agreed download observation period. Do not start a download manually.
3. Open `Archived` and inspect A's conversation without starting an MMS download.
4. Return to the main list, open B's conversation, and compare the received photo with its source.
5. Unblock A, restore the original `Auto-retrieve` setting even if the check fails, and compare the original SMS histories.

### Expected Result

- The blocked sender's MMS appears as an undownloaded message. Its photo is not downloaded automatically and no new notification appears for A while the number is blocked.
- B's MMS downloads automatically and triggers a notification. Each message is in the corresponding sender's conversation.
- The original SMS histories are preserved. Record the observed outcome if delivery or retrieval fails. Successful delivery from B does not establish delivery from A.

---

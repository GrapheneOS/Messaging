# New Conversation

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Creating a conversation after deleting its history

### Preconditions

- Use a separate Owner test profile with SMS sending and reception available. There is an individual conversation with an unblocked number, a received SMS with known text and an empty composer. Record the original history. No other messages arrive.

### Steps

1. Long-press the conversation, tap `Delete` and confirm. Wait for the result within the defined waiting period. Verify that the conversation is absent from the list.
2. Receive a new SMS from the same number.
3. Open the conversation containing the new SMS and send a reply. Wait for sending to finish and verify receipt on the second device. Close and reopen the conversation; verify that the old messages do not reappear.

### Expected Result

- The conversation contains only the new incoming SMS and the sent reply.
- The deleted history is not restored.
- The sender receives the reply once with the exact sent text.

---

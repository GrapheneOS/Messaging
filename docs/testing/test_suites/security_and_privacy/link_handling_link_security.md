# Link Handling Link Security

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Viewing an SMS that contains a link without opening the browser

### Preconditions

- Messaging is the default SMS app. Notifications are enabled for the test conversation, the sender is not blocked, and Snooze is off.
- Record the original `YouTube link previews` setting in `Settings > Privacy`, or `Settings > General > Privacy` with multiple active SIMs, then turn it off. Restore the original value after the test.

### Test Data

- `https://example.com/?a=1&b=2`

### Steps

1. Receive an SMS containing the link.
2. Tap the notification to open the conversation. Do not tap the link.
3. Return to the conversation list and reopen the same conversation. Verify that the SMS is preserved, the link text is unchanged, and the browser did not open.

### Expected Result

- Receiving or viewing the SMS does not open the browser automatically.
- The link text is preserved.

---

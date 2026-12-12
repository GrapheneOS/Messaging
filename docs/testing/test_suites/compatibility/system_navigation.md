# System Navigation

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Closing the attachment panel without removing entered text

### Preconditions

- A conversation with an empty composer is open.
- Repeat the test with Android gesture and three-button navigation if both are available. Record and restore the original navigation mode.

### Steps

1. Enter text.
2. Tap the attachment button (plus icon) without selecting a menu item.
3. Use Back.
4. If the keyboard appears, dismiss it using Back.
5. Return to the conversation list and reopen the same conversation. Verify that the draft text is preserved and there are no attachments.

### Expected Result

- Back closes the attachment panel without removing the entered text.
- The draft is preserved without attachments. No SMS is sent automatically.

---

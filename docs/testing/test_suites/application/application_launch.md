# Application Launch

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Launching Messaging with existing history and a draft
### Preconditions

- Initial setup is complete. At least two conversations contain messages and have no drafts. Record the message text in both conversations.

### Steps

1. Open one conversation, enter a draft, and return to the list.
2. Return to the home screen and launch Messaging again.
3. Open the other conversation. Verify that its history is unchanged and the message field is empty.
4. Put the app in the background and return to it through Android's recent apps screen.
5. Verify that the second conversation is still open if Android retained its screen.
6. Return to the list, open the first conversation, and verify that the draft is preserved and its history is unchanged.

### Expected Result

- Both conversation histories are preserved.
- Returning through recent apps opens the same conversation if Android retained its screen.
- The draft is preserved in the first conversation; the second has no draft.

---

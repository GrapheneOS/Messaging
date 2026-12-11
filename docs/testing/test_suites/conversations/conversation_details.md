# Conversation Details

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Available actions in individual and group conversations

### Preconditions

- Use a device that supports voice calls with initial setup complete and Contacts permission granted to Messaging. An individual conversation exists with a saved contact with a valid non-emergency number, and a group includes that contact and another recipient. A compatible Contacts app is installed.

### Steps

1. Open the individual conversation and verify that the top bar has a call button.
2. Tap the conversation title to open settings. Tap `Contact info` and verify that the correct contact card opens.
3. Close the card, exit conversation settings, return to the main list, and open the group.
4. Verify that the group top bar has no button to call the entire group.
5. Tap the group title to open settings and verify that both recipients are displayed.
6. Exit group settings and return to the main list.
7. Reopen the individual conversation, verify that the call button is available, tap its title, and verify that `Contact info` is available.

### Expected Result

- An individual conversation has a call button. `Contact info` opens the correct contact card.
- The group has no button to call the whole group. Both recipients are displayed in group settings; actions for individual participants may be available.
- The call button and `Contact info` are still available when the individual conversation is reopened.

---

## Extra Coverage

### Call button on a device without voice calling support

#### Preconditions

- Use a test device that Android identifies as not supporting voice calls, for example a data-only device with an existing SMS history. Airplane mode or removing the SIM from a voice-capable phone is not sufficient.
- An individual conversation exists with a saved contact and a valid non-emergency phone number. Messaging has access to contacts and a compatible Contacts app is installed.

#### Steps

1. Open the individual conversation and verify that there is no call button in the top bar. Do not place a call.
2. Tap the conversation header to open its settings. Tap `Contact info` and compare the contact card with the saved contact.
3. Close the contact card and leave the conversation settings. Verify that the call button is still absent from the conversation's top bar.

#### Expected Result

- The call button is not displayed even though the contact has a valid phone number.
- The conversation opens. `Contact info` opens the correct contact card. The call button does not appear after returning.

---

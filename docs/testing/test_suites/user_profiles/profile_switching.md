# Profile Switching

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving SMS while switching user profiles

### Preconditions

- Save the same number under different names in Contacts in the Owner and secondary profiles. Messaging has access to Contacts in both profiles. The Owner profile has a conversation with this contact and a text draft.

### Steps

1. In the Owner profile, open the conversation and check its existing messages and draft.
2. Switch to the secondary profile and put Messaging in the background.
3. Clear existing Messaging notifications, receive an SMS, and open the notification shade.
4. Verify that the notification shows the secondary profile's contact name and the SMS text.
5. Switch to the Owner profile and open the original conversation.
6. Verify that the Owner profile's contact name and the received SMS appear and that the previous messages and draft are still present.
7. Receive another SMS with different text from the same sender.
8. Verify that both new SMS messages appear in the same conversation and that the draft is unchanged.

### Expected Result

- Each profile uses its own saved contact name.
- Both SMS messages appear once in the existing Owner conversation.
- The previous messages and draft are preserved.

---

## Extra Coverage

### Preserving Owner data after deleting a test secondary profile

#### Preconditions

- Use a disposable secondary profile created only for this test. Before deleting it, record the contacts, SMS history, and draft text in the Owner profile.

#### Steps

1. Switch to the test secondary profile and create a local contact. Set up Messaging if supported in that profile.
2. Switch to the Owner profile and delete only the test secondary profile in Android's user settings. Verify that it no longer appears in the user list.
3. Compare the Owner profile's contacts, SMS history, and draft with the original data.
4. Receive a new SMS with different text from the sender and verify that it appears once in the correct conversation.

#### Expected Result

- Only the test secondary profile is deleted.
- The Owner profile's contacts, SMS history, and draft remain available. Messages are neither lost nor duplicated, and new SMS messages can still be received.

---

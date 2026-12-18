# Os Update

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving messages after a GrapheneOS update

### Preconditions

- An official GrapheneOS update is available for a separate test Pixel. Record the original OS and Messaging versions. Confirm that the test devices can send and receive SMS and MMS.
- The conversations contain incoming and outgoing SMS with known text, MMS with a known photo, and a saved draft. Reopen the draft's conversation and verify its text.
- Record compatible general and SIM settings, and the conversation bindings for both widget types before updating.

### Steps

1. Record the original message history and draft text.
2. Install the update using the normal Android update flow.
3. Unlock the device and open Messaging.
4. Before receiving any new messages, check the original messages, photos, draft, general settings, SIM settings, and the positions and bindings of both widget types.
5. Send an SMS and receive a reply. Send a new MMS with a known photo and receive another MMS.
6. Verify the outgoing messages on the recipient's device and open the received photo.
7. Return to the home screen. Compare widget previews and message history with Messaging.

### Expected Result

- Previous messages, attachments, and the draft remain available. Recorded compatible settings and widget bindings persist, and the widgets update with the correct new messages.
- SMS and MMS can be sent and received after the update. No messages are duplicated.

---

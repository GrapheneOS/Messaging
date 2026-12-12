# Screen Lock

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Locking the screen while editing an MMS

### Preconditions

- A conversation with the recipient is open and the composer is empty. Screen lock is configured. Prepare short text and a short addition that will fit in an SMS after removing the subject.

### Steps

1. Enter the text. Select `Show subject field` from the conversation menu, enter a subject and tap `OK`.
2. Lock the device for 30 seconds.
3. Unlock the device and return to Messaging. Verify that the original text, subject and recipient are preserved.
4. Append the short text. Remove the subject with the X button (`Delete subject`) on the subject chip.
5. Verify that the `MMS` indicator disappears and the message has not been sent. Tap the send button once.
6. Compare the received SMS on the recipient's device with the final text.

### Expected Result

- The original text, subject and recipient are preserved after unlocking. After removing the subject and sending, the recipient receives one SMS with the final text.
- No message is sent before the send button is tapped.

---

## Locking the screen immediately after sending an MMS

### Preconditions

- The device can send MMS, and the recipient's device is available. Use a recognizable photo and short unique text. Screen lock is configured. Agree on a delivery window. Use a conversation with an empty composer and record its initial history.

### Steps

1. Enter text, attach the photo, wait for it to be ready, and tap send once.
2. Lock the device immediately.
3. Check the recipient's device for the MMS within the agreed delivery window. Unlock the test device when the MMS arrives or the window ends, whichever happens first.
4. Open the original conversation.
5. Verify that one outgoing MMS with the expected content appears and the composer is empty. Compare the history and content with the received MMS. If the MMS does not arrive or the send status remains unclear, record the actual outcome. Do not resend during the check.

### Expected Result

- The recipient receives exactly one MMS with the original text and photo within the agreed delivery window.
- The original conversation shows one new outgoing entry with the original content and a successful send status.
- The composer is empty.

---

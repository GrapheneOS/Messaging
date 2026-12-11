# Keyboard

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving text when switching between the keyboard and attachments

### Preconditions

- A one-to-one conversation with a phone number is open and the compose field is empty. Prepare a photo suitable for MMS. A short message with no attachments would be sent as SMS.

### Steps

1. Enter two lines, `line1` and `line2`, and place the cursor at the end of the first line.
2. Open and close the attachment panel. Check whether the keyboard reappears and verify that both lines are still present.
3. Add the prepared photo from the media picker and wait for it to finish processing.
4. Return to the compose field, place the cursor at the end of the second line, and append ` end`.
5. Remove the photo and wait for the compose field to update.
6. Verify that both lines remain, the send button is available, and the `MMS` indicator disappears. Do not send the message.

### Expected Result

- The draft has exactly two lines: `line1` and `line2 end`. After the photo is removed, the `MMS` indicator disappears and the send button remains available.
- No message is sent.

---

## Restoring the keyboard after closing the attachment panel

### Preconditions

- A one-to-one conversation is open with an empty compose field. Use an on-screen keyboard that supports line breaks and text short enough to remain an SMS.

### Steps

1. Enter the first line with the keyboard open.
2. Open and close the attachment panel. Verify that the keyboard reappears.
3. Use Android Back to hide the keyboard. Open and close the attachment panel again without tapping the compose field. Verify that the keyboard stays hidden.
4. Tap the compose field, insert a line break, and enter a second line. Verify that both lines are in the draft and no new outgoing message appears in the conversation.
5. Tap the send button once. On the recipient's device, verify that one SMS arrives with both lines and no attachments.

### Expected Result

- Closing the attachment panel restores the keyboard only if it was previously open.
- A line break does not send the message. Tapping the send button creates one outgoing SMS, and the recipient receives both lines without attachments.

---

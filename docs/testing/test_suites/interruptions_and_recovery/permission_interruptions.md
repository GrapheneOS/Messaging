# Permission Interruptions

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving an MMS draft after changing the default SMS app

### Preconditions

- Messaging is the default SMS app and another SMS app is installed. The test conversation has a saved draft with text and a photo. Reopen it and verify the draft before changing the default.

### Steps

1. Open the conversation with the draft.
2. Select the other app under `Settings > Apps > Default apps > SMS app`.
3. Launch Messaging. From the setup screen, make it the default SMS app again and restore the required permissions. Confirm in Android settings that Messaging is the default SMS app.
4. Open the original conversation. Verify that the original text and photo remain in the draft and no new MMS was sent.

### Expected Result

- The text and photo are preserved in the draft.
- The MMS is not sent automatically.

---

## Extra Coverage

### Selecting recipients after restoring Contacts access

#### Preconditions

- Messaging is the default SMS app and has the required permissions. Android allows the `Contacts` permission to be revoked without changing the default SMS app.
- At least two contacts with different numbers are saved. The selected SIM supports group MMS, its correct own number is set, and group MMS is enabled. Both recipients can receive the message.

#### Steps

1. Open the new conversation screen. Long-press a saved contact to start creating a group without opening a one-to-one conversation.
2. Open `Settings > Apps > Messaging > Permissions > Contacts` and select `Don't allow`.
3. Return to Messaging. Follow the permission prompt and restore Contacts access from the offered settings shortcut or through Android settings.
4. Open the new conversation screen again. Long-press the first contact, then tap the second. Verify that exactly the two test numbers are selected, confirm the group and enter short text. Verify that neither device receives the message before sending. Send it once and check the text on both devices.

#### Expected Result

- Without the `Contacts` permission, the app prompts for the required permission.
- After access is restored, both contacts are available for selection.
- The message is not sent automatically. After tapping send, both recipients receive a group message with the exact text.

---

### Restoring microphone access after leaving Messaging

#### Preconditions

- A conversation contains a saved draft with text and a photo. Messaging has microphone access.

#### Steps

1. Open the conversation and start recording audio.
2. Open `Settings > Apps > Messaging > Permissions > Microphone` and deny access.
3. Return to Messaging and try to record audio.
4. Verify that a new recording does not start without permission.
5. Restore microphone access in Android settings.
6. Open the original conversation, record audio and play it.
7. Verify that the original text and photo remain in the draft.

#### Expected Result

- A new recording cannot start without permission.
- After permission is restored, audio can be recorded and played.
- The original draft is preserved.

---

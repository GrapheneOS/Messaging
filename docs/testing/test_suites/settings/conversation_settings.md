# Message Sounds and Notifications

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Independent settings for outgoing and incoming message sounds

### Preconditions

- Messaging is the default SMS app. The test conversation is not blocked or snoozed.
- Notifications are allowed, the relevant notification channel is not silent, the device is in normal sound mode with audible volume, and Do Not Disturb is off. Confirm SMS delivery and sound playback with the sender. Record both original toggle values.

### Test Data

- Four combinations: both sounds on, outgoing sound only, in-conversation sound only, and both off.

### Steps

1. Open `Settings` in Messaging. Select `General` if it appears.
2. Set one combination from Test Data.
3. Return to the latest messages in the test conversation. Send a text SMS and check the outgoing sound. Once any sound finishes, receive a text reply without closing the conversation.
4. Check the incoming sound. Reopen general settings and check both toggle values.
5. Repeat for the remaining combinations. Restore both original toggle values even if an error occurs.

### Expected Result

- Under the stated conditions, sending plays a sound when `Outgoing message sounds` is on and is silent when it is off.
- A reply in the open conversation plays a sound when `In-conversation message sounds` is on and is silent when it is off.
- Both toggle values are preserved.

---

## Limiting incoming message sound duration in an open conversation

### Preconditions

- Messaging is the default SMS app. The conversation is not blocked, Snooze is off, and app and conversation notifications are allowed.
- The device is in normal sound mode, and Do Not Disturb is off. Record the original settings and turn on `In-conversation message sounds`. Restore the original values after testing, even if an error occurs.
- Choose an audible notification sound that lasts longer than five seconds. Confirm sound playback and SMS delivery. Prepare a sender and a way to record when each message arrives and when sound starts and ends. Eliminate other sounds.

### Steps

1. Open the latest messages in the test conversation and receive text SMS A. Wait for the sound to stop and record its duration.
2. After the sound stops, receive SMS B. While B's sound is still playing, receive SMS C in the same open conversation. Record arrival times and any overlapping, restarted, or extended sound. If C arrives after B's sound ends, repeat with new SMS messages containing distinct text.
3. After B's sound ends, receive SMS D and verify that a new sound starts and stops normally.
4. Compare all received messages with the sent messages. Restore the changed settings.

### Expected Result

- A's sound stops after about five seconds, allowing for device delays and measurement error, without playing the entire long sound.
- Receiving C while B's sound is playing does not overlap, restart, or extend the sound. The duration is measured from the start of B's sound, not from C's arrival.
- After the previous sound ends, D starts a new sound that stops normally.
- All received SMS messages are shown once with their original text. Sound suppression does not prevent delivery.

---

## Extra Coverage

### Changing Android notification settings through Messaging

#### Preconditions

- Messaging notifications and notifications for the test conversation work. The conversation is not blocked, and Snooze is off.
- The conversation has a saved text draft. Record the original notification settings for Messaging and for the conversation. Restore them after testing, even if the test ends early.

#### Steps

1. Open `Settings` in Messaging, select `General` if present, and tap `Notifications`.
2. Turn off Messaging notifications in the Android settings that open.
3. Return to Messaging and open the conversation with the draft.
4. Put Messaging in the background and receive an SMS in this conversation.
5. Check the notification shade before opening the conversation. Then open it and check the incoming SMS and saved draft.
6. Return to Messaging `Settings`, select `General` if present, open `Notifications`, and turn on app notifications. Verify that notifications are allowed for the test conversation.
7. Put Messaging in the background and receive a second text SMS.
8. Verify that a notification appears.
9. Open the conversation and verify that both SMS messages and the original draft are preserved.

#### Expected Result

- The Android notification settings for Messaging open.
- The draft is preserved.
- With notifications off, the first SMS appears in the conversation history without a notification.
- After notifications are turned on, the next SMS triggers a notification.

---

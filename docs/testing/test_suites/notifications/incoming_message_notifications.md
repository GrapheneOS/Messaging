# Incoming Message Notifications

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving notifications after restoring notification permission

### Preconditions

- Messaging is the default SMS app and one SIM is active. Notifications work for the test conversation, its number is unblocked, and Snooze is off. Clear old Messaging notifications. Record the original notification permission and restore it at the end, even if stopping early.

### Steps

1. In Android `Settings > Apps > Messaging > Notifications`, turn off app notifications without changing the default SMS app or other permissions.
2. Close and relaunch Messaging.
3. Send an SMS, verify delivery, and put the app in the background.
4. Receive an SMS reply and check the notification shade.
5. Re-enable notifications in Android settings.
6. Return to Messaging without opening the test conversation. Put the app in the background, receive another SMS containing text, and check the notification shade.
7. Open the conversation and verify that the outgoing SMS and both incoming SMS messages appear once.

### Expected Result

- SMS sending and receiving work with notifications disabled. Initial setup does not appear again.
- An SMS received with notifications disabled does not trigger a notification.
- After restoring permission, the new SMS triggers a notification.
- The outgoing and incoming SMS messages remain in the history without duplicates.

---

## Updating a notification when multiple SMS messages arrive

### Preconditions

- Notifications are allowed. A conversation with a saved contact is not open, and there are no Messaging notifications in the shade.

### Steps

1. Put Messaging in the background and receive an SMS.
2. Expand the notification.
3. Receive two more SMS messages with different texts from the same contact. Wait for the notification to update after each arrival before receiving the next.
4. Expand the updated notification.
5. Open the conversation from the notification.

### Expected Result

- A single notification for the conversation updates. Visible texts in the expanded notification are in arrival order, subject to Android's display limits.
- All SMS messages appear in the history. Opening the conversation dismisses the notification.

---

## Distinguishing photo-only MMS notifications from MMS with a photo and text

### Preconditions

- Use a test Owner profile with Messaging notifications allowed. Lock screen privacy settings must not interfere with checking on an unlocked device. A saved contact can send two MMS messages with distinct photos. MMS works on both devices, the contact is unblocked, and conversation notifications are not snoozed. Enable `Auto-retrieve` for the test SIM. Record the original settings and clear existing notifications.
- For the orientation variant, prepare a received nonsquare JPEG with asymmetric markers. Its pixels are stored sideways and its EXIF orientation specifies a quarter turn. Independently confirm the orientation tag in the received attachment because the carrier or file provider may apply the rotation before delivery.

### Steps

1. Put Messaging in the background. Receive an MMS containing one photo and no subject or text. In the notification shade on the unlocked device, find the notification by the sender's saved name and verify that it refers to a photo.
2. Open the notification and compare the photo in the corresponding conversation with the sent photo.
3. Verify that the conversation's notification disappears. If it remains, record the outcome and dismiss it before the next variant.
4. Put Messaging in the background again. Receive a second MMS with a different photo and text. Check the sender and text in the shade. If Android displays a photo and the orientation variant is prepared, compare the thumbnail with a correctly oriented reference before opening the notification. Open it and check the text and photo.
5. Compare both messages in the history. Restore changed notification and MMS settings at the end, even if stopping early.

### Expected Result

- The fully received photo-only MMS notification names the correct saved sender and indicates a photo instead of repeating text from an older message. The English fallback label is `Picture` if Android displays it. Not every system layout shows a thumbnail.
- Where the layout supports text previews, the second notification shows the new text rather than the photo-only fallback.
- Each notification opens the correct conversation. Both messages remain separate with their corresponding photos and text.
- When the orientation fixture is confirmed and the thumbnail is shown, the thumbnail matches the reference without extra rotation.

---

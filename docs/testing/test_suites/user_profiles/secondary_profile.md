# Secondary Profile

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## MMS download settings are unavailable in a secondary profile

### Preconditions

- An active SIM is available. In the Owner profile, `Auto-retrieve` and `Roaming auto-retrieve` are enabled.

### Steps

1. Switch to the secondary profile.
2. With one active SIM, open `Settings > Advanced`. With multiple active SIMs, open `Settings` and select the relevant SIM.
3. Verify that the `Auto-retrieve` and `Roaming auto-retrieve` settings show `Only the Owner user can download MMS`.
4. Try to change each setting and verify that neither can be changed.
5. Switch to the Owner profile and open the settings for the same SIM.
6. Verify that both settings are still enabled.
7. Return to the conversation list. Receive an MMS with a photo and verify that it downloads automatically.
8. Open the photo and compare it with the one sent.

### Expected Result

- The MMS download settings cannot be changed in the secondary profile.
- The Owner profile's settings are unchanged.
- The MMS downloads automatically in the Owner profile, and the photo opens.

---

## SMS notification from an unknown number in a secondary profile

### Preconditions

- The secondary profile is active and Messaging is the default SMS app there. Calls, SMS, and notifications are allowed. The sender is not blocked, and the conversation is not snoozed.
- Run two variants. In both, the sender's number is not saved in the secondary profile. In the first, it is not saved in either profile. In the second, it is saved under a name only in the Owner profile.

### Steps

1. Receive an SMS.
2. Open the notification shade in the secondary profile.
3. Verify that the notification shows the sender's number and the received text, not the contact name from the Owner profile.

### Expected Result

- The notification shows the sender's number and the SMS text.
- The Owner profile's contact name is not shown for a number that is unsaved in the secondary profile.

---

## SMS notifications from different senders in a secondary profile

### Preconditions

- The secondary profile is active and Messaging is its default SMS app. Calls, SMS, and notifications are allowed. Neither sender is blocked, and neither conversation is snoozed.
- Put Messaging in the background. Prepare three identifiable SMS messages: A1 and A2 from the first sender and B1 from the second.

### Steps

1. Receive A1 and check its notification without opening or dismissing it.
2. Receive B1 from the second sender, then A2 from the first. Leave the existing notifications untouched.
3. Open the notification shade. If Android groups the Messaging notifications, expand the group. Compare the sender and text for each of the three SMS messages.

### Expected Result

- All three SMS messages are represented in the notification shade with the correct senders and text.
- B1 does not replace A1, and A2 does not replace the earlier SMS from the same sender. The messages may appear in a notification group.

---

## Hiding SMS text on the secondary profile's lock screen

### Preconditions

- Calls and SMS are allowed in the secondary profile, Messaging is the default SMS app, and notifications for the sender are enabled.
- Android's lock screen settings for the secondary profile hide sensitive notification content.

### Steps

1. Switch to the secondary profile and lock the device.
2. Receive an SMS.
3. Verify that the SMS text is not visible on the lock screen.
4. Unlock the device and open the notification shade. Check the new SMS notification.

### Expected Result

- The SMS text is hidden while the device is locked.
- The notification shows the received text after the device is unlocked.

---

## Changing a contact name only in a secondary profile

### Preconditions

- The same phone number is saved under different names in the Owner and secondary profiles. Use test contacts and record both original names.
- Messaging is the default SMS app in both profiles and has Contacts access in both. Calls and SMS are allowed in the secondary profile, and its notifications are enabled and not muted.

### Steps

1. Switch to the secondary profile, clear existing notifications, and put Messaging in the background. Receive an SMS and check the sender name in its notification.
2. Change the sender's contact name in Contacts in the secondary profile.
3. Put Messaging in the background, receive another SMS with different text, and check the sender name in the new notification.
4. Switch to the Owner profile. Open the conversation and check the contact name and both received messages.
5. Restore the original contact name in the secondary profile after recording the result, even if the test ends early.

### Expected Result

- The new notification in the secondary profile uses the changed contact name.
- The contact name in the Owner profile is unchanged.
- Both SMS messages are available in the Owner conversation history.

---

## Opening Messaging from an SMS notification in a secondary profile

### Preconditions

- The Owner profile has a conversation with existing messages.
- Messaging is the default SMS app in both profiles. Calls, SMS, and notifications are allowed in the secondary profile. The sender is not blocked and the conversation is not snoozed.

### Steps

1. Switch to the secondary profile and put Messaging in the background.
2. Receive an SMS from the sender of the existing Owner conversation.
3. Expand the notification and verify that it offers no reply, `Mark as read`, or download action.
4. Tap the notification text. Check which screen opens without selecting a conversation.
5. Switch back to the Owner profile and open the original conversation.

### Expected Result

- The secondary profile's notification offers no reply, `Mark as read`, or download action.
- Tapping it opens the Messaging conversation list in the secondary profile, not the Owner profile's conversation.
- The original messages and the new SMS are available in the Owner profile.

---

## Receiving SMS after re-enabling notifications in a secondary profile

### Preconditions

- Calls and SMS are allowed in the secondary profile. Messaging is the default SMS app in both profiles.
- Messaging notifications are enabled and working in both profiles. The sender is not blocked and the conversation is not snoozed. Clear existing notifications and prepare two SMS messages with different text.

### Steps

1. Switch to the secondary profile.
2. In Android settings for that profile, open `Settings > Apps > Messaging > Notifications` and disable notifications for Messaging.
3. Put Messaging in the background and receive the first SMS.
4. Open the notification shade and verify that no notification appears for the first SMS.
5. Re-enable Messaging notifications in the same Android settings.
6. Put Messaging in the background and receive the second SMS. Check its notification before switching profiles.
7. Switch to the Owner profile. Verify that Messaging notifications are still enabled, then open the conversation and check both SMS messages.
8. Restore the secondary profile's original notification settings, even if the test ends early.

### Expected Result

- No notification appears for the first SMS while Messaging notifications are disabled in the secondary profile.
- The second SMS triggers a notification after notifications are re-enabled.
- Both SMS messages are saved once in the Owner profile.

---

## Clearing secondary-profile SMS notifications by opening the conversation list

### Preconditions

- Calls, SMS, and notifications are allowed in the secondary profile. Messaging is its default SMS app. The senders are not blocked and their conversations are not snoozed.
- Messaging is in the background.

### Steps

1. Receive SMS messages from different senders.
2. Open the notification shade and verify that the received SMS messages appear in notifications.
3. Open Messaging in the secondary profile, navigate to the conversation list, and verify that the top of the list is visible.
4. Open the notification shade and verify that the notifications for these SMS messages are gone.
5. Switch to the Owner profile and verify that the received SMS messages are still in the conversation histories.

### Expected Result

- Opening the top of the conversation list clears notifications for the SMS messages in the secondary profile without requiring other notifications to disappear.
- The received SMS messages remain in the Owner profile's conversation histories.

---

## Disabling and restoring call and SMS access in a secondary profile

### Preconditions

- The Owner profile has saved contacts, a conversation with SMS messages, and a text draft. The secondary profile has its own contacts. The same phone number is saved under a different name in each profile.
- Calls and SMS are allowed in the secondary profile.

### Steps

1. Switch to the secondary profile and check its saved contacts.
2. Open Messaging and check what content is available.
3. Put Messaging in the background, receive an SMS, and verify that a notification appears.
4. Switch to the Owner profile and open `Settings > System > Multiple users`.
5. Turn off call and SMS access for the secondary profile.
6. Switch to the secondary profile and try to open Messaging. Verify that its regular content is unavailable.
7. If `This app isn't allowed by the device owner.` appears, tap `OK` and verify that Messaging closes.
8. Receive another SMS and check whether its notification appears in the secondary profile.
9. Switch to the Owner profile and restore call and SMS access for the secondary profile.
10. Switch to the secondary profile, open Messaging, and complete initial setup if prompted.
11. Put Messaging in the background, receive another SMS, and verify that its notification appears.
12. Switch to the Owner profile and verify that its contacts, previous messages, and draft are preserved.

### Expected Result

- Messaging is available in the secondary profile while access is allowed.
- Its regular content is unavailable while access is disabled. If the warning appears, `OK` closes Messaging.
- After access is restored, Messaging opens and new SMS notifications appear again.
- The Owner profile's contacts, messages, and draft are preserved.

---

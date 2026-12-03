# Secondary Profile

## Restrictions on MMS download settings in a secondary profile

### Preconditions

- A SIM card is active on the device.
- The Owner profile and a secondary profile with calls and SMS allowed exist. The SIM settings section is available in both profiles.
- `Auto-retrieve` and `Roaming auto-retrieve` are enabled in the Owner profile.

### Steps

1. Switch to the secondary profile.
2. In Messaging, open `Settings > Advanced` with one active SIM. With multiple active SIMs, open `Settings` and select the relevant SIM.
3. Check `Auto-retrieve` and `Roaming auto-retrieve`, and try to change them.
4. Return to the Owner profile and check both settings.

### Expected Result

- The switches are unavailable in the secondary profile, and `Only the Owner user can download MMS` is displayed.
- The values in the Owner profile remain unchanged.

---

## Sender name in a secondary profile notification

### Preconditions

- Calls, SMS, and notifications are allowed in the secondary profile.
- One number is saved under different names in the Owner and secondary profiles.

### Steps

1. Switch to the secondary profile.
2. Receive an SMS from this contact.
3. Check the notification.

### Expected Result

- The notification displays the name from the secondary profile's Contacts and the received text.
- The name from the Owner profile is not used.

---

## Notification from an unknown number in a secondary profile

### Preconditions

- SMS and notifications are allowed in the secondary profile.
- The sender's number is not saved in its Contacts.

### Steps

1. Receive an SMS.
2. Open the notification shade in the secondary profile.
3. Check the number and text.

### Expected Result

- The notification displays the sender's number and received text.
- No name is displayed for the unsaved contact.

---

## Notifications from different senders in a secondary profile

### Preconditions

- The secondary profile is active, and SMS and notifications are allowed.

### Steps

1. Receive an SMS from one sender.
2. Without dismissing the notification, receive an SMS from another sender.
3. Open the notification shade.

### Expected Result

- Both notifications are available with their corresponding senders and text.
- The second notification does not replace the first.

---

## Hiding SMS text on the secondary profile lock screen

### Preconditions

- Calls and SMS are allowed for the secondary profile, and Messaging notifications are enabled.
- The system settings of this profile hide sensitive notification content on the lock screen.

### Steps

1. Switch to the secondary profile and lock the device.
2. Receive an SMS.
3. Check the lock screen.
4. Unlock the device and open the notification shade.

### Expected Result

- The SMS text is not displayed while the device is locked.
- After unlocking, the notification contains the received text.

---

## Downloading MMS in the Owner profile when downloads are unavailable in a secondary profile

### Preconditions

- A SIM card is active on the device.
- The Owner profile and a secondary profile with calls and SMS allowed exist. The SIM settings section is available in both profiles.
- `Auto-retrieve` is enabled in the Owner profile and MMS downloading is available.

### Steps

1. Switch to the secondary profile, open SIM settings, and check `Auto-retrieve`.
2. Return to the Owner profile and open SIM settings through `Settings > Advanced` (with multiple SIMs, select the relevant SIM).
3. Check `Auto-retrieve`, receive an MMS with a photo, and open it.

### Expected Result

- `Auto-retrieve` is unavailable in the secondary profile.
- `Auto-retrieve` remains enabled in the Owner profile; the MMS downloads and the photo opens.

---

## Changing a contact's name only in the secondary profile

### Preconditions

- One number is saved under different names in the Owner and secondary user profiles.
- Notifications are allowed.

### Steps

1. Receive an SMS in the secondary profile and check the name.
2. Change the contact's name in the secondary profile's Contacts.
3. Receive another SMS and check the new name.
4. Switch to the Owner profile and open the conversation.

### Expected Result

- The new secondary profile notification uses the updated name.
- The name in the Owner profile remains unchanged.
- Both SMS messages are accessible in the Owner profile's history.

---

## Accessing message history through a secondary profile notification

### Preconditions

- The Owner profile contains a conversation with saved history.
- Calls, SMS, and notifications are allowed in the secondary profile.

### Steps

1. Switch to the secondary profile and put Messaging in the background.
2. Receive an SMS from a sender with an existing conversation in the Owner profile.
3. Expand the notification and check the available actions.
4. Tap the notification text.
5. Return to the Owner profile and open the original conversation.

### Expected Result

- The secondary profile notification does not contain Reply, Mark as read, or Download actions.
- Tapping it opens Messaging without directly exposing the Owner profile conversation history.
- The original history and the new SMS are preserved in the Owner profile.

---

## Incoming SMS after restoring secondary profile notifications

### Preconditions

- Calls and SMS are allowed for the secondary profile.
- Messaging notifications are enabled in both the Owner and secondary profiles.

### Steps

1. Switch to the secondary profile.
2. Open `Settings > Apps > Messaging > Permissions > Notifications` and disable notifications.
3. Put Messaging in the background and receive an SMS.
4. Check the notification shade.
5. Allow notifications again in the same system settings.
6. Put Messaging in the background and receive another SMS.
7. Switch to the Owner profile and open the conversation.

### Expected Result

- While notifications are disabled in the secondary profile, no notification appears for the first SMS.
- After enabling notifications, a notification appears for the new SMS.
- Both SMS messages are preserved in the Owner profile without duplicates.

---

## Clearing secondary profile notifications when opening the conversation list

### Preconditions

- Calls, SMS, and notifications are allowed in the secondary profile.
- Messaging is in the background.

### Steps

1. Receive SMS messages from different senders.
2. Check the notifications.
3. Open Messaging and go to the top of the conversation list.
4. Check the notification shade.
5. Return to the Owner profile and check the received SMS messages.

### Expected Result

- Secondary profile notifications disappear after the newest conversation is displayed.
- The received SMS messages remain in the Owner profile's history.

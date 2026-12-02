# Conversation Settings

## Changing system notifications through Messaging settings

### Preconditions

- Messaging notifications are enabled.
- The conversation contains a saved text draft.

### Steps

1. Open Messaging settings and tap `Notifications`.
2. Disable Messaging notifications in the system settings that open.
3. Return to the app and open the conversation with a draft.
4. Minimize Messaging and receive an SMS in this conversation.
5. Check the notification shade and history.
6. Open `Notifications` from Messaging settings again and enable notifications.
7. Minimize the app and receive another SMS.

### Expected Result

- System notification settings for Messaging open.
- The draft is preserved.
- While notifications are disabled, the first SMS appears in the history without a notification.
- After enabling notifications, a notification appears for the next SMS.

---

## Independent outgoing and incoming message sound settings

### Preconditions

- Device sound is enabled, Do Not Disturb is off, and an SMS recipient is available.

### Test Data

- Four combinations: both enabled, only outgoing sound enabled, only in-conversation sound enabled, both disabled.

### Steps

1. Open Settings.
2. Set one combination of switches from Test Data.
3. Send an SMS and receive a reply without closing the conversation.
4. Check both sounds and the saved settings.
5. Repeat for the other combinations.

### Expected Result

- Outgoing sound depends only on `Outgoing message sounds`.
- Incoming SMS sound in an open conversation depends only on `In-conversation message sounds`.
- Settings are preserved.

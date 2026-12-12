# Permissions And Data Privacy

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Restoring access after repeatedly denying Contacts permission

### Preconditions

- Messaging is the default SMS app.
- The `SMS isn't private` warning has been acknowledged.
- In a separate test profile, grant all required permissions except Contacts. Android supports this setup.

### Steps

1. Launch Messaging and tap `Next`.
2. Deny Contacts permission in the Android dialog.
3. While `Next` is available, tap it and deny Contacts permission again. Once Android stops showing the permission dialog, tap `Next` again if needed and check that `Settings` appears.
4. Tap `Settings` when it appears.
5. Verify that Android opens the app info screen for Messaging.
6. Return to Messaging without granting the permission and verify that the conversation list is unavailable.
7. Tap `Settings` again, or open `Settings > Apps > Messaging > Permissions > Contacts` in Android, and grant Contacts permission.
8. Return to Messaging and check that the conversation list is accessible.

### Expected Result

- The conversation list is unavailable until Contacts permission is granted.
- When the Android permission dialog no longer appears, Messaging offers to open the permission settings.
- Returning from Android settings without granting the permission leaves the conversation list unavailable.
- Granting the permission opens the conversation list.

---

## SMS notification privacy in the owner profile

### Preconditions

- Use a dedicated test device with working SMS and notifications in the device owner profile and a secure screen lock. The sender is not blocked, conversation notifications are enabled, and Snooze is off.
- Use SMS text without personal data. Record the initial lock screen notification settings.

### Steps

1. Dismiss earlier notifications. Choose one supported Android policy: show notification content, hide sensitive content, or hide notifications on the lock screen. Record the system value and notification channel setting. Lock the device, receive an SMS, and check the lock screen. Do not count a disabled notification channel as evidence that the privacy policy worked.
2. Unlock the device and open the notification shade before opening the conversation. Verify that the notification belongs to the test SMS and that the SMS is in the correct conversation. If the notification is missing despite meeting the preconditions, record a notification failure rather than a successful privacy check. Dismiss the test notification.
3. Repeat for each supported policy and restore the original setting.

### Expected Result

- Notification content follows the selected Android policy and channel settings. With sensitive content hidden, the SMS text is not shown. With notifications hidden, the notification is absent from the lock screen.
- The received SMS remains accessible after unlocking.

---

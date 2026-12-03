# Permissions And Data Privacy

## Restoring access after repeatedly denying the Contacts permission

### Preconditions

- Messaging is set as the default SMS app.
- The `SMS isn't private` warning has been acknowledged.
- The Contacts permission has not been granted; the OS allows this state.

### Steps

1. Launch Messaging and tap `Next`.
2. Deny the Contacts permission request.
3. Repeat the request and denial until the OS stops displaying the system dialog.
4. Open `Settings > Apps > Messaging > Permissions > Contacts` and grant the permission.
5. Return to Messaging.

### Expected Result

- The conversation list is unavailable until the Contacts permission is granted.
- When the system dialog no longer appears, Messaging prompts the user to open permission settings.
- The conversation list opens after granting the Contacts permission.

# Permission Interruptions

## Selecting recipients after restoring the Contacts permission

### Preconditions

- Messaging is set as the default SMS app.
- All required permissions have been granted.
- At least two contacts are saved on the device.
- The OS allows the Contacts permission to be revoked without changing the default SMS app.

### Steps

1. Open the new conversation screen and select one contact without confirming creation.
2. Open `Settings > Apps > Messaging > Permissions > Contacts` and select `Don't allow`.
3. Return to Messaging and grant the Contacts permission.
4. Reopen the new conversation screen and select both contacts.

### Expected Result

- Without the Contacts permission, the required permissions prompt appears.
- After granting the permission, both contacts are available for selection.
- Messages are not sent automatically.

---

## Preserving a draft when changing the default SMS app

### Preconditions

- Messaging is set as the default SMS app.
- Another SMS app is installed.
- The conversation contains a saved draft with text and a photo.

### Steps

1. Open the conversation containing the draft.
2. Open `Settings > Apps > Default apps > SMS app` and select another SMS app.
3. Launch Messaging and set it as the default SMS app again.
4. Open the conversation and check the draft.

### Expected Result

- The text and photo are preserved in the draft.
- The message is not sent automatically.

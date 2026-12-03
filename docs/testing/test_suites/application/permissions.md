# Permissions

## Launching Messaging after revoking the Phone permission

### Preconditions

- Messaging is set as the default SMS app.
- Initial setup is complete and all required permissions have been granted.
- The OS allows the Phone permission to be revoked without changing the default SMS app.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Phone`.
2. Select `Don't allow`.
3. Launch Messaging.
4. Tap `Next` and grant the Phone permission.

### Expected Result

- The required permissions screen appears on launch.
- The conversation list opens after granting the Phone permission.

---

## Launching Messaging after revoking the Contacts permission

### Preconditions

- Messaging is set as the default SMS app.
- Initial setup is complete and all required permissions have been granted.
- The device has saved contacts.
- The OS allows the Contacts permission to be revoked without changing the default SMS app.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Contacts`.
2. Select `Don't allow`.
3. Launch Messaging.
4. Tap `Next` and grant the Contacts permission.
5. Open the new conversation screen.

### Expected Result

- The required permissions screen appears on launch.
- The conversation list opens after granting the Contacts permission.
- Saved contacts appear on the new conversation screen.

---

## Preserving a draft when the Microphone permission is denied

### Preconditions

- Initial setup is complete.
- The Microphone permission has not been granted.
- A conversation is open.

### Steps

1. Enter message text without sending it.
2. Try to record audio and deny the Microphone permission request.
3. Check the text in the message field.
4. Open `Settings > Apps > Messaging > Permissions > Microphone` and grant the permission.
5. Return to the conversation, record a short audio clip, and stop recording.
6. Play the recording.

### Expected Result

- After denying the permission, the draft text is preserved and no audio attachment is added.
- After granting the permission, audio can be recorded and played.
- The draft text remains unchanged, and the message is not sent automatically.

---

## Sending SMS without the Microphone permission

### Preconditions

- Initial setup is complete.
- Microphone access has not been granted.
- An SMS recipient is available.

### Steps

1. Open a conversation and enter message text.
2. Try to record audio and deny the Microphone permission request.
3. Send the text message.
4. Check the received SMS on the recipient's device.

### Expected Result

- Denying microphone access does not prevent SMS from being sent.
- The recipient receives a text message without audio.

---

## Denying optional phone number access

### Preconditions

- One SIM card is active on the device.
- Messaging is set as the default SMS app.
- Messaging data has been cleared through `Settings > Apps > Messaging > Storage & cache > Clear storage`. Phone number access has not yet been granted.

### Steps

1. Launch Messaging and complete the required initial setup steps.
2. Decline the separate system request for phone number access.
3. Close and reopen Messaging.
4. Send an SMS to a test number.

### Expected Result

- The conversation list remains accessible after denying the request.
- The phone number access request does not reappear on relaunch.
- The recipient receives the SMS.

---

## Displaying the SIM phone number after granting phone number access

### Preconditions

- One SIM card is active on the device, and its number is available to Android.
- Messaging is set as the default SMS app.
- Messaging data has been cleared through `Settings > Apps > Messaging > Storage & cache > Clear storage`.
- A separate phone number access request appears during initial setup.

### Steps

1. Launch Messaging and complete the required initial setup steps.
2. Grant phone number access in the separate system prompt.
3. Open `Settings > Advanced` in Messaging.
4. In the `MMS` section, check the number under `Your phone number`.
5. Close and reopen Messaging, then check the number again.

### Expected Result

- The active SIM's phone number provided by the system is displayed.
- After relaunch, the number is preserved, and neither initial setup nor the separate permission request is repeated.

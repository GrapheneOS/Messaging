# First Launch And Onboarding

## Acknowledging the privacy warning independently of setting the default SMS app

### Preconditions

- Another SMS app is installed and set as the default SMS app.
- Clear Messaging data in system settings: Settings > Apps > Messaging > Storage & cache > Clear storage. Confirm the action.

### Steps

1. Launch Messaging.
2. Tap `Next` on the `SMS isn't private` screen.
3. Tap `Next` on the required permissions screen.
4. Decline the request to set Messaging as the default SMS app.
5. Close and relaunch Messaging.
6. Tap `Next`, set Messaging as the default SMS app, and grant the required permissions.
7. Close and relaunch Messaging.

### Expected Result

- The `SMS isn't private` warning appears on the first launch.
- After declining the default SMS app request, the conversation list is unavailable.
- On relaunch, the warning does not reappear; the required permissions screen opens.
- After setting Messaging as the default SMS app and granting the required permissions, the conversation list opens.
- The initial setup screen does not appear on the next launch.

---

## Setting Messaging as the default SMS app after declining the first request

### Preconditions

- Another SMS app is set as the default SMS app.
- The `SMS isn't private` warning has already been acknowledged.

### Steps

1. Launch Messaging.
2. Tap `Next` on the required permissions screen.
3. Decline the request to set Messaging as the default SMS app.
4. Tap `Next` again.
5. Set Messaging as the default SMS app.
6. Grant any required permissions not yet granted.

### Expected Result

- After declining, the previously selected app remains the default SMS app. Messaging does not open the conversation list.
- Messaging can be set as the default SMS app when the request is shown again.
- After setting the default app and granting the required permissions, the conversation list opens.

---

## Restoring message history after switching the default SMS app

### Preconditions

- Messaging is set as the default SMS app.
- There is a conversation containing received SMS messages, and another SMS app is installed.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select another SMS app.
2. Receive a new SMS from the same sender.
3. Launch Messaging and set it as the default SMS app again.
4. Open the original conversation.
5. Send a reply and check delivery on the recipient's device.

### Expected Result

- The conversation displays the previous messages and the SMS received while using the other app.
- After restoring Messaging as the default SMS app, the reply is sent once and appears in the same conversation.

---

## Resuming initial setup after closing Messaging

### Preconditions

- Another app is set as the default SMS app.
- Messaging data has been cleared through `Settings > Apps > Messaging > Storage & cache > Clear storage`.

### Steps

1. Launch Messaging without acknowledging the `SMS isn't private` warning.
2. Go to the home screen, dismiss Messaging from Recent Apps, and launch it again.
3. Acknowledge the warning. When asked to set the default SMS app, close Messaging in the same way and reopen it.
4. Set Messaging as the default SMS app. When a required permission is requested, close and relaunch the app.
5. Grant the remaining required permissions.

### Expected Result

- The unacknowledged warning appears again. Once acknowledged, it no longer appears.
- On relaunch, the app prompts the user to complete the remaining setup steps.
- The conversation list opens when setup is complete.

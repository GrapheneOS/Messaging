# First Launch and Onboarding

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Acknowledging the privacy warning without setting Messaging as the default SMS app

### Preconditions

- Another installed SMS app is the default.
- Use a test profile. Clear Messaging's app data in Android settings and verify that the other app remains the default SMS app.
- For a separate sending and receiving variant, SMS service and the other participant's device are available. Avoid unrelated incoming messages and prepare different text for the outgoing SMS and reply.

### Steps

1. Launch Messaging.
2. Tap `Next` on the `SMS isn't private` screen.
3. Tap `Next` on the required permissions screen.
4. Decline the request to set Messaging as the default SMS app.
5. Close and relaunch Messaging.
6. If `Next` is available, request and confirm the default SMS role. If `Settings` is available, open Android settings and set Messaging as the default SMS app. Return to Messaging, grant missing required permissions, and respond to the optional phone number permission request if displayed.
7. Close and relaunch Messaging.
8. For the separate refusal variant, repeat steps 1-4 with cleared test app data. Immediately after declining in step 4, verify in Android settings that the original SMS app remains the default. Follow steps 5-6 to set Messaging as the default SMS app again.
9. Open a new conversation with the recipient and send the prepared SMS once. Verify receipt on the second device and send a reply with different text. Record both texts.
10. Return to the list, close Messaging, relaunch it, and open the conversation. Restore the original default SMS app after the test.

### Expected Result

- `SMS isn't private` appears on first launch.
- The conversation list is unavailable after declining the default SMS app request.
- On relaunch, the warning does not appear again; the required permissions screen opens.
- After setting Messaging as the default SMS app and granting required permissions, the conversation list opens.
- Initial setup does not appear on the next launch.
- Immediately after refusal, the original SMS app retains the role. After restoring Messaging's role, the other participant receives exactly one SMS and the reply appears in Messaging. After relaunch, both exact texts are present in the same conversation and initial setup is not repeated.

---

## Setting Messaging as the default SMS app after declining the request

### Preconditions

- Another SMS app is the default. `SMS isn't private` has already been acknowledged.
- Use a separate test profile.
- For the separate request-priority variant, acknowledge the warning, leave the other app as the default SMS app, and verify in Android settings that at least one required permission, such as Contacts, is missing. Android must display its normal default SMS app dialog. Restore permissions and the role after testing.

### Steps

1. Launch Messaging and tap `Next` on the required permissions screen.
2. Decline the system request to set Messaging as the default SMS app.
3. If `Next` is available, tap it again and accept the request. If `Settings` is offered, open Android settings and set Messaging as the default SMS app.
4. Return to Messaging. If the required permissions screen is still open, tap `Next` and grant the missing permissions.
5. When the conversation list opens, dismiss the optional system permission request if displayed. With only the list on screen, use Android's Back button or gesture.
6. Launch Messaging again using its app icon.
7. For the separate request-priority variant, set the other app as the default SMS app again and revoke one previously selected required permission from Messaging.
8. Verify both conditions in Android settings, then launch Messaging with the privacy warning already acknowledged.
9. Tap `Next` on the required permissions screen and record which system request appears first. Set Messaging as the default SMS app.
10. If Android does not grant the missing permission automatically, verify that Messaging requests it. Grant it and verify that the conversation list opens.

### Expected Result

- After refusal, the other app remains the default SMS app. Messaging does not open the conversation list.
- The list opens after Messaging is set as the default SMS app and required permissions are granted.
- Using Back from the conversation list does not display the permissions screen or privacy warning. Relaunching opens the list without repeating setup.
- When Messaging lacks both the default SMS role and a required permission, Android first prompts for the default SMS app. Messaging then requests any remaining required permissions before the conversation list opens.

---

## Restoring message history after changing the default SMS app

### Preconditions

- Messaging is the default SMS app. A conversation contains incoming SMS messages with recorded text. SMS service and the other participant's device are available.
- Another installed SMS app stores incoming SMS messages in Android's system message store.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select the other app.
2. Receive a new SMS from the same participant.
3. Launch Messaging, restore its default SMS role and required permissions, and respond to the separate phone number permission request if displayed.
4. Open the original conversation.
5. Send a reply and verify that the other participant's device receives exactly one SMS with the entered text.

### Expected Result

- The original conversation displays the previous messages and the SMS received while the other app was the default.
- After restoring Messaging as the default SMS app, the reply is sent once and appears in the same conversation.

---

## Resuming initial setup after closing Messaging

### Preconditions

- Another SMS app is the default.
- Use a test profile. Clear Messaging's app data in Android settings and verify that the default SMS app remains unchanged.

### Steps

1. Launch Messaging without acknowledging `SMS isn't private`.
2. Return to the Android home screen, dismiss Messaging from recent apps, and relaunch it.
3. Acknowledge the warning and tap `Next` on the required permissions screen. If Android allows it, exit the system request without setting Messaging as the default SMS app. Dismiss Messaging from recent apps and launch it again.
4. Set Messaging as the default SMS app. If required permissions are still missing, tap `Next`. If possible, exit the request without granting all permissions, close Messaging, and relaunch it.
5. Grant the missing required permissions through the displayed request or Android settings.

### Expected Result

- The warning appears again if not acknowledged. It does not reappear after acknowledgment.
- On relaunch, Messaging prompts the user to complete the remaining setup steps.
- The conversation list opens when setup is complete.

---

## Exiting initial setup before and after acknowledging the privacy warning

### Preconditions

- Another app is the default SMS app.
- Clear Messaging's app data in a separate test profile. Verify that the other app remains the default SMS app.

### Steps

1. Launch Messaging and tap `Exit` on `SMS isn't private` without acknowledging the warning.
2. Relaunch Messaging and tap `Next` to acknowledge the warning.
3. Tap `Exit` on the required permissions screen without setting Messaging as the default SMS app.
4. Relaunch Messaging.

### Expected Result

- Tapping `Exit` closes Messaging without completing setup.
- The privacy warning reappears after the first exit.
- The required permissions screen opens after the second exit without repeating the acknowledged warning.
- The conversation list remains unavailable until the required access is restored.

---

## Returning to Messaging after changing the default SMS app with a conversation open

### Preconditions

- Initial setup is complete. Messaging is the default SMS app, and another app that can hold the role is installed.
- A conversation with a known history exists. No optional permission request is open.

### Steps

1. Open the target conversation.
2. Put Messaging in the background. Select the other default SMS app in Android settings.
3. Return to Messaging through recent apps. If Messaging is absent from recent apps, open it using its app icon. Verify that the required permissions screen opens instead of the previous conversation.
4. Set Messaging as the default SMS app again and grant the missing required permissions.
5. Open the same conversation from the list. Verify that its previous messages are preserved.

### Expected Result

- Returning without the default SMS role displays the required permissions screen instead of the previous conversation.
- The conversation list opens when required access is restored.
- After synchronization, the original conversation and its previous messages are accessible.

---

## Extra Coverage

### Privacy warning with required permissions granted in advance

#### Preconditions

- Use a test profile. Clear Messaging's app data and do not launch the app yet.
- Without opening Messaging, set it as the default SMS app in Android settings and grant the required SMS, Phone, and Contacts permissions.
- For the second variant, reset the test profile and repeat setup, also granting the optional phone number permission in advance.

#### Steps

1. Launch Messaging and verify that the initial warning is displayed even though all required permissions are already granted.
2. Tap `Next` to acknowledge the warning.
3. Check whether a separate optional Android request for phone number access appears. Respond to it if displayed.
4. Close and relaunch Messaging.
5. Prepare the second variant with phone number access granted in advance and repeat steps 1-4.

#### Expected Result

- The warning is displayed even when Messaging is already the default SMS app and all required permissions are granted.
- After acknowledgment, the conversation list opens without requesting the required permissions again.
- If the optional permission is already granted, no separate phone number access request appears on first launch or relaunch.
- The warning does not reappear on relaunch.

---

### Recovering access through Settings when the default SMS request is not displayed

#### Preconditions

- Another app is the default SMS app. Messaging's privacy warning has already been acknowledged. When attempting to set Messaging as the default SMS app, the system request does not appear and Messaging displays instructions.

#### Steps

1. Launch Messaging and tap `Next` on the required permissions screen.
2. Verify that instructions for setting Messaging as the default SMS app are displayed.
3. Tap `Settings` and verify that Messaging's app info page opens.
4. Return to Messaging without changing the default SMS app. Verify that the conversation list does not open.
5. Open Android `Settings > Apps > Default apps > SMS app` and select Messaging.
6. Return to Messaging and grant the required permissions.

#### Expected Result

- The instructions explain how to set Messaging as the default SMS app.
- Tapping `Settings` opens the app info page.
- The conversation list opens after setting Messaging as the default SMS app and granting the required permissions.

---

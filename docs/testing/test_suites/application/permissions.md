# Permissions

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Launching Messaging after revoking Phone permission

### Preconditions

- Android allows the `Phone` permission to be revoked on its own without changing the default SMS app.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Phone`.
2. Select `Don't allow`.
3. Launch Messaging. Verify that the required permissions screen opens instead of the conversation list.
4. Relaunch Messaging and verify that the list is still unavailable.
5. Grant `Phone` permission using the available action on the permissions screen or Android settings.
6. Verify that the main conversation list opens.

### Expected Result

- Without the required `Phone` permission, the conversation list is unavailable, including after relaunch.
- The main conversation list opens after restoring the permission.

---

## Launching Messaging after revoking Contacts permission

### Preconditions

- Messaging is the default SMS app.
- Initial setup is complete and all required permissions are granted.
- Contacts are saved on the device.
- Android allows `Contacts` permission to be revoked without changing the default SMS app.
- Record the granted required permissions. Revoke only Contacts; do not change the default SMS app or any other permissions.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Contacts`.
2. Select `Don't allow`.
3. Launch Messaging. If `Settings` and a list of missing permissions are displayed, record the listed permissions. If `Next` is available, check which permission Android requests after it is tapped in the next step.
4. Grant Contacts permission using `Next`, or open `Settings` and grant it in Android settings if that is the offered action.
5. Open the new conversation screen, find a previously saved contact, select its known number, and verify the recipient without sending a message.
6. If the test ends before the permission is granted again, restore it in Android settings.

### Expected Result

- The required permissions screen appears on launch.
- The conversation list opens after Contacts permission is granted.
- The saved contact appears in search results. Selecting its known number opens the correct conversation.
- When only one permission is revoked and Messaging displays instructions with `Settings`, the instructions identify the missing permission rather than permissions already granted. The system request concerns the missing permission. If Android combines several permissions into a single request, record that separately.

---

## Recording audio after denying and restoring microphone permission

### Preconditions

- Initial setup is complete. Microphone permission is not granted, and Android can show a new permission request.
- A conversation is open with no draft or attachments. Record the original microphone permission state.
- Run the scenario with an empty message field and with unsent text separately. Restore the initial state between variants.

### Steps

1. For the draft variant, enter the prepared text without sending it. For the other variant, leave the field empty.
2. Tap the attachment button (plus icon), select `Record audio`, and deny the permission request.
3. Verify that recording does not start, no audio attachment appears, and the original field contents are unchanged.
4. Open Android `Settings > Apps > Messaging > Permissions > Microphone` and grant permission.
5. Return to Messaging and open the same conversation.
6. Tap the attachment button and select `Record audio`.
7. Wait until the timer starts and speak a phrase.
8. Stop recording and wait for the audio attachment to appear.
9. Play the recording and check the phrase. Verify that the original message field contents are preserved and the message has not been sent.
10. Remove the added audio and text without sending. Restore the original permission state.

### Expected Result

- After denial, recording does not start and no audio is added. The empty field remains empty, or draft text is preserved, depending on the variant.
- After granting permission, an audio recording containing the prepared phrase can be created and played. Any original draft text remains unchanged.
- The message is not sent automatically.

---

## Sending an SMS without microphone permission

### Preconditions

- Initial setup is complete.
- Microphone permission is not granted, and Android can show a permission request.
- A one-to-one conversation has an empty message field, no subject, and no attachments.
- Use a separate test profile. Restore the original microphone permission state after the test.

### Steps

1. Open the conversation and enter a message.
2. Tap the attachment button (plus icon), select `Record audio`, and deny the microphone permission request.
3. Send the text message.
4. Verify that an SMS with the sent text appears on the recipient's device.

### Expected Result

- Denying microphone permission does not prevent SMS sending.
- The recipient receives the text message without audio.

---

## Denying optional phone number access

### Preconditions

- One SIM is active.
- Use a separate test profile. Clear Messaging's app data in Android settings and verify that phone number access has not been granted.
- The device supports a separate phone number access request.

### Steps

1. Launch Messaging and complete the required initial setup steps.
2. Deny the separate system request for phone number access.
3. Close and reopen Messaging.
4. Send an SMS to the recipient and verify receipt on the recipient's device.

### Expected Result

- The conversation list remains accessible after the request is denied.
- The phone number access request does not appear again on relaunch.
- The recipient receives the SMS.

---

## Displaying the SIM phone number after granting phone number access

### Preconditions

- One SIM is active, group MMS settings are available, and Android can obtain the device's own phone number. The SIM number has not been entered manually in Messaging.
- Messaging's app data has been cleared using `Settings > Apps > Messaging > Storage & cache > Clear storage` in a separate test profile.
- Android supports a separate phone number access request, and this permission has not been granted yet.

### Steps

1. Launch Messaging and complete the required initial setup steps.
2. Grant phone number access in the separate system request.
3. Open `Settings > Advanced` in Messaging.
4. In the `MMS` section, check the number under `Your phone number`.
5. Close Messaging by swiping its card away from recent apps.
6. Launch Messaging.
7. Verify that neither initial setup nor the permission request is repeated. Open `Settings > Advanced` and verify that `Your phone number` contains the same number.

### Expected Result

- The SIM phone number provided by the system is displayed.
- On relaunch, the system-provided number is displayed again if the same SIM is active and permission is retained. Neither initial setup nor the separate permission request is repeated.

---

## Extra Coverage

### Relaunching Messaging after interrupting the phone number access request

#### Preconditions

- Use a separate test profile and clear Messaging's app data in Android settings. Android supports a separate phone number access request, and this permission has not been granted yet.

#### Steps

1. Launch Messaging and complete required setup until the separate phone number access request appears.
2. Without responding to the request, open Android settings and force-stop Messaging.
3. Relaunch Messaging and open the conversation list.
4. Close and relaunch Messaging.

#### Expected Result

- Interrupting the optional request does not prevent access to the conversation list.
- Messaging does not automatically repeat the optional phone number access request on relaunch.

---

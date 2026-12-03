# Accessibility

## Sending an SMS with TalkBack without visual navigation

### Preconditions

- TalkBack is enabled.
- Contacts contains a saved contact with a phone number.
- SMS sending is available.

### Steps

1. Swipe right or left to move TalkBack focus to the new conversation button and double-tap to activate it.
2. Find the saved contact by name and select their number.
3. Move focus to the message field and enter text.
4. Move focus to the send button and double-tap to activate it.

### Expected Result

- TalkBack announces the recipient selection controls, message field, and send button.
- All actions are available without visually locating controls on the screen.
- The recipient receives the entered SMS.

---

## Deleting a message with TalkBack

### Preconditions

- TalkBack is enabled.
- The conversation contains several SMS messages with distinguishable text.

### Steps

1. Use TalkBack to find the required SMS.
2. Select it and activate the delete action.
3. Cancel deletion.
4. Select the same message again and confirm deletion.

### Expected Result

- TalkBack allows the required SMS and delete action to be identified.
- All SMS messages are preserved after canceling.
- Only the selected SMS is deleted after confirmation.

---

## Managing Snooze with TalkBack

### Preconditions

- TalkBack is enabled.
- An unblocked conversation with notifications enabled exists.

### Steps

1. Use TalkBack to open conversation settings and find `Snooze chat`.
2. Select `1 hour`.
3. Reopen conversation settings.
4. Select `Unsnooze chat`.

### Expected Result

- TalkBack announces both actions and allows them to be performed.
- `Unsnooze chat` becomes available after enabling Snooze.
- Snooze is inactive again after disabling it.

---

## Selecting a contact's number with TalkBack

### Preconditions

- TalkBack is enabled.
- Contacts contains a contact with several valid phone numbers.

### Steps

1. Use TalkBack to open a new conversation and find the contact.
2. Listen to the available numbers and select the required one.
3. Enter and send an SMS.
4. Check the recipients' devices.

### Expected Result

- TalkBack allows the numbers to be distinguished and the required one selected.
- Only the selected number receives the SMS.
- The message field and send button are available.

---

## Distinguishing Mark as read and Archive actions with TalkBack

### Preconditions

- TalkBack is enabled.
- The list contains read and unread conversations.

### Steps

1. Select an unread conversation.
2. Use TalkBack to find and activate `Mark as read`.
3. Select the conversation again and activate `Archive`.
4. Open `Archived`.

### Expected Result

- TalkBack announces distinct actions.
- After the first action, the conversation becomes read and remains in the list.
- After the second, it moves to the archive.
- Other conversations remain unchanged.

---

## Deletion dialog at maximum display and font sizes

### Preconditions

- The phone is configured with maximum `Font size` and `Display size`.
- The list contains several conversations.

### Steps

1. Select any conversation.
2. Tap `Delete`.
3. Scroll the dialog if necessary.
4. Cancel deletion.
5. Open the selected conversation and other conversations.

### Expected Result

- The confirmation and cancel buttons are accessible.
- The selected conversation can be identified.
- All histories are preserved after canceling.

---

## Selecting a SIM with TalkBack

### Preconditions

- TalkBack is enabled.
- Two SIM cards with distinguishable names are active on the device.
- A conversation is open.

### Steps

1. Swipe right or left to move TalkBack focus to the SIM selector.
2. Double-tap the screen to open the SIM list.
3. Move focus to the second SIM and select it with a double-tap.
4. Enter message text, move focus to the send button, and double-tap to activate it.

### Expected Result

- TalkBack announces the current SIM and allows the second SIM to be selected without looking at the screen.
- The recipient receives the SMS from the second SIM.

---

## Removing a selected attachment with TalkBack

### Preconditions

- TalkBack is enabled.
- The draft contains text and several different photos.
- MMS sending is available.

### Steps

1. Use TalkBack to navigate to the attachments.
2. Find and activate the removal action for one photo.
3. Check the remaining attachments and send the MMS.
4. Open the message on the recipient's device.

### Expected Result

- TalkBack allows a specific attachment to be selected for removal.
- Only the remaining photos and original text are sent.

---

## Photo Viewer actions with TalkBack

### Preconditions

- TalkBack is enabled.
- One of several photos is open in Photo Viewer.

### Steps

1. Find and open `Image details` using TalkBack.
2. Return to the photo.
3. Find and activate `Save`.
4. Open the saved file.

### Expected Result

- The actions are accessible through TalkBack.
- The currently open photo is saved.
- The original history is accessible after returning.

---

## Recording video with the built-in camera using TalkBack

### Preconditions

- TalkBack is enabled.
- The Camera and Microphone permissions have been granted.
- A text draft exists.

### Steps

1. Use TalkBack to open the attachment panel and built-in camera, then select video mode.
2. Start recording.
3. Check whether switching modes and cameras is available.
4. Stop recording after a few seconds.
5. Return to the message composer.

### Expected Result

- TalkBack allows recording to be started and stopped.
- Switching cameras and modes is unavailable during recording.
- The draft contains one video and the original text; the message is not sent automatically.

---

## Copying a number from message details with TalkBack

### Preconditions

- TalkBack is enabled.
- An incoming SMS exists, and the sender's number is known.

### Steps

1. Use TalkBack to select the SMS and open `View details`.
2. Navigate to `From` and copy it.
3. Paste the result into a text editor.
4. Return to the conversation.

### Expected Result

- Copying is available without visually selecting the field.
- The exact `From` value is pasted into the editor.
- The SMS and contact data remain unchanged.

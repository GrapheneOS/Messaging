# Accessibility

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending an SMS with TalkBack without visual navigation

### Preconditions

- TalkBack is enabled.
- The recipient's number is saved in Contacts.

### Steps

1. Open Messaging. Swipe right or left until TalkBack announces `Start chat`. Double-tap the screen.
2. Find the search field, double-tap the screen, and enter the contact's name.
3. Use the spoken feedback to find the correct number and select it with a double-tap.
4. Find the message field, double-tap the screen, and enter text.
5. Find `Send Message` and double-tap the screen.
6. Verify on the recipient's device that the SMS contains the entered text.

### Expected Result

- TalkBack announces contacts, phone numbers, the message field, and `Send Message`.
- The SMS can be sent without visual navigation, and the recipient receives the entered text.

---

## Deleting a message with TalkBack

### Preconditions

- TalkBack is enabled.

### Steps

1. Open a conversation containing at least three SMS messages.
2. Find three consecutive SMS messages. Tap the middle SMS once. Verify that TalkBack reads the SMS aloud and the SMS is not selected in Messaging.
3. Tap the screen with three fingers to open the TalkBack menu.
4. Select `Actions`, then `Select message`. If the action is already available in the menu, select it directly.
5. Verify that only the middle SMS is selected.
6. Find `Delete` in the top bar and double-tap the screen. Verify that the deletion dialog opens.
7. Find `Cancel` and double-tap the screen. Verify that the dialog closes, all three SMS messages remain, and the middle SMS is still selected.
8. Without selecting the SMS again, find `Delete` in the top bar and double-tap the screen. In the dialog, find `Delete` and double-tap again.
9. Verify that only the middle SMS is removed. The messages above and below it remain in the conversation.

### Expected Result

- Message selection, deletion, and canceling deletion are available through TalkBack.
- After activating `Cancel`, all SMS messages remain and the selected SMS stays selected.
- Only the selected SMS is deleted after confirmation.

---

## Managing Snooze with TalkBack

### Preconditions

- TalkBack is enabled.
- A conversation with an unblocked number exists. Notifications are enabled and Snooze is disabled.

### Steps

1. Open the conversation. Find its title in the top bar and double-tap the screen.
2. Find `Snooze chat` and activate it with a double-tap.
3. Select `1 hour`, find `Snooze`, and activate it with a double-tap.
4. Verify that `Unsnooze chat` is now available in the conversation settings. If the settings have closed, reopen them using the conversation title.
5. Find `Unsnooze chat` and activate it with a double-tap.
6. Verify that `Snooze chat` is available again.

### Expected Result

- TalkBack announces `Snooze chat`, the duration options, `Snooze`, and `Unsnooze chat`.
- `Unsnooze chat` is available after enabling Snooze. `Snooze chat` is available after disabling it.

---

## Selecting a contact's number with TalkBack

### Preconditions

- TalkBack is enabled.
- A contact with two phone numbers is saved in Contacts.

### Steps

1. Open Messaging, find `Start chat`, and activate it with a double-tap.
2. Use the search field to find the contact by name.
3. Swipe right or left to hear both phone numbers. Select one with a double-tap.
4. Find the message field, double-tap the screen, and enter text.
5. Find `Send Message` and activate it with a double-tap.
6. Check both numbers. Verify that the SMS arrives at the selected number but not at the other number.

### Expected Result

- TalkBack announces both numbers and allows the required number to be selected.
- The SMS arrives at the selected number only.

---

## Distinguishing Mark as read and Archive with TalkBack

### Preconditions

- TalkBack is enabled.
- The list contains several read and unread conversations.

### Steps

1. Open the conversation list. Listen for the read or unread status of each conversation. Find an unread conversation without opening it.
2. Double-tap the screen and hold after the second tap. Verify that only this conversation is selected.
3. Find `More options` in the top bar, activate it with a double-tap, and select `Mark as read`.
4. Verify that the conversation is now read and remains in the list. The read status of other conversations is unchanged.
5. Select the same conversation again using the TalkBack long-press gesture.
6. Find `Archive` in the top bar and activate it with a double-tap. Verify that the conversation disappears from the main list.
7. Open `More options`, select `Archived`, and verify that the conversation is in the archive. Other conversations have not moved.

### Expected Result

- TalkBack announces `Mark as read` and `Archive` as distinct actions.
- `Mark as read` changes the read status without moving the conversation.
- `Archive` moves only the selected conversation to the archive.

---

## Selecting a SIM with TalkBack

### Preconditions

- TalkBack is enabled.
- Two SIMs are active.

### Steps

1. Open a conversation with the first SIM selected and enter a message.
2. Use spoken feedback to find `Send Message`. Do not activate the send button.
3. Tap the screen with three fingers, open TalkBack actions, and select `SIM selector`. Verify that the SIM list opens.
4. Find the second SIM and select it with a double-tap.
5. Find `Send Message` and double-tap the screen.
6. Verify on the recipient's device that the SMS comes from the second SIM's number and contains the entered text.

### Expected Result

- `SIM selector` opens the SIM list without sending the message.
- TalkBack allows the second SIM to be selected.
- The SMS is received from the second SIM's number.

---

## Removing a selected attachment with TalkBack

### Preconditions

- TalkBack is enabled.
- A draft contains text and several different photos.

### Steps

1. Open the conversation containing the draft.
2. Swipe right or left to find one of the photos, for example the second. Use the spoken feedback to identify which photo will be removed.
3. Find the removal action for that photo and activate it with a double-tap.
4. Verify that only the selected photo is removed and the remaining photos and text stay in the draft.
5. Find `Send Message` and activate it with a double-tap.
6. Open the MMS on the recipient's device and verify that it contains only the remaining photos and original text.

### Expected Result

- TalkBack allows photos to be distinguished and the selected photo to be removed without affecting other attachments.
- The recipient receives an MMS with the remaining photos and original text.

---

## Using photo viewer actions with TalkBack

### Preconditions

- TalkBack is enabled.
- A conversation contains several different photos. One photo is open in the photo viewer with the top bar visible.

### Steps

1. Swipe right or left to find `More options`.
2. Activate `More options` with a double-tap and select `Image details`.
3. Listen to the photo details. Close `Image details` using Back.
4. Find `Save` in the top bar and activate it with a double-tap.
5. Open the saved photo in a file viewing app. Verify that the photo matches the one that was open.
6. Return to Messaging. Find `Close` and activate it with a double-tap.
7. Verify that the original conversation opens and its photos and messages remain.

### Expected Result

- `Image details`, `Save`, and `Close` are accessible through TalkBack.
- The selected photo is saved.
- Closing the viewer returns to the original conversation.

---

## Copying a sender's number from message details with TalkBack

### Preconditions

- TalkBack is enabled.
- A conversation contains an incoming SMS from a known number.

### Steps

1. Open the conversation and tap the incoming SMS once.
2. Tap the screen with three fingers, open TalkBack actions, and select `View details`.
3. Swipe right or left to find the number in the `From` row.
4. Open TalkBack actions and select `Copy`.
5. Open a text editor and paste the copied number. Verify that it matches the sender's number.
6. Return to Messaging and close the message details. Verify that the original SMS and contact information are unchanged.

### Expected Result

- TalkBack announces the `From` row and allows the number to be copied.
- The pasted number matches the `From` value.
- The original SMS and contact information remain unchanged.

---

## Composing and sending a photo MMS with TalkBack

### Preconditions

- TalkBack is enabled.
- A photo with a known filename is available on the device.

### Steps

1. Open Messaging. Find `Start chat` and activate it with a double-tap.
2. Find the required number, select it with a double-tap, and enter a message.
3. Find `Add an attachment`, activate it with a double-tap, and select `Choose media`.
4. Use spoken feedback to find the required photo and add it to the draft.
5. Verify that the draft contains the entered text and one selected photo.
6. Find `Send Message` and activate it with a double-tap.
7. Verify on the recipient's device that exactly one MMS arrives with the selected photo and entered text.

### Expected Result

- TalkBack lets the tester select the recipient, enter the text, and add the photo.
- The recipient receives one MMS with the selected photo and entered text.

---

## Changing conversation notification settings with TalkBack

### Preconditions

- TalkBack is enabled, and Messaging notifications are allowed.
- Two conversations with unblocked numbers exist. Notifications are enabled for both, and Snooze is disabled.

### Steps

1. Open the first conversation. Find its title in the top bar and double-tap the screen.
2. Find `Notifications` and activate it with a double-tap.
3. In Android settings, find the notification switch for this conversation and turn it off with a double-tap.
4. Use spoken feedback to verify that notifications are disabled.
5. Return to Messaging. Verify that notifications are disabled for the first conversation and enabled for the second.
6. Return to the Android home screen. Dismiss any previous Messaging notifications.
7. Send one SMS to the device from each of the two numbers.
8. Swipe down with two fingers from the top edge of the screen to open the notification shade. Verify that only the second conversation has a notification.
9. Open both conversations and verify that both SMS messages were received.
10. Enable notifications for the first conversation again.

### Expected Result

- Notification settings are accessible with TalkBack, and the switch state is announced.
- A new notification appears only for the second conversation.
- Both SMS messages are stored in their respective conversations.

---

## Recording and stopping audio with TalkBack without holding a button

### Preconditions

- TalkBack is enabled.
- Messaging has microphone permission.
- A conversation is open with an empty message field and no attachments.

### Steps

1. Find the microphone button `Tap & hold to record audio` and double-tap the screen without holding.
2. Verify that the hint about holding the button appears, recording does not start, and no audio attachment appears.
3. Find `Add an attachment`, activate it with a double-tap, and select `Record audio`.
4. Speak a few words. Verify that recording continues without holding a button.
5. Find `Stop recording and attach audio` and activate it with a double-tap.
6. Wait for processing. Verify that one audio attachment appears in the draft and play it.
7. Remove the audio attachment using TalkBack. Verify that the message field is empty and no new message appears in the conversation history.

### Expected Result

- Double-tapping the microphone without holding does not start recording.
- `Record audio` starts recording without holding a button; `Stop recording and attach audio` stops it.
- The recording can be played and removed using TalkBack. No message is sent.

---

## Extra Coverage

### Deletion dialog at maximum font and display sizes

#### Preconditions

- Set Android `Font size` and `Display size` to their maximum values.
- Messaging contains several conversations with messages.

#### Steps

1. Open the conversation list and long-press one conversation to select it.
2. Tap `Delete` in the top bar.
3. Verify that `Delete this conversation?`, the warning, and the `Cancel` and `Delete` buttons are visible without clipped text.
4. Tap `Cancel`.
5. Verify that the dialog closes, the same conversation remains selected, and all other conversations remain.
6. Exit selection mode. Open the selected conversation and verify that its messages are preserved.
7. Restore the original `Font size` and `Display size` settings.

#### Expected Result

- The title, warning, and `Cancel` and `Delete` buttons are displayed without clipped text.
- Both buttons can be tapped.
- Tapping `Cancel` does not delete conversations or messages.

---

### Recording video with the built-in camera using TalkBack

#### Preconditions

- TalkBack is enabled.
- Messaging has camera and microphone permissions.
- A conversation contains a text draft without attachments.

#### Steps

1. Open the conversation containing the draft. Find `Add an attachment` and activate it with a double-tap.
2. Select `Choose media`, then find `Video` and activate it with a double-tap.
3. Use spoken feedback to find the start recording button and activate it with a double-tap.
4. While recording, verify that the mode (`Photo` or `Video`) and camera cannot be switched.
5. After a few seconds, find the stop recording button and activate it with a double-tap.
6. Wait for video processing, return to the conversation, and verify that one video and the original text are in the draft. Verify that the message has not been sent.

#### Expected Result

- TalkBack allows video recording to be started and stopped.
- The mode and camera cannot be switched during recording.
- The video is added to the draft. The text is preserved and the message is not sent automatically.

---

### Selecting and deleting two nonconsecutive messages with TalkBack

#### Preconditions

- TalkBack is enabled.

#### Steps

1. Open a conversation and find four consecutive SMS messages.
2. Tap the first SMS once. Tap the screen with three fingers, open TalkBack actions, and select `Select message`.
3. Swipe to the third of these four SMS messages and double-tap the screen. Verify that only the first and third SMS messages are selected and the counter shows 2.
4. Find `Delete` in the top bar and activate it with a double-tap. Find `Cancel` in the dialog and activate it with a double-tap.
5. Verify that all four SMS messages remain and the first and third are still selected.
6. Without selecting the messages again, find `Delete` in the top bar and double-tap the screen. In the dialog, find `Delete` and double-tap again.
7. Verify that only the first and third SMS messages are deleted. The second and fourth remain in their original order.

#### Expected Result

- TalkBack allows two nonconsecutive SMS messages to be selected.
- After activating `Cancel`, all four SMS messages remain and both selected messages stay selected.
- Only the two selected SMS messages are deleted after confirmation.

---

### Announcing delivery status and message actions with TalkBack

#### Preconditions

- TalkBack is enabled.
- A conversation contains a delivered outgoing SMS without links and an MMS with a photo that failed to send. Retrying the MMS is available.

#### Steps

1. Open the conversation. Tap the delivered SMS once and listen to its text and delivery status.
2. Swipe to the adjacent element and back to the SMS. Verify that the status is announced with the message rather than as a separate element without actions.
3. Tap the screen with three fingers and open TalkBack actions.
4. Verify that `Copy text` and `View details` are available, with no action for opening a link or attachment.
5. Select `Copy text`, paste the text into a text editor, and verify that the full SMS is copied.
6. Return to the conversation. Tap the failed MMS once. Listen to the hint and verify that TalkBack offers `Send` to retry rather than opening the photo.
7. Do not activate `Send` or double-tap the MMS.

#### Expected Result

- TalkBack announces the SMS text and delivery status together.
- `Copy text` and `View details` are available for the SMS. The full text can be copied.
- For the failed MMS, TalkBack announces the retry action rather than a photo-opening action.
- No new messages are sent.

---

### Copying individual links and selecting message text with TalkBack

#### Preconditions

- TalkBack is enabled.
- A conversation contains an incoming SMS with text and the links `https://example.com/alpha` and `https://example.org/beta`. The first link occurs twice.

#### Steps

1. Open Messaging settings: `Settings > Privacy > Links in messages` (`Settings > General > Privacy > Links in messages` with multiple SIMs).
2. Select `Don't open` and tap `OK`.
3. Open the conversation and tap the SMS once. Tap the screen with three fingers, open TalkBack actions, and find the action for copying the link ending in `/beta`.
4. Select that action, paste the address into a text editor, and verify that `https://example.org/beta` was copied.
5. Return to the SMS and reopen TalkBack actions.
6. Verify that there is only one copy action for the link ending in `/alpha`, even though it occurs twice.
7. Select the action. Paste the address into a text editor and verify that `https://example.com/alpha` was copied.
8. Return to the SMS, open TalkBack actions, and select `Select text`. Find `Copy` in the text selection menu and activate it with a double-tap.
9. Paste the copied text into a text editor. Verify that the full SMS, including both occurrences of the first link, was copied.
10. Return to Messaging.
11. Verify that message selection mode has not been activated and no browser has opened. Clear text selection if it remains. Restore the original link opening setting.

#### Expected Result

- Each copy action copies the full address of the corresponding link. A repeated link has only one copy action.
- `Select text` selects the SMS text without entering message selection mode. `Copy` copies the full text.
- No browser opens.

---

### TalkBack reading order for pinned and unpinned conversations

#### Preconditions

- TalkBack is enabled.
- The list contains two pinned and two unpinned conversations with different titles. All four are visible on screen.

#### Steps

1. Open the conversation list. Tap the first conversation once.
2. Swipe right with one finger until TalkBack has announced all four conversations.
3. Verify that they are announced in their on-screen order: the two pinned conversations first, then the two unpinned conversations.
4. From the last conversation, swipe left. Verify that the same four conversations are announced in reverse order.
5. Verify that no conversation has opened, selection mode has not been activated, and pinning is unchanged.

#### Expected Result

- The announcement order matches the on-screen conversation order in both directions.
- None of the four conversations is skipped.
- Moving focus does not open or select conversations.

---

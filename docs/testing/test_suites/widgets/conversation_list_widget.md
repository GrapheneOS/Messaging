# Conversation List Widget

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Archiving and unarchiving a conversation

### Preconditions

- A conversation list widget and a widget for an unarchived conversation have been added. The list widget contains other conversations.

### Steps

1. Open Messaging and archive the conversation.
2. Return to the device's home screen.
3. Verify that the conversation disappears from the list widget and that its messages remain in the conversation widget.
4. Open Messaging and move the conversation from `Archived` back to the main list.
5. Return to the home screen. Verify that the conversation reappears in the list widget with the original last-message preview.
6. Receive a new SMS in the conversation.
7. Verify that the new SMS appears in both widgets, the previous messages remain, and other conversations are unchanged.

### Expected Result

- The archived conversation is not displayed in the list widget.
- The conversation widget continues to display its messages.
- Both widgets update after the conversation is unarchived and receives an SMS.
- Other conversations remain unchanged.

---

## Conversation count limit in the list widget

### Preconditions

- A conversation list widget has been added. There are exactly 25 unarchived, unblocked conversations containing text SMS messages. Contacts have small photos or no photos. The widget can be scrolled through all rows, and no additional launcher or resource limits apply. No unrelated messages arrive during the test.

### Steps

1. Scroll to the end of the widget and count the conversation rows separately from the `View more conversations` row.
2. Verify that 25 conversations are displayed and `View more conversations` is absent.
3. Create another conversation and send an SMS.
4. Return to the home screen. Verify that 25 conversations and `View more conversations` are displayed.
5. Tap `View more conversations`. Verify that the Messaging conversation list opens and contains all 26 conversations.
6. Archive one of the conversations displayed in the widget.
7. Return to the home screen.
8. Verify that the archived conversation is absent, the remaining 25 conversations are displayed, and `View more conversations` is absent.

### Expected Result

- The widget displays no more than 25 conversations.
- `View more conversations` appears when there are more than 25 eligible conversations.
- Tapping the row opens the main list. The row is absent when all remaining conversations fit in the widget.

---

## Opening conversations from the list widget

### Preconditions

- The list widget displays a conversation with a saved contact, one with an unsaved number, and conversations with similarly named contacts whose phone numbers differ.

### Steps

1. Verify that the widget displays contact names or phone numbers, avatars, and the text and dates of the last messages.
2. Tap the row for the saved contact. Verify that the correct conversation opens.
3. Return to the home screen.
4. Tap the row for the unsaved number. Verify that the conversation with that number opens.
5. Open each of the similarly named contacts' conversations from the widget, returning to the home screen each time.
6. Verify that the phone numbers and messages match the selected conversations.

### Expected Result

- Saved contacts are identified by name, and unsaved numbers by phone number.
- The information in the widget matches the conversations.
- Tapping a row opens the selected conversation.

---

## Displaying a draft in the conversation list widget

### Preconditions

- A conversation list widget and a widget for the target conversation have been added. All messages in the conversation are visible in its widget.
- The conversation contains a sent SMS and no draft. SMS sending is available, and the recipient's device is accessible.

### Steps

1. Open the conversation, enter a short message, and return to the home screen without sending it.
2. Verify that the list widget shows the draft in the conversation row. Compare the conversation widget with the original message history.
3. Open the conversation from the list widget. Verify that the draft matches the entered text and send it once.
4. Wait for successful sending and verify that the recipient receives exactly one SMS with the entered text.
5. Return to the home screen. Verify that the draft indicator disappears from the list widget, the sent text is displayed, and the conversation widget contains the sent SMS exactly once.

### Expected Result

- Before sending, the list widget displays the draft and the conversation widget displays only the existing message history, without the unsent draft.
- After sending, the draft indicator disappears, the list widget shows the sent message text, and the conversation widget displays the SMS exactly once.
- The recipient receives exactly one SMS.

---

## Displaying photo and audio MMS in the conversation list widget

### Preconditions

- A conversation list widget has been added. Two conversations have no drafts.

### Steps

1. Receive an MMS containing only a photo in the first conversation.
2. Receive an MMS containing only an audio file in the second conversation.
3. Wait until both MMS messages are downloaded.
4. Open the main Messaging list and check how each conversation's latest MMS is represented.
5. Return to the home screen. Verify that each latest-message preview in the widget corresponds to its attachment type.
6. Open the first conversation from the widget and open the photo.
7. Return to the home screen, open the second conversation from the widget, and play the audio file.
8. Verify that the photo and audio match the sent attachments.

### Expected Result

- The conversation rows display information about the latest MMS according to its attachment type.
- The correct conversations open.
- Both received attachments are accessible.

---

## Updating the list widget after pinning and unpinning a conversation

### Preconditions

- The list widget displays two unpinned conversations with different last-message times.
- A conversation widget has been added for the older conversation.
- No new messages arrive during the test.

### Steps

1. Open Messaging.
2. Long-press the older conversation and tap the pin icon in the top bar.
3. Return to the home screen.
4. Verify that the pinned conversation is displayed above the newer unpinned conversation and that both last-message previews are unchanged.
5. Verify that the conversation widget still displays the messages of the same conversation.
6. Open Messaging and unpin the conversation.
7. Return to the home screen.
8. Verify that the conversation returns to its original position and the last-message previews are preserved.
9. Open both conversations from the list widget, one at a time, and verify that their messages are unchanged.

### Expected Result

- After pinning, the target conversation appears above the newer unpinned conversation in the list widget. After unpinning, it returns to its position according to the time of its last activity.
- The conversation widget retains its original conversation and message history. The other conversation retains its history and preview.
- Both list widget rows open their corresponding original conversations. No messages are added, deleted, or sent.

---

## Updating read status in the conversation list widget

### Preconditions

- There are at least three unread conversations.
- A conversation list widget and a widget for one of the unread conversations have been added.

### Steps

1. Open the conversation from its conversation widget.
2. Return to the home screen.
3. Verify that the opened conversation is no longer marked as unread in the list widget and that the other unread conversations retain their status.
4. Open another unread conversation from the list widget and check its history.
5. Return to the home screen. Verify that both opened conversations are marked as read and that the remaining conversations are still marked as unread.

### Expected Result

- Opening a conversation marks it as read.
- Other conversations remain unread until they are opened.
- Each conversation retains its message history.

---

## Starting a conversation using the list widget's `+` button

### Preconditions

- A conversation list widget has been added. A saved contact has no existing conversation.

### Test Data

- Messaging contains existing conversations.
- Messaging contains no conversations.

### Steps

1. Prepare Messaging for the selected variant. Use separate test data for each variant, with a contact that has no existing conversation.
2. Verify that the widget displays the existing conversations or contains no conversation rows if there are none.
3. Tap `+` in the widget's top bar.
4. Verify that the recipient selection screen opens.
5. Select the contact and send an SMS.
6. Verify that the recipient receives the SMS.
7. Return to the home screen. Verify that the new conversation appears in the widget.
8. Tap the new conversation row. Verify that the correct conversation opens with the sent SMS.
9. Repeat for the other variant.

### Expected Result

- The `+` button is available whether or not there are existing conversations.
- A new conversation can be started from the widget.
- After sending an SMS, the new conversation appears in the widget and opens when tapped.

---

## Extra Coverage

### Displaying a draft when Snooze is enabled and disabled

#### Preconditions

- Messaging is the default SMS app.
- The list widget displays a read conversation with notifications enabled, Snooze disabled, and no saved draft. Use a separate conversation for this check.

#### Steps

1. Record the text and state of the target conversation row in the list widget.
2. Tap the row, open the conversation settings, select `Snooze chat`, select `Always`, and tap `Snooze`.
3. Return to the conversation, enter a message, and return to the home screen without sending it.
4. Verify that the row displays the entered draft text.
5. Tap the conversation row, open the conversation settings, and tap `Unsnooze chat`.
6. Return to the home screen. After the widget refreshes, verify that the draft text is preserved and other rows are unchanged.
7. Delete only the draft created during the test. Restore Snooze to its original disabled state if the test is interrupted.

#### Expected Result

- The widget displays the draft text on return to the home screen. The draft is preserved after Snooze is disabled.
- The contents of other rows remain unchanged.

---

### Updating the list widget after undoing a conversation archive

#### Preconditions

- The list widget displays several unarchived conversations with different short messages. All target conversations fit in the widget.

#### Steps

1. Archive one conversation and wait until `Undo` disappears.
2. Archive another conversation and tap `Undo`.
3. Return to the home screen. Verify that the first conversation is absent from the list widget and that the second and remaining conversations are displayed.
4. Use the widget to open the second conversation and compare its history with the original history.

#### Expected Result

- The first, archived conversation is absent from the list widget.
- The second conversation reappears with its original history.
- Other rows remain visible.

---

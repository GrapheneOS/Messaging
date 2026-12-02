# Conversation List Widget

## Archiving a conversation with active widgets

### Preconditions

- A Conversation List Widget and a Conversation Widget for one unarchived conversation have been added.
- Other conversations exist.

### Steps

1. Archive the conversation associated with the Conversation Widget.
2. Return to the home screen and wait for the widgets to update.
3. Unarchive the conversation.
4. Check the widgets again.

### Expected Result

- The archived conversation disappears from the Conversation List Widget.
- The Conversation Widget continues to display its history.
- After unarchiving, the row returns to the conversation list widget.
- Other conversations remain unchanged.

---

## Conversation limit in the Conversation List Widget

### Preconditions

- A Conversation List Widget has been added.
- The main list contains more than 25 conversations with distinguishable messages and last-activity times.

### Steps

1. Wait for the widget to update.
2. Scroll to the end of the list and count the displayed conversations.
3. Tap `View more conversations`.
4. Check the full list in Messaging.

### Expected Result

- The widget displays no more than 25 conversations and a link to the full list.
- All conversations are available in Messaging.
- The link opens the list rather than an individual conversation.

---

## Opening a conversation from the list widget when contact names are similar

### Preconditions

- The Conversation List Widget displays contacts with similar names, different phone numbers and different messages.

### Steps

1. Tap the row for one contact.
2. Check the header and history of the opened conversation.
3. Return to the home screen.
4. Tap the other contact's row.

### Expected Result

- Each tap opens the conversation with the selected contact.
- Similar names do not cause the wrong conversation to open.

---

## Displaying a draft in the Conversation List Widget

### Preconditions

- A Conversation List Widget has been added.
- A conversation contains a sent message.

### Steps

1. Enter new text and return to the home screen.
2. Check the conversation row in the widget.
3. Open the conversation from the widget and send the draft.
4. Return to the home screen.

### Expected Result

- Before sending, the draft is displayed.
- After sending, the draft indicator disappears and the sent message text is displayed.
- The recipient receives one SMS.

---

## Photo and audio previews in the Conversation List Widget

### Preconditions

- A Conversation List Widget has been added.
- MMS receiving is available.

### Steps

1. Receive an MMS containing only a photo in one conversation and an MMS containing only audio in another.
2. Wait for the download.
3. Check the conversation previews.
4. Open both conversations from the widget.

### Expected Result

- Each preview reflects the corresponding attachment type.
- The correct attachment opens in each conversation.

---

## Displaying Snooze and a draft in the Conversation List Widget

### Preconditions

- A Conversation List Widget has been added.
- Several read conversations exist.

### Steps

1. Set `Snooze chat > Always` for one conversation.
2. Enter draft text in that conversation.
3. Return to the home screen and check the widget.
4. Cancel Snooze using `Unsnooze chat`.
5. Check the widget again.

### Expected Result

- While Snooze is active, both the muted notification indicator and draft are visible.
- After canceling Snooze, its indicator disappears and the draft remains.
- Other rows remain unchanged.

---

## Updating the list widget after undoing archiving

### Preconditions

- Several unarchived conversations are visible in the Conversation List Widget.

### Steps

1. Archive one conversation and wait until `Undo` is no longer available.
2. Archive another conversation and tap `Undo`.
3. Return to the home screen.
4. Open the restored conversation from the widget.

### Expected Result

- The first archived conversation is absent from the list widget.
- The conversation whose archiving was undone is displayed with its original history.
- Other rows do not disappear.

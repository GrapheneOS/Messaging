# Conversation Widget

## Message limit in the Conversation Widget

### Preconditions

- A conversation contains more than 25 distinguishable messages.
- A Conversation Widget can be added to the home screen.

### Steps

1. Add a widget for this conversation.
2. Scroll to the end of the messages in the widget and count them.
3. Tap the action to view additional messages.
4. Check the full conversation in Messaging.

### Expected Result

- The widget displays no more than 25 messages.
- The link opens the full history, including older messages.

---

## Updating widgets after deleting the newest message

### Preconditions

- A conversation contains several SMS messages.
- A Conversation Widget for this conversation and a Conversation List Widget have been added.
- Other conversations exist in the list.

### Steps

1. Delete the latest SMS in the selected conversation.
2. Return to the home screen and wait for the widgets to update.
3. Open the conversation from the widget.

### Expected Result

- The Conversation Widget no longer shows the deleted SMS.
- The Conversation List Widget shows the previous message text below the conversation name.
- Other conversations in the widget remain unchanged.

---

## Updating both widget types after sending and receiving SMS

### Preconditions

- A Conversation List Widget and a Conversation Widget for one conversation have been added.
- This and other conversations contain messages.

### Steps

1. Receive an SMS in the selected conversation.
2. Check both widgets.
3. Open the conversation from the Conversation Widget and send a reply.
4. Return to the home screen.

### Expected Result

- After receiving and sending, the Conversation List Widget displays the latest message text.
- The Conversation Widget displays both new messages in chronological order.
- Messages from other conversations do not appear in it.

---

## Displaying an MMS in a widget before and after downloading

### Preconditions

- A SIM is active.
- `Auto-retrieve` is disabled in settings.
- A Conversation Widget has been added for a conversation that can receive MMS.

### Steps

1. Receive an MMS with a photo without opening the conversation.
2. Check the widget.
3. Open the conversation from the widget and tap `Download`.
4. Wait for the download and return to the home screen.

### Expected Result

- Before downloading, a pending download state is displayed; the unavailable attachment is not shown as downloaded.
- After downloading, the received content is displayed without duplicates.

---

## Displaying sending failure and retry in a widget

### Preconditions

- A Conversation Widget has been added for a conversation with an available recipient.
- On the test device, sending SMS without connectivity fails instead of waiting for the network to return.

### Steps

1. Enable airplane mode, disable Wi-Fi and try to send an SMS.
2. Wait for the failure and check the widget.
3. Restore connectivity and retry sending.
4. Check the widget again.

### Expected Result

- The widget displays the sending failure.
- After a successful retry, the error disappears.
- The recipient receives one message and the history contains no extra entries.

---

## Updating read status in the conversation list widget

### Preconditions

- Several unread conversations exist.
- A Conversation List Widget and a Conversation Widget for one of them have been added.

### Steps

1. Open the conversation from the Conversation Widget.
2. Return to the home screen.
3. Check the read status in the list widget.
4. Open another unread conversation from the list widget.

### Expected Result

- The opened conversation is marked as read.
- The other conversations remain unread until opened.
- Each conversation's history is preserved.

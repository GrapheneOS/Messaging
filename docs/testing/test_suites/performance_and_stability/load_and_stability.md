# Load And Stability

## Receiving a series of SMS messages in different conversations

### Preconditions

- Several senders are available.
- Messaging is in the background.

### Steps

1. Receive a series of SMS messages with distinguishable text from each sender.
2. Open the list and corresponding conversations.
3. Close and reopen the app.
4. Compare histories with the sent messages.

### Expected Result

- All delivered SMS messages appear in their corresponding conversations without duplicates.
- Histories are accessible after restarting.

---

## Preserving a draft after keeping the app in the background for an extended period

### Preconditions

- One conversation has a text draft and another has message history.

### Steps

1. Minimize Messaging for 30 minutes.
2. During this period, receive an SMS in the other conversation.
3. Open Messaging from Recent Apps.
4. Check both conversations.

### Expected Result

- The draft is preserved.
- The new SMS appears in the other conversation without duplicates.
- The previous history is accessible.

---

## Repeatedly deleting and recreating a conversation

### Preconditions

- An SMS sender is available and another conversation has saved history.

### Steps

1. Receive an SMS, open and delete the conversation.
2. Repeat receiving a new SMS and deleting the conversation 20 times.
3. Close and reopen the app.
4. Receive another SMS and check both conversations.

### Expected Result

- The recreated conversation shows only the latest SMS; previously deleted messages do not return.
- The other conversation is unchanged.

---

## Updating widgets during a series of incoming messages

### Preconditions

- Conversation List Widget and Conversation Widget for different conversations are on the home screen.

### Steps

1. Receive a series of SMS messages with distinguishable text in these conversations.
2. Check the widgets.
3. Open each conversation using its widget.

### Expected Result

- Widgets update and show messages from the corresponding conversations.
- Tapping opens the correct conversations.
- All received SMS messages are preserved.

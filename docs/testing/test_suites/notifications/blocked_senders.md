# Blocked Senders

## Receiving messages while blocked and after unblocking

### Preconditions

- Several unblocked conversations contain messages. Notifications are allowed.

### Steps

1. Open the first conversation, select `Block` and confirm.
2. Minimize Messaging and receive one SMS from each sender.
3. Check notifications, the archive and the blocked conversation's history.
4. Open `Blocked contacts` and unblock the number.
5. Minimize Messaging and receive another SMS from that number.
6. Open the conversation.

### Expected Result

- After blocking, the first conversation is archived and the number appears in `Blocked contacts`.
- The blocked sender's message is saved without a notification. The second sender's message triggers a notification.
- After unblocking, the number disappears from `Blocked contacts` and the conversation returns to the main list.
- The next SMS triggers a notification. All messages from this number remain in one history without duplicates.

# System Navigation

## Closing the attachment panel without deleting text

### Preconditions

- A conversation is open.
- Test separately with gesture navigation and three-button navigation if both are available.

### Steps

1. Enter text.
2. Open the attachment panel.
3. Perform the system Back action.
4. If the keyboard appears, dismiss it.
5. Return to the conversation list and reopen the conversation.

### Expected Result

- The Back action closes the panel without deleting the text.
- The draft is preserved, no attachments are added, and the SMS is not sent automatically.

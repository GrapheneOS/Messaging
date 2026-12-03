# New Conversation

## Creating a conversation after deleting its previous history

### Preconditions

- A conversation contains a previously received SMS.

### Steps

1. Delete the conversation.
2. Receive a new SMS from the same number.
3. Open the conversation that appears and send a reply.

### Expected Result

- The conversation contains only the new incoming SMS and the sent reply.
- The deleted history is not restored.
- The reply is sent to the sender's number.

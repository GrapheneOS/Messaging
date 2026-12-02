# Conversation List

## Receiving an SMS in another conversation while a chat is open

### Preconditions

- Several conversations exist. The conversation that will receive an SMS is read. Notifications are allowed.

### Steps

1. Open any conversation and leave it at the latest message.
2. Receive an SMS in another previously read conversation.
3. Return to the list.
4. Open the conversation with the new SMS, then return to the previously open conversation.

### Expected Result

- The conversation with the new SMS appears unread until opened.
- The new SMS appears only in the sender's conversation.
- After opening, the conversation with the new SMS is marked read. The previously open conversation's history is unchanged.

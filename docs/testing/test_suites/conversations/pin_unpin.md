# Pin Unpin

## Preserving read status when unpinning

### Preconditions

- There are read pinned and unpinned conversations.

### Steps

1. Receive one SMS in a pinned conversation and one in an unpinned conversation.
2. Open the unpinned conversation and return to the list.
3. Select the pinned conversation with the new SMS and tap `Unpin`.
4. Restart Messaging.

### Expected Result

- The unpinned conversation remains unread.
- The previously opened conversation remains read.

---

## Conversation ordering after receiving and sending messages

### Preconditions

- There are several unpinned conversations with different last-message times.

### Steps

1. Receive an SMS in the conversation at the top of the list and check the order.
2. Send an SMS in another conversation and return to the list.
3. Receive an SMS in another conversation and check the list. Wait at least three seconds between operations.

### Expected Result

- Receiving an SMS in the top conversation does not change the order.
- After sending, the conversation with the outgoing SMS moves to the top; the others retain their relative order.
- After the next incoming SMS, its conversation moves to the top, followed by the conversation with the just-sent SMS.
- Each row displays the latest message of its own conversation.

---

## Pinning several conversations and changing their order

### Preconditions

- Several conversations contain messages. There is a pinned conversation with the latest message and unpinned conversations with different last-activity times.

### Steps

1. Select several unpinned conversations, leaving others unselected, and tap `Pin`.
2. Receive an SMS in an unpinned conversation and check the order.
3. After a few seconds, receive an SMS in one of the newly pinned conversations and check the order.
4. Unpin the conversations pinned in the first step and restart Messaging.

### Expected Result

- After pinning, selected conversations appear above unpinned conversations. Pinned conversations are ordered by last activity.
- An unpinned conversation does not move above pinned conversations.
- After receiving an SMS, the pinned conversation with the new message moves to the top of the pinned list.
- After unpinning, the originally pinned conversation remains pinned; others are ordered by last activity. New messages are preserved.

---

## Ordering pinned conversations after receiving an SMS

### Preconditions

- There are several pinned conversations with different last-activity times and unpinned conversations.

### Steps

1. Receive an SMS in an unpinned conversation and check the order.
2. After a few seconds, receive an SMS in a pinned conversation that is not at the top of the list.
3. Check the order and restart Messaging.

### Expected Result

- An unpinned conversation does not move above pinned conversations.
- After receiving an SMS, the relevant pinned conversation moves to the top of the pinned list. Unpinned conversations remain below pinned conversations.
- After restarting, the order and latest messages are preserved.

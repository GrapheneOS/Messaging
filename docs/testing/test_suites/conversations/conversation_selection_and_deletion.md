# Conversation Selection And Deletion

## Selecting all conversations from the main list

### Preconditions

- Both the main list and archive contain conversations.

### Steps

1. Select one conversation.
2. Choose `Select all` from the menu and check the selection count.
3. Tap `Archive`.
4. Open the archive.

### Expected Result

- All conversations in the main list are selected; archived conversations are not selected.
- After archiving, the main list is empty. The archive contains all moved and previously archived conversations with their original messages.

---

## Deleting all archived conversations

### Preconditions

- Both the archive and main list contain conversations with messages.

### Steps

1. Open `Archived`.
2. Select a conversation and tap `Select all`.
3. Check the selection count.
4. Tap `Delete` and confirm.
5. Open the main list.

### Expected Result

- All archived conversations are selected; conversations in the main list are not selected.
- After deletion, the archive is empty.
- Conversations in the main list and their histories are preserved.

---

## Canceling and confirming deletion of several conversations

### Preconditions

- The list contains conversations with messages: pinned, unread, with drafts, and ordinary conversations.

### Steps

1. Select a pinned conversation, an unread conversation and a conversation with a draft, leaving others unselected. Tap `Delete`.
2. Cancel deletion and check the list.
3. Select the same conversations again and confirm deletion.
4. Restart Messaging and check the remaining conversations.

### Expected Result

- After cancellation, all conversations are preserved.
- After confirmation, only selected conversations are deleted, including the draft.
- Histories of unselected conversations remain unchanged.

---

## Updating the list after deleting the newest message

### Preconditions

- A conversation contains several SMS messages with different text.

### Steps

1. Open the conversation and select the newest message.
2. Delete it and confirm.
3. Return to the conversation list and check the text below the conversation name.
4. Open the conversation again.

### Expected Result

- The list displays the text of the previous message.
- The deleted message is absent from the history; other messages are preserved.

---

## Exiting conversation selection mode

### Preconditions

- The main list contains several conversations.

### Steps

1. Long-press the first conversation, then select the second.
2. Deselect the first conversation.
3. Exit selection mode using `Close`.
4. Open any conversation with a normal tap and return to the list.
5. Long-press the second conversation.

### Expected Result

- The selected conversation count changes to 1, 2 and 1 in sequence.
- After `Close`, selection mode ends and a normal tap opens a conversation.
- When selecting again, only the second conversation is selected. Histories are preserved.

---

## Deleting conversations with blocked numbers without deleting the group

### Preconditions

- There are individual conversations with three numbers. The first two are blocked. A group with the first and third numbers was created before blocking.

### Steps

1. Open `Blocked contacts`.
2. Select the two blocked numbers, start deleting their conversations and cancel.
3. Check their histories in the archive.
4. Repeat deletion and confirm.
5. Open the group and the individual conversation with the unblocked number.
6. Check `Blocked contacts`.

### Expected Result

- After cancellation, both histories remain accessible.
- After confirmation, only individual conversations with the blocked numbers are deleted.
- The group and the third conversation are preserved.
- Both numbers remain blocked.

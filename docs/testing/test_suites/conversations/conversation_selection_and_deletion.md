# Conversation Selection And Deletion

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Selecting all conversations in the main list

### Preconditions

- The main list and archive contain conversations with different messages. Record the number of conversations in each list and their histories. No new messages arrive.

### Steps

1. Long-press one conversation to enter selection mode.
2. Open the selection menu and choose `Select all`. Verify that the counter equals the original number of conversations in the main list.
3. Tap `Archive` and wait for the list to update within the defined waiting period. Verify that all selected conversations disappear.
4. Open `Archived` from the main list menu. Compare the histories of the newly archived and previously archived conversations with the original histories.

### Expected Result

- All conversations in the main list are selected. Archived conversations are not selected.
- The main list is empty after archiving. The archive contains all newly archived and previously archived conversations with their histories preserved.

---

## Deleting all archived conversations after selecting them manually

### Preconditions

- Use a separate test profile. The archive contains several conversations with known messages and the main list contains at least one. No new messages arrive. Use only conversations that may be deleted. Record both lists and their histories before deletion.

### Steps

1. Open `Archived`.
2. Long-press one archived conversation. Tap all other conversations in the archive to select them.
3. Verify that the counter equals the recorded number of archived conversations.
4. Tap `Delete` and confirm deletion.
5. Wait for the result within the defined waiting period and verify that the main list opens after successful deletion.
6. Compare the conversations and histories in the main list with their original state.
7. Open `Archived` again and verify that no conversations remain.

### Expected Result

- The counter matches the number of manually selected archived conversations.
- After the last archived conversation is successfully deleted, Messaging leaves the archive. When `Archived` is reopened, the list is empty.
- The main list conversations and their histories are preserved.

---

## Canceling and confirming deletion of multiple conversations

### Preconditions

- Use a separate test profile. The main list contains separate pinned, unread, draft and ordinary conversations. Record each history and the exact draft text. No new messages arrive during deletion.

### Steps

1. Long-press the pinned conversation to select it.
2. Tap the unread conversation and the conversation containing a draft to select them. Do not select the other conversations.
3. Tap `Delete`.
4. Tap `Cancel` and verify that all conversations remain in the list and the same three conversations remain selected.
5. Without clearing the selection, tap `Delete` again, confirm deletion and wait for the result. Verify that no deletion error appears.
6. Close Messaging by swiping its card away in the recent apps screen.
7. Launch Messaging.
8. Verify that the deleted conversations are absent and compare each remaining conversation's history with the original data.

### Expected Result

- Canceling preserves all conversations and leaves the same conversations selected.
- Confirming deletes only the selected conversations, including the draft in one of them.
- The histories of unselected conversations are unchanged.

---

## Updating the list after deleting the latest message

### Preconditions

- Use a separate test profile. An unarchived conversation contains at least two SMS with different texts and send or receive times. There is no draft. Another conversation contains an SMS with known text and no draft. Record both histories. No new messages arrive.

### Steps

1. Open the conversation. Long-press the latest message outside the selectable text area to enter message selection mode.
2. Tap `Delete` and confirm deletion.
3. Return to the conversation list and verify that the affected row shows the previous message text and the other conversation's preview is unchanged.
4. Reopen the affected conversation and compare the remaining history.
5. Open the other conversation and verify that its history is unchanged.

### Expected Result

- The list displays the previous message text.
- The deleted message is absent and the other messages are preserved. The other conversation's preview and history are unchanged.

---

## Leaving conversation selection mode

### Preconditions

- The main list contains at least two conversations with known histories. Record both histories. No new messages arrive.

### Steps

1. Long-press the first conversation to select it.
2. Verify that the counter shows 1. Tap the second conversation and verify that the counter shows 2.
3. Tap the first conversation again to deselect it. Verify that the counter shows 1 again.
4. Tap `Close selection` to leave selection mode.
5. Tap either conversation to open it and return to the list.
6. Long-press the second conversation and verify that only it is selected. Leave selection mode and compare both histories with the originals.

### Expected Result

- The selection counter shows 1, 2 and 1 in sequence.
- After `Close selection`, selection mode ends and a regular tap opens a conversation.
- Only the second conversation is selected when selection mode is entered again. The histories are preserved.

---

## Deleting conversations with blocked numbers without deleting the group

### Preconditions

- Use a separate test profile with three individual conversations and known histories. Before blocking, create a group with the first and third numbers, then block the first two numbers. No new messages arrive. Record all three individual histories, the group history and both blocked numbers. Verify that both blocked conversations are displayed in `Blocked contacts`.

### Steps

1. Open `Blocked contacts`.
2. Long-press one blocked conversation and tap the other to select it. Tap `Delete` and cancel in the confirmation dialog.
3. Verify that both conversations remain selected. Leave selection mode, open each conversation in turn, compare its history and return to `Blocked contacts` after each check.
4. Select both blocked conversations again, tap `Delete` and confirm. Wait for the result. Verify that both rows disappear and no deletion error appears.
5. Return to the main list, open the group and the individual conversation with the unblocked number, and compare their histories.
6. Return to the main list, verify that `Blocked contacts` remains available and open it again. If a separate blocked-number list is available on the device, verify that both numbers remain blocked. If no separate list is available, the continued blocking of each number after deletion remains unverified.

### Expected Result

- Canceling preserves both histories and leaves both conversations selected.
- Only the two selected individual conversations are deleted.
- The group and the third individual conversation are preserved.
- `Blocked contacts` remains available from the main menu. The deleted conversations are no longer displayed there. Both numbers remain blocked; menu availability alone does not verify this.

---

## A new conversation is not selected after Select all

### Preconditions

- Use individual test conversations with different senders and known histories, without drafts or pins. SMS reception works in the Owner profile. Record the histories.
- Prepare an unblocked sender N with no conversation or draft and another sender B whose conversation is not first in the list. Use different texts for the two incoming SMS. No unrelated messages arrive.

### Steps

1. Long-press a conversation, open the selection menu, choose `Select all` and record the selected conversations and counter.
2. While selection is active, receive an SMS from N. Wait for the new row and check the selected rows without tapping the new one.
3. Receive an SMS from B. After the list updates, check B's new position, its selection state, N's unselected state and the full selection. Compare names or numbers, not the previous row positions. If B does not move, the reordering variant remains unverified.
4. Tap `Archive` and open `Archived`. Compare the archived conversations with the original selection. Open B and check the new SMS and original history.
5. Return from B to the archive, then return to the main list. Open N's conversation and compare the received SMS.

### Expected Result

- N's new conversation is not selected. The counter and selected conversations do not change after either SMS, even if B moves.
- `Archive` moves only the original selection. B retains its new SMS and previous history.
- N remains in the main list and contains the expected incoming SMS.

---

## Leaving selection mode by deselecting the last conversation

### Preconditions

- The main list contains at least two conversations with messages. Record their histories.

### Steps

1. Long-press one conversation and tap it again to deselect it.
2. Verify that the normal list toolbar is restored. Tap the same conversation to open it.
3. Return to the list. Long-press one conversation and tap the other to select both.
4. Tap the two selected conversations in turn. Verify that the counter shows 1 after the first tap. Verify that the counter and selection toolbar disappear after the second tap.
5. Tap one conversation to open it. Return to the list, open the other and compare both histories with the originals.

### Expected Result

- Deselecting the last selected conversation closes selection mode: the counter and selection actions disappear.
- A regular tap opens the conversation rather than selecting it.
- Neither conversation is archived or deleted. The histories remain unchanged.

---

## Canceling and then deleting the last conversation

### Preconditions

- Use a separate test profile. The main list contains only one conversation with messages. Initial synchronization is complete and no new messages arrive.

### Steps

1. Long-press the conversation, tap `Delete` and cancel deletion.
2. Verify that the conversation remains in the list, selection is preserved and the counter shows 1. Tap `Delete` again and confirm deletion.
3. Wait for deletion to finish. Verify that no deletion error appears. Verify that the main list is empty, selection mode has ended, the empty-list message appears, and `Start chat` is available.
4. Close Messaging by swiping its card away in the recent apps screen.
5. Launch Messaging.
6. Verify that the conversation is still absent. Tap `Start chat` and verify that the recipient picker opens.

### Expected Result

- Canceling preserves the conversation and leaves it selected.
- After confirmation, the main list is empty. Selection mode closes, an empty-list message is displayed and `Start chat` is available.
- The deleted conversation does not reappear after reopening. `Start chat` opens the recipient selection screen.

---

## Canceling deletion in the archive and changing the selection

### Preconditions

- Use a separate test profile. The archive contains at least three conversations with known messages, and the main list contains another conversation. Record their histories. No new messages arrive.

### Steps

1. Open `Archived`. Long-press one conversation and tap a second to select it.
2. Tap `Delete` and cancel.
3. Verify that both originally selected conversations remain selected and the counter shows 2.
4. Tap the second selected conversation to deselect it, then tap the third to select it.
5. Tap `Delete` again and confirm. Wait for deletion to finish.
6. Open the remaining archived conversation and compare its history. Return to the main list and compare the other conversation's history.

### Expected Result

- Canceling preserves both conversations and leaves them selected.
- Confirming deletes only the first and third archived conversations.
- The second archived conversation and the other conversation in the main list retain their histories.

---

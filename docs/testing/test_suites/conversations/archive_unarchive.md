# Archive Unarchive

## Preserving pinned status after archiving

### Preconditions

- There is a pinned conversation and an unpinned conversation with messages.

### Steps

1. Select the pinned conversation and tap `Archive`.
2. Open `Archived`.
3. Select this conversation and tap `Unarchive`.
4. Close and reopen Messaging.

### Expected Result

- After unarchiving, the conversation remains pinned and its messages are preserved.
- The other conversation remains unpinned.

---

## Undoing the archiving of several conversations

### Preconditions

- The main list contains several conversations with messages.

### Steps

1. Long-press a conversation, then select several others, leaving the rest unselected.
2. Tap `Archive`.
3. Check the list and tap `Undo` while available.
4. Check the archive.
5. Open the restored conversations.

### Expected Result

- The selected conversations disappear from the main list; the others remain unchanged.
- After undoing, the selected conversations return to the main list and are absent from the archive.
- Messages in the restored conversations are preserved.

---

## Receiving an SMS in an archived conversation

### Preconditions

- The archive contains several unblocked conversations with messages.

### Steps

1. Receive an SMS from a participant in the first archived conversation.
2. Open the main list and the received message.
3. Open `Archived`.

### Expected Result

- The first conversation returns to the main list, with old and new messages in the same history.
- The second conversation remains archived.

---

## Undoing the unarchiving of several conversations

### Preconditions

- Both the archive and main list contain conversations with messages.

### Steps

1. Open `Archived` and select several conversations.
2. Tap `Unarchive`.
3. Tap `Undo` while it is available.
4. Check the main list and archive.

### Expected Result

- The selected conversations return to the main list after unarchiving.
- After `Undo`, the selected conversations return to the archive; the others stay where they were.
- Conversation histories are preserved.

---

## Archiving with short and long swipes

### Preconditions

- The main list contains several unpinned conversations.
- The interface language is English.

### Steps

1. Slowly swipe a conversation a short distance towards `Archive`, then release.
2. Check that the conversation remains in the main list.
3. Slowly swipe the same conversation a long distance towards `Archive`, then release.
4. Open `Archived` and unarchive the conversation.

### Expected Result

- After the short swipe, the conversation remains in the main list.
- After the long swipe, the conversation moves to the archive.
- After `Unarchive`, the conversation returns to the main list with its message history intact.
- The other conversations remain in the main list.

---

## Sending an SMS from an archived conversation

### Preconditions

- The archive contains several unblocked conversations. SMS sending is available.

### Steps

1. Open the first conversation from `Archived`.
2. Send an SMS and verify receipt.
3. Return to the main list and open this conversation.
4. Check the archive.

### Expected Result

- The conversation returns to the main list, containing its previous messages and one sent SMS.
- The second conversation remains archived.

---

## Receiving an MMS in an archived conversation

### Preconditions

- An active SIM is available. MMS settings are accessible through `Settings > Advanced` (with multiple active SIMs, select the relevant SIM in `Settings`).

- The archive contains several conversations. `Auto-retrieve` is enabled and MMS downloading is available.

### Steps

1. Leave Messaging on the main list.
2. Receive an MMS with a photo from a participant in the first archived conversation.
3. Wait for the download and open the conversation that appears.
4. Open the photo and check the archive.

### Expected Result

- The conversation returns to the main list without manual unarchiving.
- The MMS appears once and the photo opens.
- The second conversation remains archived.

---

## Swiping while conversation selection is active

### Preconditions

- The main list contains several conversations.

### Steps

1. Long-press the first conversation to select it.
2. Perform a long swipe on the second conversation towards `Archive`.
3. Exit selection mode.
4. Check the archive and open the second conversation from the main list.

### Expected Result

- While selection mode is active, the long swipe does not archive the second conversation.
- The conversations remain in the main list. The history of the swiped conversation is preserved.

---

## Undoing two consecutive archive operations

### Preconditions

- The main list contains several conversations with messages. No new SMS messages arrive during the test.

### Steps

1. Archive the first conversation.
2. While `Undo` is visible, archive the second conversation.
3. Tap `Undo` for the first operation.
4. Wait for the option to undo the second operation and tap `Undo`.
5. Open the restored conversations.

### Expected Result

- The first undo restores only the first conversation; the second undo restores the second conversation.
- The other conversations remain in the main list. Messages in the restored conversations are preserved.

---

## Undoing only the second archive operation

### Preconditions

- The main list contains several conversations with messages.

### Steps

1. Archive the first conversation.
2. While `Undo` is available, archive the second conversation.
3. Wait for the undo period of the first operation to expire.
4. Tap `Undo` for the second operation.
5. Check the main list and archive.

### Expected Result

- The first conversation remains archived.
- The second conversation returns to the main list with its messages intact. Other conversations remain unchanged.
- Undoing the second operation does not undo the first.

---

## Archiving from the list and conversation settings

### Preconditions

- The main list contains several unblocked conversations with messages.

### Steps

1. Archive the first conversation using selection mode in the list.
2. Open the second conversation, go to its settings and tap `Archive`.
3. Check the archive.
4. Unarchive the first conversation from the archive list and the second from its settings.
5. Open the unarchived conversations.

### Expected Result

- Conversations archived during the test appear in the archive without duplicates.
- After unarchiving, the selected conversations return to the main list with their previous messages intact.

---

## Undoing archiving of a pinned conversation with a draft

### Preconditions

- The main list contains a pinned conversation with an SMS and a draft, and an unpinned conversation.

### Steps

1. Perform a long swipe on the pinned conversation towards `Archive`.
2. Tap `Undo`.
3. Open the restored conversation and check its draft.
4. Receive an SMS in the unpinned conversation.

### Expected Result

- The pinned conversation returns to the main list with its pinned status, message and draft intact.
- The new SMS in the second conversation does not move it above the pinned conversation.

---

## Sending an MMS from an archived conversation

### Preconditions

- The archive contains several conversations with messages. MMS sending is available.

### Steps

1. Open a conversation containing a previously received SMS from `Archived`.
2. Add a photo and text, then send the MMS.
3. Verify MMS receipt on the recipient's device.
4. Return to the main list and check the archive.

### Expected Result

- The first conversation returns to the main list with its previous SMS and one sent MMS containing text and a photo.
- The second conversation remains archived.

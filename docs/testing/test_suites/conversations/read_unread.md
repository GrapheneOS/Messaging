# Read Unread

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Changing the read state with a swipe

### Preconditions

- The main list contains at least two read conversations. Record their names or numbers and original read states. No new messages arrive during the test.
- Use the English interface.

### Steps

1. Swipe one conversation from left to right far enough for the mark-as-unread icon to appear, then release.
2. Wait for the animation to finish.
3. Verify that the row returns to its original position, the conversation is marked as unread and the other remains read.
4. Repeat the long left-to-right swipe on the same conversation to mark it as read, then release.
5. Wait for the animation to finish. Verify that the row returns to its original position, the conversation is read and it has not moved to `Archived`.

### Expected Result

- The first swipe marks the conversation as unread and the second marks it as read.
- The other conversation remains read.
- Both conversations remain in the main list.

---

## Reading an archived conversation without affecting the main list

### Preconditions

- There is an unread conversation in the archive and another unread conversation in the main list. No new messages arrive during the test.

### Steps

1. Open `Archived`.
2. Long-press the unread archived conversation. Verify that unarchiving and deletion are available but marking it as read is not.
3. Leave selection mode using `Close selection`, then tap the same archived conversation to open it.
4. Return to the archive and verify that the conversation remains archived and is marked as read.
5. Return to the main list and verify that the other conversation remains unread.

### Expected Result

- The archive selection toolbar provides unarchive and delete actions. `Mark as read` is absent.
- Opening the archived conversation marks messages as read without returning it to the main list.
- The other conversation in the main list remains unread.

---

## Changing conversation read states independently

### Preconditions

- The Owner profile contains two read, unblocked individual conversations. Both numbers can send SMS to the device under test. No unrelated messages arrive.

### Steps

1. Receive one SMS from each participant. Verify that both conversations are marked as unread in the main list.
2. Open the first conversation and return to the list. Verify that it is read and the second remains unread.
3. Receive another SMS in the first conversation without opening it. Verify that both conversations are unread.
4. Open the second conversation, return to the list and verify that it is read while the first remains unread.

### Expected Result

- Opening the first conversation marks it as read; the second remains unread.
- Receiving another SMS marks the first conversation as unread again.
- Opening the second conversation marks it as read; the first remains unread.

---

## Changing the read state of multiple conversations

### Preconditions

- The main list contains at least two read and two unread conversations under test. Record their original states and message texts. No new messages arrive.

### Steps

1. Long-press one unread conversation and tap the other unread conversations under test. Do not select read conversations. Open the selection menu and choose `Mark as read`. Verify that all conversations under test are read.
2. Long-press a read conversation under test and tap at least one more, leaving at least one read conversation unselected.
3. Open the selection menu and choose `Mark as unread`.
4. Verify that the selected conversations become unread and the others remain read.
5. Open one of the conversations marked unread and return to the list.
6. Verify that only that conversation becomes read.
7. After recording the states, open the conversations under test and compare their histories with the originals.

### Expected Result

- All conversations under test are read after the first action.
- After the second action, the selected conversations are unread and unselected ones remain read.
- Opening one unread conversation marks it as read; the other conversations selected in step 2 remain unread and the control conversation remains read. Histories are unchanged.

---

## Changing read states for a mixed selection of read and unread conversations

### Preconditions

- The main list contains one read and one unread conversation under test, plus a separate unread conversation. No new messages arrive. Record the original states.

### Steps

1. Long-press the read conversation and tap the unread conversation.
2. Choose `Mark as read` from the selection menu.
3. Verify that both selected conversations are read, the control conversation remains unread and selection mode closes.
4. Long-press one of the same two conversations and tap the other. Choose `Mark as unread` from the selection menu.
5. Verify that all three conversations are unread and selection mode closes.
6. Close and reopen Messaging without opening any conversation. Verify that all three remain unread.

### Expected Result

- `Mark as read` is available for the mixed selection; both selected conversations become read.
- When both are read, `Mark as unread` is available; both become unread.
- Both selected conversations and the control conversation remain unread after relaunching.
- Both actions clear the selection and restore the normal list toolbar. The other conversation remains unread.

---

## Manually marking a read conversation as unread before opening another conversation

### Preconditions

- Two unblocked individual conversations contain SMS with different texts. Record the message texts and list previews. Leave both conversations unread. No new messages arrive.

### Steps

1. Open the first conversation and return to the main list. Verify that it becomes read while the second conversation's state is unchanged.
2. Long-press the first conversation and choose `Mark as unread` from the selection menu.
3. Verify that both conversations are unread without opening them.
4. Open the second conversation and return to the list.
5. Verify that the second conversation is read, the first remains unread and the previews match the original messages. Reopen the second conversation to check its history. After recording the final states, open the first conversation and check its history.

### Expected Result

- Opening the first conversation marks it as read without affecting the second.
- Manually marking the first conversation as unread changes its state without receiving a new message. Both conversations are unread.
- Opening the second conversation marks it as read while the first remains unread. The original previews are displayed and both histories are preserved.

---

## Extra Coverage

### A sending failure and a new unread message in different conversations

#### Preconditions

- The Owner profile contains two read, unblocked individual conversations with messages and no drafts. The second number can send SMS to the device under test.
- SMS sending and reception work. Record the original airplane mode and Wi-Fi settings. Restore these settings after the test, even if it ends early.
- The configuration permits a visible SMS sending failure when cellular service is unavailable, which remains visible after service is restored until manually retried.

#### Steps

1. Turn on airplane mode and turn off Wi-Fi.
2. Send a normal text SMS in the first conversation.
3. Wait for a visible sending failure. Do not continue while the message is pending or retrying.
4. Restore connectivity and receive an SMS in the second conversation.
5. Verify that the first conversation row displays the sending failure indicator and the second conversation is marked as unread.
6. Open the second conversation and return to the list. Verify that the second conversation is marked as read and the first still displays the failure.

#### Expected Result

- One conversation displays a sending failure and the other is unread.
- Opening the unread conversation does not clear the sending failure in the other conversation.

---

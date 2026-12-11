# Pin Unpin

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving unread state when unpinning a conversation

### Preconditions

- In the Owner profile, two unblocked individual conversations contain different messages. Both are initially read; one is pinned and the other is not. Both test senders can send SMS. No other messages arrive.

### Steps

1. Open the main list and receive one SMS from each sender. Before opening either conversation, verify that both are marked as unread.
2. Open the unpinned conversation and return to the list.
3. Without opening the pinned conversation, long-press it and tap `Unpin`.
4. Verify that the first conversation is unpinned and remains unread, while the second is read.
5. Close and reopen Messaging without opening either conversation, and repeat these checks.

### Expected Result

- The first conversation is unpinned and remains unread before and after relaunching.
- The second conversation, which was opened, remains read.

---

## Conversation order after receiving and sending SMS

### Preconditions

- In the Owner profile, at least three unblocked individual conversations have different latest-message times. The main list has no pinned conversations or drafts. SMS sending and reception work on the test numbers. No unrelated messages arrive during the test.
- Record the original row order and the three histories. Use different text for each new SMS.

### Steps

1. From the device with the number in the first conversation, send an SMS to the device under test. Verify that it is received, the first conversation remains first and the order of the others is unchanged.
2. On the device under test, send a text SMS in another conversation. Wait for sending to finish, return to the list and verify that this conversation moves to first place and the others retain their relative order.
3. After sending in step 2 and the list update, receive a new SMS in the third conversation.
4. Verify that the third conversation moves to first place, the conversation from step 2 is second, and the others retain their relative order.
5. Open all three conversations and compare the old and new messages.

### Expected Result

- Receiving an SMS in the first conversation does not change the list order.
- After sending, the conversation with the outgoing SMS moves to the top. The relative order of the other rows is unchanged.
- After the next incoming SMS, its conversation moves to first place and the conversation with the recently sent SMS is second. The others retain their relative order.
- Each row displays its own latest message. Each SMS appears once and only in the correct history.

---

## Pinning multiple conversations and preserving pin states

### Preconditions

- The Owner profile's main list contains one pinned and at least three unpinned individual conversations. Their latest-message times differ and there are no drafts. The pinned conversation's latest message is newer than the others. The numbers can send SMS to the device under test. No unrelated messages arrive.

### Steps

1. Long-press an unpinned conversation. Tap at least one more unpinned conversation, leaving at least one unselected. Tap `Pin`.
2. Receive an SMS in the unselected, unpinned conversation. After the list updates, verify that it remains below all pinned conversations.
3. After a few seconds, receive an SMS in one of the newly pinned conversations that is not first among the pinned conversations. Verify that it remains pinned and its latest-message preview is updated.
4. Close Messaging by swiping its card away in the recent apps screen. Launch Messaging. Verify that all pinned conversations remain pinned and their latest messages are preserved.
5. Long-press one of the conversations pinned in step 1 and tap the other conversations pinned in that step. Do not select the originally pinned conversation. Tap `Unpin`, close and reopen Messaging. Verify that only the originally pinned conversation remains pinned and the others are sorted by latest-message time.

### Expected Result

- Pinned conversations are displayed above unpinned conversations.
- A new SMS in an unpinned conversation does not move it above pinned conversations.
- A pinned conversation receiving a new SMS remains pinned and displays the new message preview.
- After the first relaunch, pin states and latest messages are preserved.
- After unpinning, the originally pinned conversation remains pinned. The others are sorted by latest activity, and new messages are preserved.

---

## Pinning a mixed selection of conversations

### Preconditions

- The main list contains one pinned and two unpinned conversations with different messages. Record their histories. No new messages arrive.

### Steps

1. Long-press the pinned conversation and tap one unpinned conversation.
2. Verify that `Pin` is available. Tap `Pin` and verify that both conversations are pinned and selection mode closes.
3. After the operation finishes, long-press one of the same two conversations, tap the other and tap `Unpin`.
4. Verify that selection mode closes again.
5. Verify that all three conversations are unpinned.
6. Close Messaging by swiping its card away in the recent apps screen.
7. Launch Messaging. Before opening the conversations, verify that none have become pinned again.
8. Compare each history with its original.

### Expected Result

- `Pin` is available for the mixed selection; both selected conversations become pinned.
- `Unpin` is available for two pinned conversations; both become unpinned and remain so after relaunching.
- The unselected conversation and all histories are unchanged.
- Both completed operations clear the selection and restore the normal main-list toolbar.

---

## Extra Coverage

### Preserving list scroll position when pinning conversations

#### Preconditions

- A separate test profile contains enough unpinned conversations with different latest-message times to scroll the list. Conversations can be identified by name or number. There are no pinned conversations or drafts. No new messages arrive.

#### Steps

1. At the top of the list, record the order of visible conversations. Long-press a visible conversation below the first row and tap `Pin`.
2. After the transition finishes, verify that the selected conversation has moved to the top and is visible.
3. Unpin the conversation, wait for the row to finish moving and verify that the original order is restored.
4. Scroll until an unpinned conversation is the first visible row and the list is far from the top.
5. Record the names and positions of nearby rows or take a screenshot.
6. Long-press the first visible conversation and tap `Pin`. Do not scroll manually.
7. Verify that the visible area remains near its previous position and the list does not jump to the top.
8. Scroll to the top and verify that the selected conversation is pinned.

#### Expected Result

- Pinning near the top moves the selected conversation to the top, where it is visible.
- Unpinning restores order by latest-message time.
- Pinning while scrolled does not jump to the top to follow the moved conversation. The first visible row may change after reordering; the visible area stays near the recorded position.
- The selected conversation is displayed as pinned when scrolling to the top.

---

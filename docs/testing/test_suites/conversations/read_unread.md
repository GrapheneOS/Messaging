# Read Unread

## Changing read status by swiping

### Preconditions

- The main list contains several read conversations.
- The interface language is English.

### Steps

1. Swipe one conversation towards `Mark as unread` until the action triggers.
2. Check the read status of this and the other conversations.
3. Swipe the same conversation again for `Mark as read`.
4. Check read status and ensure the conversation did not move to `Archived`.

### Expected Result

- After the first swipe, the selected conversation is unread; after the second, it is read.
- The other conversations remain read.
- Conversations remain in the main list and are not archived.

---

## Marking archived conversations as read

### Preconditions

- The archive and main list contain unread conversations. No new messages arrive during the test.

### Steps

1. Open `Archived`.
2. Select several unread conversations in the archive and tap `Mark as read`.
3. Check the main list.
4. Return to the archive and open one of the conversations.

### Expected Result

- The selected conversations remain archived and are displayed as read.
- Unread conversations in the main list remain unread.
- Histories remain unchanged.

---

## Changing conversation read status independently

### Preconditions

- The list contains several read conversations.

### Steps

1. Receive SMS messages in different conversations.
2. Open the first conversation and return to the list.
3. Receive another SMS in the first conversation without opening it.
4. Open the second conversation and return to the list.

### Expected Result

- After opening the first conversation, it is read; the second remains unread.
- After receiving another SMS, the first conversation becomes unread again.
- Opening the second conversation does not change the first conversation's status.

---

## Changing read status of several conversations

### Preconditions

- There are several read and unread conversations.

### Steps

1. Select unread conversations and tap `Mark as read`.
2. Select several read conversations, leaving others unselected, and tap `Mark as unread`.
3. Open one of the conversations marked unread and return to the list.

### Expected Result

- After the first action, all conversations are read.
- After the second action, the selected conversations are unread; the others remain read.
- After opening one unread conversation, the other selected conversations remain unread. Histories are unchanged.

---

## Sending failure and a new unread message in different conversations

### Preconditions

- There are two read conversations.
- SMS sending and receiving are available.
- Without connectivity, sending on the device fails rather than automatically resuming when the network is restored.

### Steps

1. Enable airplane mode and turn off Wi-Fi.
2. Try to send an SMS in one conversation. Wait for the sending error.
3. Restore connectivity and receive an SMS in the other conversation.
4. Check the list, open the unread conversation and return to the list.

### Expected Result

- One conversation displays a sending error; the other is marked unread.
- After opening the unread conversation, the sending error in the other conversation remains.

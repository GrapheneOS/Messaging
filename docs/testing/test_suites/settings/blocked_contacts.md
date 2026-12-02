# Blocked Contacts

## Undoing blocking using Undo

### Preconditions

- Several conversations contain SMS messages. Senders are not blocked and notifications are enabled.

### Steps

1. Select the first conversation, choose `Block` and confirm.
2. Check the conversation list.
3. Tap `Undo`.
4. Open `Blocked contacts`.
5. Minimize Messaging and receive an SMS from the first sender.

### Expected Result

- After blocking, the conversation disappears from the main list.
- After undoing, the number is absent from `Blocked contacts` and the conversation returns to the list.
- Previous and new SMS messages appear in one history. The new SMS triggers a notification.
- The second conversation remains unchanged.

---

## Unblocking from a conversation while another draft exists

### Preconditions

- The first conversation is blocked and archived; the second contains a saved draft.

### Steps

1. Open the first conversation from `Archived`.
2. Tap `Unblock` on the conversation screen.
3. Return to the main list and send an SMS in the unblocked conversation.
4. Verify SMS receipt and open the second conversation.

### Expected Result

- The unblocked conversation returns to the main list with its previous history; the SMS is delivered.
- The second conversation's draft remains unchanged.

---

## Canceling contact blocking

### Preconditions

- An unblocked conversation is in the main list.
- Notifications are enabled.

### Steps

1. Open the conversation and select the contact blocking action.
2. Tap `Cancel` in the dialog.
3. Check `Blocked contacts` and the main list.
4. Minimize Messaging and receive an SMS from this contact.

### Expected Result

- The contact is not added to the blocked list.
- The conversation remains in the main list.
- A notification appears when the SMS arrives.

---

## Unblocking one contact from Blocked contacts

### Preconditions

- Several blocked contacts have saved histories.
- Notifications are enabled.

### Steps

1. Open `Blocked contacts`.
2. Unblock one contact.
3. Check the list.
4. Minimize Messaging and receive SMS messages from the unblocked and other blocked contacts.

### Expected Result

- The unblocked contact disappears from the blocked list; the others remain.
- A notification appears only for the unblocked contact.
- Received messages are saved in their corresponding conversations.

---

## Unblocking several selected contacts

### Preconditions

- Several blocked contacts have archived conversations.
- Notifications are enabled.

### Steps

1. Open `Blocked contacts`.
2. Select several contacts, leaving at least one unselected.
3. Tap `UNBLOCK`.
4. Check the list.
5. Minimize Messaging and receive SMS messages from selected and unselected contacts.

### Expected Result

- Selected contacts are unblocked; unselected contacts remain blocked.
- Notifications appear only for unblocked contacts.
- Messages from blocked contacts remain archived.

# Widget Configuration

## Independent updates of widgets for different conversations

### Preconditions

- Conversation Widgets for different conversations have been added to the home screen.

### Steps

1. Receive an SMS in one conversation and check the widgets.
2. Receive an SMS in another conversation and check the widgets again.
3. Open each conversation from its widget.

### Expected Result

- Each widget displays messages only from its own conversation.
- Tapping opens the corresponding conversation.

---

## Removing one of several widgets for the same conversation

### Preconditions

- Several Conversation Widgets for the same conversation are on the home screen.

### Steps

1. Remove one widget from the home screen.
2. Receive a new SMS in this conversation.
3. Open the remaining widget.

### Expected Result

- The remaining widget updates and opens the correct conversation.
- The removed widget does not reappear.

---

## Restoring widgets after reboot

### Preconditions

- A Conversation List Widget and Conversation Widgets for different conversations have been added.
- The widgets have different sizes.

### Steps

1. Reboot and unlock the device.
2. Open the home screen.
3. Receive SMS messages in the conversations associated with the widgets.
4. Open the conversations from the widgets.

### Expected Result

- Widget settings and sizes are preserved.
- Messages appear in the corresponding widgets.
- Tapping opens the correct conversation.

---

## Widget behavior after deleting the associated conversation

### Preconditions

- A Conversation List Widget and Conversation Widgets for different conversations with messages have been added.

### Steps

1. Delete the conversation associated with one Conversation Widget.
2. Check the widgets on the home screen.
3. Receive a new SMS from the deleted contact.
4. Check the previous widget and configure it for the new conversation.

### Expected Result

- After deletion, the conversation disappears from the list widget and its associated widget enters configuration mode.
- Other widgets preserve their histories.
- After receiving the SMS, a new conversation appears in the list.
- After reconfiguration, the widget displays the new history, not the deleted one.

---

## Updating several widgets for the same conversation after deleting an SMS

### Preconditions

- Several Conversation Widgets have been added for the same conversation with messages.

### Steps

1. Receive a new SMS and check all widgets for this conversation.
2. Open the conversation from one widget and delete the received SMS.
3. Return to the home screen.
4. Open the conversation from another widget.

### Expected Result

- All widgets initially display the new SMS.
- After deletion, it disappears from every widget.
- Remaining messages are preserved, and each widget opens the correct conversation.

---

## Searching for an older conversation when adding a Conversation Widget

### Preconditions

- The list contains more than five conversations with saved contacts. The required conversation is not among the five most recent.
- Another Conversation Widget already exists on the home screen.

### Steps

1. Start adding a new Conversation Widget.
2. Check that the required conversation is not displayed in the initial list.
3. Find it by contact name without tapping `Show more`.
4. Select the conversation, complete setup and open it from the widget.

### Expected Result

- Search finds the conversation outside the initial list.
- The new widget opens the selected history.
- The previously added widget remains unchanged.

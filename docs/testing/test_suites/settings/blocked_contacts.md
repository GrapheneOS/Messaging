# Blocked Contacts

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Using Undo to remove the only conversation block

### Preconditions

- Use a dedicated device with an Owner test profile where Messaging is the default SMS app. No numbers are blocked.
- Prepare two unblocked individual conversations with known SMS history, notifications enabled, and Snooze off. Record both histories and verify that the first number can send SMS to the test device.

### Steps

1. Long-press the first conversation in the main list, select the block action, and confirm it.
2. Verify that the first conversation disappears from the main list. Tap `Undo` while it is available and verify that the conversation returns.
3. Open the main list menu and verify that `Blocked contacts` is not available.
4. Put Messaging in the background and dismiss previous notifications from the notification shade.
5. Receive an SMS with new text from the first sender. Check its notification and compare both conversation histories with the recorded histories.

### Expected Result

- Blocking removes the first conversation from the main list. Tapping `Undo` returns it.
- After the only block is undone, `Blocked contacts` is absent from the menu.
- Previous and new messages from the first sender are in the same conversation. The new SMS triggers a notification.
- The second conversation remains unchanged.

---

## Canceling a contact block in the confirmation dialog

### Preconditions

- An unblocked individual conversation is in the main list, not in the archive. Record the contact's number or address and the text of one message from the history.
- Notifications work for the conversation, and Snooze is off.

### Steps

1. Open the conversation settings and select the block action.
2. Check the recipient number or address in the dialog. Tap `Cancel` and verify that the dialog closes while the settings remain open.
3. Return to the main list. If `Blocked contacts` is in the menu, open it, verify that the contact is not listed, and return to the main list. Open `Archived`, verify that the conversation is absent, then return to the main list, open the conversation, and check the recorded message.
4. Put Messaging in the background, receive an SMS with new text from the contact, and check the notification shade.

### Expected Result

- The contact is not added to the blocked list.
- The conversation remains in the main list and its history does not change.
- The new SMS triggers a notification.

---

## Unblocking one contact from the Blocked contacts list

### Preconditions

- Several contacts are blocked and have saved conversation histories. The contacts' devices are available to send SMS messages.
- Notifications are allowed for Messaging and for the test conversations. Snooze is off in all test conversations.

### Steps

1. Open `Blocked contacts`.
2. Unblock one contact.
3. Verify that the unblocked contact is removed from the list and the other contacts remain.
4. Put Messaging in the background and dismiss previous notifications. Receive a text SMS from the unblocked contact, then check the notification and conversation history. Dismiss the notification. Repeat for each contact who remains blocked, checking the notification shade before opening the conversation.

### Expected Result

- The unblocked contact is removed from the blocked list. The other contacts remain.
- Only the unblocked contact's SMS triggers a notification.
- The received messages are saved in their respective conversations.

---

## Deleting selected blocked conversations without unblocking their numbers

### Preconditions

- In a separate Owner test profile, set Messaging as the default SMS app. Prepare at least three blocked individual conversations with known messages and record their histories.
- At least one of the two numbers selected for deletion can send a new SMS to the test device. Notifications are allowed, and Snooze is off.

### Steps

1. Open `Blocked contacts`.
2. Long-press one contact and tap a second to select it. Leave the third contact unselected.
3. Tap `Delete` and confirm.
4. Wait for the two selected rows to disappear. Verify that the third row remains, then close `Blocked contacts`.
5. Put Messaging in the background, dismiss earlier notifications, and receive a text SMS from one of the blocked numbers whose conversation was deleted. Verify that no notification appears within the chosen observation period. Open `Blocked contacts` and check the newly created conversation.

### Expected Result

- Both selected conversations are deleted and their rows disappear. The third blocked conversation remains.
- Deleting a conversation does not unblock its number. When the new SMS arrives, an individual conversation appears in `Blocked contacts` with the new SMS but without the deleted history. The number remains blocked and no notification appears within the observation period.

---

## Canceling deletion and clearing selection in Blocked contacts

### Preconditions

- Messaging is the default SMS app in the test profile. The blocked list contains three individual conversations. Record several messages from each conversation for comparison.

### Steps

1. Open `Blocked contacts`. Long-press the first row and tap the second row. Check the selection count and verify that the third row is not selected.
2. Tap `Delete`, then tap `Cancel` in the confirmation dialog.
3. Verify that the first two rows remain selected and the third does not. Tap the close icon on the selection toolbar.
4. Verify that the normal blocked contacts list is open. Open each conversation in turn, compare its history with the recorded messages, and return to the list without tapping `Unblock`.

### Expected Result

- Canceling closes only the confirmation dialog. Both rows remain selected and no conversation is deleted.
- The close icon clears selection without closing the blocked contacts list.
- All three conversations remain in `Blocked contacts` with their original histories. No contact is unblocked.

---

## Extra Coverage

### Unblocking from a conversation while another conversation has a draft

#### Preconditions

- Two individual conversations exist. The contact in the first conversation is blocked. The second conversation has a saved text draft.

#### Steps

1. Open `Blocked contacts` from the main list menu and tap the first conversation.
2. Tap `Unblock` on the conversation screen.
3. Return to the main list, closing `Blocked contacts` if needed. Reopen the unblocked conversation and send a text SMS.
4. Verify receipt on the recipient's device. Open the second conversation and verify that its draft remains unchanged.

#### Expected Result

- The unblocked conversation returns to the main list with its previous history. The recipient receives the outgoing SMS.
- The draft in the second conversation remains unchanged.

---

### Conversation lists after blocking and unblocking a contact

#### Preconditions

- Use a test profile where Messaging is the default SMS app. Verify that no other numbers are blocked, including numbers without an existing conversation.
- Prepare an unblocked, unarchived individual conversation A with known history and a separate unblocked conversation with an SMS for forwarding whose text has been recorded.
- Record the initial block and archive states. Do not send anything.

#### Steps

1. Long-press beside the source SMS to select it and choose `Forward` from the selection menu. Verify that A appears in `Recent conversations`. Tap `Show more` if needed. Do not use search, because this checks the recent list, not contact search results. Close the screen without selecting a recipient and return to the main list.
2. Open the settings for A, block the contact, and confirm.
3. After the lists update, verify that A is absent from the main list and appears in both `Archived` and `Blocked contacts`.
4. Return to the source conversation, select the same SMS again, and choose `Forward` from the selection menu. Check `Recent conversations` and close the screen.
5. Unblock A from `Blocked contacts`.
6. Verify that the screen closes automatically without using Back.
7. After the lists update, verify that `Blocked contacts` is no longer in the menu, A is back in the main list, and A is absent from `Archived`.
8. Open A and verify that its original history remains unchanged.
9. Return to the main list and reopen the source conversation. Select the same SMS and choose `Forward` again.
10. Check whether A has returned to `Recent conversations`.
11. Close the screen, check the source SMS, and restore the original state if needed.

#### Expected Result

- Blocking the existing individual conversation archives it and adds it to `Blocked contacts`. While archived, it is absent from the recent conversation list for forwarding.
- Unblocking the only blocked contact automatically closes `Blocked contacts`. After the lists update, that menu item is absent. Closing the screen alone does not establish that unblocking succeeded.
- After unblocking, A is back in the main list and in the forwarding recent list, but is absent from the archive and blocked list. Its history is preserved.
- The original SMS remains unchanged and nothing is sent. Contact search results are outside the scope of this check.

---

### Avatar quick actions for blocked contacts

#### Preconditions

- In the test profile, Messaging is the default SMS app and Contacts permission is granted. Two blocked individual conversations have known histories. One number is saved in Contacts under a known name. The other is not saved.
- Do not make calls, send messages, save a contact, or tap `Unblock`.

#### Steps

1. Open `Blocked contacts`.
2. Tap the saved contact's avatar and select the `Contact info` icon. Check the name and number against the saved contact, then close the contact details.
3. Tap the avatar for the unsaved number and select the `Add contact` icon. Check the number in the confirmation dialog and tap `Cancel`.
4. Long-press the saved contact's row, then tap the avatar in the other row.
5. Check which rows are selected and whether the quick actions menu appears. Clear selection with the close icon on the toolbar.
6. Tap the avatar for the unsaved number again and select the `Send message` icon. Check the number and history in the conversation that opens. Do not enter or send text.
7. Return from the conversation to `Blocked contacts`. If the main list opens, select `Blocked contacts` again.
8. Verify that both rows are still listed and the second number is still unsaved.

#### Expected Result

- `Contact info` opens the saved contact details. `Add contact` shows the correct unsaved number and does not save it after cancellation.
- In selection mode, tapping another avatar selects its row without opening quick actions.
- `Send message` opens the existing blocked conversation with the correct number and sends nothing. Its history remains unchanged and both numbers remain blocked.

---

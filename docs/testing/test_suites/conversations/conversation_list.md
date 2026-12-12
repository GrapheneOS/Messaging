# Conversation List

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving an SMS in another conversation while a conversation is open

### Preconditions

- In the Owner profile, there are two unblocked individual conversations with known messages, both marked as read. Record both histories. Prepare a short SMS to send from the second contact's device. No other messages arrive.

### Steps

1. Open the first conversation and leave it at the latest message.
2. Send the prepared SMS from the second contact's device without closing the first conversation on the device under test.
3. Return to the main list. Before opening the second conversation, verify that its preview shows the new SMS text and the conversation is marked as unread.
4. Open the second conversation and verify that the new SMS appears in its history. Return to the list and verify that it is marked as read. Open the first conversation and compare its history with the original.

### Expected Result

- The conversation with the new SMS remains unread until opened.
- The SMS appears only in the sender's conversation.
- The second conversation is marked as read after opening it. The first conversation's history remains unchanged.

---

## Returning to the top of the conversation list using the button and header

### Preconditions

- The main list contains enough conversations for the first row to scroll completely off screen. Record its name and latest message. No new messages arrive.

### Steps

1. Scroll slightly so that the first row is partially visible.
2. Verify that `Scroll to top` appears. Continue scrolling until the first row disappears completely.
3. Tap `Scroll to top` (the upward arrow) and wait for scrolling to finish.
4. Verify that the first conversation is fully visible in its original position, its latest message matches the recorded text, and the button is hidden.
5. Scroll again until the first row is completely off screen.
6. Tap the Messaging title in the top bar and wait for scrolling to finish.
7. Repeat the checks of the first row's position, latest message text and absence of the scroll button.

### Expected Result

- `Scroll to top` is available when the list is scrolled away from its initial position, including when the first row is partially visible.
- Both actions return to the first conversation without opening it or changing its latest message.
- The button disappears when the list is fully back at the top and the first row is in its original position.

---

## Jumping to a new SMS while viewing older messages

### Preconditions

- An individual conversation contains enough SMS with different texts for the latest message to scroll off screen. Record the latest message and an older message. Use the English interface. Prepare an SMS to send from the other participant's device. No other messages arrive.

### Steps

1. Open the conversation and scroll to the recorded older message until the latest message is off screen. Stop scrolling.
2. Send the prepared SMS from the other participant's device while older messages are visible on the device under test. Do not scroll or leave the conversation before receiving it. Observe the screen within the defined waiting period after receipt.
3. Tap `View` next to `New message`. Verify that the prepared SMS is visible in the same conversation.
4. Scroll back to the recorded older message and compare its text. Return to the latest message and verify that the new SMS appears once.

### Expected Result

- Receiving an SMS does not automatically scroll to the latest message while older messages are being viewed. `New message` appears with the `View` action.
- Tapping `View` displays the new SMS in the same conversation. Its exact text appears once and the older message is unchanged.

---

## Truncation of a long conversation name in the list

### Preconditions

- A saved contact has a long name beginning with a known word. Its latest message is short. Another conversation has a short name. Use a screen width at which the long name does not fit on one line.

### Steps

1. Find both rows in the main list.
2. Verify that the long name is truncated with an ellipsis, its preview shows its own latest message and the second conversation's short name is not truncated.
3. Open the conversation with the long name. Confirm the recipient using the header or conversation details.
4. Return to the list and verify that the long-name row is displayed as before.

### Expected Result

- The long name occupies one line and ends with an ellipsis when it does not fit. The short name is not truncated, and the long-name row displays its own preview.
- Tapping the truncated name opens the correct conversation. The full contact name is unchanged.

---

## Preserving the list scroll position when an incoming SMS reorders conversations

### Preconditions

- In the Owner profile, there are enough unpinned individual conversations with different names and histories to scroll far down the main list. No drafts, selected conversations or pinned conversations exist. Prepare senders whose conversations can move to the top when an SMS arrives. Record the first conversation's name and the histories used in the scenario. Use a different SMS text for each variant. No other messages arrive.

### Steps

1. Return the list fully to the top. Receive an SMS in a visible conversation below the first row. Without touching the list, wait for the update and compare the new first row and its position with the original top position.
2. Without scrolling away from the top, receive another SMS in a conversation that was previously below the visible area. Repeat the same checks.
3. Scroll down so that a chosen conversation row is partially visible at the top of the list. Record its name and position (a screenshot may be used). Receive an SMS in another conversation below the visible area that should move to the top. Do not touch the list; once the update finishes, compare the visible row and its position.
4. Return to the top and verify that the latest sender's conversation is first and its preview matches the new SMS. Open the affected conversations and verify that each new SMS appears once in its own history. If an SMS has arrived and the conditions for reordering are met but the row does not move, record the discrepancy.

### Expected Result

- When the list is at the top, the conversation receiving an SMS moves to first place and is fully visible at the normal top position.
- In a scrolled list, the same partially visible row stays in its previous visible position after the update. The list does not jump to the newly reordered conversation.
- Returning to the top shows the correct latest conversation and preview. All received SMS appear once in their respective histories; unrelated conversations are neither opened nor selected.

---

## MMS attachment previews and text priority in the conversation list

### Preconditions

- Use the English interface and an individual conversation containing an older SMS with known text. There is no draft or subject. Prepare different photos, audio, video and a vCard. The other-document variant requires a prepared incoming MMS with a valid local attachment URI and a known preview type.
- A separate control conversation contains messages with recorded text. For each variant, check the preview only after the MMS has fully downloaded and is confirmed as the latest message in the conversation under test.

### Steps

1. Send an MMS from the other test device containing only one attachment of a prepared type, without text or subject. Wait until it has fully downloaded. Return to the main list and verify that the preview corresponds to the new attachment type and the control row is unchanged.
2. Open the correct conversation. Verify that the latest MMS matches the sample, contains no text or subject and includes the correct attachment. Open or play the supported attachment; for the other document, check its known properties where possible. Return to the list.
3. Repeat steps 1-2 for the other prepared attachment types. Use the prepared test setup for the other-document variant.
4. Receive a fully downloaded MMS with a photo and distinctive non-empty text. Return to the main list and compare the preview, then open the conversation and check the exact text and photo. Reopen Messaging and compare the latest preview and both histories.

### Expected Result

- For a fully downloaded attachment-only MMS, the English preview corresponds to the type: `Picture`, `Audio clip`, `Video`, `Contact card`, or `MMS` for the prepared other-document variant. The previous SMS text is not shown. The message and supported attachment are available in the correct conversation.
- An MMS with a photo and non-empty text displays the actual text rather than an attachment-only label. Any displayed thumbnail belongs to the correct message.
- The control history is unchanged, no unintended message is sent, and the latest preview is preserved after reopening.

---

## Extra Coverage

### Interrupting the scroll-to-top animation

#### Preconditions

- The main list contains enough conversations for the scroll animation to be visible when returning to the top. No new messages arrive. Record the names, latest previews and read states of the first and another conversation.

#### Steps

1. Scroll far down the list and tap `Scroll to top`.
2. While the list is moving, scroll in the opposite direction, toward the lower rows.
3. Record the position after scrolling stops. If the list has already reached the top, scroll down again.
4. Tap `Scroll to top` and verify that the first row returns to its original top position.
5. Open `Settings` from the main menu.
6. Verify that the settings screen opens and go back.
7. Verify that the conversation list opens and the previews and read states of both conversations are unchanged.

#### Expected Result

- A manual gesture can interrupt automatic scrolling, and the list responds to subsequent gestures.
- The next scroll-to-top action succeeds, and settings can be opened and closed.
- Scrolling does not open conversations or change their state.

---

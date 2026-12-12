# Message Selection

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Available actions for one or more selected messages

### Preconditions

- A conversation contains at least two received SMS messages with different nonempty text and one fully downloaded incoming MMS with nonempty text and a photo.

### Steps

1. Long-press beside the first SMS to select it.
2. Verify that the selection count is 1.
3. Open the overflow menu. Check the actions on the toolbar and in the menu against the expected actions for one SMS.
4. Close the menu if it is open.
5. With selection mode active, tap the second SMS. Verify that the count is 2 and deletion is the only available message action.
6. Close the overflow menu if it is open. Tap the second SMS to deselect it, then tap the MMS. Verify that the first SMS and the MMS are selected, the count is 2, and deletion is the only action available.
7. Tap the first SMS to leave only the MMS selected.
8. Verify that the selection count is 1.
9. Open the overflow menu and verify that saving the attachment is also available.
10. Close the menu and tap the selected MMS. Verify that the selection toolbar closes and the regular conversation toolbar returns.

### Expected Result

- For one SMS, `Copy text`, `Delete`, `Share`, `Forward`, and `View details` are available. Downloading, resending, and saving an attachment are not available.
- Deletion is the only available message action when multiple messages are selected.
- `Save attachment` is also available when one fully downloaded MMS is selected.
- The selection toolbar closes when no messages are selected.

---

## Clearing message selection when opening another conversation

### Preconditions

- Use a phone with a single-pane layout and two separate conversations containing messages with different text. No messages are selected. Record both conversation histories.

### Steps

1. Open the first conversation. Long-press beside an SMS and verify that this SMS is selected.
2. Use Android Back.
3. Verify that the selection clears and the first conversation stays open.
4. Use Back again to return to the list. Open the second conversation.
5. Verify that no messages are selected in the second conversation. Long-press beside a message to select only that message, tap `Delete`, and cancel. Verify that the same message stays selected and the history is unchanged.
6. Clear the selection, return to the conversation list, and reopen the first conversation.
7. Verify that the messages are still present and the selection toolbar is not visible.

### Expected Result

- The first Back action clears the selection without closing the conversation. Selection does not carry over from the first conversation to the second.
- The deletion dialog applies only to the selected message in the current conversation.
- Canceling does not delete any messages.

---

## MMS actions before and after downloading

### Preconditions

- Use the device Owner profile with an active SIM that can receive MMS.
- Record the original `Auto-retrieve` setting. Turn off `Auto-retrieve` in `Settings > Advanced`. If multiple SIMs are active, select the relevant SIM in `Settings`.
- The conversation has one fully downloaded photo-only MMS and another incoming MMS awaiting manual download. The second MMS's text and photo are known on the sender's device.

### Steps

1. Long-press beside the MMS that is awaiting download.
2. Verify that the download, delete, and message details actions are available, but actions on the message contents are unavailable.
3. Close the menu if it is open.
4. Exit selection mode. Long-press beside the fully downloaded photo-only MMS and verify that it can be forwarded and its attachment saved, but that text copying is unavailable.
5. Exit selection mode. Briefly tap a blank area beside the undownloaded MMS without touching another message. Verify that neither download nor selection starts. Then tap `Tap to download` on the undownloaded MMS itself.
6. Wait for the text and photo to finish downloading, then long-press beside the MMS.
7. Verify that the actions on the message contents listed in Expected Result are available, including in the overflow menu, and the separate download action is absent.
8. Tap `Copy text`, paste into an empty editor field, and compare the exact text. Return to the conversation and verify that the downloaded message appears only once. Restore the initial `Auto-retrieve` setting even if the test encounters an error.

### Expected Result

- Before download, `Download`, `Delete`, and `View details` are available, but actions on the message contents are not. Briefly tapping beside the message does not start a download or select the message. The explicit download action starts the download.
- For a downloaded photo-only MMS, forwarding and saving the attachment are available, but `Copy text` is unavailable.
- After downloading an MMS with text, `Copy text`, `Forward`, `Share`, and `Save attachment` are available, and `Download` is no longer needed.
- The copied text matches the received text and the history contains no duplicates.

---

## Selecting a message by long-pressing beside its text

### Preconditions

- The conversation contains an SMS with several words and no links. No text or messages are selected. TalkBack touch exploration is off. A blank area beside the SMS is available for a long press.

### Steps

1. Long-press a word in the SMS to select text.
2. Long-press a blank area beside the same SMS, outside the selectable text, to select the whole message.
3. Verify that the text selection is gone and the toolbar shows a selection count of 1.
4. Use the close button on the selection toolbar. Verify that the toolbar closes and neither the message nor its text is selected.

### Expected Result

- Selecting the whole SMS clears the text selection.
- The selection toolbar shows one selected message.
- Exiting selection mode leaves neither the message nor its text selected.

---

## Selecting messages by tapping a link or audio play button

### Preconditions

- One conversation shows a plain SMS, an SMS with a safe test link, and a fully downloaded MMS with recognizable playable audio. Audio is not playing. TalkBack touch exploration is off.

### Steps

1. Long-press a blank area beside the plain SMS. Verify that only that SMS is selected.
2. Tap the visible URL in the second message. Verify that both SMS messages are selected and neither a link confirmation dialog nor another app opens.
3. Tap the play button in the third message.
4. Verify that the MMS is selected but playback has not started and the playback position has not changed.
5. Tap the same button again. Verify that only the MMS is deselected and the two SMS messages remain selected. Exit selection mode from the toolbar.
6. Tap the play button again. Verify that the recording plays, then pause it.

### Expected Result

- In selection mode, tapping a URL selects its SMS without opening a confirmation dialog or another app.
- The first tap on play selects the MMS and the second tap deselects it. Audio does not start, playback progress does not change, and the other messages remain selected.
- Outside selection mode, the button starts and pauses playback without selecting the message.

---

## Receiving an SMS while messages are selected

### Preconditions

- The active SIM in the device Owner profile can receive SMS. The conversation contains several recent SMS messages with different text, at least two of which can be selected. Another device can send a new SMS to that conversation.

### Steps

1. Long-press beside one existing SMS and tap another. Note the two selected messages and confirm the count is 2.
2. Without leaving selection mode, send an SMS from the second device and wait for it to appear in the open conversation.
3. Verify that the checkmarks are still on the same two SMS messages, identifying them by text rather than row position. Verify that the count is 2 and the new message is not selected.
4. Tap the checkmark on one of the two original messages. Verify that only that checkmark clears, the count drops to 1, and the available actions apply to the remaining message. Tap the same SMS again and verify that the same two messages are selected and the count is back to 2.
5. Exit selection mode. Verify that the checkmarks disappear and the new SMS remains in the conversation.

### Expected Result

- The new SMS is not selected automatically.
- After the history updates, checkmarks remain on the original two SMS messages and the count remains 2. A change in row position does not move the selection to different messages.
- Tapping a checkmark changes only its message's selection. The count and actions update and the new SMS stays unselected. Exiting selection mode hides the checkmarks and preserves all messages.

---

## Selecting received, sent, and failed SMS messages together with an MMS

### Preconditions

- A separate test conversation contains a received SMS and a successfully sent SMS with different text, an outgoing SMS with nonempty text and a final send failure (`Not sent. Tap to try again.`), and a fully downloaded MMS with text and a photo. Use the English app interface. Prepare the failed SMS without automatic retry. No new messages arrive and no message statuses change during selection.

### Steps

1. Long-press beside the received SMS. Verify that only that SMS is selected and the count is 1. Record the available actions.
2. Select the sent SMS, the failed SMS, and the MMS one at a time.
3. After each tap, verify that the count increases to 2, 3, and 4 respectively, only the intended messages are selected, and deletion is the only available message action, including in the overflow menu.
4. Deselect every message except the SMS with the final send failure.
5. Verify that the count is 1 and the actions listed for a failed SMS are available. Do not restart sending.
6. Exit selection mode and compare the history and status of all four messages with their initial state.

### Expected Result

- The count matches the selection after each action. Only `Delete` is available while multiple messages are selected.
- A selected SMS with nonempty text and a final send failure offers `Copy text`, `Delete`, `View details`, and `Send`. `Share`, `Forward`, `Download`, and `Save attachment` are unavailable.
- Exiting selection mode restores the regular toolbar and does not change the messages.

---

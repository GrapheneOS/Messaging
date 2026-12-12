# Archive Unarchive

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Pinning state after manually unarchiving a conversation

### Preconditions

- The main list contains one pinned and one unpinned conversation with different messages. Record both histories.
- No new messages arrive during the test.

### Steps

1. Long-press the pinned conversation and tap `Archive`.
2. Wait for `Undo` to disappear.
3. Open `Archived` from the main list menu. Long-press the archived conversation and tap `Unarchive`.
4. Close Messaging by swiping its card away in Recents. Relaunch Messaging.
5. Verify that both conversations are in the main list and neither is pinned.
6. Open the unarchived conversation and compare its history with the original.

### Expected Result

- The unarchived conversation appears in the main list and is unpinned. Its message history is preserved.
- The second conversation remains unpinned.

---

## Undoing the archiving of multiple conversations

### Preconditions

- The main list contains a pinned and an unpinned conversation with different messages, plus a separate conversation that must not be selected. No new messages arrive. Record the histories and original archive and pin states.

### Steps

1. Long-press one prepared conversation, then tap the second to select it. Do not select the other conversation.
2. Tap `Archive`.
3. Verify that only the two selected conversations disappear from the main list and selection mode closes. Tap `Undo` while available. If it is missed, restore the initial state and repeat once.
4. Open `Archived` and verify that both conversations for which Undo was tapped are absent.
5. Return to the main list. After refresh, verify that each restored conversation appears exactly once.
6. Compare the pin states of the selected and control conversations with their original states.
7. Close Messaging by swiping its card away in Recents.
8. Relaunch Messaging.
9. Verify that each restored conversation appears once in the main list and is absent from the archive. Compare each conversation's pin state and history with its state before archiving.

### Expected Result

- Selected conversations disappear from the main list; the others remain unchanged.
- After Undo and relaunch, each restored conversation appears exactly once in the main list and is absent from the archive.
- Only conversations pinned before archiving regain their pinned state. Unpinned conversations remain unpinned. Histories are preserved.
- Archiving selected rows closes selection mode.

---

## Receiving an SMS in an archived conversation

### Preconditions

- The archive contains at least two unblocked conversations with different messages. The first is an individual conversation with the sender. SMS reception is available in the Owner profile. Record both histories and prepare short text. No other messages arrive during the test.

### Steps

1. Open the Messaging main list. Send an SMS to the device under test from the number in the first archived conversation.
2. Wait for delivery and list refresh within the established observation period. Verify that the sender's conversation appears in the main list, open it, and compare the new SMS and original history. If it does not appear, check separately whether the SMS was received: delivery failure is not an unarchive failure.
3. Return to the main list and open `Archived` from its menu. Verify that the first conversation is no longer archived and the second remains with its original history.

### Expected Result

- The first conversation returns to the main list; old and new messages are in one history.
- The second conversation remains archived.

---

## Undoing the unarchiving of multiple conversations

### Preconditions

- The archive contains at least three conversations with different message texts. The main list contains another separate conversation. Record the archived and control conversation histories. No new messages arrive during the test.

### Steps

1. Open `Archived`. Long-press one conversation, tap another, and leave at least one unselected.
2. Tap `Unarchive`. Immediately verify that the selected rows disappear and `Undo` is available. If the opportunity to undo is missed, restore the initial state and repeat.
3. Tap `Undo` while available.
4. After refresh, verify that both unarchived conversations are back in the archive.
5. Return to the main list and verify that both conversations are absent.
6. Close Messaging by swiping its card away in Recents.
7. Relaunch Messaging and verify that neither restored conversation appears in the main list. Open `Archived` and verify that each appears exactly once with its original history.

### Expected Result

- After `Unarchive`, selected rows disappear from the archive and `Undo` is available.
- After Undo and relaunch, each selected conversation appears exactly once in the archive and is absent from the main list; the others remain in place.
- Histories are preserved.

---

## Archiving with short and long swipes

### Preconditions

- The main list contains unpinned conversations with message texts that can be compared. Record their histories. No new messages arrive; selection mode is off and the Undo bar is not displayed.
- The interface language is English.
- For an additional variant, use a setup that can confirm a short, fast horizontal swipe meeting the velocity threshold but shorter than a long swipe. Approximate manual gestures provide observations only, not confirmation of the velocity check.

### Steps

1. Slowly swipe a short distance on one conversation toward the `Archive` action and release.
2. Wait for the animation to finish.
3. Verify that the row returns to its original position, the conversation remains in the main list, and no archive Undo bar appears.
4. Slowly perform a long swipe on the same conversation toward `Archive` and release.
5. Open `Archived`, long-press the moved conversation, and tap `Unarchive`.
6. Return to the main list.
7. After the conversation is restored and Undo disappears, perform the confirmed fast, short swipe toward Archive.
8. Check the main list and archive, unarchive the moved conversation, and compare the histories.

### Expected Result

- After a short slow swipe, the row returns to its original position, the conversation remains in the main list, and no archive Undo bar appears.
- A long swipe moves the conversation to the archive.
- After `Unarchive`, the conversation returns to the main list with its previous history.
- Other conversations remain in the main list.
- A confirmed fast horizontal swipe archives the conversation when the minimum gesture distance is met, even if shorter than the long swipe. Its history is preserved after unarchiving. The slow short swipe is checked separately.

---

## Sending an SMS from an archived conversation

### Preconditions

- In the Owner profile, at least two unblocked archived conversations contain known messages. SMS sending works and the recipient's device is available. The first is an individual conversation with an empty composer. Prepare short text that is sent as SMS on the selected SIM. No other messages arrive.

### Steps

1. Open the first conversation from `Archived`.
2. Send an SMS without attachments or a subject. Verify receipt on the recipient's device.
3. Return from the conversation to the list. If the archive is open, return to the main list.
4. Open the recipient's conversation.
5. Verify that the original messages remain and exactly one sent SMS has appeared.
6. Return to the main list, open `Archived`, and verify that the second conversation remains archived.

### Expected Result

- The first conversation returns to the main list. Its previous messages are preserved and one sent SMS is displayed.
- The second conversation remains archived.

---

## Receiving an MMS in an archived conversation

### Preconditions

- Use the Owner profile with an active SIM that supports MMS downloading. MMS settings are available through `Settings > Advanced` (with multiple active SIMs, select the required SIM in `Settings`).
- The archive contains at least two unblocked conversations with different histories. `Auto-retrieve` is enabled for the receiving SIM. Record both histories. No other messages arrive during the test.

### Steps

1. Leave Messaging on the main list.
2. From the first archived conversation's participant device, send an MMS with a photo and text to the device under test.
3. Wait for MMS download to finish.
4. Verify that the sender's conversation appears in the main list, open it, and compare the original history and new text with the test data.
5. Open the photo and compare it with the sent image.
6. Return to the main list and open `Archived`.
7. Verify that the first conversation is absent and the second remains with its original history.

### Expected Result

- The conversation returns to the main list automatically.
- Original messages remain in the same conversation. Exactly one new MMS with the expected text appears and opens the correct photo. No duplicate conversation is created.
- The second conversation remains archived.

---

## Swiping a conversation while selection mode is active

### Preconditions

- The main list contains at least two conversations with known histories. The archive contains a separate control conversation. Record all three histories. No new messages arrive.

### Steps

1. Long-press the first conversation to select it.
2. Perform a long swipe toward `Archive` on the other, unselected conversation.
3. Tap `Close selection` to exit selection mode.
4. Verify that both rows remain in the main list. In `Archived`, verify that the control conversation remains and the swiped conversation is absent. Return to the main list, open the swiped conversation, and compare its history.

### Expected Result

- In selection mode, the long swipe does not archive the second conversation.
- Both conversations remain in the main list. The swiped conversation's history is preserved.

---

## Undoing two consecutive archive operations

### Preconditions

- The main list contains at least three unpinned conversations with different messages. Record the archive contents and all three histories. Use one as a control. No new messages arrive.

### Steps

1. Long-press the first conversation and tap `Archive`.
2. While the first `Undo` button remains visible, long-press the second conversation and tap `Archive`. If the first button has disappeared, restore the initial state and repeat once.
3. Tap the current `Undo` button exactly once.
4. Verify that both rows return to the main list.
5. Open `Archived` and verify that neither conversation is there.
6. Return to the main list, open each restored conversation, and compare its history.
7. Open the other conversation and verify that its history is unchanged.

### Expected Result

- One tap of `Undo` restores both conversations to the main list.
- Neither restored conversation remains in the archive. Both histories and the unselected control conversation are preserved.

---

## Undoing only the second archive operation after the first Undo expires

### Preconditions

- The main list contains at least three conversations with different message texts. Record the histories of the first and second conversations. No new messages arrive.

### Steps

1. Long-press the first conversation and tap `Archive`.
2. Wait for the first `Undo` button to disappear without tapping it.
3. Long-press the second conversation, tap `Archive`, then tap the new `Undo` button while visible.
4. Verify that only the second of the two archived conversations is in the main list.
5. Open `Archived` and verify that the first conversation remains archived and the second is absent. Return to the main list, open the second conversation, and compare its history with the original.

### Expected Result

- The first conversation remains archived.
- The second returns to the main list with its history preserved. Other conversations remain unchanged.

---

## Archiving from the conversation list and conversation settings

### Preconditions

- The main list contains two unblocked conversations with known messages. The archive contains a separate control conversation. Record all three histories. No new messages arrive.

### Steps

1. Long-press the first conversation in the main list and tap `Archive`.
2. Open the second conversation, tap its title in the top bar, and tap `Archive` in settings.
3. Return to the main list if it does not open automatically, open `Archived`, and verify that both conversations appear in the archive.
4. Long-press the first archived conversation and tap `Unarchive`.
5. Tap the second to open it, tap its title in the top bar, and tap `Unarchive` in settings.
6. Verify that the other conversation remains archived.
7. Return to the main list, open both restored conversations, and compare their histories with the originals.

### Expected Result

- Both archived conversations appear in the archive without duplicates.
- After unarchiving, both conversations appear in the main list with their original messages preserved. The control conversation remains archived.

---

## Undoing archiving of a pinned conversation with a draft

### Preconditions

- The Owner profile contains a pinned conversation with an SMS and an unsent text draft. Record the SMS, draft text, and pin state.
- A separate unpinned individual conversation with the sender supports SMS. Prepare a short incoming SMS with unique text. No other messages arrive.

### Steps

1. Perform a long swipe toward `Archive` on the pinned conversation.
2. Tap `Undo` while available. If missed, restore the initial state and repeat once.
3. After list refresh, verify that the restored conversation appears exactly once.
4. Close and reopen Messaging. Before opening the conversation, verify that it is pinned again.
5. Open the restored conversation, compare the SMS and draft, and return to the list without making changes.
6. Receive the prepared SMS in the unpinned conversation.
7. Verify that its preview shows the new SMS text but the conversation does not move above the pinned one.

### Expected Result

- The restored conversation appears exactly once in the list. After relaunch, its pinned state, SMS, and draft are preserved.
- The unpinned conversation displays the new SMS but does not move above the pinned conversation.

---

## Sending an MMS from an archived conversation

### Preconditions

- The Owner profile contains at least two unblocked archived conversations with known messages. The first is individual, contains a received SMS, and has an empty composer. Record both histories. MMS sending on the active SIM and downloading on the recipient's device work. Prepare a suitably sized photo. No other messages arrive.

### Steps

1. Open the first conversation from `Archived` and verify that the original SMS is present.
2. Attach the photo and enter text, then send the MMS.
3. Verify that the recipient receives one MMS with the sent text and photo.
4. Return from the conversation to the list. If the archive is open, return to the main list.
5. Open the recipient's conversation and check the original SMS and sent MMS. Return to the main list, open `Archived`, and verify that the second conversation remains archived and the first is absent.

### Expected Result

- The first conversation returns to the main list. Its original SMS is preserved and one sent MMS with text and a photo is displayed.
- The second conversation remains archived.

---

## Unarchiving a conversation with a swipe in either direction

### Preconditions

- The archive contains at least three conversations under test with messages. Record their histories. No new messages arrive.

### Steps

1. Open `Archived`. Perform a short, slow swipe on the first conversation and release. Verify that it remains archived.
2. Perform a long swipe on the first conversation toward either side of the screen, starting inside the row rather than at the screen edge. Release. Record the direction and check whether the row disappears within the established observation period.
3. Perform a long swipe on the second conversation in the opposite direction and release.
4. Wait for the row to disappear within the established observation period.
5. Return to the main list, open both restored conversations, and verify that their histories are unchanged.
6. Reopen `Archived` and verify that only the third of the three conversations remains there.

### Expected Result

- After a short swipe, the first conversation remains archived.
- A long swipe in either direction restores the corresponding conversation to the main list.
- Both restored histories are preserved; the third conversation remains archived.

---

## Undoing two consecutive unarchive operations with one action

### Preconditions

- The archive contains at least three conversations with different messages. Record their histories. No new messages arrive.

### Steps

1. Open `Archived`. Long-press the first conversation and tap `Unarchive`.
2. While the first operation's `Undo` button is available, long-press the second conversation in the archive and tap `Unarchive`.
3. Verify that both conversations disappear from the archive and the message next to `Undo` refers to two conversations.
4. Tap it once while available.
5. If the first operation's button disappeared before the second unarchive, restore the initial state and repeat.
6. In the archive, open both restored conversations in turn and compare each history with the original, returning to the archive after each check.
7. Return to the main list and verify that both conversations are absent.

### Expected Result

- Both rows disappear from the archive and the `Undo` message refers to two conversations.
- Tapping `Undo` once restores both conversations to the archive. The third remains archived throughout the test.
- The restored conversations are absent from the main list, with their histories preserved.

---

## Extra Coverage

### Undoing blocking while archive Undo is available

#### Preconditions

- Use a separate test profile. The main list contains unpinned, unblocked individual conversations A and B with different messages and a separate conversation C. No new messages arrive. Record the archive contents, blocked numbers, and all three histories. Do not use emergency numbers.

#### Steps

1. Archive A in the main list and verify that the Undo button is visible.
2. While archive Undo is available, long-press B, choose blocking, and confirm.
3. Verify that the blocking message replaces the archive message. If the first button disappeared before blocking finished, restore the initial state and repeat once.
4. Tap the current `Undo` button once while available. Wait for the list to refresh.
5. Open B from the main list and compare its history. Verify that B's number is not blocked. Return to the main list, open `Archived`, verify that A remains archived, and compare its history. Return to the main list and verify that C's history is unchanged.

#### Expected Result

- Blocking Undo replaces the previous archive Undo rather than combining the two operations.
- One tap of `Undo` reverses only B's blocking. B returns to the main list with its original history, and its number is no longer blocked.
- A remains archived with its history preserved. C and other blocked numbers remain unchanged.

---

# Recipient Selection

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Selecting and deselecting a recipient during group creation

### Preconditions

- Contacts contains two recipients with different working numbers.

### Steps

1. Open the new conversation screen. Long-press the first contact's number to start group creation and verify that the number is selected.
2. Find the first contact again, tap the same number, and verify that the recipient chip disappears.
3. Select the first contact's number again, returning to multi-recipient selection with a long press if needed, then select the second contact's number.
4. Before confirming the group, verify that both numbers are selected and each appears exactly once.

### Expected Result

- Long-pressing starts group creation with the first recipient selected.
- Tapping an already selected number removes it.
- After selecting both numbers, each appears once in the recipient list.

---

## Sending SMS to different numbers of the same contact

### Preconditions

- Contacts contains a contact with two different valid numbers. Both devices are available. The sender's device can send SMS.

### Steps

1. On the new conversation screen, find the contact and select its first number.
2. Send an SMS with text.
3. Return to the conversation list, reopen the new conversation screen, select the same contact's second number, confirm it is selected, and send an SMS with different text.
4. On each device, verify that only the intended SMS is received.
5. On the sender's device, open both conversations separately by number and verify that each message is in the corresponding history.

### Expected Result

- Each device receives only its intended SMS.
- Histories for the two numbers are displayed separately.

---

## Selecting one of two contacts with identical names

### Preconditions

- Contacts contains two contacts with identical names and different valid numbers. Both devices are available. A conversation already exists with the first number; record its history.

### Steps

1. Find both contacts by name.
2. Compare the displayed numbers and select the second.
3. Send an SMS with text and verify on both devices that only the second number receives it.
4. Return to the conversation list, open the existing conversation with the first number, and check the recipient number and history.

### Expected Result

- The SMS arrives only on the device with the second number.
- The message is absent from the first number's conversation history.

---

## Canceling contact creation for an unsaved number

### Preconditions

- An individual conversation contains an SMS from a known unsaved number.

### Steps

1. Open conversation settings, tap `Add contact`, verify the number in `Add to Contacts?`, and confirm `Add Contact`.
2. Enter a contact name and cancel saving.
3. In Contacts, verify that the number is not saved. Return to Messaging and check the original conversation header.
4. Receive another SMS from the same number.

### Expected Result

- No new contact is created.
- The conversation continues to display the phone number.
- Both SMS messages are in one history.

---

## Selecting a second number of an already selected contact

### Preconditions

- Contacts contains a contact with two different valid numbers. Record both numbers; no other contacts have the first number.

### Steps

1. Open the new conversation screen and enter the full first number. After the search, verify that both recorded numbers are available for the saved contact. Long-press the first number to start group creation.
2. Verify that the first number is selected.
3. Search for the contact by name again.
4. Select the second number and verify that both recipient chips are displayed.
5. Tap `Next`, open group settings, and check both participant numbers. Do not send a message.

### Expected Result

- The first number remains selected unless tapped again.
- The second number remains available.
- Both distinct numbers appear once in the final recipients and created group. No message is sent.
- Searching only for the first number makes both saved numbers of the contact available.

---

## Adding an unknown number to an existing contact

### Preconditions

- A saved contact has one number with an existing individual conversation. An SMS with text has been received from another, unsaved number. No other contacts have either number. Record the conversation list and both histories.

### Steps

1. Open settings for the conversation with the unsaved number, tap `Add contact`, verify the number, and confirm `Add Contact`.
2. In Contacts, add the number to the existing contact.
3. Return to Messaging, open the new conversation screen, and search for the contact by name.
4. Verify that both numbers appear. Open the conversation with the added number and compare its history with the recorded SMS. Return to the list and verify that no additional conversation has appeared. Open the original number's conversation and compare its history.

### Expected Result

- The contact has two distinct numbers.
- Selecting the added number opens its SMS history.
- Selecting the original number does not open the added number's history.
- Changing the contact alone does not create an additional conversation.

---

## Selecting a forwarding recipient from contacts with identical names

### Preconditions

- Contacts contains two contacts with identical names and different valid numbers. Both devices are available. Only one has an unarchived conversation in `Recent conversations`. A third conversation contains an SMS with text to forward. SMS sending and receiving are available; the recipient without a conversation has no draft.

### Steps

1. Long-press the SMS in the third conversation and choose `Forward` from the selected-message menu.
2. Find both contacts with identical names.
3. Expand `Recent conversations` if necessary.
4. Compare the existing recipient's number in that list with the names and numbers in contact search results.
5. Select only the new number and verify that it is the recipient. If a conversation with a draft opens, send it once. If a pre-send preview opens, confirm sending once. Record which screen opens. If neither opens, record the result and do not repeat sending.
6. Verify that the message is received exactly once and only on the selected recipient's device.
7. Open the original conversation and verify that its original message is unchanged.

### Expected Result

- Only the selected number receives the message, once.
- The new conversation belongs to that number.
- The original message is unchanged.

---

## Searching for a contact without a phone number or email address

### Preconditions

- Contacts contains a uniquely named contact without a phone number or email and another contact with a valid number. SMS sending is available and the recipient's device can be checked.

### Steps

1. Open the new conversation screen and enter the name of the contact without a phone number or email.
2. Wait for results and verify that the contact cannot be selected as a recipient.
3. Clear the search and select the contact with a number.
4. Send an SMS and verify receipt.

### Expected Result

- The contact without a phone number or email cannot be selected as a recipient.
- The contact with a number can be selected and receives the SMS.

---

## Sending two contacts as separate vCards

### Preconditions

- Prepare two contacts with different names, phone numbers, and email addresses. The system contact picker supports selecting multiple contacts. The recipient's conversation has an empty composer. Both devices support sending and downloading MMS; the combined size of both cards fits within the MMS limit.

### Steps

1. Open the MMS recipient's conversation.
2. Tap the attachment button (plus icon, `Add an attachment`), choose `Choose a contact`, and select both test contacts in the system picker.
3. Observe attachment preparation within the established observation period.
4. Verify that both distinct contact cards are added to the draft and send the MMS once. If preparing the valid cards fails, record the failure and do not proceed with dependent sending checks.
5. On the recipient's device, open both cards and compare their names, numbers, and email addresses with the original contacts.

### Expected Result

- The draft and received MMS contain two separate vCards.
- Each card displays its corresponding contact's data.
- The contacts are not merged and the message is not sent to other recipients.

---

## Selecting the correct number with the keyboard action

### Preconditions

- A saved contact with a unique name has two different test numbers. Searching each full number finds only this contact, with no additional result pages. Use a keyboard with a Go action or equivalent.
- To test an incomplete search, use a setup that can delay a new query while the previous full-number result is visible, or show one result while further pages remain available.

### Steps

1. Open recipient selection and search for the contact by name. Wait for the search and verify that the one contact shows both numbers.
2. Tap Go on the keyboard without selecting a number. Verify that the recipient list remains open and no conversation opens.
3. Tap the search field again if needed. Enter the full second number, wait for the result, and tap Go.
4. Verify that the conversation opens with the second number. Do not send an SMS.
5. For the incomplete-search variant, reopen recipient selection. Reproduce one prepared intermediate state and tap Go.
6. Verify that no conversation opens. Remove the delay if used, and wait for the search to finish.

### Expected Result

- Searching by a name with two possible numbers does not select either automatically.
- While results belong to an earlier query, are loading, or have further pages, Go does not open a conversation based on the single visible row. Dismissing only the keyboard does not select a recipient.
- Searching the full second number opens the correct conversation. Selection alone does not send an SMS.

---

## Keyboard action with multiple matching contacts

### Preconditions

- Contacts contains two contacts with identical names and different normalized numbers. No other contacts have that name. Use a keyboard with the `Go` action.

### Steps

1. Open the new conversation screen, enter the shared name, and wait for both results.
2. Tap `Go` and verify that no conversation opens.
3. Tap a specific number in the results. Verify that the conversation opens with the selected number.

### Expected Result

- The keyboard action does not select a contact when multiple results exist.
- Tapping a specific number opens its conversation.

---

## Confirming group recipients with an empty search field

### Preconditions

- Prepare three distinct saved test numbers and a keyboard with the `Go` action. Prepare an alphabetic query with no contact matches that is not a valid recipient address.

### Steps

1. Open the new conversation screen. Long-press the first number to start group creation, then select the second number.
2. Enter the prepared query and wait for the search to finish with no results.
3. Tap `Go`.
4. Verify that no group opens and both recipients remain selected. Tap the search field again if necessary and clear the query without removing recipients.
5. Tap `Go` with an empty query and an enabled group confirmation button. Verify that the group opens with only the two selected numbers.
6. Return to the conversation list and start creating a new group without selected recipients. Leave the search empty. If the keyboard action is available while confirmation is disabled, tap it and verify that no group opens.

### Expected Result

- A nonempty query without a single available result does not confirm a group even when confirmation is enabled.
- With an empty query and enabled confirmation, the group opens with the previous recipients. With confirmation disabled, no group opens.
- No additional recipients are added and no messages are sent.

---

## Searching for a saved contact with only an email address

### Preconditions

- Contacts contains a uniquely named contact with a valid email address but no phone number.

### Steps

1. Open the new conversation screen and search for the contact by name.
2. Verify that the contact's saved email is offered in the search results.

### Expected Result

- The saved contact's email address is offered as a recipient address.

---

## Removing a recipient by tapping its chip

### Preconditions

- The multi-recipient selection screen is open with several distinct numbers selected. Tap the empty search field so no recipient chip is highlighted.

### Steps

1. Tap one selected recipient's chip.
2. Verify that the chip is highlighted and the recipient count is unchanged.
3. Tap the same chip again.
4. Verify that only the chip tapped twice disappears and the other recipients remain selected.
5. In a separate variant, restore the original recipients and clear the search. Tap a recipient chip once, then tap the empty search field. Verify that highlighting is cleared but the recipient remains. Tap the same chip once again and verify that it is highlighted rather than removed.
6. While the chip is highlighted, enter a character in the search field without selecting a result. Verify that highlighting is cleared and all original recipients remain. Clear the query and tap the same chip once; it should be highlighted rather than removed.

### Expected Result

- The first tap highlights the chip without removing the recipient.
- The second tap removes only that recipient.
- Tapping the search field or editing the query clears chip highlighting without removing the recipient. The next tap highlights the chip again; another tap is required to remove it.

---

## Removing selected recipients using the on-screen keyboard

### Preconditions

- The group creation screen is open with several distinct numbers selected. Use an on-screen keyboard with Backspace and disconnect the physical keyboard.

### Steps

1. Tap the empty search field.
2. Verify that no recipient chip is highlighted and the cursor is at the start of the field.
3. Record the order of selected recipients.
4. Press Backspace once.
5. Verify that only the last selected recipient is removed and the others remain selected.

### Expected Result

- The last selected recipient is removed. The others remain selected.

---

## Clearing recipient chip highlighting when editing a search query

### Preconditions

- The group creation screen is open with two distinct numbers selected and an empty search field. No recipient chip is highlighted.

### Steps

1. Tap the first recipient's chip once. Verify that it is highlighted and both recipients remain selected.
2. Tap the search field and enter another contact name. Verify that both chips remain and the first is no longer highlighted.
3. Tap the first chip once.
4. Verify that it is highlighted and both recipients remain selected.
5. Tap the same chip again and verify that only the first recipient is removed.
6. Verify that the second recipient remains selected, the group creation screen is open, the group is not confirmed, and no message is sent.

### Expected Result

- Tapping the search field or changing the query clears chip highlighting without removing the recipient.
- After highlighting is cleared, the first tap highlights the chip and the second removes the recipient. The second recipient remains selected.

---

## Canceling contact creation in the confirmation dialog

### Preconditions

- An individual conversation contains an SMS from a known number. Verify in Contacts that the number is unsaved. Messaging has Contacts permission, a compatible contact editor is installed, and another SMS can be sent from the sender's device.

### Steps

1. Open conversation settings, tap `Add contact`, and verify that the confirmation dialog displays the original unsaved number.
2. Cancel without tapping `Add Contact`. Verify that the contact editor does not open.
3. Verify in Contacts that the number is not saved. Return to Messaging and receive a second SMS with different text from the same sender. Wait for delivery and list refresh within the established observation period, then compare the history and latest-message preview.

### Expected Result

- After cancellation, the number remains unsaved and the contact editor does not open.
- Messaging still displays the number. Both SMS messages appear in the original conversation, with no duplicate conversation.

---

## Contact list section headers and selected recipients after clearing search

### Preconditions

- Use a test profile and English system language for the specified headings. Save three contacts with different numbers, for example Alice QA, Boris QA, and 123 Taxi QA. Searching Taxi must find only the third contact. The search field is empty. Do not send messages.

### Steps

1. Open the new conversation screen. Long-press Alice QA's number to enter multi-recipient selection. Verify that the Alice QA chip is displayed. Scroll if necessary and verify that Alice QA is in section A, Boris QA in B, and 123 Taxi QA in the final # section.
2. Enter Taxi and wait for results.
3. Verify that the matching contact is displayed without a section header. Without tapping the result, verify that the selected contact chip remains.
4. Clear only the search text.
5. Wait for the full list. Verify that section headers return, the Alice QA chip remains, and its row is marked selected. Exit without confirming recipients or sending.
6. Repeat the transition separately using a setup that can confirm the previous list is still visible while the new query is being processed. Check headers when switching to search results and back before the displayed list changes.

### Expected Result

- The full list has A and B sections, and the numeric name is in the final # section. Taxi search results display the contact without section headers.
- Clearing the search restores sections. Alice QA remains selected, no other recipients are added, and no message is sent.
- While the previous list remains visible, its headers do not change prematurely: full-list headers remain until search results appear, and previous search results remain without headers until the full list loads.

---

## Extra Coverage

### Selecting contacts with the same number during group creation

#### Preconditions

- Contacts contains two contacts with the same working number and a third with a different working number. The test device supports sending SMS and is configured to send a separate SMS to each recipient. Both recipient devices are available. Verify that the two contacts with the same number appear in separate rows; if Contacts merges them, use test data that preserves both entries.

#### Steps

1. On the new conversation screen, long-press the first contact's number.
2. Find the second contact with the same number and tap it. Verify that the number is no longer selected.
3. Select that number again, then select the third contact.
4. Tap `Next`, send an SMS, and verify receipt on both devices.

#### Expected Result

- Tapping the same selected number deselects it instead of adding a duplicate.
- The final selection contains two distinct numbers.
- Each number receives one SMS.

---

### Removing a selected recipient with Backspace

#### Preconditions

- A physical keyboard is connected. Contacts contains two contacts with distinct numbers. Do not send messages.

#### Steps

1. Open the new conversation screen. Long-press the first contact to enter group recipient selection, then select the second contact.
2. Tap the search field, enter one character, and place the cursor after it.
3. Press Backspace once. Verify that the search field is empty and both recipient chips remain.
4. Verify that the search field is empty and the cursor is at the start. Press Backspace again and verify that only the first recipient's chip remains.

#### Expected Result

- The first press removes the input character and both recipients remain selected.
- The second press removes the last selected recipient.
- The first contact remains selected.

---

### Selecting one recipient in different number formats when sending separate SMS messages

#### Preconditions

- Use the Owner profile and one active SIM. The network and SIM countries match number A's country. Save A in international format and record its national format and valid variants with separators. Save a second valid number B. No other saved numbers match.
- Settings specify a separate SMS to each recipient rather than a group MMS.

#### Steps

1. Open the new conversation screen and long-press saved number A to enter multi-recipient selection. Verify that A is selected once.
2. Enter A in national format and wait for results. Verify that there is no separate `Send to` row for the already selected number. If saved A appears in results, tap it, verify that it is deselected, and select A again.
3. Repeat step 2 for valid formats with separators. After each attempt, verify that A is selected exactly once.
4. Select B, verify that only A and B are selected, tap `Next`, and send one SMS with unique text. Check delivery on devices A and B.
5. Return to the conversation list and start a new multi-recipient selection. First select A in national format, then find its saved international number.
6. Check deselection and reselection as in step 2.
7. Repeat sending as in step 4. For each supported separator variant, repeat this run with new SMS text.

#### Expected Result

- An equivalent format does not add a second recipient A. Tapping already selected saved A deselects it instead of adding a copy. A can be selected again.
- Only A and B are selected at sending time. Each receives exactly one SMS per run.

---

### Canceling an individual conversation opening before loading completes

#### Preconditions

- Use the single-pane interface in a test profile. Two saved contacts A and B have different valid numbers. Each has an individual conversation with different messages and no draft. Record both histories. No new messages arrive during the test.
- A setup is required that can delay opening A from the new conversation screen and release the delay without changing history. The waiting state must be verifiable. Establish an observation period after releasing the delay.

#### Steps

1. Open the new conversation screen and tap A. While loading, verify that the loading indicator belongs to A and the search field cannot be edited.
2. Try tapping B if its row remains visible. Otherwise, record that selecting another recipient is unavailable while waiting. Do not release A's delay yet.
3. Use the system Back action once.
4. Verify that the conversation list is open, release A's delayed result, and observe within the established period whether a conversation opens unexpectedly.
5. Reopen the new conversation screen, select B after normal opening behavior is restored, and check its recipient and history. Return to the list and open A directly to compare its history. Do not send messages.

#### Expected Result

- While A loads, the search field cannot be edited and the visible indicator belongs to A. Tapping B does not replace the pending request or open B.
- Back returns to the conversation list. After the delay is released, neither A nor another conversation opens spontaneously.
- After cancellation, normal selection of B opens B with its original history. Both histories remain unchanged and no outgoing messages are created.

---

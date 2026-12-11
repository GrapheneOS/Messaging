# Android Intents And External Apps

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Opening an SMS link with prefilled text

### Preconditions

- A test web page contains the SMS links below. The conversation for the number in the links has no draft.

### Test Data

Replace `number` with a valid phone number.

| Link | Text |
|---|---|
| `sms:number?body=QA%20%C3%A9%20end` | `QA é end` |
| `sms:number?body=QA%2Bend` | `QA+end` |
| `sms:number?body=QA%26end` | `QA&end` |
| `sms:number?body=QA%25end` | `QA%end` |

### Steps

1. On the Android device running Messaging, open the test page in a mobile browser.
2. Tap the first SMS link on the page.
3. Verify that Messaging opens the conversation for the number in the link.
4. Verify that the compose field contains the exact text in the table. Verify that no new outgoing SMS appears in the conversation history and that the recipient receives no SMS.
5. Clear the compose field, return to the conversation list, and verify that the existing messages have not changed. Return to the browser.
6. Repeat for the remaining links.
7. Open one of the links again, edit the prefilled text, and send the SMS.
8. Verify that the recipient receives only the SMS with the edited text.

### Expected Result

- Messaging opens the conversation for the specified number.
- The prefilled text matches the table, including spaces and special characters.
- The text can be edited before sending. No new SMS appears in the conversation or reaches the recipient before the tester sends it. Existing messages remain unchanged.

---

## Opening a group conversation from an SMS link

### Preconditions

- The active SIM supports group MMS, and `Group messaging` is enabled. An app that can open SMS links and two test phone numbers are available.

### Test Data

- Link: `smsto:number1,number2?body=Hello`. Replace both placeholders with valid phone numbers.

### Steps

1. Open the SMS link containing the two numbers and the prefilled text.
2. Open the group conversation settings and check the participants' numbers. Return to the compose field and verify that the prefilled text is unchanged.
3. Send the message.

### Expected Result

- A group conversation opens with the specified recipients and prefilled text.
- Both recipients receive the group MMS. The group contains no other participants.

---

## Opening an existing group from an SMS link with a different separator

### Preconditions

- There is an existing group conversation for the two recipients. Record the text of an existing message. Do not use a conversation with an important draft.
- Group MMS is available.

### Test Data

- Link: `smsto:number1;number2?body=Hello`. Replace both placeholders with the recipients' valid phone numbers.

### Steps

1. In the app that opens SMS links, open the SMS link with the same numbers separated by a semicolon.
2. Verify that the existing group opens with the same participants and previous messages.
3. Send the prefilled text.

### Expected Result

- The existing conversation opens with the same participants.
- The new MMS appears in the existing conversation and reaches the specified recipients. No duplicate group conversation is created.

---

## Preserving a draft after making a call from a conversation

### Preconditions

- A one-to-one conversation has a saved text draft.

### Steps

1. Open the conversation.
2. Tap the contact's name or number in the top bar.
3. Tap `Make a call` next to the participant.
4. Verify that the call uses the participant's number.
5. End the call or dismiss the call method chooser if one appears.
6. Return to Messaging and open the original conversation.
7. Verify that the draft text is unchanged and no new outgoing message appears.

### Expected Result

- The call uses the participant's number.
- The draft is unchanged on returning to Messaging.
- No message is sent automatically.

---

## Extra Coverage

### Opening SMS links with invalid recipients of 100 and 101 digits

#### Preconditions

- Messaging is the default SMS app.
- A test web page has two SMS links. Each includes a valid number and an invalid recipient, separated by a comma. The invalid recipient has exactly 100 digits in the first link and 101 in the second. Each link has distinct text.
- Record the history of the conversation for the valid number. Its compose field is empty.

#### Steps

1. Tap the first prepared link in the browser.
2. Verify that only the valid number remains and that the compose field contains the exact text from that link.
3. Clear only the new draft without sending it. Check the conversation history and the valid recipient's device, then return to the browser.
4. Repeat steps 1-3 with the second link and its distinct text. Do not send either message.

#### Expected Result

- Both invalid recipients, whether 100 or 101 digits long, are omitted.
- Only the valid number remains, and the compose field displays the text from the corresponding link.
- No SMS is sent.

---

### Opening an SMS link with a number in Arabic-Indic digits

#### Preconditions

- A conversation exists for a valid phone number written in ASCII digits. Record the text of one existing message. An active SIM and an app that can open SMS links are available.

#### Test Data

- Replace each digit of the number with the corresponding character in `٠١٢٣٤٥٦٧٨٩`.

#### Steps

1. Open an SMS link that uses the Arabic-Indic version of the number and includes distinctive short text in its body parameter.
2. Verify that the existing conversation for the correct number opens, that the previous messages remain, and that the compose field contains the exact text from the link.
3. Send the prefilled SMS. Verify its text on the recipient's device and in the original conversation.

#### Expected Result

- The conversation for the correct number opens and the recipient receives the SMS.
- Using a different set of digits does not create a duplicate conversation.

---

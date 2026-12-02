# Android Intents And External Apps

## Text length limit when sharing a text file

### Preconditions

- Prepared text files are available in Files.
- Messaging is available in the Share menu.
- A text editor or character counter is available on the device.

### Test Data

- Text files containing Latin letters with lengths of 99,999, 100,000 and 100,001 characters.

### Steps

1. Share each file in turn through `Share > Messaging`.
2. Select a recipient.
3. Copy the resulting text to the editor and check its length.
4. Close without sending after each file.

### Expected Result

- Up to 100,000 characters are shared in full.
- For the file containing 100,001 characters, only the first 100,000 are shared.
- The messages are not sent.

---

## Sharing a photo with several separate recipients

### Preconditions

- Several MMS recipients are available.
- An app that supports sharing a photo with text is available.

### Steps

1. Share a photo and text to Messaging.
2. Select several separate recipients.
3. Confirm sending.
4. Open the attachment on the recipients' devices.

### Expected Result

- Each selected recipient receives their own copy of the photo with text.
- Each attachment opens independently.

---

## Opening an SMS link with spaces and Unicode characters

### Preconditions

- Messaging is set as the default SMS app.
- A test page contains a prepared SMS link with a valid test phone number.

### Test Data

- Link: `sms:test_number?body=QA%20%C3%A9%20end`.

### Steps

1. Open the page in a browser and tap the SMS link.
2. Check the recipient and text.
3. Close without sending.

### Expected Result

- A conversation opens with the specified number and the text `QA é end`.
- The text does not contain encoded representations of spaces or Unicode characters.
- The SMS is not sent.

---

## Opening an SMS link with an invalid phone number

### Preconditions

- Messaging is set as the default SMS app.
- A test page contains an SMS link with a valid test phone number and an invalid 100-digit number.

### Steps

1. Tap the prepared link in a browser.
2. Check the recipients in Messaging.
3. Close the screen without sending the message.

### Expected Result

- The invalid long number is not added.
- The valid test number remains.
- The message is not sent.

---

## Opening a group conversation from an SMS link

### Preconditions

- An active SIM supports group MMS.
- `Group messaging` is enabled.
- Test phone numbers and an app that opens SMS links are available.

### Test Data

- SMS link format: `smsto:number1,number2?body=Hello`. Replace the numbers with valid test phone numbers.

### Steps

1. Open the SMS link containing multiple phone numbers and text.
2. Check the recipients and text.
3. Send the message.

### Expected Result

- A group opens with the specified recipients and text.
- All specified recipients receive the group MMS; no additional participants are included.

---

## Opening an existing group from an SMS link with a different separator

### Preconditions

- Group MMS is available.
- A group conversation with test phone numbers already exists.
- An app for opening SMS links is available.

### Test Data

- SMS link: `smsto:number1;number2?body=Hello`, using valid test phone numbers.

### Steps

1. Open the link with the same numbers separated by a semicolon.
2. Check the group participants and message history.
3. Send the prepared text.

### Expected Result

- The existing group conversation opens with the same participants.
- After sending, the new message appears in its history; no additional group is created.

---

## Opening an SMS link with a phone number in Arabic-Indic digits

### Preconditions

- A valid test phone number and an app for opening SMS links are available.

### Test Data

- Replace the digits of the test number with the corresponding characters `٠١٢٣٤٥٦٧٨٩`.

### Steps

1. Open the SMS link whose phone number is written using Arabic-Indic digits.
2. Check the recipient.
3. Send an SMS and check receipt.

### Expected Result

- A conversation opens with the correct number.
- The recipient receives the SMS; no separate conversation is created because of the different number representation.

---

## Sharing several photos and text into a new draft

### Preconditions

- An app that supports sharing photos with accompanying text is available.
- The recipient is available and has no draft.

### Steps

1. Select several different photos and text in the source app.
2. Use `Share > Messaging` and select the recipient.
3. Check the attachments and text.
4. Return to the conversation list and reopen the conversation.
5. Send the MMS.

### Expected Result

- All shared photos and text are preserved in the draft.
- The recipient receives them in one MMS.

---

## Returning from the Phone app with a saved draft

### Preconditions

- The conversation with a test phone number contains a text draft.
- The device supports calls.

### Steps

1. Open conversation settings and tap `Make a call`.
2. Cancel the call or end the test call.
3. Return to Messaging and open the conversation.

### Expected Result

- Phone uses the selected contact's number.
- The draft is preserved; no SMS is sent automatically.

---

## Sharing an empty text file together with a photo

### Preconditions

- An empty text file and a photo are available in Files.
- The system menu supports sharing both files to Messaging at once.

### Steps

1. Select both files and tap `Share > Messaging`.
2. Select a recipient.
3. Check the input field and attachments.

### Expected Result

- The photo is added to the message.
- The empty file does not add extra text or blank lines.

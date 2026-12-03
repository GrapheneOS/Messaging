# Localization

## Preserving a draft when changing the language

### Preconditions

- The system language is English.
- A conversation with an empty message field is open.

### Steps

1. Enter text containing Cyrillic characters and emoji and return to the conversation list.
2. Change the language to Arabic in system settings.
3. Open Messaging and check the draft.
4. Restore English and check the draft again.

### Expected Result

- Available translations are displayed in the selected language.
- The draft text and recipient remain unchanged.

---

## Sending a message with Arabic and Latin text

### Preconditions

- The system language is Arabic.
- An Arabic keyboard and an SMS recipient are available.

### Test Data

- `مرحبا QA 123`.

### Steps

1. Open a conversation and enter the text from Test Data.
2. Check the cursor position when entering digits.
3. Send the message.
4. Copy the received text on the other device and compare it with the original.

### Expected Result

- The send button is accessible with a right-to-left interface.
- The recipient receives the exact text with the original character order preserved.

---

## Sending MMS at maximum font and display sizes

### Preconditions

- The device allows system Font size and Display size to be changed.
- MMS sending is available.

### Steps

1. Set maximum `Font size` and `Display size` in system settings.
2. Open a conversation, enter text, and attach a photo.
3. Scroll the screen or dismiss the keyboard if necessary.
4. Check attachment controls and send the MMS.
5. Open message details.

### Expected Result

- The message field, attachment panel, attachment removal, sending, and details are accessible without reducing the scale.
- The recipient receives the text and photo.

---

## Preserving a phone number and text when changing the language

### Preconditions

- The system language is English.
- A saved contact with a valid number exists.

### Steps

1. Enter text containing digits, Cyrillic characters, and emoji, then save the draft.
2. Change the system language to Russian.
3. Open the conversation and check the number and text.
4. Restore English and send the SMS.

### Expected Result

- The recipient's number remains unchanged.
- The text is preserved without character changes in both languages.
- The recipient receives the original text.

---

## Preserving an MMS subject when switching to a right-to-left language

### Preconditions

- An MMS draft contains a subject, photo, and text in different languages.
- The system language is English.

### Steps

1. Save the draft.
2. Change the system language to Arabic.
3. Open the draft and check the text, subject, and photo.
4. Send the MMS.

### Expected Result

- The text and subject are not truncated or replaced with different characters.
- The photo is preserved.
- The recipient receives the original content.

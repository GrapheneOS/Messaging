# Localization

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving a draft when changing the system language

### Preconditions

- The system language is English. No separate app language is set for Messaging.
- Two target conversations contain messages with known text. Record both histories. The first conversation has an empty message field. Choose one general Messaging setting and record its value.

### Steps

1. Enter text containing Cyrillic characters and emoji in the first conversation. Return to the list, reopen the conversation, and verify that the draft is saved. Return to the list again.
2. Change the language to Arabic in Android settings.
3. Open Messaging. Verify that the draft text, recipient, both conversation histories, and selected setting are unchanged.
4. Restore English and repeat the same checks.

### Expected Result

- Interface text appears in the selected language where translations are available.
- The draft text, recipient, histories, and recorded setting remain unchanged. User-entered text is not translated.

---

## Sending an MMS at maximum font and display sizes

### Preconditions

- The device supports changing system font and display sizes. Record both original values and restore them after the test, even if interrupted.
- MMS can be sent from the test device and checked on a second device. Prepare two different photos.

### Steps

1. Set `Font size` and `Display size` to their maximum values in Android settings.
2. Open the recipient's conversation and enter text. Select `Show subject field` from `More options`, enter a subject in the `Subject` dialog, and tap `OK`. Use the attachment button (plus icon) and `Choose media` to add both photos.
3. Scroll the screen or hide the keyboard if needed.
4. Verify that the attachment thumbnails and their removal controls are visible and accessible. Remove one photo, verify that the other remains, and send the MMS once.
5. Verify on the recipient's device that exactly one MMS arrives with the original text, subject, and remaining photo.
6. Long-press the sent MMS and select `View details` from the selected-message menu.
7. Return to the conversation, tap its title in the top bar, and verify that `Notifications` and `Snooze chat` (or `Unsnooze chat`) are accessible.
8. Restore the original font and display sizes.

### Expected Result

- The message field, subject, attachment panel, attachment removal, sending, message details, and conversation settings are accessible without reducing the display or font sizes.
- The recipient receives exactly one MMS with the original text, subject, and remaining photo.

---

## Preserving the recipient number and draft text when changing the system language

### Preconditions

- The system language is English, and Messaging uses it.
- A contact with a known phone number is saved. Its conversation has an empty message field.

### Steps

1. Enter text containing digits, Cyrillic characters, and emoji.
2. Return to the conversation list, reopen the conversation, and verify that the text is preserved.
3. Return to the list.
4. Change the system language to Russian.
5. Open the conversation and verify that the draft text and recipient number are unchanged.
6. Restore English, check the draft and recipient number again, then send the SMS once and compare the received text on the other test device.

### Expected Result

- The recipient number remains unchanged.
- The exact text is preserved in both interface languages.
- The recipient receives the original text without changes.

---

## Reading an incoming MMS with long text at maximum display and font sizes

### Preconditions

- The target conversation contains a fully downloaded incoming MMS with a known subject, two different photos, and long text whose first and last lines differ. Save the original text for comparison. Use an MMS whose sent or received time is visible at the original font and display sizes.
- Record the original Android font and display sizes. If preparing the MMS on another device, verify that the full text and both photos are received before changing the font and display sizes.

### Steps

1. Open the conversation at the original font and display sizes. Find the subject, both photos, message text, and timestamp.
2. Set `Font size` and `Display size` to their maximum values in Android settings.
3. Reopen the same conversation and scroll through the history to see the subject, both photos, the entire text, and the MMS timestamp.
4. Tap the second photo and verify that this photo opens. Close the photo viewer and verify that the same MMS is available in the conversation.
5. Restore both original Android settings, even if the test fails.

### Expected Result

- The subject is above the photos and the text is below them. Scrolling allows the entire text, including its first and last lines, to be read. The subject, photos, text, and timestamp do not overlap.
- The second photo opens, not the first. After closing the viewer, the subject, both photos, text, and timestamp remain accessible in the same MMS.

---

## Extra Coverage

### Sending an SMS with Arabic text, Latin characters, and digits

#### Preconditions

- The system language is Arabic, and Messaging uses it. The keyboard supports Arabic input. The test device can send SMS, and the recipient can check the text.

#### Test Data

- `مرحبا QA 123`

#### Steps

1. Open a new conversation and select a number in the right-to-left interface. Enter `مرحبا QA ` without the final digits `123`.
2. Add `123` at the end. Copy the text from the message field and verify that the character order matches the sample, regardless of visual placement.
3. Send the SMS.
4. Copy the received text on the recipient's device and compare it with the sample.
5. Enter and send the short message `مرحبا`.
6. Copy it on the recipient's device and compare it with this sample.
7. Restore the original system language if it was changed for the test.

#### Expected Result

- The send button is accessible in the right-to-left interface.
- In each variant, the recipient receives the exact text with the original character order.

---

### Preserving an MMS subject when switching to a right-to-left language

#### Preconditions

- An MMS draft exists with a previously recorded multilingual subject and text, and one photo. MMS sending is available.
- The system language is English. No separate app language is set for Messaging.

#### Steps

1. Return to the conversation list. Reopen the conversation and verify that the subject, text, and photo are preserved. Return to the conversation list.
2. Select Arabic in Android system settings.
3. Open the same conversation and verify that the subject, text, and photo are preserved.
4. Send the MMS once. On the recipient's device, compare the subject, text, and photo with the original draft. Restore the system language to English after the test.

#### Expected Result

- The subject and text are not truncated and characters are not replaced.
- The photo is preserved.
- The recipient receives the original subject, text, and photo.

---

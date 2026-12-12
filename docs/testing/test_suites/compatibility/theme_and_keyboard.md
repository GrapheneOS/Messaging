# Theme And Keyboard

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Switching light and dark themes while editing an MMS

### Preconditions

- Light theme is enabled and Android theme switching is available. A conversation with an empty composer is open; a photo is prepared. Do not send the message. Record the original theme.

### Steps

1. Enter text and attach the photo.
2. Enable `Dark theme` in system settings.
3. Return to Messaging and compare the text and photo with the originals.
4. Verify that the text is readable and the composer and Send button are visible and available in dark theme.
5. Add more text.
6. Restore the original light theme and compare the fully edited text and photo. Verify that the message has not been sent.

### Expected Result

- The text and Send button are clearly visible in both themes.
- Returning to light theme preserves the photo and all draft text, including the text added in dark theme.

---

## Switching keyboards while editing text with emoji

### Preconditions

- Two keyboards are installed and available through the system keyboard selector. Record the selected keyboard.
- An individual conversation with the recipient is open. The composer is empty.

### Test Data

- `AAA 🙂 BBB`.

### Steps

1. Enter the Test Data text and place the cursor immediately after the first word, before the space.
2. Switch keyboards through the system keyboard selector. Verify that the cursor remains in the same position before entering text.
3. Enter the letter X at the current position.
4. Send the SMS once and compare the full text on the recipient's device. Restore the original keyboard afterward.

### Expected Result

- The cursor position is preserved.
- The recipient receives `AAAX 🙂 BBB`; the emoji and other characters are intact.

---

## Extra Coverage

### Preserving active Snooze when switching themes

#### Preconditions

- Light theme is enabled. Snooze is disabled in the first test conversation and enabled indefinitely in the second: in conversation settings, select `Snooze chat`, then `Always`, and tap `Snooze`. Record the message histories and original Snooze settings.

#### Steps

1. Open the first conversation's settings.
2. Enable dark theme in Android settings and return to Messaging.
3. Select `Snooze chat`, then `1 hour`, and tap `Snooze`. Record the confirmation time.
4. Restore light theme before the hour expires.
5. Before the hour expires, open both conversations' settings in turn, returning to the main list between them. Verify that `Unsnooze chat` is available in each without changing the setting. Measure the hour from the recorded confirmation time.
6. After the hour expires, reopen both conversations' settings in turn. Verify that `Snooze chat` is available in the first and `Unsnooze chat` in the second. Return to each conversation and compare its history with the original. After both observations, restore the original Snooze settings and theme.

#### Expected Result

- After switching themes and before the hour expires, `Unsnooze chat` is available in both conversations. After expiry, `Snooze chat` is available in the first, while `Unsnooze chat` remains available in the second.
- The message histories of both conversations remain unchanged.

---

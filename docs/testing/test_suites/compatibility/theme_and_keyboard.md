# Theme And Keyboard

## Switching light and dark themes while editing an MMS

### Preconditions

- A conversation with MMS sending available is open.

### Steps

1. Enter text and attach a photo.
2. Enable `Dark theme` in system settings.
3. Return to Messaging.
4. Disable the dark theme and check the message field.

### Expected Result

- The text and send button are clearly visible in both themes.
- The photo and entered text are preserved.

---

## Switching keyboards while editing text with emoji

### Preconditions

- Two keyboards are installed.
- A conversation is open.

### Test Data

- `AAA 🙂 BBB`.

### Steps

1. Enter the text from Test Data and position the cursor after the first word.
2. Switch keyboards using the system keyboard selector.
3. Enter the letter X at the current position.
4. Send an SMS.

### Expected Result

- The cursor position is preserved.
- The recipient receives `AAAX 🙂 BBB`; the emoji and other characters are intact.

---

## Preserving Snooze when changing the theme

### Preconditions

- One conversation has notifications enabled, and another has Snooze set to `Always`.

### Steps

1. Open the settings of the first conversation.
2. Enable the system dark theme and return.
3. Enable `Snooze chat` for 1 hour.
4. Restore the light theme.
5. Check the settings of both conversations.

### Expected Result

- The first conversation has the selected 1-hour Snooze; the other retains `Always`.
- Changing the theme does not change history or notification settings.

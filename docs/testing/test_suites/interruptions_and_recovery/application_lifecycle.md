# Application Lifecycle

## Preserving a draft after closing the app through Recent Apps

### Preconditions

- The conversation contains a saved draft with text and a photo.

### Steps

1. Return to the conversation list.
2. Open Recent Apps and swipe Messaging away.
3. Launch Messaging again and open the conversation.

### Expected Result

- The text and photo are preserved.
- The message is not sent automatically.

---

## Putting Messaging in the background after sending an SMS

### Preconditions

- An SMS recipient is available.

### Steps

1. Send an SMS and immediately go to the home screen.
2. Wait for the SMS to arrive on the other device.
3. Return to Messaging and check the history.

### Expected Result

- The recipient receives the SMS once.
- The history displays one successfully sent message.

---

## Putting Messaging in the background during manual MMS download

### Preconditions

- MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced` (with multiple SIMs, select the relevant SIM).
- An MMS with a photo has been received.

### Steps

1. Tap `Download` and immediately put the app in the background.
2. Wait for the download to finish.
3. Return to Messaging and open the conversation.

### Expected Result

- The photo opens after a successful download.
- The message appears once and does not require downloading again merely because the app was put in the background.

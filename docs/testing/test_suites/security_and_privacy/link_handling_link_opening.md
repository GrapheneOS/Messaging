# Link Handling Link Opening

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Copying and opening a link without a protocol prefix

### Preconditions

- The conversation contains an SMS with the text in Test Data. The device recognizes ordinary web addresses. Recognition of a link without a protocol prefix is part of the test.
- `Open on tap` is selected in `Settings > Privacy > Links in messages`. With multiple active SIMs, use `Settings > General > Privacy > Links in messages`.

### Test Data

- `Visit www.example.com then stop`

### Steps

1. Long-press the link to open the action menu and select `Copy link`.
2. Paste the address into a text editor and verify that it shows `http://www.example.com` without adjacent words.
3. Return to the conversation. If the text is still selected, tap outside the link to clear the selection, then tap the link.
4. Verify that the browser opens `www.example.com`. Allow for a redirect to HTTPS.

### Expected Result

- The complete address is copied with `http://` added.
- The browser opens the specified site. The browser or site may redirect to HTTPS.
- Adjacent words are not included.

---

## Tapping a link while text is selected in another message

### Preconditions

- The conversation contains a plain-text SMS and a separate SMS with a recognized web link.
- `Open on tap` is selected in `Settings > Privacy > Links in messages`. With multiple active SIMs, use `Settings > General > Privacy > Links in messages`.

### Steps

1. Long-press a word in the plain-text message to select it.
2. Tap the link in the other message.
3. Verify that the selection clears, Messaging remains open, and the browser does not open.
4. After the selection clears, tap the link again as a separate tap, not a double-tap.

### Expected Result

- The first tap clears the selection without opening the browser.
- The second tap opens the selected link.

---

## Opening an email address and a postal address from an SMS

### Preconditions

- Email and maps apps are installed and configured. `Open on tap` is selected in `Settings > Privacy > Links in messages`. With multiple active SIMs, use `Settings > General > Privacy > Links in messages`.
- Record the original mode and default apps. Use test addresses and do not send email. Restore modified settings after the test.
- An SMS contains a recognized email address and postal address.

### Test Data

- A test email address and a valid postal address in one message.

### Steps

1. Tap the email address and check the recipient address in the email app without sending anything.
2. Return to Messaging and tap the postal address.
3. Verify that the maps app uses the original postal address as the search query or destination.
4. Return to the conversation.

### Expected Result

- The email app shows the original recipient address, and the maps app shows the original postal address.
- No adjacent text is passed to either app.
- The original SMS remains unchanged.

---

# Link Handling Link Opening

## Copying and opening a link without a protocol prefix

### Preconditions

- The conversation contains an SMS with a website address without `http://`.
- A browser is installed.

### Test Data

- `Visit www.example.com then stop`.

### Steps

1. Long-press the link and copy it.
2. Paste it into a text editor.
3. Clear the selection and tap the link.
4. Check the address in the browser.

### Expected Result

- The full address is copied with `http://` added.
- The browser opens the specified website (the browser may redirect to HTTPS if necessary).
- Adjacent words are not included.

---

## Tapping a link while text is selected

### Preconditions

- The conversation contains several SMS messages, one of which contains a link.
- A browser is installed.

### Steps

1. Select a word in one message.
2. Tap a link in another message.
3. Check whether the browser opens.
4. Tap the link again.

### Expected Result

- The first tap clears the selection without opening the browser.
- The second tap opens the selected link.

---

## Opening an email address and a postal address from an SMS

### Preconditions

- An email app and a maps app are installed.
- The SMS contains a recognized email address and postal address.

### Test Data

- A test email address and a valid postal address in one message.

### Steps

1. Tap the email address and check the recipient address in the email app without sending anything.
2. Return and tap the postal address.
3. Check the address in the maps app.
4. Return to the SMS.

### Expected Result

- Each app displays only the corresponding address.
- Adjacent text is not passed to the app.
- The original SMS remains unchanged.

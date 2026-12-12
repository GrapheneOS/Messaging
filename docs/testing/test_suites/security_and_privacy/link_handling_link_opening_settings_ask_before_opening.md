# Link Handling Link Opening Settings Ask Before Opening

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Showing the destination domain of a URL that contains user information

### Preconditions

- A conversation contains an SMS where `https://example.org@example.com/path` is recognized as a single link. `Ask before opening` is selected.

### Steps

1. Tap the recognized link.
2. Verify that the dialog shows example.com as the destination domain and `https://example.org@example.com/path` as the full address.
3. Tap `Cancel` without opening the link.

### Expected Result

- The dialog shows example.com, not example.org, as the destination domain.
- The dialog displays the complete recognized address.
- Canceling closes the dialog without opening the browser.

---

## Confirming a recognized phone number or email address

### Preconditions

- An SMS contains a recognized test phone number and email address. `Ask before opening` is selected. Phone and email apps that handle these links are installed.

### Steps

1. Tap the phone number, check the dialog contents, and tap `Cancel`.
2. Tap the email address and check the confirmation dialog. Tap `Open`.
3. Verify that the email app opens with the original recipient address. Do not send an email.

### Expected Result

- The dialog shows a readable phone number rather than an encoded address. Canceling does not open the phone app.
- The email confirmation shows a readable email address.
- Confirming opens the email app with the original recipient address.

---

## Canceling one link confirmation and opening a different link after returning

### Preconditions

- `Ask before opening` is selected. One conversation contains two different recognized test HTTPS links with different domains or paths. The sites do not redirect. Another conversation is available.

### Steps

1. Tap the first link and compare the destination domain and full address with the tapped link. While the dialog is open, try tapping the second link outside it and verify that the second link does not open.
2. Dismiss the dialog, open the other conversation, then return to the original conversation.
3. Tap the second link, check the destination domain and the full address, tap `Open`, and verify the address in the browser.

### Expected Result

- Closing the dialog and switching conversations does not launch an external app. The dialog for the first link does not reappear. Only the second link opens after confirmation.

---

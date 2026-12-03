# Link Handling Link Detection

## Copying a link with query parameters

### Preconditions

- The conversation contains an SMS with a recognized link.

### Test Data

- `https://example.com/?a=1&b=2`.

### Steps

1. Long-press the link and select `Copy link`.
2. Paste the copied link into a text editor without sending a message.

### Expected Result

- The full link address is copied, including all parameters.
- The browser does not open.

---

## Copying one of several links in a message

### Preconditions

- The conversation contains an SMS with two different links.

### Test Data

- `https://example.com/a https://example.com/b`.

### Steps

1. Long-press the second link and select `Copy link`.
2. Paste the link into a text editor.
3. Repeat for the first link.

### Expected Result

- The selected link is copied in full each time.
- The other link is not included.
- The browser does not open.

---

## Copying an email address and phone number from an SMS

### Preconditions

- The conversation contains an SMS with a recognized email address and a valid test phone number.

### Test Data

- `qa@example.com` and a test phone number.

### Steps

1. Long-press the email address and select `Copy email address`.
2. Paste the result into a text editor.
3. Repeat for the phone number using `Copy phone number`.

### Expected Result

- The corresponding email address or phone number is copied without the surrounding text.
- The email and phone apps do not open.

---

## Copying a recognized link without surrounding characters

### Preconditions

- The conversation contains an SMS with a link in parentheses.
- The system recognizes the link.

### Test Data

- `See (https://example.test/qa) now`.

### Steps

1. Long-press to select part of the link.
2. Adjust the selection if necessary.
3. Select the action for copying the recognized link.
4. Paste the text into the editor.

### Expected Result

- The full link address is copied without parentheses or adjacent words.
- The browser does not open.

---

## Copying identical links in one message

### Preconditions

- The conversation contains an SMS with two identical recognized links and text between them.

### Test Data

- `https://example.test/a then https://example.test/a`.

### Steps

1. Select the first link and copy it.
2. Clear the selection and repeat for the second link.
3. Select both links and the text between them, then use the regular copy action.

### Expected Result

- When selected individually, only one link is copied.
- When the entire fragment is selected, the regular copy action preserves both links and the text between them.
- The link does not open.

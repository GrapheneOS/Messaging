# Link Handling Link Detection

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Copying a link with query parameters

### Preconditions

- The conversation contains an SMS with the address in Test Data. The device recognizes ordinary web addresses. Recognition of all query parameters in this link is part of the test.

### Test Data

- `https://example.com/?a=1&b=2`

### Steps

1. Long-press the link to open the action menu and select `Copy link`.
2. Paste the copied link into a text editor without sending a message.

### Expected Result

- The complete URL, including all query parameters, is copied.
- The browser does not open.

---

## Copying one of several links in an SMS

### Preconditions

- The conversation contains an SMS with the two addresses in Test Data. Verify that both addresses are recognized as separate links.

### Test Data

- `https://example.com/a https://example.com/b`

### Steps

1. Long-press the second link and select `Copy link`.
2. Paste the address into a text editor.
3. Return to the conversation, long-press the first link, select `Copy link`, and paste the address into an empty text editor field.
4. Return to the conversation and long-press the first link again. Drag the selection handles to include both addresses and the space between them. Check the menu, tap `Copy`, and paste the result into an empty text editor field.
5. Return to the SMS and select a fragment within only the second link. Check the menu and tap `Copy link`. Compare the clipboard text with the complete second URL.

### Expected Result

- Copying either link on its own copies its complete address without the other link.
- When the selection spans two different links, the text selection menu does not offer `Copy link` for a single address. `Copy` includes both links and the space between them.
- When the selection falls entirely within the second link, `Copy link` becomes available again and copies its full address.
- The browser does not open.

---

## Copying an email address and a phone number from an SMS

### Preconditions

- The conversation contains an SMS with a recognized email address and a valid phone number.

### Test Data

- `qa@example.com` and a phone number.

### Steps

1. Long-press the email address to open the action menu and select `Copy email address`.
2. Paste the result into a text editor.
3. Return to the SMS. Long-press the phone number to open the action menu, select `Copy phone number`, and paste the number into an empty text editor field.

### Expected Result

- The complete email address and phone number are copied without surrounding text.
- Neither the email nor the phone app opens.

---

## Copying a recognized link without adjacent characters

### Preconditions

- The conversation contains an SMS with the text in Test Data, including the parentheses.
- The device recognizes ordinary web addresses. Recognition of the link inside the parentheses is part of the test.

### Test Data

- `See (https://example.test/qa) now`

### Steps

1. Long-press the link text.
2. Verify that the entire link is selected without the parentheses.
3. Tap `Copy link`.
4. Paste the text into a text editor.

### Expected Result

- The complete address is copied without parentheses or adjacent words.
- The browser does not open.

---

## Copying a link that wraps onto multiple lines next to another link

### Preconditions

- An SMS contains two different recognized links. The first is long enough to wrap onto multiple lines on the screen.

### Steps

1. Long-press the part of the first link on the second line.
2. Verify that the entire first link is selected. Tap `Copy link`, paste the address into an empty text editor field, and compare it with the original address.
3. Return to the conversation. Long-press the second link to open the action menu, select `Copy link`, and paste the address into an empty text editor field.

### Expected Result

- The entire link that spans multiple lines is selected without selecting the adjacent link.
- Each copied address matches its original link.
- Long-pressing either link does not open the browser.

---

## Extending a link selection to include plain text

### Preconditions

- An SMS contains a recognized link followed by plain text.

### Steps

1. Long-press the link.
2. Drag the selection handle to include the link and the next word.
3. Tap `Copy` and paste the result into a text editor.

### Expected Result

- The selection includes the link and the next word.
- The entire selection is copied, not just the link address.

---

## Extra Coverage

### Copying identical links in one SMS

#### Preconditions

- The conversation contains an SMS with two identical recognized links and text between them.

#### Test Data

- `https://example.test/a then https://example.test/a`

#### Steps

1. Long-press the first link to open the action menu, select `Copy link`, and paste the copied address into a text editor.
2. Return to the SMS. Long-press the second link to select it.
3. Verify that the second occurrence is selected, select `Copy link`, and paste the address into an empty text editor field.
4. Return to the SMS. Long-press the first link and extend the text selection to include both links and the text between them. Select `Copy` and paste the result into an empty text editor field.

#### Expected Result

- Selecting and copying either link individually copies only its address.
- Copying the entire selection preserves both links and the text between them.
- The link does not open.

---

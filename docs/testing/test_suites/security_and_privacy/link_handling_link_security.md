# Link Handling Link Security

## Long-pressing a link without opening the browser

### Preconditions

- The conversation contains an SMS with a link, and a browser is installed.

### Test Data

- `before https://example.com/ after`.

### Steps

1. Long-press the link and release your finger.
2. Check the selection.
3. Select `Copy link`.
4. Paste the result into a text editor.

### Expected Result

- The browser does not launch.
- The link is selected, and its full address is copied without adjacent words.

---

## Viewing an SMS containing a link without opening the browser

### Preconditions

- A browser is installed.
- `YouTube link previews` is disabled in `Settings > Privacy`.

### Test Data

- `https://example.com/?a=1&b=2`.

### Steps

1. Receive an SMS with a link.
2. Open the notification and conversation without tapping the link.
3. Return to the conversation list and reopen the conversation.

### Expected Result

- The browser does not open automatically when receiving or viewing the SMS.
- The link text is preserved.

# Keyboard

## Preserving text when switching between the keyboard and attachments

### Preconditions

- An individual conversation is open and a photo is available.

### Steps

1. Enter two lines, `line1` and `line2`, and place the cursor after the first line.
2. Open the attachment panel, close it and reopen the keyboard.
3. Add a photo using the media picker.
4. Return to the text and append ` end` to the second line.
5. Remove the photo.

### Expected Result

- The text contains two lines: line1 and line2 end.
- After removing the photo, the message type returns to SMS and the send button is available.
- The message has not been sent.

---

## Restoring the keyboard after closing the attachment panel

### Preconditions

- A conversation is open.

### Steps

1. Enter the first line of the message with the keyboard open.
2. Open and close the attachment panel. Check the keyboard.
3. Close the keyboard, then open and close the attachment panel again.
4. Open the keyboard manually, add a line break and a second line. Send the message.

### Expected Result

- If the keyboard was open, it reappears after the attachment panel closes.
- If the keyboard was closed, it does not open automatically.
- The recipient receives an SMS with both lines and no attachments.

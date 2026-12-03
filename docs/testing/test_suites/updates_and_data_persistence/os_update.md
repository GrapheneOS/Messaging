# Os Update

## Preserving messages after updating GrapheneOS

### Preconditions

- An official GrapheneOS update is available on a dedicated test Pixel.
- Saved SMS messages, an MMS with a photo, and a draft exist.

### Steps

1. Record the original history and draft.
2. Install the update using the standard update process.
3. Unlock the device and open Messaging.
4. Check messages and the draft.
5. Send an SMS and receive a reply and a new MMS.

### Expected Result

- Previous messages, attachments, and the draft are accessible.
- After the update, new SMS and MMS messages are sent and received without duplicates.

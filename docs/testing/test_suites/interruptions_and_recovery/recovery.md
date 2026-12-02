# Recovery

## Preserving a sent SMS and an undownloaded MMS after rebooting

### Preconditions

- An SMS has been sent successfully and received by the recipient.
- `Auto-retrieve` is disabled in Messaging: with one active SIM, open `Settings > Advanced`; with multiple active SIMs, open `Settings` and select the relevant SIM.
- Another conversation contains an undownloaded MMS with a photo.

### Steps

1. Reboot and unlock the device.
2. Open both conversations and check the sent SMS and undownloaded MMS.
3. On the recipient's device, verify that no new SMS has appeared.
4. In Messaging, tap `Download` and open the photo.

### Expected Result

- The previously sent SMS is preserved and is not sent again.
- After rebooting, the MMS is waiting for manual download.
- After tapping `Download`, the photo downloads and opens. There are no duplicates.

---

## Preserving an MMS draft after Force stop

### Preconditions

- The conversation contains a saved draft with text, subject, and photo.

### Steps

1. Return to the conversation list.
2. Open `Settings > Apps > Messaging` and tap `Force stop`.
3. Launch Messaging again and open the conversation.

### Expected Result

- The text, subject, and photo are preserved.
- The message is not sent automatically.

---

## Relaunching after Force stop does not duplicate a sent SMS

### Preconditions

- A successfully sent SMS exists, and a draft is saved in another conversation.

### Steps

1. Open `Settings > Apps > Messaging` and tap `Force stop`.
2. Launch Messaging again.
3. Check the sent SMS, the draft, and the recipient's device.

### Expected Result

- The SMS is not sent again.
- There is one outgoing entry in the history.
- The other conversation's draft is preserved.

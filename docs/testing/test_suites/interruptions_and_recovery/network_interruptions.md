# Network Interruptions

## Retrying MMS download after enabling mobile data

### Preconditions

- The carrier allows MMS notifications to be received without mobile data but requires mobile data to download attachments.
- `Auto-retrieve` is disabled in `Settings > Advanced` (with multiple SIMs, select the relevant SIM).
- An MMS with a photo has been received but not downloaded.

### Steps

1. Disable mobile data in system settings.
2. Tap `Download` and wait for an error.
3. Enable mobile data.
4. Tap `Download` again and open the photo.

### Expected Result

- The photo does not download without mobile data.
- After re-enabling mobile data, the MMS downloads and the photo opens.
- One received MMS appears in the conversation.

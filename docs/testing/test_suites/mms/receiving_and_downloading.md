# Receiving And Downloading

## Manually downloading MMS

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- Another device is available to send MMS.

### Steps

1. In Messaging, open `Settings > Advanced` and disable `Auto-retrieve`.
2. Send an MMS with text and a photo from the other device.
3. Open the received message.
4. Tap `Download` and wait for the download to finish.
5. Open the photo.

### Expected Result

- The photo is not downloaded before tapping `Download`.
- After downloading, the original text and photo are displayed.
- The photo opens, and no duplicate message appears in the conversation.

---

## Automatically downloading MMS

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.

### Steps

1. Open `Settings > Advanced` and enable `Auto-retrieve`.
2. Send an MMS with text and a photo from the other device.
3. Open the conversation and wait for the download to finish.
4. Open the photo.
5. Close and reopen Messaging.

### Expected Result

- The MMS downloads without tapping `Download`.
- One message with the text and photo appears in the conversation, with no separate pending download entry.
- The photo is accessible after relaunching the app.

---

## Receiving different MMS messages with the same subject

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is enabled in `Settings > Advanced`.
- Another device is available to send MMS.

### Steps

1. Send an MMS with a subject and photo from another device.
2. Send another MMS from the same device with the same subject but a different photo.
3. Open the conversation and open both photos in turn.
4. Close and relaunch Messaging. Check the received messages.

### Expected Result

- Two separate messages with the same subject appear in the conversation.
- Each message contains the photo sent with it.
- Both messages are preserved after relaunch.

---

## Retrying an MMS download after an error

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced`.
- An MMS containing text and a photo has been received but not downloaded.
- On the test device, manual downloading without mobile service fails instead of waiting for connectivity to return.

### Steps

1. Enable airplane mode and turn off Wi-Fi.
2. Tap `Download` and wait for a download error.
3. Disable airplane mode and wait for mobile service to return.
4. Tap `Download` again and wait for the download to finish.
5. Open the photo.

### Expected Result

- Without connectivity, the MMS is not downloaded and an error appears.
- After restoring connectivity and tapping `Download` again, the text and photo are displayed.
- Only one message remains in the conversation.

---

## Automatically downloading MMS while roaming

### Preconditions

- One SIM card is active, and the device is roaming.
- The carrier supports receiving MMS while roaming.

### Steps

1. In Messaging, open `Settings > Advanced`. Enable `Auto-retrieve` and disable `Roaming auto-retrieve`.
2. Send an MMS with a photo from another device. Check the message without tapping `Download`.
3. Enable `Roaming auto-retrieve` in the same settings section.
4. Send a new MMS with a different photo from the other device.
5. Open the new message after it downloads.
6. If the first message has not been downloaded, tap `Download` on it.

### Expected Result

- With `Roaming auto-retrieve` disabled, the first MMS does not download automatically.
- With `Roaming auto-retrieve` enabled, the new MMS downloads automatically and its photo opens.
- If the first MMS remained undownloaded, it can be downloaded manually.

---

## Receiving MMS with a subject, text, and photos

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is enabled in `Settings > Advanced`.

### Steps

1. Send one MMS with a subject, text, and several different photos from another device.
2. Open the received message after it downloads.
3. Open each photo in turn.
4. Return to the conversation list and reopen the conversation.

### Expected Result

- The sent subject, text, and all photos appear in one message.
- Each photo can be opened.
- The message and photos are accessible after reopening the conversation.

---

## Receiving MMS before and after enabling Auto-retrieve

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.

### Steps

1. In Messaging, open `Settings > Advanced` and disable `Auto-retrieve`.
2. Receive an MMS with a photo. Do not tap `Download`.
3. Check that the photo has not been downloaded.
4. Enable `Auto-retrieve`.
5. Receive a new MMS with a different photo and wait for it to download.
6. If the first MMS has not been downloaded, tap `Download` on it.
7. Open the photos from both messages.

### Expected Result

- With `Auto-retrieve` disabled, the first MMS waits to be downloaded.
- After enabling `Auto-retrieve`, the new MMS downloads automatically.
- After both messages download, each contains its own photo. There are no duplicates in the conversation.

---

## Manually downloading individual MMS messages in one conversation

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced`.

### Steps

1. Receive several MMS messages with different photos from the same sender.
2. Open the conversation and tap `Download` on one message.
3. Wait for the download to finish and open the photo.
4. Check the other messages.
5. Download the remaining MMS messages one at a time.

### Expected Result

- Only the selected message downloads. The others wait for manual download.
- After each MMS downloads, its corresponding photo opens.
- The conversation contains no duplicate or undownloaded messages.

---

## Downloading MMS in different conversations

### Preconditions

- One SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced`.
- Different conversations contain undownloaded MMS messages with different photos. To test concurrent downloads, choose messages that do not download instantly.

### Steps

1. Tap `Download` in one conversation.
2. While the MMS is downloading, open another conversation and tap `Download` on the other message.
3. Wait for both messages to finish downloading.
4. Open the photos in their respective conversations.
5. Close and relaunch Messaging. Check both messages.

### Expected Result

- Each conversation contains its own downloaded message with the corresponding photo.
- The photos are not mixed up, and there are no duplicates.
- Both messages are accessible after relaunch.

---

## Viewing previously downloaded MMS when a new download fails

### Preconditions

- A SIM card is active on the device, and MMS receiving is available.
- `Auto-retrieve` is disabled in Messaging: with one active SIM, open `Settings > Advanced`; with multiple active SIMs, open `Settings` and select the relevant SIM.
- One conversation contains a downloaded MMS with a photo and an undownloaded MMS with a different photo.
- Without mobile service, manual downloading on the test device fails.

### Steps

1. Enable airplane mode and turn off Wi-Fi.
2. Tap `Download` on the new MMS and wait for an error.
3. Open the photo from the previously downloaded MMS.
4. Disable airplane mode and wait for connectivity to return.
5. Tap `Download` again on the new message and open its photo.

### Expected Result

- The photo from the previously downloaded MMS opens offline.
- After connectivity returns, the new MMS downloads.
- Each message contains its own photo, and the previous message is unchanged.

---

## Tapping Download again during an MMS download

### Preconditions

- MMS receiving is available.
- `Auto-retrieve` is disabled in Messaging: with one active SIM, open `Settings > Advanced`; with multiple active SIMs, open `Settings` and select the relevant SIM.
- An undownloaded MMS with a photo is available and takes several seconds to download.

### Steps

1. Tap `Download`.
2. Before the download finishes, check whether `Download` can be tapped again. If available, tap it.
3. Wait for the download to finish and open the photo.

### Expected Result

- Tapping again is either unavailable or does not create a duplicate message.
- One MMS appears in the conversation, and the photo opens.

---

## Receiving a contact card via MMS and a standard SMS

### Preconditions

- SMS and MMS sending and receiving are available.
- Another device has a saved contact that is not in Contacts on the test device.

### Steps

1. Send a contact card via MMS from the other device, followed by a standard SMS.
2. Open the received contact card and check its name and phone number.
3. Return to the conversation and check the SMS.
4. Open Contacts and check whether the received contact has been added.

### Expected Result

- The conversation shows a separate MMS containing the contact card and a standard SMS.
- The name and phone number match the sent contact card.
- No new contact is added unless it is saved through Contacts.

# Receiving And Downloading

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Downloading MMS manually

### Preconditions

- In the Owner profile, Messaging is the default SMS app. One MMS-capable SIM is active. The app is in English.
- A second device can send MMS. Agree on the maximum download observation period.

### Steps

1. Open `Settings > Advanced`, record the original `Auto-retrieve` setting, and turn it off.
2. Send an MMS with text and a photo from the second device.
3. Return to the conversation list and open the relevant conversation.
4. Verify that the new MMS shows `New MMS message to download` and `Tap to download`, and the photo is not available yet.
5. Tap `Tap to download` once.
6. Wait for the download to complete, fail permanently, or reach the observation limit.
7. Record any error or incomplete state. Check the photo only after a successful download.
8. Open the photo and compare it with the sent photo.
9. Compare the received text with the sent text. Restart Messaging and open the same conversation. Verify that a single downloaded MMS replaces the pending entry, and open the photo again.
10. Restore the original `Auto-retrieve` setting even if the test ends early.

### Expected Result

- The photo is not available before the manual download.
- The original text and photo are visible after download.
- The photo opens before and after restart. One fully downloaded MMS replaces the pending entry without duplicates.

---

## Downloading MMS automatically

### Preconditions

- In the Owner profile, Messaging is the default SMS app. One MMS-capable SIM is active and is not roaming.
- A device with an unblocked number can send MMS. Prepare text and an identifiable photo. Agree on the maximum download observation period.

### Steps

1. Open `Settings > Advanced`, record the original `Auto-retrieve` setting, and enable it.
2. Send an MMS with the text and photo from the other device.
3. Return to the conversation list and open the relevant conversation without tapping `Tap to download`.
4. Wait for the download to complete, fail permanently, or reach the observation limit.
5. Record any error or incomplete state. Check the photo only after a successful download.
6. Open the photo and compare it with the sent photo.
7. Restart Messaging and reopen the conversation. Verify that the text matches and that exactly one new downloaded MMS appears, with no separate pending entry. Open the photo again.
8. Restore the original `Auto-retrieve` setting even if the test ends early.

### Expected Result

- MMS downloads without tapping `Tap to download`.
- The conversation contains one new message with text and a photo, with no separate pending entry.
- The photo remains available after restart.

---

## Receiving distinct MMS messages with the same subject

### Preconditions

- One MMS-capable SIM is active and `Auto-retrieve` is enabled in `Settings > Advanced`.
- An unblocked device can send MMS. Prepare two distinct small photos and use the same subject for both messages. Record the latest messages in the conversation.

### Steps

1. Send an MMS containing the subject and first photo from the other device.
2. From the same device, send a second MMS with the same subject and the other photo.
3. Open the conversation and wait for both messages to download. Verify that their subjects match, then open each photo and compare it with the corresponding original.
4. Restart Messaging and reopen the conversation. Verify that both messages remain with their respective photos.

### Expected Result

- Two distinct new messages appear with the same subject and different photos. Existing messages are unchanged.
- Each message contains the photo sent with it.
- Both messages remain after restart.

---

## Recovering an MMS download after an error

### Preconditions

- The Owner profile is active and `Auto-retrieve` is off. One downloaded photo MMS and a new undownloaded MMS with a different photo are in the same conversation. A download without a network connection fails and can be retried manually before the MMS expires.

### Steps

1. Enable airplane mode and turn off Wi-Fi.
2. Tap `Tap to download` on the new MMS.
3. Wait for `Couldn't download`. Verify that `Tap to download` is available.
4. Open the photo from the already downloaded MMS and verify that it opens offline.
5. Turn off airplane mode and restore the connection.
6. If the new MMS is still undownloaded and `Tap to download` is available, tap it.
7. Wait for the download, check the text, and open the new photo.
8. Reopen the previous photo and verify that it is still available.

### Expected Result

- The failed MMS is not shown as downloaded.
- The previously downloaded MMS is available offline.
- After connectivity returns, the new MMS can be downloaded manually if a manual retry is available.
- Both messages contain the corresponding photos without duplicates.

---

## Downloading MMS automatically while roaming

### Preconditions

- In the Owner profile, Messaging is the default SMS app. An active MMS-capable SIM is roaming, Android data roaming is enabled, and the app is in English.
- The carrier supports MMS while roaming. An unblocked second device can send MMS. Two distinct photos are available.

### Steps

1. Open the relevant SIM's settings in Messaging. For one active SIM, open `Settings > Advanced`; for multiple active SIMs, select the SIM in `Settings`.
2. Record the original `Auto-retrieve` and `Roaming auto-retrieve` settings. Enable `Auto-retrieve` and disable `Roaming auto-retrieve`.
3. Send an MMS with the first photo from the second device.
4. Return to the list and open the conversation. Verify that the new MMS is waiting for manual download without tapping `Tap to download`.
5. Return to the SIM's settings and enable `Roaming auto-retrieve`.
6. Send a new MMS with the other photo from the second device.
7. Return to the conversation, wait for the second MMS to download without tapping `Tap to download`, and open its photo.
8. Verify that the photo matches the second sent photo.
9. Check the first MMS. If it is still awaiting manual download and has not expired, tap `Tap to download`, wait for completion, and open the original photo.
10. Restore both settings even if the test ends early.

### Expected Result

- With `Roaming auto-retrieve` disabled, the first MMS does not download automatically.
- With `Roaming auto-retrieve` enabled, the new MMS downloads automatically and its photo opens.
- If the first MMS remains undownloaded, it can be downloaded manually.

---

## Receiving an MMS with a subject, text, and photos

### Preconditions

- One MMS-capable SIM is active.
- `Auto-retrieve` is enabled in `Settings > Advanced` and the device is not roaming. An unblocked sender's device is available. Prepare a subject, text, and several distinct small photos. Record the latest messages in the test conversation. If enabling `Auto-retrieve` for the test, record its original setting first.

### Steps

1. Send one MMS with the subject, text, and distinct photos from the other device.
2. Open the conversation after download and compare the subject and text with what was sent.
3. Open each photo and compare it with the corresponding original.
4. Return to the list and reopen the conversation. Verify that exactly one new entry contains the subject, text, and all photos, then open each photo again.
5. Restore `Auto-retrieve` if changed, even if the test ends early.

### Expected Result

- The sent subject, text, and all photos appear in a single MMS.
- Each photo opens.
- The message and photos remain available after reopening the conversation.

---

## Receiving MMS with Auto-retrieve enabled and disabled

### Preconditions

- The Owner profile is active. The SIM supports MMS and is not roaming. The sender is unblocked.

### Steps

1. Open the SIM settings. With one SIM, go to `Settings > Advanced`; with multiple SIMs, select the relevant SIM in `Settings`.
2. Record the selected SIM's original `Auto-retrieve` setting, then turn it off.
3. Receive an MMS with text and a photo. Verify that it waits for manual download.
4. Tap `Tap to download`, wait for completion, check the text, and open the photo.
5. Enable `Auto-retrieve` on the same SIM.
6. Receive an MMS with different text and a different photo. Verify that it downloads automatically.
7. Turn off `Auto-retrieve` and receive a third MMS with different text and a different photo.
8. Verify that the third MMS waits for manual download, its photo is unavailable, and the photos in both downloaded messages open.
9. Download the third MMS manually. Check its text and photo.
10. Dismiss Messaging from Android Recents. Open Messaging and check all three messages.
11. Restore the selected SIM's original `Auto-retrieve` setting.

### Expected Result

- New MMS messages wait for manual download with `Auto-retrieve` off and download automatically with it on.
- Changing the setting does not affect previously downloaded MMS messages.
- All three messages remain with their respective texts and photos, without duplicates or separate pending entries.


---

## Manually downloading individual MMS messages in one conversation

### Preconditions

- In the Owner profile, Messaging is the default SMS app and one MMS-capable SIM is active. An unblocked sender's device is available. The app is in English.
- Record the original `Auto-retrieve` setting, disable it in `Settings > Advanced`, and restore it after the test even if stopping early.

### Steps

1. Receive five MMS messages from one sender with distinct texts and five distinct photos, one per message.
2. Record which text goes with each photo, and verify that all five messages wait for manual download.
3. Open the conversation and tap `Tap to download` on the second pending message.
4. Wait for the download to finish, compare the text with what was sent, and open the photo from that message.
5. Verify that the other four messages remain pending.
6. Download the remaining four MMS messages one at a time. After each download, compare the text and open the corresponding photo before moving on. Restart Messaging and reopen the conversation. Verify that exactly five new messages remain with the correct texts and photos.

### Expected Result

- Only the selected message downloads; the others continue waiting for manual download.
- Each MMS opens the photo sent with it after download.
- After five successful downloads, five fully downloaded messages appear with their own texts and photos, without duplicates or separate pending entries.

---

## Receiving a contact card by MMS and a separate SMS

### Preconditions

- On the sender's device, save a contact with a unique name and number absent from Contacts on the recipient's device. Record the contact search result on the recipient's device before testing.

### Steps

1. Send the contact card by MMS from the other device, then send an ordinary SMS.
2. Wait for MMS download and start it manually if needed. Open the card and compare the name and number with the original. Do not tap `Add contact` or perform actions on individual fields.
3. Return to the conversation and compare the SMS text with what was sent.
4. Open Contacts on the recipient's device and search for the test name or number. Verify that no new contact was added.

### Expected Result

- The conversation shows two separate messages: an MMS with a contact card and an ordinary SMS.
- The name and phone number match the sent contact card.
- Receiving the card does not add it to Contacts unless the user saves it.

---

## Extra Coverage

### Downloading MMS messages in different conversations

#### Preconditions

- One MMS-capable SIM is active.
- Record the original `Auto-retrieve` setting in `Settings > Advanced` and disable it. Restore it after the test even if stopping early.
- Two conversations each contain one nonexpired pending MMS, with different texts and photos. Record the text and photo for each conversation. Use downloads that remain observable long enough when possible.

#### Steps

1. Open the first conversation and tap `Tap to download` on the pending MMS.
2. While the first message shows `Downloading…`, open the second conversation and tap `Tap to download` on the second MMS. Verify that Messaging accepts or queues the second download before the first finishes; simultaneous network transfers are not required.
3. Wait for both downloads to finish.
4. In each conversation, compare the text and open the photo to compare it with what was sent.
5. Verify that each MMS appears once and only in the correct conversation.
6. Restart Messaging. Open both conversations again and verify that the messages and photos remain.

#### Expected Result

- When two download requests are accepted for one SIM, the second may wait for the first. After success, each conversation shows its own message and photo.
- Photos are not mixed up and there are no duplicates.
- Both messages remain available after restart.

---

### Tapping an MMS again while it downloads

#### Preconditions

- MMS reception works. Record and disable `Auto-retrieve`. For one active SIM, open `Settings > Advanced`; for multiple active SIMs, select the relevant SIM in `Settings`.
- A pending MMS with an identifiable photo is available for manual download.

#### Steps

1. Tap `Tap to download`.
2. While `Downloading…` is shown, tap the same message again.
3. Wait for the download to finish within the agreed observation period.
4. Verify that the conversation contains exactly one MMS with the photo, then open the photo.
5. Restore `Auto-retrieve` even if the test ends early.

#### Expected Result

- While `Downloading…` appears, the download action is not offered again. Tapping does not create a second entry.
- The conversation contains exactly one MMS with the expected content. The photo opens.

---

# Recovery

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving a sent SMS and an undownloaded MMS after a reboot

### Preconditions

- An SMS with known text was sent successfully and received on the recipient's device. Record its text and initial send status.
- `Auto-retrieve` is off. With one active SIM, use `Settings > Advanced`; with multiple active SIMs, open `Settings` and select the applicable SIM. Another conversation contains an undownloaded photo MMS.

### Steps

1. Reboot and unlock the device.
2. Open both conversations. Verify that the original SMS is preserved with its previous status and that the MMS still awaits manual download.
3. Verify on the recipient's device that the SMS was not received again.
4. In the MMS conversation, verify that the message has not expired. If `Tap to download` is available, tap it and observe the result within the agreed download window. Open the photo after a successful download.

### Expected Result

- The previously sent SMS is preserved and is not sent again.
- The MMS still awaits manual download after reboot.
- After tapping `Tap to download`, the photo downloads and opens. No duplicate messages appear.

---

## Preserving an MMS draft after force-stopping Messaging

### Preconditions

- The test conversation contains a saved MMS draft with text, a subject and a photo. Reopen it and verify that all three are saved. Record the history of another conversation. The recipient's device is available.

### Steps

1. Return to the conversation list.
2. Open `Settings > Apps > Messaging` and tap `Force stop`.
3. Launch Messaging again.
4. Open the original conversation and compare all parts of the draft.
5. Verify that the other conversation's history is unchanged and no new MMS appears in the original conversation or on the recipient's device.

### Expected Result

- The text, subject and photo are saved. The other conversation's history is unchanged.
- No new MMS appears in the history or on the recipient's device without tapping send.

---

## Checking that a sent SMS is not sent again after force-stopping Messaging

### Preconditions

- One text SMS was sent and received successfully. Another conversation has a saved draft, confirmed by reopening it. Record both histories and the draft.

### Steps

1. Open `Settings > Apps > Messaging` and tap `Force stop`.
2. Launch Messaging again.
3. Verify that the outgoing history and recipient's device each contain exactly one copy of the SMS and that the draft in the other conversation is preserved.

### Expected Result

- The SMS is not sent again.
- The outgoing history contains exactly one entry for the SMS.
- The other conversation's draft is preserved.

---

## Restoring unread SMS notifications after restarting the device

### Preconditions

- Messaging is the default SMS app on a dedicated test device. Messaging notifications are allowed. All three conversation channels are enabled, and none of the conversations is snoozed. No unrelated messages arrive during the check.
- Each of three senders can send an SMS with different text. Record their texts and numbers. Agree on an observation window after unlocking. Turn off restrictions that hide notifications, such as Do Not Disturb.

### Steps

1. Receive an SMS from the control sender.
2. Open its conversation from the notification. Verify that the message is marked as read and that its notification disappears.
3. Go to the Android home screen.
4. While Messaging is in the background, receive one SMS from each of the other two senders.
5. Verify that both notifications appear. Do not open or dismiss them, or mark them as read.
6. Restart the device normally and unlock it. Within the agreed observation window and without opening Messaging, verify that notifications for both unread SMS messages appear and the control notification does not return.
7. Expand grouped notifications if needed. Compare the texts and senders with the two recorded messages. Then open the conversations and verify that each recorded message remains in its original conversation without duplicates.

### Expected Result

- After the restart, notifications appear for both previously unopened SMS messages. The read control message does not trigger another notification.
- Each of the three messages appears exactly once in its own conversation. Restoring notifications does not duplicate messages.

---

## Extra Coverage

### Recovering an active send or download after interruption

#### Preconditions

- Use a test device and a setup that can confirm an active SMS send, MMS send, manual one-to-one MMS download or automatic one-to-one MMS download. Use different content for each variant. A `Downloading` label alone does not prove that data transfer has started.
- Test each operation separately with Android `Force stop` and with a reboot. For the separate process termination variant, use a setup that can terminate and confirm the end of the process without `Force stop`, clearing data or rebooting, and delay the Android result until the next launch.

#### Steps

1. Start the operation and verify that it is active, not queued. Before it completes, use `Force stop`, reboot, or terminate the process using the test setup. For process termination, confirm the old process has ended before releasing the delayed result.
2. Open Messaging; after a reboot, unlock first. In the process termination variant, open the app before releasing the delayed result. Record the first visible status and any changes before retrying manually. For outgoing messages, check actual delivery.
3. If the test setup confirms non-delivery and a manual retry is available, restore connectivity and retry sending once. After a download failure, retry the same MMS if retry is available and the message has not expired. After a successful download, compare the text and photo. Compare the number of Messaging entries and received messages.

#### Expected Result

- The previously stored entry remains available. If its status still indicates an active send or download when the app performs startup recovery, it changes to a failure. An Android result received before or after recovery may update that status. The error does not have to appear immediately when opening the conversation.
- A successful download restores the correct content in the same entry. An outgoing send is not retried if the previous result is unknown. Verify exactly one delivery only when the result can be independently confirmed.

---

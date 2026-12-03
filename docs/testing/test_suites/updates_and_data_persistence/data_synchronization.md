# Data Synchronization

## Restoring SMS after clearing Messaging data

### Preconditions

- A dedicated test device is used on which Messaging data may be cleared.
- Messaging contains a received SMS.

### Steps

1. Open the conversation and note the received message.
2. Open `Settings > Apps > Messaging > Storage & cache > Clear storage` and confirm clearing data.
3. Launch Messaging, acknowledge the warning, and complete setup.
4. Receive another SMS from the same sender.
5. Open the conversation.

### Expected Result

- The warning appears again on the first launch after clearing data.
- After setup is complete, the previous SMS stored by Android and the new SMS appear in the same conversation without duplicates.

---

## Preserving pinned, archived, and Snooze states after rebooting

### Preconditions

- Pinned and archived conversations exist, as well as a conversation with `Snooze chat > Always`.

### Steps

1. Reboot and unlock the device.
2. Open the main list and `Archived`.
3. Check Snooze.
4. Put the app in the background and receive an SMS in the snoozed conversation.

### Expected Result

- Pinned and archived conversations retain their states.
- Snooze remains enabled, and the new SMS is saved without a notification.
- Previous messages are accessible.

---

## Synchronizing SMS deletion performed in another SMS app

### Preconditions

- Messaging is set as the default SMS app.
- Another SMS app that can delete an individual message is installed.
- One conversation contains two SMS messages, and another contains at least one SMS.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select another SMS app.
2. Open the first conversation in that app and delete one of the two messages.
3. Set Messaging as the default SMS app again through the same settings.
4. Launch Messaging and wait for synchronization.
5. Check both conversations.
6. Close and relaunch Messaging, then check the history.

### Expected Result

- The message deleted in the other app does not appear in Messaging.
- The remaining message in the first conversation and the history of the second conversation are preserved.
- Relaunching does not restore the deleted message or create duplicates.

---

## Synchronizing sent and received SMS after switching SMS apps

### Preconditions

- Messaging is set as the default SMS app.
- Another SMS app is installed.
- Several conversations with available test numbers exist.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select another SMS app.
2. In the other app, send an SMS in the first conversation and receive an SMS in the second.
3. Set Messaging as the default SMS app again through the same settings.
4. Launch Messaging and wait for synchronization.
5. Open the conversations in which SMS messages were sent and received, then restart Messaging and check them again.

### Expected Result

- The first conversation displays the sent SMS, and the second displays the received SMS.
- Both messages retain the correct direction without duplicates after relaunching.

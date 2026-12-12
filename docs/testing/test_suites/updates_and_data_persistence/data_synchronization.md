# Data Synchronization

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Restoring SMS after clearing only Messaging app data

### Preconditions

- A conversation contains an incoming SMS. Verify that the SMS is in Android system storage and will remain there after clearing Messaging's data. Do not clear system SMS storage.

### Steps

1. Open the conversation and check the received SMS text.
2. Open `Settings > Apps > Messaging > Storage & cache`.
3. Tap `Clear storage` and confirm clearing Messaging's app data. Do not clear Android system SMS storage.
4. Launch Messaging and verify that the `SMS isn't private` warning appears.
5. Complete initial setup and wait for message history to load.
6. Open the conversation and verify that the previously received SMS is visible.
7. Receive another SMS from the same sender.
8. Verify that both SMS messages appear once each in the same conversation.

### Expected Result

- The warning appears again on the first launch after clearing app data.
- The original SMS from system storage and the new SMS appear once each in the same conversation after setup.

---

## Preserving pin, archive, unread state, and Snooze after a reboot

### Preconditions

- Prepare separate conversations: pinned, archived, unread, indefinitely snoozed, one with a saved draft, and a control with notifications enabled and Snooze off. Record their states and histories.

### Steps

1. Reboot and unlock the device.
2. In the conversation list, verify that the pinned conversation remains pinned and the unread conversation is marked unread without opening it.
3. Open `Archived`, verify that the archived conversation remains there, and return to the conversation list.
4. Open the conversation with a draft and compare the draft text.
5. Return to the conversation list and open the indefinitely snoozed conversation. Open its settings and verify that `Unsnooze chat` is available.
6. Put Messaging in the background. Receive distinct SMS messages in the snoozed and control conversations. Check delivery and notifications separately.

### Expected Result

- The pinned conversation stays pinned, the archived one stays in the archive, and the unread one stays unread until opened. The draft is retained.
- Snooze remains active. The SMS reaches the snoozed conversation without a notification. The control SMS verifies that notifications work in this configuration.
- The previous messages remain available.

---

## Synchronizing after deleting an SMS in another app

### Preconditions

- Another SMS app can delete individual messages.
- The first conversation contains two SMS messages with distinct text. The second contains an SMS.
- Agree on a synchronization observation period.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and set the other app as the default SMS app.
2. Open the first conversation in the other app.
3. Delete one SMS and verify that only the selected message is removed.
4. Use the same settings to set Messaging as the default SMS app again.
5. Launch Messaging and wait for synchronization.
6. Open the first conversation and verify that the deleted SMS is absent and the other SMS is unchanged.
7. Open the second conversation and verify that its messages remain.
8. Swipe the Messaging card away in Android Recents and relaunch Messaging.
9. Check both conversations again. Verify that the deleted message has not returned and the remaining messages have no duplicates.

### Expected Result

- Messaging does not show the deleted SMS.
- The other SMS in the first conversation and the second conversation's history are retained.
- Relaunching Messaging does not restore the deleted message or create duplicates.

---

## Displaying SMS sent and received in another app

### Preconditions

- Another SMS app is installed. Two one-to-one conversations have existing messages.
- Agree on a synchronization observation period.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and set the other app as the default SMS app.
2. Send an SMS in the first conversation in the other app.
3. Verify that the recipient receives the SMS.
4. Receive an SMS from the participant in the second conversation.
5. Verify that both messages appear in the correct conversations in the other app.
6. Use the same settings to make Messaging the default SMS app again.
7. Launch Messaging and wait for synchronization.
8. Open the first conversation and verify that the new SMS appears as outgoing.
9. Open the second conversation and verify that the new SMS appears as incoming.
10. Compare both texts with the original messages and verify that earlier messages remain.
11. Swipe the Messaging card away in Android Recents and relaunch Messaging.
12. Reopen both conversations and verify that the messages remain without duplicates.

### Expected Result

- The sent SMS appears as outgoing in the first conversation. The received SMS appears as incoming in the second.
- After relaunching, both messages retain the correct direction and no duplicates appear.

---

## Displaying MMS sent and received in another app

### Preconditions

- Another app that supports MMS is installed. Two one-to-one conversations have existing messages.
- Agree on a synchronization observation period.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and set the other app as the default SMS app.
2. Send an MMS with text and a photo in the first conversation.
3. Verify that the recipient receives the correct text and photo.
4. Receive an MMS with different text and a different photo in the second conversation.
5. Verify that both messages appear in the other app and that their photos open.
6. Use the same settings to make Messaging the default SMS app again.
7. Launch Messaging, complete any required setup, and wait for synchronization.
8. Open the first conversation and verify that its MMS appears as outgoing.
9. Open the second conversation and verify that its MMS appears as incoming.
10. Check the senders, recipients, and text of both messages, and open their photos.
11. Verify that earlier messages remain in both conversations.
12. Swipe the Messaging card away in Android Recents and relaunch Messaging.
13. Check both MMS messages, their photos, and the earlier messages again. Verify that no duplicates appear.

### Expected Result

- Each MMS from system storage appears once in the correct conversation and direction, with its photo available.
- The original history remains and relaunching does not create duplicates.

---

## Keeping a conversation archived after receiving an SMS in another app

### Preconditions

- Another SMS app is installed.
- One archived conversation contains SMS messages and another conversation is in the main list. Prevent unrelated messages in these conversations during the test.
- Agree on a synchronization observation period.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and set the other app as the default SMS app.
2. Receive an SMS from the participant in the archived conversation.
3. Verify that the new SMS appears in the other app.
4. Use the same settings to make Messaging the default SMS app again.
5. Launch Messaging and wait for synchronization.
6. Verify that the archived conversation is absent from the main list.
7. Open `Archived` and the corresponding conversation.
8. Verify that the new SMS appears and that the earlier messages remain.
9. Return to the main list and verify that the other conversation and its messages are unchanged.
10. Swipe the Messaging card away in Android Recents and relaunch Messaging.
11. Verify that the first conversation is still archived, the second is still in the main list, and no messages are duplicated.

### Expected Result

- The conversation remains in `Archived`, not in the main list. It contains one copy of the received SMS and retains its history.
- The other conversation remains in the main list with its history. Relaunching Messaging neither moves nor duplicates either conversation.

---

## Extra Coverage

### Synchronizing a history that contains an MMS with an unsupported document

#### Preconditions

- Use a separate test device with a prepared Android message history. In another compatible SMS/MMS app, a fully downloaded incoming MMS has known text and an openable PDF of type `application/pdf`. Confirm that both parts are in Android system storage.
- Prepare ordinary messages with known text before and after that MMS. At least one is in another conversation.
- Record the original default SMS app. Agree on a synchronization observation period using a known change in shared storage as a guide. Do not create the test data by sending a file that exceeds the size limit.

#### Steps

1. In the other SMS app, record each message's text, receive order, and conversation.
2. Make Messaging the default SMS app and complete setup. Within the agreed period, open both conversations. Verify that the earlier messages and MMS text remain and that the PDF is not displayed as an attachment.
3. Relaunch Messaging and check the same messages and counts. Restore the original default SMS app, including if the test ends early.

#### Expected Result

- The MMS appears once in the correct conversation with its original text. The imported MMS has no `application/pdf` attachment row or PDF preview. Files already saved in Messaging's local history are outside this check.
- The earlier and later control messages appear in their correct conversations without duplicates. The unsupported part does not prevent the rest of the history from synchronizing.

---

### Recovering the complete SMS history after interrupting a partial import

#### Preconditions

- Android system SMS storage contains messages with distinct text in two conversations. Messaging has not imported this history.
- The fixture allows you to confirm that some messages have appeared in Messaging while the rest remain in system storage and are still being imported.

#### Steps

1. Make Messaging the default SMS app and complete any required initial setup.
2. Wait until some messages appear. Verify that the import is still running and the remaining messages are not yet visible.
3. Open `Settings > Apps > Messaging` and tap `Force stop`. Do not clear data.
4. Launch Messaging and wait for the import to finish.
5. Open both conversations. Verify that every original message appears once with the same text, direction, and order.
6. Swipe the Messaging card away in Android Recents, relaunch, and check both conversations again.

#### Expected Result

- The remaining messages import after relaunching.
- All original messages appear in their correct conversations without loss or duplication.
- Message text, direction, and order survive another relaunch.

---

### Importing sent SMS without importing a draft from another app

#### Preconditions

- Use a test Android device, a second SMS app, and a test recipient. Messaging is initially the default SMS app. Save a text draft in an existing Messaging conversation.
- The second app or test fixture can save an unsent draft for the same conversation in Android system SMS storage. Confirm independently that the draft is in system storage rather than only in the other app's compose field.
- Use distinct text for the Messaging draft, the other app's draft, and the outgoing SMS. Agree on a synchronization observation period.

#### Steps

1. Make the second app the default SMS app. Send an SMS in the target conversation and verify the exact text on the recipient's device.
2. Save a draft in the second app in the same conversation without sending it. Independently verify that Android system storage contains an unsent draft separate from the outgoing SMS.
3. Make Messaging the default SMS app again, launch it, and open the same conversation. Wait for the sent SMS to import.
4. Verify that the sent SMS appears once in the history, that the second app's draft is absent from the history, and that the compose field still contains the original Messaging draft. Reopen the conversation and check all three texts again without sending.
5. If the test ends early, restore Messaging as the default SMS app.

#### Expected Result

- The sent SMS appears once as outgoing in the correct conversation.
- The second app's draft does not appear in Messaging history or replace the original Messaging draft. The original draft remains unsent in the compose field.
- Neither draft reaches the recipient.

---

### Distinguishing initial synchronization from an empty conversation list

#### Preconditions

- Android system SMS storage contains exactly two SMS messages in separate conversations. Messaging has not imported them.
- The fixture can expose two intermediate states: the list has received empty data while import is still in progress, and the first conversation has appeared while the second is still loading.

#### Steps

1. Make Messaging the default SMS app and complete initial setup.
2. While the list has received empty data but the import is still running, verify that `Loading conversations…` is shown rather than an empty list with `Start chat`.
3. After the first conversation appears and before the second loads, verify the contact and message preview in the first row.
4. Wait for the import to finish and verify that both conversations appear.
5. Open each conversation and verify its SMS text.
6. Swipe the Messaging card away in Android Recents, relaunch Messaging, and verify that both conversations and messages remain.

#### Expected Result

- `Loading conversations…` appears during loading before the first conversation is available.
- Conversations that have already loaded appear before the full import finishes.
- After the import and a relaunch, each SMS appears once in its correct conversation.

---

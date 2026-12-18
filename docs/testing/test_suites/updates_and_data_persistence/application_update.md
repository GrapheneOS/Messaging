# Application Update

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving messages and drafts after updating Messaging

### Preconditions

- The first conversation contains incoming and outgoing SMS and MMS with photos. The second has a draft with text, a subject, and a photo. The third has a text draft.

### Steps

1. Update Messaging.
2. Launch Messaging and open the first conversation.
3. Verify that all messages remain and that their contents, direction, and order have not changed.
4. Open the MMS photos one at a time and compare them with the pre-update photos.
5. Open the second conversation. Verify that the draft retains its text, subject, and photo.
6. Open the third conversation and verify that the draft text remains.
7. Send the draft in the third conversation as an SMS.
8. Verify that the recipient receives one SMS with the expected text.
9. Reopen the second conversation and verify that its draft has not changed.

### Expected Result

- Messages remain unchanged and no duplicates appear.
- MMS photos remain viewable.
- All drafts are retained. Sending one draft does not affect another.

---

## Preserving general and SIM settings after an update

### Preconditions

- A SIM is active. Sound is enabled and Do Not Disturb is off.
- Notifications are enabled for the target conversation and Snooze is off.

### Steps

1. Open `Settings`. If more than one SIM is active, select `General`.
2. Turn off `Outgoing message sounds` and turn on `In-conversation message sounds`.
3. With one SIM, open `Advanced`. With multiple SIMs, return to `Settings` and select the SIM under test.
4. Turn on `SMS delivery reports` and turn off `Auto-retrieve`.
5. Update and launch Messaging.
6. Verify that all four settings are unchanged.
7. Open the conversation and send an SMS. Verify that no outgoing sound plays.
8. Verify that the recipient receives the SMS. If the carrier supports delivery reports, wait for the report and verify that `Delivered` appears.
9. Receive an SMS reply with the conversation open. Verify that the incoming message sound plays.
10. Receive an MMS with a photo and verify that it does not download automatically.
11. Tap `Tap to download` and open the photo after the download completes.

### Expected Result

- General and per-SIM settings survive the update.
- The configured incoming and outgoing sounds apply.
- `Delivered` appears when the carrier supports delivery reports.
- The MMS can be downloaded manually.

---

## Preserving conversation states after an update

### Preconditions

- Prepare separate conversations: pinned, archived, unread, blocked, one with a saved draft, and one that is not blocked.

### Steps

1. Update and launch Messaging.
2. Verify that the pinned conversation is still pinned.
3. Without opening the unread conversation, verify that it is still marked unread.
4. Open `Archived` and verify that the archived conversation remains there.
5. Open `Blocked contacts`. Verify that the blocked numbers have not changed and previously unblocked contacts are not blocked.
6. Open the conversation with a draft and verify that the draft is unchanged.
7. Open the prepared conversations and verify that their earlier messages remain.
8. Unblock the number.
9. Receive an SMS from that sender and verify that it appears in the existing conversation.

### Expected Result

- Conversation states, messages, and drafts persist.
- The blocked contact list is unchanged.
- Unblocking works, and the new SMS appears in the existing conversation without duplicates.

---

## Preserving manually selected SIMs after updating Messaging

### Preconditions

- Two SIMs with different numbers are active.
- Different SIMs have been manually selected in two one-to-one conversations.

### Steps

1. Check the original Messaging version, each SIM's number, the default SMS SIM, and the SIM selected in each conversation.
2. Update Messaging.
3. Open both conversations in turn and verify that each retains its previous SIM selection.
4. Send an SMS from each conversation.
5. Verify that each recipient receives the message from the number of the SIM selected in that conversation.

### Expected Result

- The per-conversation SIM selections survive the update.
- An SMS uses the saved conversation SIM rather than automatically using the default SMS SIM.

---

## Preserving per-conversation notification settings after an update

### Preconditions

- In the older version, notifications are off for the first conversation and on for the second. Neither is snoozed.
- Android allows Messaging notifications.
- Prepare two update paths: from legacy notification settings to Android notification channels, and between two versions that already use channels.

### Steps

1. Update and launch Messaging.
2. Open the notification settings for both conversations. Verify that notifications are off for the first and on for the second.
3. Put Messaging in the background and receive a distinct SMS in each conversation.
4. Open the notification shade. Verify that only the second conversation has a notification.
5. Swipe the Messaging card away in Android Recents and relaunch Messaging.
6. Verify that the notification settings are unchanged and both messages remain.
7. Repeat for the other update path.

### Expected Result

- Notification settings persist separately for each conversation.
- Only the conversation with notifications enabled produces a notification.
- Both received messages remain in their conversations.

---

## Preserving custom notification sounds and vibration after an update

### Preconditions

- The first conversation uses a nondefault notification sound with vibration off. The second uses the default sound with vibration on.
- Notifications and sound are enabled. Snooze and Do Not Disturb are off.
- Prepare two update paths: from legacy notification settings to Android notification channels, and between two versions that already use channels.

### Steps

1. Before updating, receive an SMS in each conversation in turn and check the sound and vibration.
2. Update and launch Messaging.
3. Open each conversation's notification settings and verify that its sound and vibration settings remain.
4. Put Messaging in the background and receive an SMS in the first conversation. Verify that the custom sound plays without vibration.
5. After the sound ends, receive an SMS in the second conversation. Verify that the default sound plays and the device vibrates.
6. Reopen both notification settings and verify that they are unchanged.
7. Repeat for the other update path.

### Expected Result

- Sound and vibration settings survive the update.
- Each conversation follows its own settings without affecting the other.

---

## Preserving timed and indefinite Snooze after a compatible update

### Preconditions

- Both compatible signed builds support Snooze.
- Prepare three conversations: one for `Always`, one for a timed Snooze long enough to complete the update, and one with notifications enabled and Snooze off.
- Record the original settings and histories. For the timed variant, record its expiry time or its start time and duration.

### Steps

1. Set both Snooze variants in the older build and update without clearing app data. Before the timed Snooze expires, check all three conversations' settings, put Messaging in the background, and receive one SMS in each.
2. After the original expiry time, receive another SMS in each conversation without changing Snooze manually.
3. Compare the notifications and histories. Restore the original Snooze settings.

### Expected Result

- `Always` stays active. The timed Snooze does not restart at the update and expires at its original time.
- The conversation without Snooze shows notifications when enabled. The snoozed conversations suppress them only while their respective Snooze is active.
- All received SMS messages remain in their conversations.

---

## Extra Coverage

### Preserving widgets after updating Messaging

#### Preconditions

- Two builds with the same package name and compatible signatures can be used for an in-place update. Use the same Android profile and launcher.
- The home screen has a conversation list widget and two widgets for individual target conversations. Record the linked conversations, contents, sizes, and separate controls row. Prepare senders for both target conversations.

#### Steps

1. Install the newer version over the older one without clearing app data.
2. Before receiving new messages, verify that the original widgets remain on the home screen and link to the same conversations.
3. Receive a distinct SMS in each target conversation.
4. Check both individual widgets and both preview rows in the conversation list widget. Compare the controls row and open each conversation through its widget.

#### Expected Result

- Widgets remain on the home screen and stay linked to the original conversations. They show the corresponding new SMS messages and open the correct conversations.
- The separate controls row is unchanged.

---

### Pinning a conversation after updating from a version without Pin

#### Preconditions

- The older supported build has no Pin feature. The newer build has Pin and can be installed over the older one without clearing data, using the same package name and a compatible signature.
- Several conversations exist in the older version. Record their histories.

#### Steps

1. Install the newer version without clearing app data.
2. Open the conversation list. Verify that nothing is pinned and compare the histories with the original ones.
3. Long-press a conversation and choose `Pin`. Verify that it is pinned.
4. Swipe the Messaging card away in Android Recents and relaunch Messaging. Verify that the conversation remains pinned.
5. Receive an SMS in another conversation. Verify that the pinned conversation remains pinned.

#### Expected Result

- Existing histories are available and no conversation is pinned automatically.
- A conversation can be pinned and remains pinned after relaunching.
- Receiving an SMS in another conversation does not unpin it.

---

### Preserving a large message history after an update

#### Preconditions

- In the older version, one conversation contains 1,000 SMS messages and other conversations also contain messages.

#### Steps

1. Update and launch Messaging.
2. Open the conversation with the large history.
3. Scroll to the oldest messages.
4. Verify that messages at the beginning, middle, and end match the pre-update history.
5. Compare the message count and order with the original history.
6. Open the other conversations and verify that their messages remain.
7. Swipe the Messaging card away in Android Recents, relaunch Messaging, and check the history again.

#### Expected Result

- The entire history is available after the update.
- Message contents, count, and order are unchanged.
- Other conversations remain intact.

---

### Canceling a supported update before installation and completing it later

#### Preconditions

- Record messages, drafts, and settings on the test device.
- A compatible signed update is available and the installer allows cancellation before installation starts.

#### Steps

1. Start the normal update flow and cancel before installation begins. Do not interrupt an installation already in progress or cut power. Verify the installed version and original data.
2. Start the same update again and let it finish normally. Check the version, then open Messaging and compare the messages, drafts, and settings.

#### Expected Result

- Canceling before installation leaves the original version and data intact.
- Completing the supported update preserves compatible data.

---

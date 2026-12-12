# Snooze

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Snoozing notifications for several conversations

### Preconditions

- At least three separate, unblocked conversations have notifications on and Snooze off. Leave one unselected during the bulk operation.
- Record the initial conversation states and clear old notifications.

### Steps

1. Long-press one conversation in the list, then tap additional conversations, leaving at least one unselected. Tap `Snooze chat` on the selection bar, select `Always`, and confirm with `Snooze`. Verify Snooze is on for the selected conversations.
2. Put Messaging in the background. Receive an SMS with distinct text in each conversation and open the shade without opening a conversation. Verify that only conversations with Snooze off produce notifications.
3. Open settings for one snoozed conversation and choose `Unsnooze chat`.
4. Put Messaging in the background. Receive an SMS in the unsnoozed conversation and another in a still-snoozed one. Verify that only the unsnoozed conversation produces a new notification. Open both conversations and verify that both new messages were saved. Open the unselected conversation to verify that its message from step 2 remains. Restore the original settings afterward.

### Expected Result

- While Snooze is on, only unsnoozed conversations produce notifications.
- After unsnoozing, a new SMS produces a notification for that conversation. The still-snoozed conversation does not produce one.
- All SMS messages are preserved in their respective conversations.

---

## Temporarily snoozing notifications for one conversation

### Preconditions

- At least two unblocked conversations have working notifications and Snooze off.

### Steps

1. In the test conversation's settings, open `Snooze chat`, select `1 hour`, `8 hours`, or `24 hours`, and tap `Snooze`.
2. Test each duration separately, starting with Snooze off.
3. Put Messaging in the background.
4. Before the selected duration expires, receive messages with distinct text in the test and control conversations.
5. Verify that only the other conversations produce notifications.
6. Open the test conversation and verify that its SMS was saved and `Unsnooze chat` is available in settings.
7. Open the other conversations and verify that each contains its respective SMS.
8. After recording results, tap `Unsnooze chat` if available. Restore the initial state before each new run and if stopping early.

### Expected Result

- Only other conversations produce notifications.
- The test conversation retains the received SMS.
- Snooze is still active when its settings are checked.

---

## Preserving indefinite Snooze after restarting Messaging

### Preconditions

- Notifications are enabled. The conversation is unblocked and Snooze is off.

### Steps

1. Open `Snooze chat` in the conversation's settings, choose `Always`, and tap `Snooze`.
2. Close and relaunch Messaging.
3. Open the conversation's settings and verify that `Unsnooze chat` is available. Put Messaging in the background, receive an SMS with text, and check the shade.
4. Open the conversation's settings and select `Unsnooze chat`.
5. Put Messaging in the background. Receive a second SMS with different text and check the notification and both messages in the conversation.
6. Restore Snooze to the original off state, even if the test ends early.

### Expected Result

- Snooze remains active after restarting and the first SMS produces no notification.
- After unsnoozing, a notification appears for the next SMS.

---

## Receiving notifications after Snooze expires

### Preconditions

- Notifications are enabled.
- The conversation is unblocked, Snooze is off, and SMS notifications from the sender work.
- If stopping before expiration, record the outcome and remove the test Snooze.

### Steps

1. Open `Snooze chat` in the conversation's settings, choose `1 hour`, `8 hours`, or `24 hours`, tap `Snooze`, and record the confirmation time. Test each duration separately.
2. Put Messaging in the background. Before the period ends, receive an SMS with text and immediately check the shade without opening the conversation.
3. After the original period expires, receive an SMS with different text without changing the device clock or restarting Messaging.
4. Verify that a notification appears for the second SMS.
5. Open the conversation and verify that both messages remain and Snooze is no longer active in its settings.

### Expected Result

- Before the period ends, the SMS is saved without a notification.
- After Snooze expires, the new SMS produces a notification.
- Snooze is no longer active.

---

## Incoming SMS sound in an open snoozed conversation

### Preconditions

- Device sound is on, Do Not Disturb is off, and Messaging notifications are allowed. The conversation is unblocked, Snooze is off, and its channel uses an audible sound.
- `In-conversation message sounds` is enabled.
- The test conversation is open.

### Steps

1. Receive an SMS in the open conversation and record whether the incoming message sound plays.
2. Open the conversation's settings, choose `Snooze chat`, select `Always`, and tap `Snooze`.
3. Return to the conversation. Wait for the first sound to end and verify that it is no longer playing.
4. Receive a new SMS in the open conversation. Verify that it appears in the history without an incoming message sound.
5. Restore the original Snooze state, even if the test ends early.

### Expected Result

- The incoming message sound plays before Snooze is enabled.
- With Snooze active, a new SMS appears in the open conversation without that sound.

---

## Canceling Snooze without changing notifications

### Preconditions

- The conversation is unblocked, notifications work, and Snooze is off.

### Steps

1. Open `Snooze chat` in the conversation's settings.
2. Verify that `1 hour` is selected initially.
3. Select `Always`, then tap `Cancel`.
4. Verify that conversation settings still offer `Snooze chat`.
5. Put Messaging in the background, receive an SMS with text, and verify that a notification appears.
6. Open the conversation and verify that the new message contains the sent text.

### Expected Result

- The dialog initially selects `1 hour`.
- After canceling, `Snooze chat` remains available in settings.
- A notification appears for the new SMS, and the message is saved in its conversation.

---

## Applying Snooze to conversations in different Snooze states

### Preconditions

- Two unblocked conversations show incoming SMS notifications while Messaging is in the background.
- One conversation is snoozed for `1 hour`, the other is not. Record the original states and verify that enough time remains to test before expiration. Notifications are allowed, and no Android restriction suppresses them. Clear old notifications.
- Use test conversations. Remove test Snooze after recording the outcome, even if the test ends early. Manual unsnoozing does not count as expiration.

### Steps

1. Long-press one conversation in the main list, then tap the other.
2. Verify that the selection bar offers `Snooze chat`. Tap it, choose `Always`, and confirm with `Snooze`.
3. Open each conversation's settings, returning to the main list between checks. Verify that each offers `Unsnooze chat`.
4. Return to the list. Long-press one conversation, then tap the other.
5. Verify that the selection bar offers `Unsnooze chat` and tap it.
6. Put Messaging in the background.
7. Receive a different SMS in each conversation.
8. Check both notifications, then open both conversations and verify that the received messages remain.

### Expected Result

- A mixed selection offers `Snooze chat`, not `Unsnooze chat`.
- After snoozing, both conversations offer `Unsnooze chat` in their settings.
- When all selected conversations are snoozed, the selection bar offers `Unsnooze chat`. Both conversations receive notifications again after using it.

---

## Extra Coverage

### Preserving the Snooze deadline after restarting the app and device

#### Preconditions

- Notifications are enabled.
- The conversation is unblocked, Snooze is off, and SMS notifications from the sender work.
- Automatic time is enabled.
- If stopping before the observation ends, record the outcome and remove test Snooze.

#### Steps

1. Open `Snooze chat` in conversation settings, choose `1 hour`, tap `Snooze`, and record the confirmation time.
2. Dismiss Messaging from Android Recents.
3. Open Messaging.
4. Open the conversation's settings and verify that `Unsnooze chat` remains available. Reboot before the original deadline with enough time left for the following checks.
5. Unlock the device, open Messaging and the test conversation's settings, and verify that `Unsnooze chat` is available. Put Messaging in the background, receive an SMS with text, and check the shade before the original deadline. If the SMS arrives or the check takes place after the deadline, repeat with a new Snooze period.
6. Receive another SMS shortly before the original hour elapses. Verify that no new notification appears.
7. Receive a new SMS after that hour elapses. Verify that a notification appears. Open the conversation, confirm that all three messages remain, and verify that the original Snooze has expired.

#### Expected Result

- Before the original hour elapses, messages are saved without notifications.
- A notification appears after the original deadline.
- Restarting the app or device does not reset the Snooze period.
- All messages remain in the conversation.

---

### Replacing a temporary Snooze with indefinite Snooze

#### Preconditions

- Two separate unblocked conversations have notifications enabled and Snooze off.

#### Steps

1. Open `Snooze chat` in the first conversation's settings, choose `1 hour`, tap `Snooze`, and record the confirmation time.
2. Before the hour elapses, tap `Unsnooze chat`, reopen `Snooze chat`, choose `Always`, and tap `Snooze`.
3. Wait for the original hour to elapse.
4. Put Messaging in the background. After the original deadline, receive an SMS with distinct text in each conversation. Check notifications within the agreed interval, then check the histories and Snooze state. Record actual receipt times.
5. Restore the original off state even if the test ends early.

#### Expected Result

- The conversation set to `Always` produces no notification even after the original one-hour period.
- The second conversation produces a notification.
- Both messages are preserved.

---

### Independence of Snooze and in-conversation message sounds

#### Preconditions

- One conversation uses indefinite Snooze (`Always`). The other has notifications enabled and Snooze off.
- `In-conversation message sounds` is enabled in Messaging. Record its original setting and restore it afterward.

#### Steps

1. Disable `In-conversation message sounds`.
2. Put Messaging in the background. Receive a different SMS in each conversation and check the shade before changing the sound setting again.
3. Return to Messaging, reopen general settings, and enable `In-conversation message sounds`.
4. Return to the main list, open each conversation, and verify its received SMS and which action its settings offer: `Snooze chat` or `Unsnooze chat`.

#### Expected Result

- Changing `In-conversation message sounds` does not turn off Snooze.
- While Messaging is in the background, only the unsnoozed conversation produces a notification.

---

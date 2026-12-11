# Sim Selection

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending with the SIM selected for a conversation instead of the default SIM

### Preconditions

- Two SIMs with different numbers are active. The first SIM is the default for SMS in Android. Two individual conversations are available.

### Steps

1. Open the first conversation and select the second SIM.
2. Return to the main list, open the second conversation, and select the first SIM.
3. Return to the main list and reopen each conversation. Verify that the second SIM is selected in the first conversation and the first SIM in the second.
4. Send an SMS from each conversation.
5. Verify that each recipient received the SMS from the number of the SIM selected for that conversation.
6. In Android settings, make the second SIM the default for SMS.
7. Reopen both conversations and verify that the manual selections are unchanged.
8. Send an SMS from each conversation and check the sender numbers on the recipients' devices.

### Expected Result

- Each conversation retains its own manual SIM selection.
- Changing the default SMS SIM does not override a manual selection.
- The SMS messages are sent from their respective selected numbers.

---

## Switching SIMs manually with a saved draft

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- A conversation is open with one SIM selected. Record the selection. Restore it after the test, even if the test ends early.

### Steps

1. Enter message text.
2. Open the conversation's SIM selector and select the other SIM.
3. Check the draft text and selected SIM. Return to the conversation list, reopen the same conversation, and check both again.
4. Send the SMS and check its sender number.

### Expected Result

- The text is preserved after switching SIMs and reopening the conversation.
- The SMS is sent using the selected SIM.

---

## Sending group MMS and individual SMS with different per-SIM settings

### Preconditions

- Two active SIMs with different numbers can send and receive SMS. Both support group MMS and have the correct own numbers configured.
- A group conversation is available, with access to participants' devices to check incoming SMS and MMS. Use short texts without subjects or attachments so that only the group mode affects the message type.

### Steps

1. Open Messaging `Settings`, open each SIM's settings in turn, and record its original `Group messaging` setting.
2. Select `Send a single MMS to all recipients` for SIM A and the option to send individual SMS for SIM B. Tap `OK` for each selection and verify the saved settings.
3. In the test group conversation, select SIM A. Wait for the MMS indicator, send a short text, and check the participants' devices.
4. Select SIM B. Wait for the MMS indicator to disappear, send a different short text, and check each participant's device.
5. On each device, check delivery, whether the conversation is a group or individual conversation, the text, and the sender number. Restore the original `Group messaging` settings for both SIMs.

### Expected Result

- Each participant receives one group MMS from the number of the SIM with group sending enabled.
- Each participant receives one individual SMS from the other SIM.
- The sender numbers match the selected SIMs.

---

## Applying separate Auto-retrieve settings to incoming MMS on two SIMs

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS and receive and download MMS.
- Messaging is the default SMS app in the Owner profile. The device is not roaming, and the senders are not blocked.

### Steps

1. Open Messaging `Settings`, open each SIM's settings in turn, and record both original `Auto-retrieve` settings.
2. Enable `Auto-retrieve` for one SIM and disable it for the other.
3. Receive one MMS at each number. Use different photos.
4. Within the established observation period, verify that the first MMS downloads automatically and the second waits for manual download. If the first completes, open its photo. Continue with the manual-download check regardless of the first download's outcome.
5. If the second MMS is available to download, tap `Tap to download` and wait for the result within the established observation period. Open the downloaded photos and compare them with the originals.
6. Restore both original `Auto-retrieve` settings.

### Expected Result

- Only the MMS received on the SIM with `Auto-retrieve` enabled downloads automatically.
- The second MMS remains undownloaded until the manual download is started.
- After both downloads complete, the corresponding photos are displayed and no duplicate messages appear.

---

## Changing the sending SIM in conversation settings

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- SIM A is manually selected in two individual conversations. The first contains a saved text draft. Both recipients' devices are accessible.
- Record the original SIM selection for both conversations. Restore the original selection in the first after the test.

### Steps

1. Open the settings for the first conversation, which contains the draft.
2. Tap `Send with` and select SIM B.
3. Return to the conversation and verify that SIM B is selected and the draft text is unchanged. Send the SMS and check the sender number and text on the recipient's device.
4. Return to the main list, open the second conversation, and check its selected SIM.

### Expected Result

- The first conversation switches to SIM B. Its original draft text is preserved until sending.
- The SMS uses the SIM selected in conversation settings.
- The second conversation's SIM selection is unchanged.

---

## Sending the first SMS with the SIM selected when starting a conversation

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- One SIM is the default for SMS. There is no conversation with the test recipient number.

### Steps

1. Tap `Start chat` to open the new conversation screen.
2. On that screen, select the SIM that is not the default for SMS.
3. Tap the recipient's number to open an individual conversation.
4. Send an SMS. On the recipient's device, verify that the sender number belongs to the SIM selected on the new conversation screen, not the default SIM.

### Expected Result

- The first SMS uses the selected SIM, not the default SMS SIM.
- One conversation is created for the selected recipient.

---

## Retaining different conversation SIM selections after a reboot

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- Different SIMs are manually selected in two individual conversations. Before rebooting, reopen both conversations and record which SIM is selected in each.

### Steps

1. Close Messaging and reboot the device.
2. Reopen both conversations in turn and verify that each still shows its original SIM.
3. Send an SMS from each conversation and check the sender numbers on the recipients' devices.

### Expected Result

- Each conversation retains its pre-reboot SIM selection.
- Each SMS is sent from its corresponding number.

---

## Sending group MMS from two active SIMs in the same conversation

### Preconditions

- Two active SIMs have different known numbers and support group MMS. Both use `Send a single MMS to all recipients`.
- A test group has known message history and no draft. Its members' devices are accessible; neither sending SIM's number is in the recipient list. Record the history, original SIM selection, and group MMS settings before changing them.

### Steps

1. Open the group conversation and select the first SIM. Send a short text and verify that each participant receives one group MMS from the first SIM's number.
2. In the same conversation, select the second SIM. Wait for the selected SIM and MMS indicator to update, then send a different text. On each participant's device, verify receipt of one group MMS from the second SIM's number.
3. Return to the list, reopen the original group conversation, and compare its history and participant numbers with the initial record.
4. Verify that both new messages are present and restore the modified settings.

### Expected Result

- Both messages arrive as group MMS from the selected numbers.
- Both new messages appear in the sender's original group conversation. Its earlier history and participant list are preserved.
- Group conversations on the recipients' devices may differ because the sender number changed.

---

## Switching the sending SIM with a saved MMS draft

### Preconditions

- Two MMS-capable SIMs have different numbers. Prepare a small photo supported by both carriers. Record the conversation's original SIM selection.

### Steps

1. Open an individual conversation, select SIM A, enter text and a subject, and attach the photo.
2. Return to the list and reopen the conversation to verify that the draft was saved.
3. Select SIM B. Verify that the draft still contains the text, subject, and photo. Return to the list, reopen the same conversation, and verify that all three parts remain and SIM B is still selected.
4. Send the MMS. On the recipient's device, check the sender number, subject, text, and photo. Restore the conversation's original SIM selection.

### Expected Result

- All three parts of the draft are preserved after reopening, and SIM B remains selected.
- The recipient receives one MMS from SIM B.

---

## Comparing SMS delivery reports on two SIMs

### Preconditions

- Two test SIMs support SMS and delivery reports. Verify that the test setup returns a positive delivery report for a successfully received SMS when a report is requested.
- Both SIM numbers are known, and the recipient's device is accessible.

### Steps

1. Record the original SMS delivery report settings for both SIMs.
2. Enable reports for SIM A and disable them for SIM B. Reopen settings and verify both saved values.
3. Send a short SMS with different text from each SIM. Check the text and sender number of each received SMS.
4. Wait until the established delivery report observation period ends. Check the status of each outgoing SMS and restore the original settings after recording the result, even if the test ends early.

### Expected Result

- The recipient receives each SMS once from its selected SIM's number.
- The SMS sent from SIM A shows `Delivered` after a positive report is received. A `Delivered` status from a requested positive report is not expected for SIM B.
- The absence of `Delivered` alone does not establish that no report was requested. Verify whether a report was requested only when the agreed test setup can show this; record the observed status and any test setup limitations.

---

## Extra Coverage

### Selecting a SIM on the preview screen when forwarding to several recipients

#### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- An SMS is available to forward, and several recipients' devices are accessible. No SIM has previously been selected manually in their conversations.

#### Steps

1. Select the SMS and choose `Forward` in the selected message's menu. Enter multiple-recipient selection mode. When choosing from recent conversations, long-press the first conversation.
2. Select the intended recipients.
3. Tap `Next` to open the preview screen and select a SIM other than the default SMS SIM.
4. Tap `Send Message` once. On each recipient's device, check the text, sender number, and number of received copies. Reopen the original conversation and check the source SMS.

#### Expected Result

- The selected recipients receive the message from the number of the selected SIM.
- No extra copies are sent using the other SIM.
- The source SMS is unchanged.

---

### Restoring the previously selected forwarding SIM after re-enabling it

#### Preconditions

- Two active SIMs have different numbers and can send SMS.
- The preview screen is open for a message being forwarded to multiple recipients.
- Verify in advance that the device retains the preview screen when switching to Android SIM settings and back.

#### Steps

1. On the preview screen, select a SIM other than the default SMS SIM.
2. Disable the selected SIM in Android's `Settings > Network & internet > SIMs` and return to the preview screen.
3. Check the preview without selecting a SIM manually or sending. The SIM selector may be hidden when only one SIM is active.
4. Re-enable the disabled SIM and return to the preview screen.
5. Verify that the original selection has been restored and confirm sending.
6. Check the sender number on the recipients' devices. Restore the initial configuration, including re-enabling the SIM if the test ends early.

#### Expected Result

- The preview remains open when returning from settings on the supported device configuration.
- When the selected SIM is disabled, the other active SIM is used.
- Re-enabling the original SIM restores its selection.
- Recipients receive the message from the originally selected number.

---

### Preserving a draft when disabling and re-enabling the selected SIM

#### Preconditions

- Two active SIMs can send SMS. SIM B is manually selected for the conversation. Save a text draft, reopen the conversation, and check its contents.

#### Steps

1. Disable SIM B in Android SIM settings and return to the conversation without sending.
2. Verify that the draft text is unchanged. Record whether the SIM selector is available with only one active subscription.
3. Re-enable SIM B, return to the same conversation, and wait for both SIMs to become available.
4. Verify that the original draft text is still present.
5. Explicitly select SIM B if necessary, send the saved text once, and check receipt and the sender number. Restore the original SIM selection after the test; if the test ends early, re-enable SIM B.

#### Expected Result

- Disabling and re-enabling the SIM does not change the draft.
- After SIM B is restored and selected, the recipient receives the saved text once from SIM B's number.

---

### Sending the first SMS with no default SMS SIM set in Android

#### Preconditions

- Two active test SIMs have different known numbers and can send SMS. No conversation exists for the recipient.
- Android settings allow the default SMS SIM to be left unset. Record the original setting and the SIM names or slot numbers.

#### Steps

1. Clear the default SMS SIM selection in Android settings. Verify separately that no default is set.
2. Return to Messaging and start a conversation with the recipient number without manually selecting a SIM. Before entering text, check which active SIM is selected.
3. Enter a short text, check the selected SIM again, and send once without switching SIMs manually.
4. Check the message status in Messaging. On the recipient's device, verify the sender number and exact text.
5. Return to the conversation list, reopen the conversation, and compare the outgoing message with the received copy. Restore the original default SMS SIM setting.

#### Expected Result

- With no system default or previous conversation selection, Messaging selects one active SIM. The selector clearly identifies it.
- The SMS is sent using the displayed SIM. The recipient receives the exact text once, and the local conversation has one matching outgoing message.

---

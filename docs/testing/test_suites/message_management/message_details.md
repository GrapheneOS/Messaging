# Message Details

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Viewing details of incoming and outgoing SMS

### Preconditions

- The conversation contains a received SMS and a successfully sent SMS with different known text. Use the English app interface.
- The phone numbers of both devices are known. Record the actual send and receipt times when preparing the messages.
- For the SIM label variant, prepare messages sent or received through each active SIM and verify in advance which SIM each message used.

### Steps

1. Long-press beside the received SMS, outside the selectable text. Select `View details` from the selection overflow menu.
2. Verify that the preview matches the received SMS, `From` contains the sender's number, and `Type` is `Text message`.
3. Compare `Received` and, if shown, `Sent` with the recorded times to the precision displayed.
4. Return to the conversation. Long-press beside the successfully sent SMS and select `View details` in the selection overflow menu.
5. Verify that the preview matches the sent SMS, `To` contains the recipient's number, and `Type` is `Text message`.
6. Compare `Sent` with the recorded send time to the precision displayed. Verify that `Received` is absent.
7. With at least two SIMs active, open the details of each prepared message associated with a known SIM. Verify that the label shows the name or slot of the SIM used to send or receive it. Disable the test SIM or switch to a prepared configuration with one active SIM and reopen the original message's details. Restore the SIM and the original settings.

### Expected Result

- Incoming SMS details show the correct sender; outgoing SMS details show the correct recipient.
- `Type` is `Text message` for both messages.
- The incoming SMS has `Received`, and `Sent` if the sender's timestamp is available. A successfully sent SMS has `Sent` but not `Received`.
- The preview matches the selected message.
- With at least two active SIMs, messages associated with an active SIM show its name or, if unnamed, its slot. The label is absent for an inactive SIM or when fewer than two SIMs are active. The message, text, and time remain unchanged.

---

## Clearing message selection after viewing details

### Preconditions

- A conversation contains at least two SMS messages with different text. Message selection mode is not active.

### Steps

1. Long-press beside one SMS and select `View details` from the selection overflow menu.
2. Return to the conversation. Verify that no SMS is selected and the regular conversation toolbar is visible.
3. Long-press beside another SMS and verify that the selection toolbar shows 1.

### Expected Result

- The first selection is cleared.
- Only the last selected message remains selected, and the count is 1.

---

## Copying the sender's number and receipt time from SMS details

### Preconditions

- The conversation contains a received SMS from a saved contact. Record the sender's number, SMS text, and receipt time shown in its details.
- Use an empty editor field for each paste.

### Steps

1. Long-press beside the SMS to select it and select `View details` from the selection overflow menu.
2. Note the number in `From`. Long-press the row to copy it and paste it into an empty editor field.
3. Verify that the pasted number matches the recorded number.
4. Return to the details screen, long-press the `Received` row to copy the receipt time, and paste into a different empty field. Verify that it matches the displayed value.
5. Return to the details screen and use Android Back to return to the conversation. Verify that the original SMS is unchanged.

### Expected Result

- The pasted number and time match `From` and `Received`.
- The original SMS is unchanged.

---

## Viewing details of received SMS and MMS

### Preconditions

- The conversation contains a received SMS and a fully downloaded incoming MMS with a known photo. Use the English app interface.

### Steps

1. Long-press beside the SMS, then select `View details` from the selection overflow menu.
2. Verify that `Type` is `Text message` and that `Priority` and `Size` are absent.
3. Return to the conversation. Long-press beside the MMS and select `View details` from the selection overflow menu.
4. Verify that `Type` is `Multimedia message`, `Priority` is displayed, and the preview shows the original photo. If `Size` is displayed, verify that it contains a number and a unit.

### Expected Result

- `Type` is `Text message` for SMS and `Multimedia message` for MMS.
- The MMS shows a value and unit under `Size` when its size is available.
- The MMS shows `Priority`; the SMS shows neither `Priority` nor `Size`. The MMS preview shows the photo from the selected message.

---

## Viewing details of an SMS that failed to send

### Preconditions

- Use the English app interface and an active SIM that supports SMS. Prepare a condition that causes a final send failure and does not cause the message to resend automatically when the network recovers. Record the text and recipient's number.

### Steps

1. Send an SMS with unique text under the prepared failure condition and wait for a final send failure.
2. Long-press beside the failed SMS and select `View details` from the selection overflow menu.
3. Verify that the preview matches the failed SMS, `Type` is `Text message`, the recipient is correct, and `Sent` and `Received` are absent.
4. Return to the conversation and verify that the SMS still shows a send failure. Do not tap it to retry.

### Expected Result

- The preview matches the SMS from step 1 and `Type` is `Text message`.
- The correct recipient is shown. Neither `Sent` nor `Received` is shown.
- The message stays in the failed state until it is retried or its state otherwise changes.

---

## Checking the sender and recipients in group MMS details

### Preconditions

- The device Owner profile can send and receive group MMS. Use a group conversation with two other participants and known phone numbers for all three devices.

### Steps

1. Receive a group MMS from one participant. If needed, tap `Tap to download` and wait for the download to finish.
2. Long-press beside the received MMS and select `View details` from the selection overflow menu.
3. Note the values of `From`, `To`, and `Type`.
4. Verify the sender, recipients, and MMS type against Expected Result.
5. Return to the conversation. Send a group MMS from the device under test and wait for it to send successfully.
6. Long-press beside the sent MMS and select `View details` from the selection overflow menu.
7. Compare `Type` and the numbers in `To` with the known group participants.

### Expected Result

- For the incoming MMS, `From` shows the sender's number and `To` shows the numbers of the device under test and the other participant when the app knows those numbers. The sender is not included in `To`.
- For the outgoing MMS, `To` lists the other group participants' numbers and excludes the device under test.
- `Type` shows `Multimedia message` in English, or its localized equivalent, for both MMS messages.

---

## Reopening SMS details after a successful retry

### Preconditions

- Use the English app interface. A one-to-one conversation has an SMS with a final send failure and another message with different text. Prepare a failure condition with no automatic retry and a way to restore SMS sending. Record the latest messages on both devices and the first send attempt time.
- For the order variant, be able to send a separate control SMS after the first failure but before retrying the failed SMS manually. Space the actions far enough apart for the times to be distinguishable in the interface.

### Steps

1. Long-press beside the failed SMS to select it.
2. Open the selection overflow menu and select `View details`.
3. Verify that the details show the selected SMS text and correct recipient, with no send or receipt time.
4. Return to the conversation and restore SMS sending. If the message is still failed and can be retried manually, select it, tap `Send`, and record the retry time.
5. After the SMS sends successfully, verify its exact text on the recipient's device. Reselect the same outgoing SMS and open `View details` from the selection overflow menu. Check the preview, recipient, type, and time. Compare `Sent` with the retry time to the precision displayed. Verify that you are checking the original row, not a new message.
6. Return to the conversation. Verify that the control message is unchanged and that the recipient received exactly one copy of the retried SMS.
7. For the order variant, cause the first SMS to fail, send a separate control SMS successfully, and then retry the first SMS.
8. Compare the messages' order and individual timestamps. If available, select each message to see its time.

### Expected Result

- Before retrying, details show the correct preview and recipient without `Sent` or `Received`.
- After a successful retry, details show the same text and recipient, `Text message`, and a `Sent` value matching the retry time to the precision displayed. `Received` is absent.
- The control message remains unchanged and no unintended duplicates appear.
- In the order variant, an SMS below the control message does not show an earlier time. A shared group timestamp does not count as an individual SMS timestamp.

---

## Extra Coverage

### Copying recipients and size from MMS details

#### Preconditions

- The conversation contains a fully downloaded group MMS whose details show distinct values in `To`, `Size`, and `Priority`. Record the initial clipboard contents.

#### Steps

1. Long-press beside the MMS to select it and choose `View details` from the selection overflow menu.
2. Note the `To` value. Long-press its row to copy the recipients and paste them into an editor.
3. Verify that the list matches the recorded value, including its separators.
4. Return to the details screen. Note the `Size` value, long-press its row to copy it, and paste into a separate empty field.
5. Verify that the size and unit match the recorded value.
6. Return to details, long-press `Type`, and paste the clipboard contents into the editor. Verify that the previously copied size is unchanged.
7. Return to details, long-press `Priority`, and paste the clipboard contents into another empty field.
8. Verify that the previously copied size is pasted unchanged.

#### Expected Result

- The copied recipient list matches `To`, including separators.
- The copied size matches `Size`, including its unit.
- Long-pressing `Type` or `Priority` does not copy those rows. The clipboard retains the previously copied size.

---

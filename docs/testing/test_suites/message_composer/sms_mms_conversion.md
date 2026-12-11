# Sms Mms Conversion

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Message type when the subject contains only spaces

### Preconditions

- A one-to-one conversation with a phone number is open and has an active SIM and an empty compose field. Prepare short text that can be sent as SMS.

### Steps

1. Enter the short text, wait for the compose field to update, and verify that the `MMS` indicator is absent.
2. Select `Show subject field` from the conversation overflow menu.
3. Enter three spaces in the `Subject` dialog and tap `OK`. Wait for the compose field to update. Verify that neither the subject chip nor the `MMS` indicator is visible.
4. Select `Show subject field` again, enter a nonempty subject instead of spaces, and tap `OK`. Verify that the subject chip and `MMS` indicator appear.
5. Tap the X on the subject chip (`Delete subject`).
6. Wait for the field to update. Verify that the chip and indicator disappear while the message text remains.

### Expected Result

- A subject with only spaces produces no subject chip or `MMS` indicator.
- A nonempty subject appears on the chip and causes the `MMS` indicator to appear.
- Deleting the subject removes the chip and the `MMS` indicator without changing the message text.

---

## Sending a short message as MMS by adding a subject

### Preconditions

- A one-to-one conversation is open with an empty compose field. The selected SIM can send MMS. The recipient's device is available and can receive MMS.
- Prepare short text that remains SMS without a subject.

### Steps

1. Enter the prepared text.
2. From the conversation overflow menu, select `Show subject field`. Enter a subject in the `Subject` dialog and tap `OK`.
3. Verify that the `MMS` indicator and a chip with the entered subject appear.
4. Tap the X on the subject chip (`Delete subject`). Wait for the `MMS` indicator to disappear and verify that the message text is unchanged.
5. Select `Show subject field` again from the conversation overflow menu, enter the subject, and tap `OK`.
6. Wait for the `MMS` indicator to appear, then tap the send button.
7. Open the MMS on the recipient's device and verify that its subject and text match what you entered.

### Expected Result

- A nonempty subject makes the `MMS` indicator appear. Removing it clears the indicator without changing the text.
- The recipient receives one MMS with the entered subject and text.

---

## Preserving the subject while editing text and removing a photo

### Preconditions

- A one-to-one conversation is open with an empty compose field. Prepare one supported photo and two different short texts that can be sent as SMS without a subject or attachments.

### Steps

1. Enter the first text, select `Show subject field` from the overflow menu, enter a subject, and tap `OK`. Add the photo and wait for it to finish processing.
2. Replace the entire message text with the second text.
3. Remove the photo from the draft.
4. Return to the list and reopen the conversation. Verify that the new text and original subject remain, there are no attachments, and the `MMS` indicator is visible.
5. Send the MMS. On the recipient's device, verify that it contains the new text and original subject, without the photo.

### Expected Result

- The original subject and new text are preserved, with no attachments.
- The message remains an MMS.
- The recipient receives an MMS containing only the new text and original subject.

---

## Canceling changes to an existing MMS subject

### Preconditions

- A one-to-one conversation is open with short text and a nonempty subject. The subject is long enough to be cut off on the chip but is fully visible in the edit dialog. Record the full subject and message text.

### Steps

1. Verify that the chip shows the beginning of the subject and an ellipsis. Tap the chip and compare the full subject in the dialog with the recorded text.
2. Replace the subject with different text and tap `Cancel`.
3. Verify that the chip shows the original subject, the message text is unchanged, and the `MMS` indicator remains.
4. Tap the subject chip again. Verify that the dialog shows the full original subject and tap `Cancel`.

### Expected Result

- The chip shows the start of the long subject and an ellipsis. The dialog shows the full subject, including its ending. `Cancel` preserves the original subject.
- The draft remains an MMS with its original text. No message is sent.

---

## Message type while adding and removing photos

### Preconditions

- A one-to-one conversation with a phone number is open. Prepare short text that can be sent as SMS with the selected SIM and two different photos that can be sent together in one MMS. The draft has no text, subject, or attachments.

### Steps

1. Enter the short text and verify that the `MMS` indicator is absent.
2. Add the first photo. Wait for it to finish processing and verify that the `MMS` indicator appears.
3. Add the second photo. Wait for it to finish processing and verify that both photos are visible and the `MMS` indicator remains.
4. Remove the first photo. Verify that the second photo and original text remain and that the `MMS` indicator is still visible.
5. Remove the last photo, wait for the field to update, and verify that the text is unchanged and the `MMS` indicator disappears. Do not send the message.

### Expected Result

- Adding the first photo changes the message type to MMS. It remains MMS as long as at least one photo is attached.
- Removing the last photo changes the type back to SMS. The original text is preserved and no message is sent.

---

## Switching between SMS and MMS when the text length changes

### Preconditions

- The one-to-one conversation has no subject or attachments. The SMS-to-MMS threshold for the selected SIM is known separately for Latin and Cyrillic text.

### Steps

1. Enter text shorter than the threshold and verify that the `MMS` indicator is absent.
2. Increase the text to the maximum length that stays SMS and verify that the indicator is absent.
3. Add one character to reach the first length above the threshold. Verify that the `MMS` indicator appears.
4. Delete that character and verify that the indicator disappears.
5. Repeat with the other encoding and its threshold.

### Expected Result

- The `MMS` indicator appears above the SMS threshold and disappears when the text returns to a supported SMS length.
- Only the specified edits change the text. No message is sent.

---

## Keeping a message as MMS while the subject, attachment, or text length requires it

### Preconditions

- A one-to-one conversation with one phone-number recipient, not an email address, is open with an empty draft. The SMS-to-MMS text length threshold is known for the selected SIM. Prepare short SMS text, long text that requires MMS, a nonempty subject, and a supported photo.

### Steps

1. Enter the short text and verify that the `MMS` indicator is absent.
2. Add a subject and verify that the `MMS` indicator appears.
3. Add the photo. Verify that the text, subject, and photo are visible and the `MMS` indicator remains.
4. Tap the X (`Delete subject`) to remove the subject. Verify that the `MMS` indicator remains.
5. Remove the photo. Verify that the `MMS` indicator disappears and the text is unchanged.
6. Add the subject again. Verify that the `MMS` indicator appears.
7. Add the photo and remove the subject. Verify that the `MMS` indicator remains.
8. Replace the short text with the long text. Remove the photo and verify that the `MMS` indicator and long text remain.
9. Replace the long text with the original short text. Verify that the `MMS` indicator disappears and that there is no subject or attachment. Do not send the message.

### Expected Result

- The message remains MMS as long as it has a subject, an attachment, or text long enough to require MMS.
- Removing both the subject and photo leaves the short text as SMS. Adding the subject again changes it to MMS.
- Once all MMS conditions are removed, the short text remains without the `MMS` indicator.

---

## Clearing a subject with Cancel and OK

### Preconditions

- A one-to-one conversation with a phone number and an available compose field is open. Enter short text that can be sent as SMS without a subject and add a nonempty subject. Do not attach anything.

### Steps

1. Tap the subject chip to open the dialog. Tap the X in the subject field (`Delete subject`) and verify that the subject field is empty.
2. Tap `Cancel`. Wait for the compose field to update and verify that the original subject, message text, and `MMS` indicator remain.
3. Reopen the subject dialog, tap the same clear button, and tap `OK`.
4. Wait for the compose field to update. Verify that the text is unchanged and the subject chip and `MMS` indicator disappear. Do not send the message.

### Expected Result

- `Cancel` discards the unconfirmed change. The original subject is preserved and the message remains an MMS.
- `OK` confirms the empty subject. The subject chip and `MMS` indicator disappear, and the message text is unchanged.

---

## Extra Coverage

### Restoring different types of drafts after a reboot

#### Preconditions

- Use two one-to-one conversations with phone-number recipients and existing history. The first has an empty compose field and its recipient's device is available. The second has a separate saved text draft. The selected SIM supports SMS and MMS. Prepare short text that remains SMS without a subject or attachments and photos that can be sent together in one MMS. Record the text, subject, and attachments for each variant, and the second conversation's draft. Use the same recipient device for every variant.

#### Test Data

- Text only; text and subject; photos without text; text, subject, and photos.

#### Steps

1. Create a draft in the first conversation using the first variant.
2. Return to the list and reopen the first conversation to verify that the draft is saved. Return to the list, reboot the device, and unlock it.
3. Open Messaging and check both conversations in turn. Verify that both drafts match the recorded contents. In the first conversation, verify that the `MMS` indicator is absent for the text-only variant and visible for any variant with a subject or photos.
4. Return to the list and open the first conversation. Send the restored draft. On the recipient's device, verify that one message arrives with exactly the text, subject, and photos for that variant. Verify that the first conversation's compose field is empty after sending.
5. Repeat for the remaining variants without changing the second conversation's draft.

#### Expected Result

- The text, subject, and photos are restored after reboot according to the variant. The `MMS` indicator is absent for text only and visible for all other variants.
- The draft in the second conversation is unchanged.
- The recipient receives only the text, subject, and photos specified for the variant. The compose field is empty after sending.

---

### Switching between SMS and MMS during rapid edits near the length threshold

#### Preconditions

- A one-to-one conversation is open and the SMS-to-MMS threshold for its selected SIM is known. Prepare the longest text that remains SMS and one character that would make it MMS. No subject, attachments, or other conditions require MMS.

#### Steps

1. Enter the longest text that can stay SMS. Wait for the compose field to update and verify that the `MMS` indicator is absent.
2. Quickly add and remove the prepared character several times without waiting for an update after each edit. Finish with text at the maximum SMS length.
3. Wait for the compose field to update. Verify that the text matches the last edit and the `MMS` indicator is absent.
4. Repeat the rapid edits, this time ending with text one character longer than the SMS maximum.
5. Wait for the update and verify that the text is preserved and the `MMS` indicator is displayed.

#### Expected Result

- The final state matches the last edit: the indicator is absent at the maximum SMS length and present above it. The last edit determines the indicator without changing the text.
- No message is sent.

---

### Checking the message type for an email recipient

#### Preconditions

- Prepare a valid test email address that is not saved in Contacts. The device has an active SIM. Use a configuration that supports email recipients but has no SMS-to-email gateway configured. Do not send a message.

#### Steps

1. Open the new conversation screen, enter the full email address, and wait for the search to finish.
2. If the address can be selected, select it, open conversation settings, and verify that the recipient details show the entered address. Do not continue if the conversation could not be opened.
3. Return to the conversation and enter short nonempty text with no subject or attachments. Wait for the compose field to update and verify that the `MMS` indicator is visible in this configuration.

#### Expected Result

- A supported email address can be selected, and the opened conversation's recipient matches the entered address.
- In the configuration without an SMS-to-email gateway, the `MMS` indicator is shown. Email delivery is not tested.

---

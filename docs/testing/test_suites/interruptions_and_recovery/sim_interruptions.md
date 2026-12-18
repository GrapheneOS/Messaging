# Sim Interruptions

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Preserving sent SMS details after disabling a SIM

### Preconditions

- Two active SIMs have different numbers and can send and receive SMS. A conversation is available with a recipient whose device can be checked.
- Record both SIMs' original states and the default SMS SIM. Restore them after the check, even if it ends early.

### Steps

1. Send a text SMS from the first SIM.
2. Verify on the recipient's device that it came from the first number.
3. Before disabling the SIM, open the selected SMS's details from its menu. Record the successful send status and the SIM information in `Message details`.
4. Disable the first SIM in Android settings.
5. Open the conversation, long-press the sent SMS and select `View details` from the menu.
6. Verify the original text, time, recipient and send status.
7. Close the details screen and exit selection mode if active. Send a new SMS with different text from the active SIM.
8. Verify on the recipient's device that the new SMS came from the second number.
9. Enable the first SIM again. When both are active, reopen `Message details` for both SMS messages and compare their SIM information with the sender numbers on the recipient's device.

### Expected Result

- The original SMS keeps its text, time, recipient and successful send status. SIM information may be hidden while only one SIM is active.
- Once both SIMs are active again, each SMS's details identify the SIM used to send it rather than the SIM selected for new messages.
- The new SMS is sent from the remaining active SIM.
- The history contains separate message entries.

---

## Retrying a failed MMS after selecting another SIM for new messages

### Preconditions

- Two active SIMs have different numbers. The recipient's device can identify the sender's number for a photo MMS. Messaging is the default SMS app. Both SIMs can send MMS after connectivity is restored.
- The test setup can produce a final send failure on the first SIM and confirm that attempt did not deliver the MMS. Record the initial SIM and connectivity settings and restore them after the check, even if interrupted.

### Steps

1. Select the first SIM in the conversation and send an MMS with a photo and text.
2. Wait for final failure, independently confirm non-delivery and record which entry failed.
3. Restore MMS connectivity.
4. Select the second SIM in the same conversation, enter different text and leave it in the draft.
5. Verify that the original MMS is still unsent and can be retried.
6. Long-press the original MMS. Tap `Send` once in the selection toolbar, not in the composer. Within the agreed window, verify that the original entry changes to sent and that the draft text is unchanged. On the recipient's device, compare the sender's number, text and photo.

### Expected Result

- The MMS is retried from the first number even though the second SIM is selected for new messages. The original entry changes to sent. The recipient receives exactly one MMS with the original text and photo.
- The draft text remains in the composer and is not added as a separate outgoing entry.

---

## Extra Coverage

### Disabling a SIM during an MMS send or download

#### Preconditions

- Two SIMs with different numbers are active. Record their initial states and the default SMS SIM. Restore them after the check even if it ends early. In the send variant, explicitly select one SIM; in the download variant, receive a one-to-one MMS with test content on that SIM.
- Android allows the applicable SIM to be disabled. The test setup can independently confirm an active operation, not just a pending retry. For the download SIM check, the setup must also identify the SIM that received the notification and the SIM used for each download request.

#### Steps

1. Start the selected operation and confirm that it is active. Disable the applicable SIM in Android settings before the operation finishes. Record the local status and, for sending, whether the message was delivered and which sender number was used.
2. Re-enable the same SIM. Observe whether the operation resumes automatically within the agreed window. Retry sending only after confirmed non-delivery; retry downloading only if it did not complete and retry is available. Compare the content, history entry and recipient with the original data. For the download SIM check, record the SIM that received the notification and the SIM used for each download request before and after recovery. Record any differences for review. Restore the original SIM configuration.

#### Expected Result

- The status matches the actual send or download result. The message remains in the original conversation with its original content. A successful download restores the correct MMS once.
- If another SIM was used to send, record the sender number and compare it with the agreed product behavior. A switch to another SIM does not establish that the behavior is correct.

---

### Changing the default SMS SIM after an MMS send request is accepted

#### Preconditions

- Two test SIMs with different numbers are active. Record the original default SMS SIM. The test setup or carrier records can confirm that an MMS request from the explicitly selected first SIM was accepted while its final result remains unknown.

#### Steps

1. Select the first SIM in a conversation and send a distinct photo MMS. Confirm that the send request was accepted for the first SIM before changing the setting.
2. In Android settings, select the second SIM as the default SMS SIM. Wait for the original request to finish within the agreed window. If success is confirmed, verify that the recipient received one MMS from the first number and that Messaging shows one entry with the sent photo. Restore the original default SMS SIM.

#### Expected Result

- If the accepted request succeeds, the history contains one entry and the recipient receives one MMS from the first number. Changing the default SMS SIM does not itself start another send.

---

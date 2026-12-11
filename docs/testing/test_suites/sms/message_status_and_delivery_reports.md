# Message Status And Delivery Reports

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Disabling SMS delivery reports after sending the first SMS

### Preconditions

- A SIM is active. With one active SIM, its settings are available in `Settings > Advanced`.
- The carrier supports SMS delivery reports, and `SMS delivery reports` is enabled. Prepare two conversations using the same SIM and establish an observation period for reports.

### Steps

1. Send an SMS in the first conversation. Check its text on the recipient's device and check for `Delivered` within the observation period.
2. Record the result even if no report arrives.
3. Return to the main list. With one active SIM, open `Settings > Advanced`. With several active SIMs, open `Settings` and choose the relevant SIM.
4. Turn off `SMS delivery reports`.
5. Return to the list and open the second conversation. Send a different SMS using the same SIM and verify receipt.
6. Within the observation period, open both conversations and check the status under each outgoing SMS.
7. Restore the original `SMS delivery reports` setting, even if the test ends early.

### Expected Result

- The first SMS retains `Delivered` if the report arrived before the setting was disabled. Status retention can only be checked when that original report was received.
- The second SMS reaches the recipient, but `Delivered` does not appear during the established observation period.

---

## Preserving an earlier SMS's sent status when a later SMS fails

### Preconditions

- An SMS conversation with an accessible recipient device is available. Prepare two different texts.
- Use a non-emergency number and a configuration that can produce a final send failure when all SMS transport options are unavailable.

### Steps

1. Send an SMS and wait for it to be sent successfully.
2. Turn on airplane mode and turn off Wi-Fi and any other available SMS transport options. Send a second SMS with different text.
3. Within the observation period, wait for `Not sent. Tap to try again.` on the second SMS. Verify that the first SMS is not marked as failed. On the recipient's device, verify that the first SMS arrived and the second did not.
4. Restore the original connectivity settings. If the second SMS is still marked as failed, select it and tap `Send` once.
5. Verify that the first SMS is still marked as sent, the second sends after retrying, and the recipient receives each SMS exactly once.

### Expected Result

- The first SMS remains successfully sent.
- The failure affects only the second SMS.
- After a successful retry, the recipient receives each SMS exactly once.

---

## Opening a failed SMS from its notification

### Preconditions

- Messaging notifications and the Alerts channel are enabled, and the app is in English. Several inactive conversations are available. There are no other unseen send or download failures. Use a recipient whose device is accessible to verify delivery.
- The setup can produce a final SMS send failure after Messaging moves to the background. Record the original network settings and restore them after the test, even if it ends early.

### Steps

1. Disable available SMS transport options, send an SMS with unique text, and put Messaging in the background immediately, before a final failure appears.
2. Within the observation period, verify that one `Message not sent` notification appears with the correct conversation name and SMS text. Expand the notification if needed and check for `Try again`. If a time is shown, compare it with the failed SMS time in the conversation, allowing for display precision.
3. Tap the notification itself, not its retry action. Check the opened conversation and failed SMS.
4. Before restoring connectivity, check whether the notification is still present after opening the conversation. Restore the original network settings. If the SMS is still unsent, long-press to select it and tap `Send` once on the selection toolbar. Check the exact text on the recipient's device, the notification shade, and that the conversation has no second copy of the SMS. Do not retry while the previous delivery outcome is unknown.

### Expected Result

- The notification opens the correct conversation with the failed SMS. Retrying sends it to the correct recipient.
- The notification is gone after the conversation is opened and the retry succeeds. Record whether opening the conversation alone cleared it.
- The notification uses the Alerts channel, shows the correct conversation and text, and offers a retry action. If a time is shown, it matches the recorded message time. Checking that the notification offers a retry is separate from retrying in the conversation; do not trigger the notification's retry action in this test.

---

## Extra Coverage

### Checking available actions before and after retrying a failed SMS

#### Preconditions

- The conversation contains a successfully sent SMS.
- The test setup can produce a final SMS send failure when all transport options are unavailable.

#### Steps

1. Disable cellular service, Wi-Fi, and any other available SMS transport options.
2. Send a text SMS and wait for the final `Not sent. Tap to try again.` error, not the intermediate `Sending…` or `Failed` state while an automatic retry is pending.
3. While the error is visible, tap the empty area next to the failed SMS, outside the text and other messages. Verify that the SMS is not selected and no retry starts. Long-press the same area to select it. Check all actions, including the menu, and verify that only this SMS is selected and no retry starts. Clear the selection.
4. Restore cellular service. If the SMS is still unsent, select it and choose `Send`.
5. After the recipient receives the SMS, select the retried message again and check its actions. Choose `Forward` from the selected message's menu to forward it to another recipient.

#### Expected Result

- Tapping next to the failed SMS neither selects it nor retries sending. Long-pressing selects only that SMS without retrying. `Copy text`, `Send`, `Delete`, and `View details` are available; `Forward`, `Share`, `Download`, and `Save attachment` are absent.
- After successful sending, forwarding and `Share` are available.
- The forwarded message reaches the intended recipient, and the original SMS is unchanged.

---

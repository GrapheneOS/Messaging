# Sim Selection

## Sending using the selected SIM instead of the default SIM

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- One SIM is selected as the default for SMS in system settings.

### Steps

1. Open a conversation and select the other SIM before sending.
2. Send an SMS and check the sender's number on the recipient's device.
3. Close and reopen the conversation.
4. In another conversation, explicitly select the default SIM, then change the system default SIM and check sending in both conversations.

### Expected Result

- The SMS is sent using the manually selected SIM even if the system default SIM is different.
- The selection is preserved when the conversation is reopened.
- Changing the system default SIM does not override the explicit selection in either conversation.

---

## Independent SIM selection in different conversations

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Several conversations with available recipients exist.

### Steps

1. Select one SIM in one conversation and the other SIM in another conversation.
2. Switch between the conversations and check the selected SIM.
3. Send an SMS from each conversation and check the sender's number on the recipients' devices.

### Expected Result

- Each conversation retains its own SIM selection.
- Messages are sent from the numbers selected in the corresponding conversations.

---

## Manually switching SIMs with a saved draft

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- A conversation is open, and one SIM is selected.

### Steps

1. Enter message text.
2. Switch to the other SIM using the SIM selector in the conversation.
3. Return to the conversation list and reopen this conversation.
4. Send an SMS and check the sender's number.

### Expected Result

- The text is preserved when switching SIMs and reopening the conversation.
- The SMS is sent using the selected SIM.

---

## Group MMS with independent SIM settings

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Both SIMs support group MMS, and their own phone numbers are available.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Under `Group messaging`, select `Send a single MMS to all recipients` for one SIM and individual SMS mode for the other.
3. In the group conversation, select the SIM with group mode enabled and send a message.
4. Select the other SIM and send a new message.
5. Check delivery on the recipients' devices.

### Expected Result

- Recipients receive a group MMS from the SIM with group mode enabled.
- Recipients receive separate SMS messages from the other SIM.
- The sender's numbers match the selected SIMs.

---

## Independent Auto-retrieve settings for incoming MMS on different SIMs

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Both SIMs support receiving MMS, and the device is not roaming. Perform the test in the Owner profile.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Enable `Auto-retrieve` for one SIM and disable it for the other.
3. Receive an MMS on each number. Use different photos.
4. Wait for the MMS on the SIM with the setting enabled to download automatically.
5. Manually download the MMS on the other SIM using `Download`.

### Expected Result

- Only the MMS on the SIM with `Auto-retrieve` enabled downloads automatically.
- The second MMS remains pending until manually downloaded.
- Both messages contain their corresponding photos, without duplicates.

---

## Changing the selected SIM in conversation settings

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Several conversations use the same SIM. One contains a saved text draft.

### Steps

1. Open the settings of the conversation containing the draft.
2. Tap `Switch SIMs` and select the other SIM.
3. Return to the conversation, check the SIM selection and text, and send an SMS.
4. Open another conversation and check its selected SIM.

### Expected Result

- The SIM selection in the conversation containing the draft is updated, and the text is preserved until sending.
- The SMS is sent using the SIM selected in settings.
- The SIM selection in the other conversation is unchanged.

---

## Sending the first message using the SIM selected during conversation creation

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- One SIM is the default for SMS, and a number without an existing conversation is available.

### Steps

1. Open the new conversation screen.
2. Before confirming the recipient, select a SIM other than the system default SIM.
3. Select the recipient and confirm conversation creation.
4. Send an SMS and check the sender's number on the recipient's device.

### Expected Result

- The first message is sent using the selected SIM rather than the system default SIM.
- One conversation with the selected recipient is created.

---

## Selecting a SIM when forwarding to multiple recipients on the Review screen

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- An SMS is available to forward, and several recipients are available. No SIM has been manually selected in their conversations.

### Steps

1. Use `Forward` on the message and select several recipients.
2. Open `Review` and select a SIM other than the system default SIM.
3. Confirm sending and check the sender's numbers on the recipients' devices.

### Expected Result

- The selected recipients receive the forwarded message from the selected SIM.
- Sending is not duplicated using the other SIM.
- The original message remains unchanged.

---

## Preserving selected SIMs in different conversations after restarting

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Different SIMs have been manually selected in different conversations.

### Steps

1. Close Messaging and reboot the device.
2. Open the conversations and check the selected SIMs.
3. Send an SMS from each conversation and verify the sender's number on the recipients' devices.

### Expected Result

- Each conversation retains the SIM selection made before rebooting.
- Sending uses the corresponding number.

---

## Restoring the selected SIM in Review after disabling it

### Preconditions

- Two SIM cards with different numbers are active; SMS sending is available on both.
- The `Review` screen is open while forwarding a message to multiple recipients.
- The `Review` screen remains accessible after opening system SIM settings.

### Steps

1. On the `Review` screen, select a SIM other than the default SIM.
2. Disable the selected SIM in system settings under `Settings > Network & internet > SIMs` and return to `Review`.
3. Check the available SIM without manually changing the selection.
4. Enable the previously disabled SIM and return to `Review`.
5. Check the selection and confirm sending.
6. Check the sender's number on the recipients' devices.

### Expected Result

- While the selected SIM is disabled, the other active SIM is available.
- After re-enabling the original SIM, the original selection is restored.
- Recipients receive the message from the originally selected number.

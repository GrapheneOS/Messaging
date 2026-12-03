# Sim Changes

## Selecting another SIM after disabling the conversation's SIM

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- The conversation uses a SIM other than the system default SIM.

### Steps

1. Enter message text.
2. Disable the selected SIM in system settings under `Settings > Network & internet > SIMs`.
3. Return to the conversation and check the SIM selection and draft.
4. Send an SMS.

### Expected Result

- The draft is preserved.
- The unavailable SIM is not used for sending; the available default SIM is selected.
- The recipient receives the SMS from the number of the available SIM.

---

## Changing the default SIM before sending to a new recipient

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Available numbers without existing conversations are available. One SIM is set as the system default for SMS.

### Steps

1. Create a conversation with a new number, do not select a SIM manually, and send an SMS.
2. In system settings under `Settings > Network & internet > SIMs`, change the default SIM for SMS (the option may vary by OS).
3. Create a conversation with another new number, do not select a SIM manually, and send an SMS.
4. Check the sender's number on the recipients' devices.

### Expected Result

- The first SMS is sent using the original default SIM.
- The second SMS from the new conversation is sent using the new system default SIM.

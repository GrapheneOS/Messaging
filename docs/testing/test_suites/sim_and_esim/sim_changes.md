# Sim Changes

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Switching to another SIM after disabling the SIM selected for a conversation

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- Record both SIMs' initial states, the default SMS SIM, and the SIM selected for the conversation. In the test conversation, manually select the active SIM that is not the default for SMS and verify that the selection takes effect.

### Steps

1. Enter the message text.
2. Disable the selected SIM in Android's `Settings > Network & internet > SIMs`.
3. Return to the conversation.
4. Wait for the active SIM information to refresh. Check the draft text and the displayed SIM. Do not switch SIMs manually before the next step.
5. Send the SMS once. Check its final status, and check the text and sender number on the recipient's device. Record any failure or attempt to use the disabled SIM before taking recovery action.
6. Re-enable the disabled SIM and restore the original default SMS SIM and the conversation's original SIM selection, even if the test ends early.

### Expected Result

- The draft is preserved.
- Messaging does not use the disabled SIM to send the message. It selects the available default SMS SIM instead.
- The recipient receives the SMS from the number of the remaining active SIM.

---

## Changing the default SMS SIM before sending to a new recipient

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- Two recipient numbers have no existing conversations. SIM A is the default for SMS in Android.

### Steps

1. Start a conversation with the first new number and send an SMS without selecting a SIM manually.
2. In Android's `Settings > Network & internet > SIMs`, change the default SMS SIM. The option may vary by OS.
3. Return to Messaging and open the main conversation list. Start a conversation with the second new number and send an SMS without selecting a SIM manually.
4. Check the sender numbers on the recipients' devices. Restore SIM A as the default SMS SIM.

### Expected Result

- The first SMS uses the original default SMS SIM.
- The SMS in the second new conversation uses the new default SMS SIM.

---

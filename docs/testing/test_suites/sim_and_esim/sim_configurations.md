# Sim Configurations

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Sending and receiving SMS with either SIM active on its own

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS. Record both SIMs' states, their phone numbers, and the default SMS SIM.
- A test conversation is available, and the recipient's device is accessible.

### Steps

1. In Android settings, disable one SIM and leave the other active.
2. Open the test conversation, check the available SIM, send one SMS, and receive a reply at the active number. If an error occurs, record it before changing the SIM configuration.
3. Enable the disabled SIM and disable the SIM used in the previous step.
4. Send another SMS with different text. Check its status and the sender number on the recipient's device. Receive a reply at the newly active number and compare the two replies. Restore the original SIM configuration and default SMS SIM.

### Expected Result

- Each SMS is sent using the sole active SIM.
- The recipient sees the corresponding sender number.
- Each reply appears once in the conversation. The other device's history confirms the destination number of each reply. If SIM information becomes visible after both SIMs are re-enabled, it matches those destination numbers.

---

## Receiving SMS on two SIMs at nearly the same time

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- Two sending devices can send distinct SMS messages to the active numbers. Record the destination number for each sender.

### Steps

1. From the two sending devices, send the SMS messages to the two active numbers at nearly the same time.
2. Open the corresponding conversations.
3. For each SMS, long-press next to the message to select it, open the selected message's menu, and choose `View details`. If SIM information is shown, verify that it identifies the SIM associated with the destination number you recorded.
4. Return to the conversation before checking the next SMS.

### Expected Result

- Each SMS appears once in the corresponding conversation.
- Any displayed SIM information matches the destination number of the SMS.

---

## Showing the satellite notice when SMS and MMS are available

### Preconditions

- Use a physical device with a SIM that supports satellite connectivity.
- The selected SIM is connected to a satellite network, and SMS and MMS are both available.

### Steps

1. Open a conversation with that SIM selected.
2. Verify that `Connected to satellite. Messages may take longer to send.` appears next to the message field.
3. Restore terrestrial connectivity on the same SIM and reopen the conversation.
4. Verify that the notice disappears.

### Expected Result

- The notice `Connected to satellite. Messages may take longer to send.` appears while SMS and MMS are available over the satellite connection.
- The notice disappears after terrestrial connectivity is restored.

---

## Showing the satellite notice when only SMS is available

### Preconditions

- Use a physical device with a SIM that supports satellite connectivity.
- The selected SIM is connected to a satellite network. SMS is available, but MMS is not.

### Steps

1. Open a conversation with that SIM selected.
2. Verify that `Connected to satellite. Only text messages can be sent, and they may take longer.` appears next to the message field.
3. Restore terrestrial connectivity on the same SIM and reopen the conversation.
4. Verify that the notice disappears.

### Expected Result

- The notice `Connected to satellite. Only text messages can be sent, and they may take longer.` appears while only SMS is available over the satellite connection.
- The notice disappears after terrestrial connectivity is restored.

---

## Showing the satellite notice when SMS is unavailable

### Preconditions

- Use a physical device with a SIM that supports satellite connectivity.
- The selected SIM is connected to a satellite network, and SMS is not available.

### Steps

1. Open a conversation with that SIM selected.
2. Verify that `Connected to satellite. Your carrier doesn't support messaging over this connection.` appears next to the message field.
3. Restore terrestrial connectivity on the same SIM and reopen the conversation.
4. Verify that the notice disappears.
5. If the carrier supports testing both MMS states, repeat with the other state: MMS available or MMS unavailable.

### Expected Result

- The notice `Connected to satellite. Your carrier doesn't support messaging over this connection.` appears while SMS is unavailable over the satellite connection.
- The notice disappears after terrestrial connectivity is restored.

---

## Sending and receiving SMS and MMS with physical SIMs and eSIMs

### Preconditions

- A dedicated test device in the Owner profile supports the SIM configuration under test. Verify in advance that each active SIM can send and receive SMS and MMS. Use other devices to exchange messages with each number.

### Steps

1. Activate one supported configuration: physical SIM only, eSIM only, one physical SIM and one eSIM, two eSIMs, or two physical SIMs.
2. For each active SIM, select it manually if the selector is available. Send a text SMS and a small photo MMS to a recipient.
3. On the recipient's device, check the sender number and the contents of both messages.
4. From the other devices, send one SMS with unique text and one MMS with an identifiable photo to each active number. Record each message's destination number. In Messaging, compare the received text and open the downloaded photos. If SIM information is shown, verify that it identifies the SIM associated with the recorded destination number. Record separately if no SIM information is shown.
5. Repeat for the other supported configurations with different test messages. Restore the original SIM configuration.

### Expected Result

- Each outgoing message reaches the intended recipient from the selected number.
- Each incoming message appears once in the correct conversation with its original contents. Any displayed SIM information matches the destination number.

---

## Extra Coverage

### Preserving message history when replacing a physical SIM

#### Preconditions

- A dedicated test device has a physical SIM and an individual conversation with known SMS history. A replacement physical SIM can send and receive SMS. Record the conversation history and any SIM information shown for older messages.

#### Steps

1. Remove the original physical SIM according to the device instructions and activate the replacement SIM.
2. Open Messaging and compare the conversation history with the record made before the SIM replacement.
3. Select the available SIM if necessary, send an SMS, and verify receipt and the sender number.
4. Reopen the conversation and check older messages, including any original SIM information shown for them.

#### Expected Result

- The existing conversation history is available without duplicates.
- The recipient receives one new SMS from the active SIM. Older messages are unchanged.

---

### Updating the satellite notice when connectivity changes

#### Preconditions

- Use a physical device with a SIM that supports satellite connectivity.
- The conversation has a saved text draft. Terrestrial connectivity is available on the selected SIM.

#### Steps

1. Open the conversation and verify that no satellite notice is shown.
2. Without leaving the conversation, switch to satellite connectivity with SMS and MMS available.
3. Verify that `Connected to satellite. Messages may take longer to send.` appears and that the draft is unchanged.
4. Switch to a state in which only SMS is available.
5. Verify that `Connected to satellite. Only text messages can be sent, and they may take longer.` appears.
6. Switch to a state in which SMS is unavailable. Verify that `Connected to satellite. Your carrier doesn't support messaging over this connection.` appears.
7. Restore satellite connectivity with SMS and MMS, then restore terrestrial connectivity. Check the notice and draft after each change.

#### Expected Result

- The notice matches the services available on the selected SIM.
- No satellite notice appears with terrestrial connectivity.
- The draft is unchanged.

---

### Updating connectivity information when switching SIMs

#### Preconditions

- Use a physical device with satellite-capable SIM service.
- Two active SIMs have different verified connectivity states: terrestrial versus satellite, or different services available over satellite.

#### Steps

1. Open a conversation and select the first SIM. Check the notice next to the message field.
2. Select the second SIM and check the connectivity notice.
3. Select the first SIM again and verify that the notice reflects its original state.

#### Expected Result

- The connectivity notice matches the selected SIM's state.
- The notice updates when switching SIMs. No SMS is sent automatically.

---

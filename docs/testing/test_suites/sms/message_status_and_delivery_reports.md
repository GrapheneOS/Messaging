# Message Status And Delivery Reports

## Delivery reports for multiple SMS messages

### Preconditions

- A SIM card is active on the device.
- The carrier supports delivery reports.
- Delivery reports are enabled in `Settings > Advanced > SMS delivery reports` (with multiple SIMs, select the relevant SIM in Settings).

### Steps

1. Send SMS messages to different recipients.
2. Open the details of the sent messages and check the delivery reports.
3. After all reports are received, check the details again.

### Expected Result

- Each report belongs to the corresponding message.
- The message text and recipients remain unchanged.
- If reports arrive at different times, only the message corresponding to the received report is updated.

---

## Disabling delivery reports after sending the first SMS

### Preconditions

- A SIM card is active on the device. The SIM settings section is available in Messaging (`Settings > Advanced` with one active SIM).
- The carrier supports delivery reports; `SMS delivery reports` is enabled.

### Steps

1. Send an SMS and wait for its delivery report.
2. In Messaging, open `Settings > Advanced` with one active SIM. With multiple active SIMs, open `Settings` and select the relevant SIM.
3. Disable `SMS delivery reports`.
4. Return to the conversation, send a new SMS, and wait for delivery.
5. Check the details of both messages.

### Expected Result

- The first SMS retains its received delivery report.
- No report is requested for the second SMS; successful sending is displayed without a delivery report.

---

## A new SMS sending error does not change the status of a previously sent SMS

### Preconditions

- A conversation with an available recipient exists.
- On the test device, sending SMS without connectivity fails instead of waiting for the network to return.

### Steps

1. Send an SMS and wait for it to be sent successfully.
2. Enable airplane mode, turn off Wi-Fi, and send another SMS.
3. Wait for an error.
4. Restore connectivity and retry only the failed SMS.

### Expected Result

- The first SMS remains successfully sent.
- The error applies only to the second message.
- After retrying, both SMS messages have been delivered once each.

---

## Opening a failed SMS from a notification

### Preconditions

- Several conversations exist.
- On the test device, sending SMS without connectivity fails instead of waiting for the network to return.

### Steps

1. Enable airplane mode, turn off Wi-Fi, send an SMS, and wait for an error.
2. Put Messaging in the background.
3. Tap the `Message not sent` notification.
4. Restore connectivity and retry sending.

### Expected Result

- The conversation containing the failed message opens.
- The retry sends the message to the correct recipient.
- The error notification disappears after successful sending.

---

## Available actions for a failed SMS and after retrying

### Preconditions

- A conversation contains a successfully sent SMS.
- On the test device, sending SMS without connectivity fails instead of waiting for the network to return.
- A recipient is available for forwarding.

### Steps

1. Enable airplane mode, turn off Wi-Fi, send an SMS, and wait for an error.
2. Select the failed message and check the available actions.
3. Restore connectivity and retry sending using `Send`.
4. After successful sending, select the message and forward it to another recipient.

### Expected Result

- Copying and retrying are available for the failed SMS; `Forward` and `Share` are absent.
- After successful sending, forwarding and Share are available.
- The forwarded message reaches the correct recipient, and the previously sent SMS is unchanged.

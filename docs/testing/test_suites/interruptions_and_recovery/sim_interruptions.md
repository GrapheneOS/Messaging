# Sim Interruptions

## Preserving sent SMS details after disabling a SIM

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- A conversation with an available recipient exists.

### Steps

1. Send an SMS using one SIM and wait for successful sending.
2. Disable that SIM in system settings.
3. Open the conversation and check the status and SIM information of the previously sent message.
4. Send a new SMS using the remaining active SIM.

### Expected Result

- The status of the previous SMS and its association with the original SIM remain unchanged.
- The new SMS is sent using the remaining SIM.
- Separate messages appear in the history.

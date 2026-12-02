# Profile Switching

## Receiving SMS while switching between profiles

### Preconditions

- The Owner profile and a secondary profile with SMS access are configured.
- A sender is available.

### Steps

1. Switch to the secondary profile and receive an SMS.
2. Check the notification.
3. Return to the Owner profile and receive another SMS from the same number.
4. Open the conversation.

### Expected Result

- A notification for the received SMS appears in the secondary profile.
- Both SMS messages appear in one conversation in the Owner profile, without duplicates.
- Contact data from different profiles is not mixed.

---

## Returning to the Owner profile after receiving SMS in a secondary profile

### Preconditions

- The Owner profile contains a conversation with messages.
- Calls, SMS, and notifications are allowed in the secondary profile.

### Steps

1. Switch to the secondary profile.
2. Receive an SMS from a contact with an existing conversation history.
3. Check the notification.
4. Return to the Owner profile and open the conversation.

### Expected Result

- The secondary profile notification contains the sender and text.
- The Owner profile retains the previous messages and one new SMS.
- Switching profiles does not create a duplicate.

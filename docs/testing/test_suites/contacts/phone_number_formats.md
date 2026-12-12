# Phone Number Formats

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Opening the same conversation using different formats of one number

### Preconditions

- Use one active SIM. The network and SIM countries match the number's country.
- Save a valid number in international format and record its equivalent national format. An existing individual conversation with the number contains an SMS with text. Record its history.

### Steps

1. On the new conversation screen, find the saved contact and tap its number. Verify that the conversation with the recorded history opens.
2. Return to the list, reopen the new conversation screen, and enter the same number in national format. Wait for results, select the matching number, and verify that the conversation with the original history opens.
3. Return to the list and repeat step 2 with valid variants containing spaces, hyphens, or parentheses.
4. Verify that every variant opens the same conversation with the original history. Do not send anything.

### Expected Result

- All equivalent formats open the same individual conversation with its original history.
- Selecting a number alone does not send an SMS.

---

## Extra Coverage

### Separate conversations for numbers with identical trailing digits

#### Preconditions

- Prepare two distinct numbers from different countries with the same trailing digits. Record both full international numbers and confirm that they belong to different devices.

#### Steps

1. Save both numbers in Contacts.
2. Create a conversation with the first number and send an SMS with text.
3. Return to the list, open a new conversation, select the second full number, and send an SMS with different text.
4. On both devices, verify that each receives only its intended SMS. Send a different reply from each number. On the device under test, open both conversations and verify that each reply appears in its corresponding history.

#### Expected Result

- Each recipient receives only its intended SMS.
- Each number opens a separate conversation.
- Replies stay in their own conversations despite the identical trailing digits.

---

### Distinguishing a national number from a saved number with another country code

#### Preconditions

- Use one active SIM whose SIM and network countries match.
- Prepare a national-format number and its known international equivalent. Do not save it. Save another number with the same national digits but a different country code. Do not send SMS in this test.

#### Steps

1. On the new conversation screen, enter the unsaved national-format number and wait for results.
2. Verify that the entered number is offered separately from the saved foreign contact.
3. Tap the `Send to` row for the entered number, open conversation settings, and compare the recipient's full number with the recorded international number.

#### Expected Result

- The entered national number is offered separately if it does not match a saved number in the country Messaging uses to interpret it.
- The conversation opens for the entered number, not the saved number with a different country code.

---

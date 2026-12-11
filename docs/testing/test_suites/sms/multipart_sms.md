# Multipart Sms

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Counting SMS characters and segments

### Preconditions

- An individual conversation is open with an empty message field and no subject or attachments.
- The selected SIM supports standard SMS segment sizes at the specified lengths without converting the message to MMS.

### Test Data

| Character | Text length | Characters remaining | Segments |
|---|---:|---:|---:|
| `A` | 159 | 1 | 1 |
| `A` | 160 | 0 | 1 |
| `A` | 161 | 145 | 2 |
| `A` | 305 | 1 | 2 |
| `A` | 306 | 0 | 2 |
| `A` | 307 | 152 | 3 |
| `Ж` | 69 | 1 | 1 |
| `Ж` | 70 | 0 | 1 |
| `Ж` | 71 | 63 | 2 |
| `Ж` | 133 | 1 | 2 |
| `Ж` | 134 | 0 | 2 |
| `Ж` | 135 | 66 | 3 |

### Steps

1. Enter 159 copies of `A` and check the counter against the table.
2. Add one `A` at a time to reach 160 and 161 characters. Check the counter after each addition.
3. Delete the last character and verify that the counter reflects 160 characters.
4. Clear the message field and enter 305 copies of `A`. Check the counter against the table.
5. Add one `A` at a time to reach 306 and 307 characters. Check the counter after each addition.
6. Delete the last character and verify that the counter reflects 306 characters.
7. Clear the field and enter 69 copies of `Ж`. Check the counter against the table.
8. Add one `Ж` at a time to reach 70 and 71 characters. Check the counter after each addition.
9. Delete the last character and verify that the counter reflects 70 characters.
10. Clear the field and enter 133 copies of `Ж`. Check the counter against the table.
11. Add one `Ж` at a time to reach 134 and 135 characters. Check the counter after each addition.
12. Delete the last character and verify that the counter reflects 134 characters.
13. Clear the message field without sending.

### Expected Result

- As characters are added or removed, the remaining character and segment counts match the table.
- The counter omits a separate segment count for a single segment. For multiple segments, the counter shows the remaining characters and number of segments.

---

## Updating the SMS counter for special characters and Cyrillic

### Preconditions

- The SIM supports standard SMS segment sizes without conversion to MMS. The conversation has no subject or attachments.

### Steps

1. Enter 79 copies of `^` followed by `AA`. Verify that the counter shows 0 with no separate segment count.
2. Add another `^` and verify that two segments are shown.
3. Delete the last character. Verify that the counter returns to 0 with no separate segment count.
4. Clear the message field and enter 160 copies of `A`. Verify that the counter shows 0 with no separate segment count.
5. Add `Ж` and verify that three segments are shown.
6. Delete `Ж`. Verify that the counter returns to 0 with no separate segment count.

### Expected Result

- Adding characters that change the SMS length or encoding changes the segment count.
- Removing the added character restores the original counter state.

---

## Receiving a long SMS without losing text

### Preconditions

- Messaging is the default SMS app in the Owner profile.
- The sender supports concatenated SMS without converting it to MMS or sending separate messages. Establish a delivery observation period beforehand using the same test SMS service.

### Steps

1. On the sender's device, prepare text longer than one SMS segment, with distinct markers at the beginning, middle, and end.
2. Keep an exact copy and verify that the text will be sent as one concatenated SMS.
3. Send the message.
4. Wait for receipt within the observation period. Open the sender's conversation and check for the new SMS in the history regardless of whether a notification appeared. If the delivery conditions were met but no SMS arrived, record the missing message and do not proceed to the text comparison.
5. If the SMS arrives, copy the received text and compare it with the original.

### Expected Result

- One SMS containing the full text appears in the conversation.
- All parts are in order and no characters are missing.

---

## Showing and hiding the SMS counter at the display threshold

### Preconditions

- An individual conversation is open with an empty message field and no subject or attachments.
- The selected SIM uses standard GSM-7 segment sizes and does not convert a 150-character SMS to MMS. A small supported image is available.

### Steps

1. Enter 149 copies of the Latin letter `A`. Verify that the counter next to the message field is hidden.
2. Add one more Latin `A`. Wait for the counter to update and verify that it shows 10 without a separate segment count.
3. Delete one character and verify that the counter is hidden again.
4. Add the character back, then attach the image to convert the draft to MMS.
5. Remove the image and wait for the counter and message type to update.
6. Clear the message field and verify that the counter is hidden.

### Expected Result

- At 149 characters (11 remaining), the counter is hidden. At 150 characters (10 remaining), the counter shows 10 without a separate segment count.
- Deleting one character hides the counter again.
- Attaching the image hides the SMS counter. Removing the only attachment changes the draft back to SMS and restores the count of 10 remaining characters unless another condition requires MMS.
- Clearing the text hides the counter.

---

## Sending SMS at segment length boundaries

### Preconditions

- The SIM supports standard concatenated SMS at the specified lengths without converting to MMS or sending individual messages. The conversation has no subject or attachments.

### Test Data

| Character | Text length | Segments |
|---|---:|---:|
| `A` | 159 | 1 |
| `A` | 160 | 1 |
| `A` | 161 | 2 |
| `A` | 305 | 2 |
| `A` | 306 | 2 |
| `A` | 307 | 3 |
| `Ж` | 69 | 1 |
| `Ж` | 70 | 1 |
| `Ж` | 71 | 2 |
| `Ж` | 133 | 2 |
| `Ж` | 134 | 2 |
| `Ж` | 135 | 3 |

### Steps

1. Enter the text for the first row in the table. Check the counter and verify that the `MMS` indicator is absent.
2. Send the SMS. Verify that the recipient receives one SMS with the full original text.
3. Repeat for every length in the table, comparing the received and sent text each time.
4. Compare the number of new messages on the sending and receiving devices.

### Expected Result

- Every variant remains an SMS. The segment count matches the table; a single segment has no separate segment count.
- The recipient receives the full text of every SMS.
- There is one message for each send, with no missing or duplicate messages.

---

## Updating segment counts and sending SMS with special characters and emoji

### Preconditions

- The SIM supports SMS of up to 3 segments without converting to MMS or sending separate SMS messages.
- The individual conversation has no subject or attachments.

### Steps

1. Enter 79 copies of `^` followed by `AA`. Verify that the text fits in one segment.
2. Add another `^` and verify that 2 segments are shown. Send the SMS.
3. Enter 160 copies of `A`, add `Ж`, and verify that 3 segments are shown. Send the SMS.
4. Repeat with 160 copies of `A` followed by `Ж🙂`, then with 160 copies of `A` followed by `👩‍💻`. In each variant, verify that 3 segments are shown and send the SMS.
5. Copy the text of the four received SMS messages and compare it with the originals, including special characters and emoji sequences.
6. Verify that each message arrives once.

### Expected Result

- The first test text uses 2 segments after the last character is added. Each of the other three texts uses 3 segments.
- The received SMS texts match the originals exactly.
- No messages are duplicated.

---

## Extra Coverage

### Receiving an SMS with a form feed character

#### Preconditions

- The sender can send an SMS with the form feed control character (U+000C), and the carrier preserves that character during delivery.

#### Steps

1. Receive an SMS with two text fragments separated by form feed (U+000C).
2. Open the conversation and verify that the fragments appear on separate lines.
3. Copy the SMS text and verify that a regular line break, not form feed, separates the fragments.
4. Close Messaging by swiping its card away from Android Recents. Start Messaging again and repeat the checks.

#### Expected Result

- The form feed is displayed and copied as a line break.
- The rest of the text is unchanged. The SMS appears once and remains after relaunching Messaging.

---

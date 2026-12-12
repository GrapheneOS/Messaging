# Vcard

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Viewing a contact card with multiple numbers and an email address

### Preconditions

- An MMS with a vCard containing a name, multiple numbers, and an email address has been received. Record the original values. The contact is not in Contacts.

### Steps

1. Tap the contact card in the received MMS.
2. Scroll through the card and compare the name, all numbers, and the email address with the original data. Differences in phone number formatting are acceptable.
3. Return to the conversation and reopen the card.
4. Open Contacts and verify that the contact from the card was not added automatically.

### Expected Result

- All fields match the original data and remain unchanged after reopening.
- The contact is not added automatically.

---

## Saving a received contact card as a new contact

### Preconditions

- An MMS with a card containing a name, a number, and an email address has been received. No such contact exists in Contacts.

### Steps

1. Open the card.
2. Tap `Add contact` and confirm the import in the installed Contacts app. If prompted to select an account, use the local test account.
3. Find the saved contact and verify that the name, phone number, and email address match the card.
4. Return to Messaging. Open the conversation list if needed, then tap `Start chat`, find the saved contact by name, and compare its number with the original.

### Expected Result

- Contacts contains one entry with the correct name, number, and email address. Messaging finds the contact by name. The original MMS remains available.

---

## Copying individual contact card fields

### Preconditions

- An MMS with a card containing a name, multiple numbers, and an email address has been received. The contact is not saved in Contacts.

### Steps

1. Open the card.
2. Record the number in one row. Long-press that row, open a text editor, paste the copied text, and compare it with the number on the card.
3. Return to the card and long-press the email address to copy it. Paste it into the editor and verify that it matches the address on the card.
4. Verify that the email app did not open.
5. Open Contacts and verify that the contact has not been added.

### Expected Result

- Only the selected field is copied. The contact is not added automatically, and the MMS remains available.

---

## Saving a contact after canceling a previous import

### Preconditions

- An MMS with a card containing a name, multiple numbers, and an email address has been received. The contact is not saved in Contacts.

### Steps

1. Open the card and tap `Add contact`.
2. Cancel the import, return to Messaging, and verify that the contact has not been added to Contacts.
3. Open the original MMS and its card, tap `Add contact` again, and confirm the import.
4. Verify that exactly one contact is created with all fields from the original card. Return to Messaging and open the original MMS.

### Expected Result

- Canceling does not add the contact, and the original card remains available. Confirming the next attempt creates exactly one contact with all original fields. The MMS remains available.

---

## Saving a video and a vCard file from MMS messages

### Preconditions

- Two MMS messages are fully downloaded: one with a test MP4 video and one with a valid vCard file. Apps are available to open the video and contact card.
- Record the initial contents of `Pictures/Messaging` and `Download`, or note if the folders do not exist yet.

### Steps

1. Long-press the MMS containing the video to select it, open the selection menu, and choose `Save attachment`. Wait for the save result.
2. Verify that selection mode closes after saving the video. Long-press the MMS containing the card, open the selection menu, and choose `Save attachment`.
3. Wait for the save result.
4. In Files, find the new video in `Pictures/Messaging` and the new card in `Download`.
5. Play the saved video and compare it with the original.
6. Open the saved card in view mode and compare its fields with the original card.
7. If it can only be opened through import, exit without saving the contact. Exit Messaging and verify that both files remain available in Files.

### Expected Result

- Both files appear in the specified folders, open, and match the original attachments. They remain available after exiting Messaging.

---

## Error opening a damaged contact card

### Preconditions

- An MMS containing a known damaged file displayed as a vCard attachment has been delivered to the conversation.
- The same conversation contains an SMS and a valid card that opens. Record the initial contents of Contacts for the test names and numbers.

### Steps

1. Tap the damaged card. Verify that `Couldn't load contact card` appears and Messaging returns to the conversation.
2. After returning, verify that the SMS remains in the conversation. Open the valid card and compare its fields with the original.
3. Verify that entries in Contacts for the test names and numbers are unchanged.

### Expected Result

- Messaging reports an error and closes the damaged card screen. No contact is created; the SMS and valid card remain available.

---

## Opening and copying a number from a contact card

### Preconditions

- An MMS containing a card with different phone numbers has been received.

### Steps

1. Open the card, record the first number, and tap its row.
2. Verify that Phone displays the first number from the card and return without placing a call.
3. Long-press the row for another number. Paste the copied text into an editor and compare it with the row. Verify that the dialer did not open.

### Expected Result

- Tapping opens Phone with the selected number. Long-pressing copies the number without opening the dialer. No contact or message is created automatically.

---

## Sending a contact card with two numbers and an email address

### Preconditions

- Contacts contains a saved contact with a unique name, two distinct numbers, and an email address. Record these values.
- The composer is empty. The contact card can be sent within the MMS limits.
- For an additional variant, merge two test contact entries with different names and photos. Add one number in national and international formats, another distinct number, an email address, and the same website address in both entries (with the same field type or label if available). Verify that Contacts displays one merged contact, record its name and photo, and check both original entries. If duplicates are hidden in the viewer, inspect the received file in a local vCard reader.

### Steps

1. Open the recipient's conversation. Tap the attachment button (plus icon, `Add an attachment`), choose `Choose a contact`, and select the contact.
2. Wait for one card to appear in the draft and send it once.
3. On the recipient's device, download the MMS, open the card, and compare the name, both numbers, and email address with the original data. Differences in number formatting are acceptable.
4. Close and reopen the card without importing it. Compare the fields and verify that the sender's original contact entry is unchanged.
5. Repeat steps 1-4 with the merged contact. Compare the name and photo on the received card with those selected in Contacts (photo resizing is acceptable), count the numbers and website addresses, and verify that both distinct numbers are preserved. Do not call the numbers.

### Expected Result

- The recipient receives one card containing the correct name, both distinct numbers, and email address. No additional card appears. The card remains available after reopening, and the original contact is unchanged.
- The merged contact produces one vCard entry with the displayed name, one selected photo, two distinct numbers without duplicating the equivalent number, and one instance of the identical website address. The original merged entries are unchanged.

---

## Preserving the second contact card in a draft after removing the first

### Preconditions

- The test conversation contains a text draft without attachments. Two contacts with different names and numbers are prepared. Both cards fit within the attachment size limit.

### Steps

1. Add cards for both contacts through the attachment menu. Wait for their names to be displayed and record which card is first.
2. Remove only the first card using its remove button.
3. Verify that one card remains and displays the second contact's name. Do not tap Send.
4. Open the remaining card, compare the name and number without importing, return to the draft, leave the conversation, and reopen it.

### Expected Result

- The first card disappears. After loading, the remaining card displays the second contact's name rather than the removed contact's name or a placeholder.
- The remaining card opens with the correct name and number. After reopening, one correct card and the original draft text are visible. No message is sent and no contact is imported.

---

## Extra Coverage

### Tapping a contact card address without a map app installed

#### Preconditions

- An MMS containing a card with a postal address has been received. No app that can open the address on a map is installed.

#### Steps

1. Open the card.
2. Tap the address row.
3. Verify that the card remains open.
4. Long-press the address row, paste the text into an editor, and compare it with the card. Return to the original conversation.

#### Expected Result

- Without a compatible app, tapping the address does not close the card. The address can be copied, and the original MMS remains available.

---

### Viewing multiple contacts from one file without saving them

#### Preconditions

- An MMS containing one vCard file with multiple contacts has been received. None of them are in Contacts.

#### Steps

1. Verify that the contact count displayed on the card in the conversation matches the number of entries in the test file.
2. Tap the card (`View contact card`).
3. Scroll through the list and verify that each contact displays its name and all numbers from the original vCard file.
4. Return to the conversation without saving any contacts.
5. Open Contacts and verify that none of the contacts have been added.

#### Expected Result

- After downloading, the card in the conversation shows the correct contact count. The detailed view shows all names and their corresponding numbers. No contact is added automatically.

---

### Importing two contacts from one received vCard file

#### Preconditions

- A downloaded MMS contains one vCard file with two contacts. Record their different names, numbers, and email addresses. Neither contact exists in the local test account.
- Verify beforehand using another test file that the installed Contacts app can import multiple entries from one vCard.

#### Steps

1. Open the received card and compare each contact's name, number, and email address.
2. Tap `Add contact` once, confirm the import of both entries, and select the local test account if prompted.
3. In Contacts, find both names. Compare each contact's number and email address.
4. Verify that exactly one entry per name is created in the selected account.
5. Return to Messaging and reopen the original card.

#### Expected Result

- Messaging shows both contacts and passes one file containing both entries. The compatible Contacts app imports each entry once without mixing fields.
- The original MMS with one vCard file remains available in Messaging. Both contacts are still displayed on the card.

---

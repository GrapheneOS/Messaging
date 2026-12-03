# Contact Search

## Updating contact search results when the query changes quickly

### Preconditions

- Contacts contains 1,000 contacts named Alex000–Alex999, 10 contacts named Maria000–Maria009, and one named John QA. All have different test phone numbers.

### Steps

1. Open the new conversation screen.
2. Enter `Alex` and scroll until more results start loading.
3. Before loading finishes, replace the query with `Maria`, then with `John QA`.
4. Wait for the results to update and select John QA.

### Expected Result

- The final results show only John QA, with no contacts from earlier queries.
- John QA appears once, and the correct number is selected.

---

## Clearing a contact search with no results

### Preconditions

- Contacts contains two contacts whose names are known to the tester.

### Steps

1. Open the new conversation screen.
2. Enter a name that is not in Contacts.
3. Clear the search.
4. Find one of the saved contacts by name.
5. Clear the search again.

### Expected Result

- No matching contacts appear when searching for a name that does not exist.
- Both contacts are available after clearing the search.
- Searching for an existing name shows the corresponding contact.
- Clearing the search again restores the full list.

---

## Preserving contact search when rotating the screen

### Preconditions

- Auto-rotate is enabled. Contacts contains two contacts named Alice and 20 contacts whose names start with QA.

### Steps

1. Open the new conversation screen and enter `Alice`.
2. Rotate the device and check the search field and results.
3. Rotate back and select the desired number from the results.

### Expected Result

- The Alice search query is preserved after rotation.
- Contacts named Alice are displayed; QA contacts do not replace the results.
- The intended contact's number is selected.

---

## Searching a large contact list

### Preconditions

- Contacts contains 1,000 test contacts named QA0000–QA0999 with different numbers. QA0999 can receive SMS.

### Steps

1. Open the new conversation screen.
2. Find QA0000, QA0500, and QA0999 in sequence, clearing the search before each query.
3. Select QA0999 and send an SMS.
4. Check that the SMS is received.

### Expected Result

- Each exact name returns the corresponding contact.
- Previous search results do not replace the current results.
- QA0999 receives the SMS.

---

## Preserving selected recipients when rotating the screen

### Preconditions

- Contacts contains three contacts with different names. Auto-rotate is enabled.

### Steps

1. Select two contacts when creating a conversation.
2. Start entering the third contact's name without selecting it.
3. Rotate the device.
4. Select the third contact from the results and remove one of the previously selected contacts.
5. Confirm the selection.

### Expected Result

- Previously selected recipients remain selected after rotation.
- The final recipient list contains the remaining original recipient and the newly selected contact.
- The message is not sent automatically.

---

## Searching for a contact after deleting one of its numbers

### Preconditions

- Contacts contains a contact with two phone numbers. Each number has a separate conversation.

### Steps

1. Find the contact by its second number and open the conversation.
2. In Contacts, delete only the first number from the contact.
3. Return to Messaging and search for the contact by name.
4. Open the existing conversations with both numbers.

### Expected Result

- Only the contact's remaining number is available in the search results.
- The history associated with the removed number is preserved and identified by the number.
- The second conversation continues to display the contact's name.

---

## Searching for contact names containing different languages and emoji

### Preconditions

- Create three test contacts using the names in Test Data and different reachable numbers.

### Test Data

- Names: `Анна QA`, `测试 QA`, `QA 🙂`. Search queries: `Анна`, `测试`, `🙂`. Use distinct SMS text for each recipient.

### Steps

1. Enter the first search query on the new conversation screen.
2. Select the matching contact by number and send an SMS.
3. Repeat for the remaining queries, clearing the search each time.
4. Check the received messages on all three devices.

### Expected Result

- Each query finds the corresponding contact, with all characters preserved.
- Each recipient receives only the SMS addressed to them.
- Conversation histories for different numbers are not merged.

---

## Selecting contacts while scrolling a large list

### Preconditions

- Contacts contains at least 300 test contacts with different numbers and a shared part of their names that can be found with one query.

### Steps

1. Open the new conversation screen and search for the shared part of the names.
2. Select two contacts near the beginning of the list.
3. Scroll to the end of the results and select another contact.
4. Remove the first contact from the recipient list.
5. Find the removed contact in the search results.

### Expected Result

- Selected contacts cannot be added again while they remain selected.
- Contacts at the end of the list are available for selection.
- The contact removed from the recipient list becomes available again; the other recipients remain selected.

---

## Changing the search after selecting a contact from a large list

### Preconditions

- Contacts contains 120 contacts named Alex001–Alex120 and 120 named Maria001–Maria120, all with different numbers.

### Steps

1. Enter `Alex` and select Alex001.
2. Scroll through the remaining results and quickly replace the query with `Maria`.
3. Wait for the results to load and select Maria120.
4. Return to the `Alex` search.

### Expected Result

- Only Alex001 and Maria120 are selected.
- Once the Maria search finishes, Alex results are not displayed.
- Alex001 cannot be selected again.

---

## Clearing an entered number without creating a contact

### Preconditions

- An unsaved test number and a saved contact are available.

### Steps

1. Open the new conversation screen.
2. Enter the unsaved number without confirming the selection.
3. Clear the search field.
4. Find the saved contact by name and select it.
5. Return to the recipient selection screen and check Contacts.

### Expected Result

- The entered but unconfirmed number is not added as a recipient.
- The saved contact's number is selected.
- No new contact is created for the manually entered number.

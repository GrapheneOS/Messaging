# Contact Search

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Clearing contact search when there are no results

### Preconditions

- In a separate test profile, Contacts contains two contacts with different names and numbers. Prepare a name that does not exist. There are no other matches.

### Steps

1. Open the new conversation screen.
2. Enter a name made up of letters that is not in Contacts. Wait for the search within the established observation period and verify that there are no matches.
3. Clear the search field and verify that both saved contacts are visible again.
4. Enter one saved contact's name and verify that the results match it.
5. Clear the search field again.

### Expected Result

- Searching for a nonexistent name returns no matches.
- Both contacts are available after clearing the search.
- Searching for an existing name shows the correct contact.
- Clearing the search again restores the full list.

---

## Preserving a contact search query when rotating the screen

### Preconditions

- Auto-rotate is enabled and portrait and landscape orientations are available. Contacts contains two contacts named Alice with different numbers and 20 contacts whose names begin with QA. There are no other Alice matches.

### Steps

1. Open the new conversation screen, enter `Alice`, and wait for the search to finish.
2. Rotate the device and verify that the `Alice` query is preserved and the results match it.
3. Rotate back, wait for the search, select the intended Alice by number, and verify that the conversation opens with the selected number.

### Expected Result

- The Alice query survives rotation.
- Alice contacts are displayed; QA contacts do not replace the results.
- The correct contact number is selected.

---

## Preserving selected recipients when rotating the screen

### Preconditions

- Contacts contains three contacts with different names and numbers. Auto-rotate is enabled. A group of three recipients can be created.

### Steps

1. Long-press the first contact on the new conversation screen to start group creation, then select the second contact.
2. Start entering the third contact's name without selecting it.
3. Rotate the device.
4. Without changing the query, verify that the search text, third contact in the results, and both previously selected recipients are preserved.
5. Select the third contact's number and deselect one of the first two.
6. Confirm the selection and open the group conversation.
7. Verify that the participant list contains the third contact and the original contact that was not deselected. Do not send a message.

### Expected Result

- Previously selected recipients and the current query are unchanged after rotation, and results match the query.
- The final list contains the remaining original recipient and the newly selected contact.
- No message is sent automatically.

---

## Searching for a contact after removing one of its numbers

### Preconditions

- Contacts contains a saved contact with two distinct numbers. Each number has a separate conversation. Record both histories. No other contacts have these numbers.

### Steps

1. On the new conversation screen, find the contact by its second number and open the conversation.
2. In Contacts, remove only the first number and save the contact.
3. Return to Messaging, open the conversation list and then the new conversation screen. Search by name. Wait for the contact data to refresh within the established observation period. Verify that only the second number is offered.
4. Close the new conversation screen, return to the list, and open both existing conversations separately. Compare their histories with the original messages.

### Expected Result

- Only the remaining contact number is available in search results.
- The history of the removed contact number is preserved, and its number is displayed instead of its name.
- The second conversation continues to display the contact name and its own messages. Messages do not move between histories.

---

## Searching for contact names in different languages and with emoji

### Preconditions

- In the Owner profile, create three contacts with the names from Test Data and different numbers. There are no other matches for the search queries.

### Test Data

- Names: `Анна QA`, `测试 QA`, `QA 🙂`. Queries: `Анна`, `测试`, `🙂`. Use different SMS text for each recipient.

### Steps

1. Open the new conversation screen, enter the first query, and wait for results. Use the same observation period for each query. Compare the displayed contact name with the saved name, including the original characters and emoji. Record the numbers found and the number of results.
2. Select the intended contact by number and send an SMS.
3. Return to the conversation list, reopen the new conversation screen, and repeat for the remaining queries. Clear the field before each new query.
4. On each of the three devices, verify that only its intended SMS is received.
5. On the sender's device, open each conversation and verify that its number and text match the sent SMS.

### Expected Result

- Each query finds the correct contact and displays its name without losing characters.
- Each recipient receives only the SMS addressed to them.
- Histories for different numbers are not merged.

---

## Clearing an entered number without creating a contact

### Preconditions

- Prepare a valid unsaved number and a saved contact with a different number.

### Steps

1. Open the new conversation screen.
2. Enter the unsaved number without confirming the selection. Wait for the search and verify that a separate row for the manually entered number is displayed.
3. Clear the search field.
4. Wait for the default contact list to return.
5. Verify that the previous number's separate row disappears and the saved contact is present.
6. Enter the saved contact's full number. After the search, verify that the named contact is displayed without a second separate row for the same number. Clear the query, find the saved contact by name, and select it.
7. Return to the conversation list and reopen the new conversation screen.
8. Verify that the unconfirmed number is not selected. In Contacts, verify that it has not been saved.

### Expected Result

- An entered but unconfirmed number does not become a recipient.
- The saved contact's number is selected.
- No new contact is created for the manually entered number.
- A valid unsaved number appears as a separate recipient row. Clearing the search removes that row and restores the default list. An exact match with a saved number does not show a second row for the same recipient.

---

## Extra Coverage

### Updating contact search results when queries change rapidly

#### Preconditions

- In a separate test profile, Contacts contains 1,000 contacts from Alex000 to Alex999, 10 from Maria000 to Maria009, and one John QA. Each has a unique number; there are no other matches.

#### Steps

1. Open the new conversation screen.
2. Enter `Alex`, wait for the first results, and scroll to load more contacts.
3. While additional results load, replace the query with `Maria`, clear it, and enter `John QA`. Check the final query's results.
4. Wait for the `John QA` search to finish. Verify that only the intended contact is listed, select its number, and check the recipient in the opened conversation.

#### Expected Result

- The final results contain only John QA, without results from earlier queries.
- John QA appears once and the correct number is selected.

---

### Searching for contacts in a large list

#### Preconditions

- In the Owner profile, use an isolated contact account or dedicated device with 1,000 separate contacts from QA0000 to QA0999. Each has a unique number. QA0999 can receive SMS. Record its exact number and do not send SMS to other numbers in the dataset. Additional runs may use 100 and 5,000 contacts; the final contact in each dataset must be available for delivery verification.

#### Steps

1. Open the new conversation screen.
2. Scroll without a query and verify that more contacts load if the list spans multiple pages. Find QA0000, QA0500, and QA0999 in turn (or the first, middle, and last contact in the selected dataset).
3. Wait for each search to finish, compare the name and number, and clear the field before the next query.
4. Select the final contact using the number that can receive SMS. Send text without a subject or attachments.
5. On the recipient's device, verify that the SMS contains the entered text and expected sender number.

#### Expected Result

- Additional known contacts appear when more than one page is expected; the same unique contact does not appear twice. Exact name search returns the corresponding contact.
- Earlier search results do not replace current results.
- The last contact in the selected dataset receives the SMS.

---

### Selecting group recipients while scrolling through a large list

#### Preconditions

- Contacts contains at least 300 contacts with distinct numbers and a shared name fragment. A group of three recipients can be created. Prepare contacts appearing at the start of the results and after further pages load.

#### Steps

1. Open the new conversation screen and search for the shared name fragment. Long-press the number of one of the first contacts.
2. Enter the shared name fragment again and select another contact's number from the first results.
3. Record both selected numbers.
4. Enter the shared query again and scroll until additional results appear within the established observation period. Select a third number distinct from the first two.
5. Find the first contact and tap it again to remove it from the selected recipients.
6. Verify that only the second and third numbers are selected, each appearing once.

#### Expected Result

- Group creation mode is preserved while loading and scrolling through results.
- Tapping the first selected contact again removes it from the recipients; the other two remain selected.
- The same number is not added twice.

---

### Changing the search query during group creation

#### Preconditions

- Contacts contains 120 contacts named Alex001 through Alex120 and 120 named Maria001 through Maria120. All have distinct numbers.

#### Steps

1. Open the new conversation screen, search for Alex, wait for results, and long-press Alex001's number.
2. Enter Alex again, scroll through results, then replace the query with Maria.
3. Wait for results, verify that no Alex matches remain, and select Maria120.
4. Enter Alex again.
5. Verify that Maria contacts are no longer in search results, while Alex001 and Maria120 remain among the selected recipients.

#### Expected Result

- Results match the latest query, not the previous one.
- Both recipients remain selected until the user deselects them.

---

### Fallback digit search when primary contact searches return no matches

#### Preconditions

- Use a separate test profile and a test setup that can independently control or confirm primary phone search, email search, and ordinary contact list results. Contact A has a number with separators and a unique digit sequence Q; B has a different number; C has an address that can match the query. In the first variant, both primary searches for Q return no results, but A is in the ordinary list. In the second, at least one primary search finds C while A's digits still match Q. No other contacts have these addresses. Prepare a nonnumeric query with no matches. Do not count the `Send to` row as a saved contact match.

#### Steps

1. Open the new conversation screen and enter Q with formatting separators. After confirming that both primary queries returned no results, verify that A is found among saved contacts and B is absent. Expand A if necessary, select its known number, and verify the address of the opened conversation without sending a message.
2. Return to recipient selection, clear the query, and configure the variant in which primary search finds C. Enter the same Q.
3. Verify that C is found and A is not added by fallback search if absent from primary results.
4. Enter the nonnumeric query with no matches.
5. Verify that no saved contacts are found. Restore the original test setup and verify that A can be found by name again.

#### Expected Result

- When both primary queries return no results, fallback search finds A by digit sequence regardless of separators. B is not shown as a matching saved contact. Selecting A opens its known number.
- If primary phone or email search finds C, primary results are used. A is not added by fallback search if absent from those results.
- A nonnumeric query with no matches does not trigger digit fallback search. After restoring the setup, ordinary name search works.

---

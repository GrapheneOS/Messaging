# Large Data Sets

## Synchronizing a large history after setting Messaging as the default SMS app

### Preconditions

- Another SMS app is set as default.
- System history contains a large set of test SMS messages across several conversations (e.g., 1,000 messages total). A message list is saved for comparison.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select Messaging.
2. Launch Messaging, complete setup and wait for the history to appear.
3. Compare the conversation contents with the saved list. Record the history loading time.
4. Close and reopen Messaging, then check the message count again.

### Expected Result

- All original messages are available in their corresponding conversations.
- Messages are not duplicated after restarting.

---

## Scrolling through a large message history

### Preconditions

- There is a conversation with a large SMS history, e.g., about 1,000 messages.
- The first and last message texts are known.

### Steps

1. Open the conversation and check the latest messages.
2. Scroll to the first message.
3. Return to the last message.
4. Receive a new SMS.

### Expected Result

- The first and last messages are accessible.
- A new SMS appears once; previously saved messages do not disappear.

---

## Quickly switching between saved drafts

### Preconditions

- Several conversations contain messages.

### Steps

1. Create different text drafts in several conversations and return to the list.
2. Switch between these conversations several times and edit the text of only one draft.
3. Close and reopen Messaging.
4. Check all drafts.

### Expected Result

- The edited text is saved only in the edited conversation.
- The other drafts remain unchanged.
- Messages are not sent automatically.

---

## Working with a large conversation list

### Preconditions

- The test profile has a large history, e.g., about 500 conversations, including pinned and archived conversations.
- The original list state is known.

### Steps

1. Open the list and scroll from beginning to end.
2. Open several conversations from different parts of the list and several archived conversations.
3. Close and reopen Messaging.
4. Compare the list and histories with the original state.

### Expected Result

- Conversations open; pinned and archived states are preserved.
- Histories correspond to the selected conversations.
- The app does not freeze or crash.

---

## Downloading several MMS messages consecutively

### Preconditions

- MMS receiving is available.
- `Auto-retrieve` is disabled in `Settings > Advanced` (with multiple SIMs, open settings for the relevant SIM).

### Steps

1. Receive several MMS messages with different photos and text.
2. Tap `Download` for each message.
3. Wait for the download.
4. Close and reopen Messaging.
5. Check the contents.

### Expected Result

- Each successfully downloaded MMS contains its own photo and text.
- Downloaded messages are not duplicated and open after restarting.

---

## Receiving a series of SMS messages while viewing older messages

### Preconditions

- A conversation has a large message history.
- The first and last message texts are known.

### Steps

1. Scroll to older messages.
2. Receive a series of new SMS messages.
3. Return to the latest message.
4. Check new and previously saved messages.

### Expected Result

- All delivered SMS messages are accessible without duplicates.
- Older messages do not disappear.
- The latest message can be reached.

---

## Repeatedly adding and removing a photo from a draft

### Preconditions

- A conversation with saved history is open.
- Another conversation contains a photo.

### Steps

1. Add a photo to the draft and remove it.
2. Repeat 20 times, periodically returning to the list and reopening the conversation.
3. Check the photo in the other conversation.
4. Send a normal SMS.

### Expected Result

- Removed attachments do not reappear.
- The history and photo in the other conversation are preserved.
- SMS sending remains available.

---

## Preserving drafts while repeatedly switching SIMs

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Different text drafts are saved in different conversations.

### Steps

1. Open the conversations in turn and change the selected SIMs without editing text.
2. Perform 30 switches (15 in each of the selected test conversations).
3. Restart Messaging and check drafts and SIM selections.
4. Send the messages and compare the content and sender number on recipients' devices.

### Expected Result

- Drafts remain in their own conversations and are not mixed.
- Each recipient receives the corresponding text from the last selected SIM.

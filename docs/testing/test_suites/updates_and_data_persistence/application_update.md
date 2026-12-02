# Application Update

## Preserving messages and a draft after updating Messaging

### Preconditions

- Older and newer Messaging versions are available, signed so that the newer version can be installed over the older version without clearing data.
- SMS/MMS sending and receiving are available.

### Steps

1. In the older version, create a history with SMS and an MMS containing a photo, and save a draft in another conversation.
2. Install the newer version over the older version without clearing data.
3. Open the conversations and the MMS photo.
4. Send the saved draft and check the message on the recipient's device.

### Expected Result

- Previous messages and the photo are accessible.
- The draft is preserved and sent once.

---

## Preserving general and SIM settings after an update

### Preconditions

- A SIM card is active on the device. The SIM settings section is available in Messaging (`Settings > Advanced` with one active SIM).
- Two compatible signed Messaging builds are available; both support the settings being tested. The carrier supports delivery reports.

### Steps

1. In the older build, open `Settings` (`General` with multiple SIMs), disable `Outgoing message sounds`, and enable `In-conversation message sounds`.
2. In Messaging, open `Settings > Advanced` with one active SIM. With multiple active SIMs, open `Settings` and select the relevant SIM.
3. Enable `SMS delivery reports` and disable `Auto-retrieve`.
4. Install the newer build over the older one without clearing data.
5. Open the general settings and settings for the same SIM.

### Expected Result

- Both sound switches retain the configured values.
- `SMS delivery reports` remains enabled and `Auto-retrieve` remains disabled for the same SIM.

---

## Preserving different drafts after an update

### Preconditions

- Two compatible versions of Messaging are available.
- Different drafts are saved in different conversations, one containing a photo.

### Steps

1. Install the newer version over the older version without clearing data.
2. Open the conversations and check the drafts.
3. Send only one of them.

### Expected Result

- Each draft retains its own content.
- Only the selected draft is sent.
- Other drafts remain unchanged.

---

## Preserving widgets after updating Messaging

### Preconditions

- Two compatible versions of Messaging are available.
- Conversation Widgets for different conversations have been added to the home screen.

### Steps

1. Install the newer version over the older version without clearing data.
2. Receive SMS messages in these conversations.
3. Check the widgets and open the conversations through them.

### Expected Result

- The widgets remain on the home screen, update, and open the corresponding conversations.

---

## Preserving blocked contacts after an update

### Preconditions

- Two compatible versions of Messaging are available.
- The older version contains a blocked contact and unblocked contacts.

### Steps

1. Install the newer version without clearing data.
2. Open the blocked contacts list.
3. Check the original states.
4. Unblock the contact and receive an SMS from them.

### Expected Result

- The blocked contact remains on the list until unblocked.
- Other contacts are not blocked automatically.
- The new SMS is accessible after unblocking.

---

## Preserving conversation states after an update

### Preconditions

- Two compatible versions of Messaging are available.
- The older version contains pinned, archived, unread, and blocked conversations, as well as a draft.

### Steps

1. Note the original states.
2. Install the newer version over the older one.
3. Check the main list, `Archived`, and the blocked contacts list.
4. Open the histories and the draft.

### Expected Result

- Conversation states, messages, and the draft are preserved.
- The update does not create new conversations or duplicate messages.

---

## Preserving selected SIMs after updating Messaging

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Two compatible signed builds are available. Different SIMs have been manually selected in different conversations.

### Steps

1. Record the current app version and selected SIMs.
2. Install the newer build over the older one without clearing data.
3. Open the conversations and check the selected SIMs.
4. Send an SMS from each conversation and check the sender's numbers.

### Expected Result

- Each conversation retains its SIM selection after the update.
- Sending uses the corresponding numbers rather than automatically using the system default SIM.

---

## Preserving disabled conversation notifications after an update

### Preconditions

- Compatible older and newer versions of Messaging are available.
- In the older version, notifications are disabled for one conversation and enabled for the others.

### Steps

1. Install the newer version without clearing data.
2. Open the conversation notification settings.
3. Put the app in the background and receive an SMS in the conversation with notifications disabled and in another conversation.
4. Restart the app and check the settings again.

### Expected Result

- Disabled notifications remain disabled.
- A notification appears for the other conversation.
- Messages are preserved in their histories.

---

## Preserving individual sound and vibration settings after an update

### Preconditions

- Compatible Messaging versions supporting sound and vibration settings are available.
- In the older version, a conversation uses a sound different from the general setting, and vibration is disabled.

### Steps

1. Install the newer version without clearing data.
2. Check the conversation's system notification settings.
3. Put the app in the background and receive SMS in this and another conversation.
4. Reopen settings.

### Expected Result

- The individual sound and vibration settings are preserved.
- Other conversations retain their own settings.

---

## Using Pin after updating from a version without Pin

### Preconditions

- Compatible older and newer versions without and with Pin, respectively, are available.
- Several conversations exist in the older version.

### Steps

1. Install the newer version without clearing data.
2. Check the list and histories.
3. Pin one conversation.
4. Close and reopen Messaging.
5. Receive an SMS in another conversation.

### Expected Result

- Existing histories are accessible and are not pinned automatically.
- The selected conversation can be pinned, and its pinned state is preserved.
- Receiving an SMS in another conversation does not unpin it.

---

## Accessing a large message history after updating Messaging

### Preconditions

- Two compatible Messaging versions are available.
- The older version contains a conversation with a large history, for example 1,000 SMS messages, and other conversations.

### Steps

1. Install the newer version without clearing data.
2. Open the large history and check its beginning and end.
3. Open the other conversations.

### Expected Result

- Previously saved messages are accessible in their respective conversations.
- The order and content of the history remain unchanged.

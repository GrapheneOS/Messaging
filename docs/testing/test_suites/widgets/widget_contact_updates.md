# Widget Contact Updates

## Updating a widget after saving an unknown number in Contacts

### Preconditions

- A conversation with an unknown number exists.
- A Conversation Widget large enough to display an avatar has been added.

### Steps

1. Save the number in Contacts with a name and photo.
2. Return to the home screen.
3. Receive an SMS from this number.
4. Open the conversation from the widget.

### Expected Result

- After updating, the saved contact details and new message are displayed.
- The widget opens the existing conversation with its preserved history.

---

## Updating a contact name and avatar in both widget types

### Preconditions

- A conversation with a saved contact exists.
- Both widget types have been added at sizes that display avatars.

### Steps

1. Change the contact's name and photo in Contacts.
2. Return to the home screen.
3. Receive an SMS from the contact.
4. Check both widgets.

### Expected Result

- Both widgets display the new name.
- Visible avatars match the new photo.
- The new SMS appears in the existing conversation.

---

## Deleting and recreating a contact with active widgets

### Preconditions

- A saved contact with an avatar and conversation exists.
- Both widget types have been added.

### Steps

1. Delete the contact in Contacts.
2. Check the widgets.
3. Save the same number again with a different name and photo.
4. Receive a new SMS from the contact.
5. Check the widgets.

### Expected Result

- After deletion, the number and default avatar are displayed.
- After recreating the contact, the new name and photo are displayed.
- The new SMS appears in the previous conversation.

---

## Updating a contact name in widgets when receiving an SMS

### Preconditions

- Both widget types have been added for a saved contact.

### Steps

1. Change the contact's name in Contacts and save it.
2. Immediately after the change, receive an SMS from the contact.
3. Return to the home screen.
4. Open the conversation from each widget.

### Expected Result

- Both widgets display the new name and received SMS.
- The old name does not return.
- Both widgets open the original conversation.

---

## Updating large avatars in widgets

### Preconditions

- Both widget types have been added with avatars displayed for saved contacts.
- Two different photos have been prepared for avatars: one normal-sized and one 4096×4096 pixels.

### Steps

1. Set the normal-sized photo as the contact avatar. Check the app and widgets.
2. Replace the avatar with the 4096×4096 photo.
3. Receive an SMS from the contact and check both widgets.
4. Open the conversation from each widget.

### Expected Result

- The app and widgets display the contact's new photo.
- The new avatar does not replace avatars of other contacts.
- Both widgets open the correct conversation.

---

## Adding a Conversation Widget for a contact without message history

### Preconditions

- A saved contact exists in Contacts without a conversation yet.
- A Conversation List Widget has been added.

### Steps

1. Add a Conversation Widget and select the contact.
2. Check that the contact has not received a message automatically.
3. Open the new widget and send an SMS.
4. Return to the home screen.

### Expected Result

- Configuring the widget does not send a message.
- After explicitly sending, the recipient receives one SMS.
- The widget opens and displays the history of the selected contact.

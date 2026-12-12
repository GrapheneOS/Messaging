# Widget Contact Updates

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Updating a widget after saving an unsaved number in Contacts

### Preconditions

- A conversation with an unsaved number contains a received SMS.
- A widget that displays avatars has been added for this conversation.

### Steps

1. Verify that the widget displays the phone number.
2. Save the number in Contacts with a name and photo.
3. Receive an SMS from that number.
4. Return to the home screen.
5. Verify that the widget displays the contact's name, photo, and new SMS.
6. Open the conversation using the widget header.
7. Verify that the existing conversation opens and displays the previous messages and new SMS.

### Expected Result

- After the update, the saved contact information and new message are displayed.
- The widget opens the existing conversation with its preserved history.

---

## Changing a contact's name and photo

### Preconditions

- A conversation with a saved contact contains incoming SMS. The contact has a saved photo. Both widget types have been added. The list widget also displays another contact with a photo.

### Steps

1. Change the contact's name and photo in Contacts.
2. Immediately after saving the changes, receive an SMS from the contact.
3. Return to the home screen. Verify that both widgets display the updated name, updated photo, and new SMS.
4. Open the conversation from both widgets, one at a time.
5. Verify that the correct conversation opens and displays the previous messages and new SMS.
6. Return to the home screen after each opening.
7. Wait for the next widget refresh. Verify that the previous name and photo do not reappear and that the other contact's data is unchanged.
8. Remove only the target contact's photo in Contacts.
9. Return to the home screen without sending or receiving new messages.
10. Verify that both widgets display the updated name and the default avatar.
11. Open the conversation and verify that the previous messages and new SMS are preserved.

### Expected Result

- Both widgets display the updated name and photo after the contact changes.
- The default avatar is displayed after removing the photo.
- The contact's name and messages are preserved.
- Other contacts' data remains unchanged.

---

## Deleting and re-creating a contact with active widgets

### Preconditions

- A saved contact with a photo has a conversation containing incoming SMS messages.
- A conversation list widget and a widget for this conversation have been added. Both display avatars.

### Steps

1. Delete the contact in Contacts.
2. Return to the home screen.
3. Verify that both widgets display the phone number and default avatar instead of the saved name and photo.
4. Save the same number again with a different name and photo.
5. Receive an SMS from the contact.
6. Return to the home screen.
7. Verify that both widgets display the new name, new photo, and received SMS.
8. Open the conversation from the widget.
9. Verify that the previous messages and new SMS are displayed in the existing conversation.

### Expected Result

- After deleting the contact, the phone number and default avatar are displayed.
- After saving the contact again, the new name and photo are displayed.
- The new SMS appears in the existing conversation.

---

## Extra Coverage

### Displaying large contact photos

#### Preconditions

- Two saved contacts have photos and incoming SMS messages. A conversation list widget and a widget for the first conversation have been added. Both display avatars.

#### Test Data

| Photo | Source image resolution |
|---|---|
| First | 1024 × 1024 pixels |
| Second | 4096 × 4096 pixels |

#### Steps

1. Set the first photo for the first contact.
2. Verify that the photo is displayed in Messaging and both widgets.
3. Replace it with the second photo.
4. Receive an SMS from the contact.
5. Return to the home screen. Verify that both widgets display the new photo and received SMS.
6. Verify that the other contact's photo is unchanged.
7. Open the conversation from each widget and check its messages.

#### Expected Result

- Contact photos are displayed in Messaging and the widgets.
- The widgets update after the photo changes.
- Other contacts' photos remain unchanged. Messages are preserved.

---

### Using multiple widgets with large contact photos and MMS

#### Preconditions

- Several contacts have different photos from source files measuring 1024 × 1024 and 4096 × 4096 pixels. Their conversations contain incoming SMS messages and downloaded MMS messages with photos. A conversation list widget and several conversation widgets have been added.

#### Steps

1. Receive new SMS messages from the contacts.
2. Return to the home screen. Verify that the widgets display the corresponding photos and new messages.
3. Resize the widgets.
4. Receive another SMS in one conversation.
5. Verify that the new SMS appears only in the corresponding widgets.
6. If `View more conversations` or `View more messages` is displayed, tap the row and check the opened list or conversation.
7. Open the conversations from the widgets, one at a time, and check the previous and new messages.

#### Expected Result

- Widgets refresh after receiving SMS messages and being resized.
- Messages and photos from different contacts are not mixed.
- Widgets open the correct conversations. Previous messages are accessible.

---

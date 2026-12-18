# Widget Configuration

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Updating widgets for different conversations independently

### Preconditions

- Widgets for two different conversations have been added.

### Steps

1. Receive an SMS in the first conversation.
2. Verify that the new SMS appears only in the first widget.
3. Receive an SMS with different text in the second conversation.
4. Verify that the new SMS appears only in the second widget.
5. Open the second conversation from its widget and send an SMS reply.
6. Verify that the recipient receives the SMS with the correct text.
7. Return to the home screen.
8. Verify that the sent SMS appears only in the second widget.
9. Open both conversations by tapping their widget headers, one at a time. Check the phone numbers and messages. Return to the home screen after each opening.

### Expected Result

- Each widget displays messages only from its own conversation.
- Tapping a widget opens the corresponding conversation.

---

## Using multiple widgets for the same conversation

### Preconditions

- Three widgets have been added for the same conversation, which contains existing messages.

### Steps

1. Receive a new SMS.
2. Verify that it appears in all three widgets.
3. Open the conversation from each widget in turn. Verify that the previous messages and new SMS are displayed.
4. Return to the home screen after each opening.
5. Open the conversation from one widget and delete the received SMS.
6. Return to the home screen. Verify that the deleted SMS disappears from all widgets and the previous messages remain.
7. Open the conversation from each widget. Verify that the deleted SMS is absent and the previous messages remain.
8. Return to the home screen and remove one widget.
9. Receive another SMS with different text.
10. Verify that it appears in both remaining widgets and the removed widget does not reappear.
11. Open the conversation from each remaining widget. Verify that the correct conversation opens with the corresponding messages.

### Expected Result

- All widgets for the conversation update after an SMS is received or deleted.
- Removing one widget does not affect the others.
- The remaining widgets display and open the correct conversation.

---

## Restoring widgets after a device reboot

### Preconditions

- A conversation list widget and widgets for different conversations have been added.
- The widgets have different sizes.

### Steps

1. Reboot the device.
2. Unlock it and open the home screen.
3. Verify that all widgets remain present and their sizes and contents are unchanged.
4. Receive SMS messages with different text in the conversations that have widgets.
5. Verify that each new SMS appears in its corresponding widget.
6. Open each conversation from its widget. Check the phone numbers or group participants and messages.

### Expected Result

- Widget configurations and sizes are preserved.
- Messages appear in the corresponding widgets.
- Tapping a widget opens the correct conversation.

---

## Widget behavior after deleting its conversation

### Preconditions

- A conversation list widget has been added.
- Widgets have been added for two different conversations containing messages.

### Steps

1. Delete the first conversation in Messaging.
2. Return to the home screen.
3. Verify that the deleted conversation disappears from the list widget.
4. Verify that its conversation widget prompts for configuration.
5. Verify that the second conversation's widget is unchanged.
6. Receive an SMS from the participant of the deleted conversation.
7. Verify that a new conversation appears in the list widget and that the original conversation widget still requires configuration.
8. Configure the conversation widget for the new conversation.
9. Open the conversation from the widget.
10. Verify that the new SMS is displayed and the deleted messages are absent.

### Expected Result

- The deleted conversation disappears from the list widget, and its conversation widget requires configuration.
- Other widgets retain their histories.
- The new conversation appears in the list widget after the SMS arrives.
- After reconfiguration, the conversation widget displays the new history, not the deleted history.

---

## Finding an older conversation when adding a widget

### Preconditions

- The list contains more than five conversations with saved contacts. The target conversation is not in the initial list of recent conversations.
- Another conversation widget is already present on the home screen.

### Steps

1. Start adding a new conversation widget.
2. Verify that the target conversation is not displayed in the initial list.
3. Search for it by contact name without tapping `Show more`.
4. Select the correct phone number and complete configuration.
5. Tap the new widget's header. Check the opened conversation's history and verify that the existing widget is unchanged.

### Expected Result

- Search finds a conversation outside the initial list.
- The new widget opens the selected conversation's history.
- The previously added widget remains unchanged.

---

## Widget behavior after revoking Contacts permission

### Preconditions

- A conversation list widget and a conversation widget have been added. Messaging has Contacts permission. Both widgets display the contact's name and photo.

### Steps

1. Open `Settings > Apps > Messaging > Permissions > Contacts` and deny access.
2. Return to the home screen and check both widgets before opening Messaging.
3. Resize both widgets to a different supported size category. Wait for a confirmed refresh.
4. After the refresh, verify that a missing-permissions message is displayed instead of the conversation contents.
5. Open Messaging and restore Contacts permission.
6. Change the contact's name and photo. Receive an SMS from that contact.
7. Return to the home screen. Verify that both widgets display the messages, updated name, and updated photo where avatars are visible.
8. Open the conversation from each widget and check the previous messages and the new SMS.

### Expected Result

- After access is revoked and a refresh checks the required permissions, conversation contents are unavailable and a missing-permissions message is displayed.
- After access is restored, the widgets display the messages and current contact information.
- Widget reconfiguration is not required. Messages are preserved.

---

## Widget behavior after changing the default SMS app

### Preconditions

- Another SMS app is installed. Both types of Messaging widgets have been added.

### Steps

1. Open `Settings > Apps > Default apps > SMS app` and select the other app.
2. Return to the home screen and check both widgets.
3. Resize both widgets to a different supported size category and wait for a confirmed refresh.
4. Verify that a missing-access message is displayed instead of conversation contents after the refresh.
5. Open Messaging and set it as the default SMS app again. Grant the requested permissions.
6. Receive an SMS in the conversation that has a conversation widget.
7. Return to the home screen. Verify that both widgets display the conversations and the new SMS.
8. Open the conversation from each widget and check the previous messages and the new SMS.

### Expected Result

- After changing the default SMS app and refreshing the widgets, conversation contents are unavailable.
- After Messaging is restored as the default SMS app, the widgets display their corresponding conversations again.
- Previous messages and widget configurations are preserved.

---

## Adding a conversation widget for a contact without message history

### Preconditions

- A contact with no existing conversation is saved in Contacts.
- A conversation list widget has been added.

### Steps

1. Start adding a conversation widget.
2. Select the contact with no existing conversation and complete configuration.
3. Verify that the recipient has not received an SMS automatically.
4. Tap the new widget's header.
5. Verify that the conversation with the selected contact opens and contains no messages.
6. Send an SMS.
7. Verify that the recipient receives exactly one SMS with the correct text.
8. Return to the home screen.
9. Verify that the sent SMS appears in both widgets.
10. Open the conversation from the new widget and check the phone number and sent SMS.

### Expected Result

- Configuring the widget does not automatically send a message.
- After manual sending, the recipient receives one SMS.
- The widget opens and displays the selected contact's conversation history.

---

## Adding the conversation list widget

### Preconditions

- Messaging contains conversations with messages.

### Steps

1. Return to the device's home screen.
2. Long-press an empty area to open the home screen menu.
3. Select `Widgets`.
4. Find Messaging and select its conversation list widget.
5. Tap `+ Add`.
6. Verify that the widget appears on the home screen and displays the app name and `+` button in its header.
7. Compare the conversations in the widget with the Messaging conversation list.
8. Tap a widget row and verify that the correct conversation opens.

### Expected Result

- The widget is added to the home screen.
- Existing conversations and their last messages are displayed.
- Tapping a row opens the correct conversation.

---

## Adding a conversation widget

### Preconditions

- Messaging contains several conversations with different messages.

### Steps

1. Open the system `Widgets` menu.
2. Find Messaging and select its conversation widget.
3. Add the widget to the home screen.
4. Select an existing conversation.
5. Verify that the widget displays messages from the selected conversation.
6. Tap the widget header and verify that the correct conversation opens.

### Expected Result

- The widget is added to the home screen and displays messages from the selected conversation.
- Tapping its header opens the corresponding conversation.

---

## Resizing widgets

### Preconditions

- A conversation list widget and a widget for a conversation containing incoming SMS messages have been added. Both display avatars.
- The launcher supports changing widget width and height.

### Steps

1. Long-press the conversation list widget to select it.
2. Reduce its width, then its height. Verify that text and controls are readable and do not overlap.
3. Resize the widget to the smallest supported size. Check the displayed messages.
4. Resize it to the largest supported size and check the displayed messages.
5. Restore the original size. Verify that avatars are displayed again.
6. Open a conversation from the widget and verify that its messages are preserved. Return to the home screen.
7. Repeat the test for the conversation widget.

### Expected Result

- Both widgets can be resized within the width and height ranges supported by the launcher.
- Text and controls do not overlap, and messages remain accessible.
- If a smaller layout is designed to hide avatars, they are hidden and reappear when the original size is restored.
- The widgets open their corresponding conversations and messages are preserved.

---

## Removing and re-adding the conversation list widget

### Preconditions

- Both widget types have been added.

### Steps

1. Remove the conversation list widget from the home screen.
2. Verify that the conversation widget remains.
3. Open Messaging and verify that conversations and messages are preserved.
4. Add the conversation list widget again.
5. Verify that it displays the existing conversations.

### Expected Result

- Removing a widget does not delete conversations or messages.
- Other widgets remain unchanged.
- After being added again, the list widget displays existing conversations.

---

## Extra Coverage

### Widget data and navigation in different user profiles

#### Preconditions

- Use separate Owner and secondary profiles on a supported GrapheneOS device. Establish whether calls and SMS are allowed and whether the launcher supports widgets in each profile.
- Save the same number with different contact names and photos in the two profiles. Prepare known message histories and separate local drafts, where supported.
- Configure a conversation list widget and a conversation widget in each profile where possible. Record the expected widget data from Messaging in each profile.

#### Steps

1. In the Owner profile, check both widgets. Tap a known conversation row or the conversation widget header.
2. Compare the contact, conversation, and history with Messaging in Owner.
3. Return to the home screen.
4. Switch to the secondary profile and configure its widgets separately if supported. Check the rows and tap the appropriate row or header. Compare the contact, available data, and opened conversation with Messaging in the secondary profile.
5. Change the contact's name and photo only in the secondary profile. Change its local draft if supported.
6. Wait for the normal refresh, compare both widgets in that profile, and open the correct conversation.
7. Switch to Owner. Check both widgets and verify that the local contact and draft are unchanged.
8. Switch to the secondary profile. Remove only its widget instance and configure it again if supported.
9. Switch back to Owner and verify that its widget configuration is unchanged. Restore the original settings and contacts.

#### Expected Result

- Each configured widget uses only the conversation and data available to its own profile under the OS policy. Tapping a row or header opens the correct conversation in that profile.
- Changing a contact or local draft only in the secondary profile does not replace it in Owner widgets. Shared SMS history allowed by the OS is acceptable; separate profiles do not necessarily mean separate SMS histories.
- Removing or reconfiguring a secondary-profile widget does not change the Owner instance.

---

### Changing the conversation of an existing widget

#### Preconditions

- Two conversation widgets are configured for different conversations A and B. A third conversation C exists. The launcher supports reconfiguring existing widgets.

#### Steps

1. Open the settings for the widget currently configured for A. Select conversation C and finish setting up the widget. Verify that the first widget displays C and the second displays B.
2. Receive SMS messages with different text in A, B, and C.
3. Verify that only messages from C appear in the first widget and only messages from B appear in the second.
4. Open each configured conversation by tapping its widget header.

#### Expected Result

- The first widget displays C instead of A; the second remains configured for B. Each widget opens the corresponding history. Conversation A remains accessible in Messaging.

---

### Canceling conversation widget configuration

#### Preconditions

- A Messaging widget is already present on the home screen.

#### Steps

1. Start adding a new conversation widget.
2. On the conversation selection screen, use Back without selecting a conversation.
3. Return to the home screen. Verify that the previously added widget is unchanged and that no widget for an unselected conversation appears.
4. Start adding a widget again.
5. Select a conversation and complete configuration.
6. Verify that the new widget displays the selected conversation.

#### Expected Result

- Adding a widget can be canceled.
- Previously added widgets remain unchanged. No conversation is selected automatically.
- A widget can be added and configured again after cancellation.

---

### Adding a widget before completing Messaging setup

#### Preconditions

- Messaging's initial setup is incomplete. Messaging does not have the required permissions.

#### Steps

1. Add a conversation list widget.
2. Verify that `Messaging needs permission to SMS, Phone and Contacts.` is displayed.
3. Open Messaging and complete its initial setup.
4. Return to the home screen.
5. Receive an SMS.
6. Verify that the widget displays the conversation with the received SMS.
7. Tap the conversation row and verify that the conversation opens.

#### Expected Result

- Messages are unavailable in the widget until the required permissions are granted.
- A missing-permissions warning is displayed.
- After setup, the widget displays messages and opens the correct conversation.

---

### Widgets from two installed versions of Messaging

#### Preconditions

- Messaging and Messaging d are installed. Messaging d is the default SMS app and has the required permissions. Messaging does not have the required permissions.

#### Steps

1. Open `Widgets` and verify that widgets are available for both apps.
2. Add conversation list widgets for Messaging and Messaging d.
3. Verify that the Messaging widget displays `Messaging needs permission to SMS, Phone and Contacts.`, and the Messaging d widget displays conversations.
4. Tap a row in the Messaging d widget. Verify that the correct conversation opens in Messaging d.
5. Return to the home screen.
6. Remove the Messaging widget.
7. Verify that the Messaging d widget remains and opens conversations.

#### Expected Result

- Widgets from the two apps can be added independently.
- Each widget's content reflects its own app's access to messages.
- Removing one widget does not affect the other.

---

### Widget appearance when changing the device theme

#### Preconditions

- Both widget types have been added.

#### Steps

1. Enable the device's light theme.
2. Return to the home screen. Verify that text and controls in both widgets are readable.
3. Open conversations from both widgets, one at a time, and verify that the correct conversations open. Return to the home screen.
4. Enable the device's dark theme.
5. Return to the home screen and check the readability of text and controls in both widgets.
6. Open a conversation from each widget.
7. Verify that messages are preserved.
8. Restore the original device theme.

#### Expected Result

- Widgets are available in light and dark themes.
- Text and controls are readable.
- Widgets open the correct conversations. Messages remain unchanged.

---

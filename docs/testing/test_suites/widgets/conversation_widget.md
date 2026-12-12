# Conversation Widget

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Message count limit in the conversation widget

### Preconditions

- A conversation contains at least 26 text SMS messages. The widget size allows all available rows to be scrolled through, and no additional launcher or resource limits apply.

### Steps

1. Add a widget for this conversation.
2. Scroll to the oldest messages displayed in the widget.
3. Count the messages separately from the navigation row. Verify that the latest 25 messages and `View more messages` are displayed.
4. Tap `View more messages`.
5. Verify that the correct conversation opens and all messages, including older ones, are accessible.

### Expected Result

- The widget displays the latest 25 messages.
- `View more messages` is displayed when older messages exist.
- Tapping the row opens the full conversation history.

---

## Updating widgets after deleting the latest message

### Preconditions

- A conversation contains three short SMS messages with different text. Record their order. There is no draft, and no new messages arrive during the test.
- A conversation list widget and a widget for this conversation have been added.
- Other conversations are present in the list.

### Steps

1. Delete the newest SMS in the target conversation.
2. Return to the home screen and wait for the widgets to refresh. Check the two remaining messages and the updated conversation preview.
3. Open the conversation by tapping its widget header and check the remaining history.
4. Delete the older of the two remaining messages.
5. Return to the home screen. Verify that the conversation widget shows only the remaining SMS and that the list widget preview is unchanged.
6. Reopen the conversation. Verify that only the middle SMS from the original sequence remains.

### Expected Result

- After each deletion, the conversation widget no longer displays the deleted SMS. The remaining messages retain their original order.
- After the first deletion, the list widget displays the middle SMS from the original sequence. After the second deletion, the preview is unchanged and that SMS remains in the conversation.
- Other conversations in the widget remain unchanged.

---

## Updating both widget types after sending and receiving SMS

### Preconditions

- A conversation list widget and a widget for the target conversation have been added.
- SMS sending and receiving are available, and the other device is accessible. The target conversation has no draft. Record its history and the history of another conversation.

### Steps

1. Receive three short SMS messages with different text in the target conversation, one at a time.
2. After each SMS arrives, wait for the widgets to refresh. Verify that the list widget displays the latest SMS text and the correct message is added to the conversation widget.
3. Verify that the three incoming SMS messages in the conversation widget have the same order and text as in the conversation history, and that the list widget shows the latest SMS text.
4. Open the conversation by tapping the widget header and send a short reply. Verify successful sending and receipt on the other device.
5. Return to the home screen. Verify that both widgets display the sent SMS as the latest message.
6. Repeat steps 4 and 5 with a different reply.
7. Verify that the list widget displays the last sent text and that the conversation widget displays the three new incoming and two outgoing SMS messages in chronological order.
8. Verify that the other conversation is unchanged.

### Expected Result

- After each incoming or outgoing SMS, the list widget displays the latest message text.
- The conversation widget displays the three incoming and two outgoing SMS messages in chronological order, together with older messages within its displayed history.
- No messages from other conversations appear in the conversation widget. The other conversation's preview and history remain unchanged.

---

## Displaying an MMS in a widget before and after downloading

### Preconditions

- In the device's Owner profile, Messaging is the default SMS app. An active SIM is available and MMS downloading works.
- Record the original `Auto-retrieve` setting and disable it before receiving the MMS.
- A widget has been added for the conversation that will receive the MMS.

### Steps

1. Receive an MMS containing a photo without opening the conversation.
2. In the widget, verify that the MMS is marked as not downloaded and that no downloaded photo is shown.
3. Open the conversation by tapping the widget header, find the undownloaded MMS, and tap `Tap to download`.
4. Wait for the download to finish or for the agreed observation period to end. Return to the home screen.
5. If downloading succeeds, verify that the widget displays the received MMS content without duplicates and compare the photo with the sent photo. Otherwise, record the widget state and verify that the unavailable attachment is not presented as downloaded.
6. Restore the original `Auto-retrieve` setting.

### Expected Result

- Before downloading, the MMS is displayed as not downloaded. An unavailable attachment is not presented as downloaded.
- After a successful download, the widget displays the received MMS content without duplicates.

---

## Displaying an SMS sending failure and retry in the conversation widget

### Preconditions

- A conversation widget has been added.
- With all SMS sending routes unavailable, the configuration produces a final sending failure rather than only waiting for the network.

### Steps

1. Open the conversation.
2. Enable airplane mode and turn off Wi-Fi. Send an SMS.
3. Wait for the final error `Not sent. Tap to try again.`.
4. Return to the home screen and verify that the widget displays the sending failure.
5. Disable airplane mode, restore connectivity, and open the conversation.
6. If the error remains, long-press the empty area next to the SMS to select it and tap `Send`.
7. Verify successful sending and that the recipient receives exactly one SMS containing the original text.
8. Return to the home screen. Verify that the error is gone and the SMS appears exactly once.

### Expected Result

- The widget displays a sending failure when an SMS reaches a final failed state.
- The error disappears after successful sending on retry.
- No duplicate SMS appears, and the recipient receives one message.

---

## Opening an SMS or a photo from the conversation widget

### Preconditions

- A widget is configured for a specific conversation. It displays a text SMS with known content and a fully downloaded MMS with a known photo. Record the conversation history.
- For the additional variant, prepare a fully downloaded MMS containing two different photos whose attachment order can be independently established. Its row is visible in the same widget. Avoid unrelated updates.

### Steps

1. Tap the SMS row. Verify that the correct conversation opens at the selected SMS, then return to the home screen.
2. Tap the row of the MMS containing a photo. Compare the opened photo with the known photo, close the viewer, and verify the conversation and message.
3. Return to the home screen. Tap the widget header and verify that the photo does not open automatically. Return to the home screen again.
4. Tap the row of the MMS containing two photos. Compare the opened photo with the first photo in the independently established attachment order.
5. Return to the conversation and open both photos from the original MMS, one at a time.
6. Return to the home screen and tap the widget header to confirm that no photo opens automatically.

### Expected Result

- Tapping the SMS row opens the correct conversation at the selected SMS. Tapping the MMS row opens its photo; closing the viewer returns to the corresponding conversation. Tapping the header opens the conversation without automatically opening an attachment.
- For an MMS containing two photos, the row opens the first photo in attachment order. Both photos remain accessible from the original MMS. The header opens only the conversation.

---

# Receiving

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Receiving identical SMS messages from one sender

### Preconditions

- An SMS sender is available. Record the initial number of messages with the chosen short text.

### Steps

1. Receive an SMS.
2. After verifying the first SMS, have the sender send the same text again as a separate SMS. Record both sends.
3. Count the two new entries in the sender's conversation. Close and reopen Messaging and count them again.

### Expected Result

- Two separate SMS messages with identical text appear in the conversation.
- After relaunching, both messages remain and neither is duplicated.

---

## Sending and receiving SMS at the same time in different conversations

### Preconditions

- Two test recipients are accessible. Each has a separate individual conversation with no sends in progress. Prepare four distinct texts, one per message.

### Steps

1. Send an SMS in the first conversation.
2. While the first outgoing SMS is still being sent, have both recipients send one SMS each.
3. Send an SMS in the other conversation.
4. Verify that each conversation contains its expected incoming and outgoing SMS with the prepared texts. Verify that each recipient received only the SMS addressed to them, with no duplicates.

### Expected Result

- All four messages appear in their corresponding conversations.
- Each recipient receives only the intended message, with no duplicates.

---

## Receiving SMS from a saved contact and an unknown number

### Preconditions

- Two senders are available. One sender's number is saved in Contacts and the other is not. No conversation yet exists for either sender.

### Steps

1. Receive one SMS from each sender.
2. Verify that the list contains two separate conversations, one showing the saved contact's name and one showing the unknown sender's number.
3. Open each conversation and compare its text with the corresponding sender's message.
4. Send a short text SMS in the conversation with the unknown number. Check both senders' devices.

### Expected Result

- The saved contact is displayed by name and the unknown sender by number.
- The incoming SMS messages appear in separate conversations.
- Only the unknown sender receives the reply.

---

## Receiving SMS from a sender that cannot receive replies

### Preconditions

- Use one active SIM and a verified alphanumeric SMS sender that cannot receive replies. Verify that the receiving SIM has no applicable alias or email gateway.
- Notifications are enabled and the conversation is closed.

### Steps

1. Receive an SMS while Messaging is in the background.
2. Open the notification shade. Check the sender name and message text, and verify there is no `Reply` action.
3. Open the conversation from the notification and check the sender name and SMS text again.
4. Verify that `You can't reply to this sender` appears in place of the message field. Check that the attachment, microphone, and send controls are unavailable. Do not attempt to send anything.

### Expected Result

- Both the notification and conversation show the sender name and SMS text.
- The notification has no `Reply` action. The conversation displays `You can't reply to this sender` instead of the message field and controls. The message field and the attachment, microphone, and send controls are unavailable.

---

## Receiving the same text from two different senders

### Preconditions

- Two test senders have numbers that remain distinct after normalization. Record both initial histories. Prepare one shared incoming text and two different replies.

### Steps

1. Receive one SMS with the same text from each sender.
2. Open each conversation and send its distinct test reply.
3. Verify that each recipient receives only their intended reply and that the two incoming SMS messages with identical text remain in separate conversations.

### Expected Result

- The incoming SMS messages appear in separate conversations.
- Each test recipient receives only the reply sent to their number.
- Messages with identical text from different senders are not merged.

---

## Showing a timestamp below the last SMS in a group of consecutive messages

### Preconditions

- An individual conversation is open. Messages from the same sender arrive on one SIM within the same day. No message has arrived in that conversation in the previous two minutes.

### Steps

1. Receive the first SMS and verify that a timestamp appears below it.
2. Receive a second SMS with different text within 30 seconds of the first. Verify that the timestamp appears only below the second SMS.
3. Wait at least 90 seconds after the second SMS and receive a third SMS with different text. Verify that a separate timestamp appears below it.
4. Return to the main list and reopen the conversation. Check the text, message order, and timestamp placement.

### Expected Result

- The first two messages share one timestamp below the second SMS.
- The third SMS has its own timestamp.
- The text, order, and timestamps remain unchanged after the conversation is reopened.

---

## Extra Coverage

### Receiving SMS from equivalent national and international sender addresses

#### Preconditions

- Use the Owner profile and one active test SIM whose home country matches the mobile network country. A sender or test setup can independently send SMS using the same valid sender number in national and international formats. Record both formats and verify that they represent the same number.
- The sender's conversation already contains incoming messages. No unrelated messages arrive during the test.

#### Steps

1. Receive an SMS from the number in national format. Open the conversation and compare the text with the original.
2. Receive a different SMS from the same number in international format. Check the conversation list before opening the SMS, then compare the conversation history.
3. Restart Messaging. Verify that the original messages and both new SMS messages are preserved. Check the number of conversations with this sender.

#### Expected Result

- With the SIM and mobile network countries matched, both verified equivalent formats resolve to one conversation.
- Both new SMS messages appear exactly once in that history, and earlier messages are preserved. No separate conversation is created for the other number format.

---

### Grouping messages by local date after a time zone change

#### Preconditions

- Use a dedicated test device or profile and a conversation with three incoming SMS messages containing different text. The recorded receipt times fall on two consecutive dates in the original time zone and on one date in the other. For example, 23:55 UTC on the first day and 00:05 and 00:10 UTC the next day all fall on the same date in UTC+02:00.
- Do not change the system clock or receive other messages during the test. Record the original Android time zone and automatic time zone setting. Work out the expected local dates from the receipt times in advance.
- For the separate date header format variant, prepare history with verified receipt times on different local dates: one in the current calendar year and one in the preceding year. Record the device date, time, and language.

#### Steps

1. Open the conversation in the original time zone. Check the three texts and their order. Check the date header above the oldest SMS and at the date boundary.
2. In Android date and time settings, change only the time zone.
3. Return to Messaging and reopen the same conversation.
4. Compare the message texts and order. Check the date headers and their placement.
5. Restore the original time zone settings, even if the test ends early. Reopen the conversation and check the original grouping.
6. For the separate header format variant, open the prepared history with one message from the current local calendar year and one from the previous year. Scroll to both messages, compare their headers with the known local dates, and check whether the year is shown. Verify that both messages remain in order.

#### Expected Result

- In the original time zone, each date has one header above its earliest message. There is no additional header between the two later SMS messages.
- In the other time zone, the message order is unchanged. One header appears for the shared local date, with no additional headers between the messages.
- Restoring the original time zone restores the original date grouping.
- The history header omits the year for a date in the current calendar year and includes it for a date in the previous year. The weekday, month, and day format depends on the locale. Check the date header in the conversation history, not the timestamp in the main conversation list.

---

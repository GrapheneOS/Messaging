# Messaging - Smoke Checklist

## Test Environment

- Application build:
- Main commit:
- OS build:
- Device:
- SIM configuration:
- User profile:

## Application

- [ ] Open Messaging and check that it launches without errors.
- [ ] Complete onboarding on a clean installation.
- [ ] Set Messaging as the default SMS application.
- [ ] Grant required permissions.
- [ ] Open the conversation list without errors.
- [ ] Open an existing conversation.
- [ ] Navigate back to the conversation list.

## Contacts and Conversations

- [ ] Create a conversation with a saved contact.
- [ ] Create a conversation using a manually entered phone number.
- [ ] Find a recipient by contact name.
- [ ] Verify contact name and avatar display.
- [ ] Verify existing message history.

## SMS

- [ ] Send a standard text SMS.
- [ ] Receive a standard text SMS.
- [ ] Send a Unicode SMS.
- [ ] Send a multipart SMS.
- [ ] Receive a multipart SMS.
- [ ] Verify outgoing message status.
- [ ] Check that received message content matches the original.
- [ ] Verify conversation list updates after sending and receiving messages.
- [ ] Verify failed message handling and retry.

## MMS

- [ ] Attach an image to a message.
- [ ] Send an MMS with an image.
- [ ] Receive and download an MMS.
- [ ] Open a received media attachment.
- [ ] Verify automatic MMS retrieval when enabled.

## Message Management

- [ ] Copy message text.
- [ ] Delete a message.
- [ ] Delete a conversation.
- [ ] Save and restore a message draft.

## Notifications

- [ ] Receive an SMS notification while Messaging is in the background.
- [ ] Open the correct conversation from a notification.
- [ ] Verify notification clearing after reading the message.
- [ ] Receive an MMS notification.

## Widgets

- [ ] Add the conversation list widget.
- [ ] Add a single conversation widget.
- [ ] Verify widget updates after receiving a message.
- [ ] Open the correct conversation from a widget.

## Settings and SIM

- [ ] Open application settings.
- [ ] Change an available setting and verify persistence.
- [ ] Verify SMS communication using the active SIM.
- [ ] Select a different SIM and send a message when multiple SIMs are available.

## Stability and Persistence

- [ ] Background and resume the application.
- [ ] Restart the application and verify message history.
- [ ] Reboot the device and verify message history.
- [ ] Verify message reception after reboot and required device unlock.
- [ ] Verify that no crash or ANR occurs during smoke execution.

## Conditional Smoke Checks

- [ ] Verify group messaging.
- [ ] Verify SMS communication in an authorized secondary user profile.
- [ ] Verify profile-specific message notifications.

## Result

- Status:
- Failed scenarios:
- Blocked scenarios:
- Related issues:

Conditional scenarios are executed only when the required feature and environment are available.

A build must not be considered smoke-tested successfully if critical communication or data integrity checks fail.

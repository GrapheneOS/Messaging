# Youtube Link Previews

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Turning off YouTube link previews

### Preconditions

- Internet access is available.
- Prepare three different links to supported YouTube videos with available thumbnails. Send each link in a separate test SMS. Use links whose thumbnails have not already loaded in this profile.

### Steps

1. Open `Settings > Privacy` with one SIM or no SIM, or `Settings > General > Privacy` with multiple SIMs.
2. Record the original `YouTube link previews` setting, then turn it off.
3. Return to the conversation and receive an SMS with the first link.
4. Check the message without opening the link.
5. Return to the conversation list, reopen `Privacy`, and turn on `YouTube link previews`. Receive an SMS with the second link, open the same conversation, and wait for the thumbnail.
6. Record whether a preview appeared for the first SMS.
7. Return to the conversation list, reopen `Privacy`, and turn off `YouTube link previews`.
8. Receive an SMS with the third link, open the same conversation, and check all three SMS messages after the setting takes effect.
9. Restore the original `YouTube link previews` setting after the test, even if the test ends early.

### Expected Result

- When the setting is off at the start, the first link does not show a thumbnail. With the setting on, the second link shows a thumbnail if available.
- After turning the setting off again, none of the three links shows a thumbnail.
- Text for all three links is preserved.

---

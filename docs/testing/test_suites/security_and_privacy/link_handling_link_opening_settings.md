# Link Handling Link Opening Settings

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Saving and canceling changes to the link opening mode

### Preconditions

- Messaging setup is complete and its interface language is English.

### Steps

1. Open `Settings > Privacy > Links in messages`. With multiple active SIMs, use `Settings > General > Privacy > Links in messages`. Record the selected mode.
2. Select a different mode and tap `Cancel`. Verify that the previous value is shown under the setting name. Reopen the dialog and check the selected option.
3. Select a different mode and tap `OK`. Check the value under the setting name, then reopen the dialog and check the selected option.
4. Close Messaging by swiping away its card in Recent Apps. Launch Messaging, open the same setting, and check the saved mode. Restore the mode recorded in step 1.

### Expected Result

- The dialog shows `Ask before opening`, `Open on tap`, and `Don't open`.
- Canceling preserves the previous mode. After tapping `OK`, the new value is shown under the setting name and when the dialog is reopened.
- The confirmed mode is preserved after reopening Messaging.

---

## Opening and copying links in different link opening modes

### Preconditions

- Two conversations contain SMS messages with different HTTPS links and text adjacent to the links. Both compose fields are empty.

### Steps

1. Open `Settings > Privacy > Links in messages` with one SIM or no SIM, or `Settings > General > Privacy > Links in messages` with multiple SIMs.
2. Select `Ask before opening` and tap `OK`.
3. Open the first conversation and tap the link. Verify that `Open link?` shows the destination domain and the full address.
4. Tap `Cancel`. Verify that the browser does not open.
5. Tap the link again and dismiss the dialog with Back. Verify that the conversation remains open.
6. Tap the link again, tap `Open`, and check the address in the browser. Return to Messaging.
7. Long-press the link to select it.
8. Verify that the link is selected and the browser does not open.
9. Select `Open link` and verify that the `Open link?` dialog appears.
10. Dismiss the dialog.
11. Select the link, tap `Copy link`, and paste the address into the message field without sending. Compare it with the original link, then clear the field.
12. In the link settings, select `Open on tap` and tap `OK`.
13. Open each conversation in turn and tap its link.
14. Verify that the browser opens the corresponding address without a warning. Return to Messaging after each check.
15. Long-press a link to select it.
16. Verify that the link is selected, the browser does not open, and `Open link` is available.
17. Tap `Copy link`, paste the address into the message field, compare it with the original link, and clear the field.
18. In the link settings, select `Don't open` and tap `OK`.
19. Tap the link in each conversation in turn. Verify that neither the browser nor a confirmation dialog opens.
20. Long-press a link to select it. Open the additional actions if necessary and verify that `Open link` is unavailable.
21. Tap `Copy link` and paste the address into the message field. Verify that the full address was copied without adjacent text, then clear the field.
22. Verify that the original SMS messages in both conversations remain unchanged.

### Expected Result

- With `Ask before opening`, the dialog shows the destination domain and full address. The browser opens only after confirmation.
- With `Open on tap`, a tap opens the corresponding address without confirmation. A long press does not open the browser.
- With `Don't open`, a tap does not open the browser and `Open link` is unavailable.
- Copying preserves the full link address without adjacent text. The original messages remain unchanged.

---

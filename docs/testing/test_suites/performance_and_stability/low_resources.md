# Low Resources

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Low storage warning

### Preconditions

- Use a dedicated test device, test files that can be deleted, and a recovery plan. Do not use personal data or fill the storage completely.
- Messaging is the default SMS app on an SMS-capable device. App notifications and the `Alerts` channel are enabled.
- Record the test SMS history in Messaging for comparison.

### Steps

1. Copy the prepared files to the device until Android shows a low storage warning, without filling the storage completely.
2. Verify that Messaging shows a low storage warning.
3. Delete the files added for the test. Within the agreed observation period, verify that Android clears its low storage warning, then check the Messaging low storage notification.
4. Receive a text SMS and check both the new message and the recorded history.

### Expected Result

- Messaging shows a low storage warning when Android reports the condition. Once storage is freed and Android clears the condition, the Messaging warning disappears within the agreed observation period.
- Previously stored messages are preserved, and new SMS messages can be received after storage is freed.

---

## Extra Coverage

### Receiving and saving MMS again after freeing device storage

#### Preconditions

- Use a dedicated test device, prepared files that can be safely deleted, and an MMS sender. Prepare a way to trigger low storage without filling it completely, and plan how to restore it.
- Record the original conversation history, available storage, and existing files in the save folder. After recording the result, remove only the files added for the test, even if it fails or the MMS does not arrive.

#### Steps

1. Trigger low storage and receive an MMS with a test photo. Try downloading it in Messaging. Record the actual outcome. Check the contents and location of any newly saved file, not just its name.
2. Remove the files added for the test and wait for storage to return to its normal state. If the same MMS can be downloaded again, retry the download and save the photo when available. Compare the saved photo with the original and check conversation histories.

#### Expected Result

- A failed download or save is not presented as a successfully downloaded attachment or saved file. After space is freed, a successful retry provides the correct photo and existing histories remain unchanged.

---

# Network Interruptions

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Resuming an MMS download after turning mobile data back on

### Preconditions

- The carrier can deliver MMS notifications while mobile data is off, but downloading MMS requires mobile data in this configuration.
- Record the initial mobile data state and the `Auto-retrieve` setting for the receiving SIM. Turn off `Auto-retrieve` under `Settings > Advanced` with one active SIM, or select the applicable SIM in `Settings` with multiple active SIMs. Before starting, verify that MMS does not download without mobile data in this configuration and record the result.
- An incoming photo MMS has not been downloaded yet.

### Steps

1. Turn off mobile data in Android settings.
2. Tap `Tap to download` and observe the download during the agreed window. Record a final failure, pending state, retry, or successful download separately. If the MMS downloads without mobile data, do not use that run to check recovery from a lost connection.
3. Turn mobile data back on.
4. Check whether the download resumes automatically. If it failed, the MMS has not expired, and `Tap to download` is available, tap it once. After it downloads, open the photo, compare it with the original, and verify that the history contains exactly one entry. Restore the original mobile data and `Auto-retrieve` settings even if the check ends early.

### Expected Result

- The photo does not download without mobile data when mobile data is required for MMS.
- After mobile data is restored, the MMS downloads and the photo opens.
- The conversation contains one incoming MMS with no duplicates.

---

## Interrupting an MMS download by disconnecting its active network

### Preconditions

- Record the receiving SIM's original `Auto-retrieve` setting and turn it off. Prepare an undownloaded one-to-one MMS with known text and a selected photo. The MMS must not expire during the check.
- The test setup or carrier allows you to confirm which connection is used to download the MMS. Turning off mobile data alone is not enough if the download can continue.

### Steps

1. Start downloading the prepared MMS manually. Verify that it is still downloading, then disconnect the connection in Android settings. Record whether it fails, stays pending or completes despite disconnection. If the download completes despite disconnection, repeat with a run in which the network loss actually interrupts the transfer and a download failure is observed.
2. Restore the connection. Wait for automatic recovery or download manually if that option is available and the MMS is still not downloaded. After it downloads, open the photo and compare it with the original. Verify that the text is preserved and that there is exactly one entry in the conversation. Restore the original `Auto-retrieve` setting.

### Expected Result

- An incomplete or undownloaded photo is not shown as successfully downloaded. After recovery, the original entry contains the complete text and photo without duplicates.

---

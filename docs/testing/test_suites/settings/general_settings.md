# General Settings

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Default settings after clearing app data

### Preconditions

- On a separate test device or in a test profile, clear Messaging data in Android through `Settings > Apps > Messaging > Storage & cache > Clear storage`. Complete initial setup and set Messaging as the default SMS app.

### Steps

1. Open `Settings` in Messaging. With multiple active SIMs, select `General`.
2. Verify that `Outgoing message sounds` is on and `In-conversation message sounds` is off.
3. Open `Privacy`. Verify that `YouTube link previews` is off and `Links in messages` is set to `Ask before opening`.

### Expected Result

- `Outgoing message sounds` is on.
- `In-conversation message sounds` is off.
- `YouTube link previews` is off.
- `Links in messages` is set to `Ask before opening`.

---

## Preserving general settings after reboot

### Preconditions

- Initial setup is complete. An SMS recipient, a conversation with a safe web link and a supported YouTube link, and a device with working sound and notifications are available.
- Record the original settings. For the initial test state, turn on `Outgoing message sounds`, turn off `In-conversation message sounds` and `YouTube link previews`, and select an available `Links in messages` value other than `Don't open`. Restore the recorded settings after the test.

### Steps

1. Open `Settings`. With multiple SIMs, select `General`.
2. Turn off `Outgoing message sounds` and turn on `In-conversation message sounds`.
3. In `Privacy`, turn on `YouTube link previews` and select `Don't open` for `Links in messages`.
4. Return to the main list and reopen general settings and privacy settings.
5. Verify that all four changed settings are preserved. Reboot the device.
6. Unlock the device, launch Messaging, and check all four settings. In the test conversation, send an SMS and verify that there is no outgoing sound. Receive a reply with the conversation open and check the incoming sound. Tap the safe link and verify that it does not open. Check the YouTube preview if a thumbnail is available. Restore all four original settings even if the test fails.

### Expected Result

- All four changed settings are preserved after reboot. Message sounds and link opening follow the saved settings. The YouTube preview is checked with a link that has an available thumbnail.

---

## Viewing open source licenses offline and returning to settings

### Preconditions

- Messaging setup is complete. Record the initial network state, turn off Wi-Fi and mobile data, and verify that no other network connection is active.

### Steps

1. Open `Settings` in Messaging. Select `General` if needed.
2. Open `Open source licenses`.
3. Scroll through the content and tap the Back button in the screen's top bar.
4. Open the licenses again and use Android Back. Restore the initial network state even if the test ends early.

### Expected Result

- Readable, nonempty license text is shown offline without an error or indefinite loading. If the content is taller than the screen, it can be scrolled.
- Both Back actions return to settings. The licenses screen can be opened again.

---

## Extra Coverage

### Messaging settings with no SIM and after inserting a SIM

#### Preconditions

- The device has no active SIMs.
- Messaging is the default SMS app and initial setup is complete.
- A test SIM whose carrier supports group MMS, SMS delivery reports, and wireless emergency alerts is available. The Android emergency alerts app is enabled.

#### Steps

1. Open `Settings` in Messaging with no active SIM.
2. Verify that general settings are available and `Advanced` is absent.
3. Open `Privacy`, change an available toggle, return to `Settings`, and reopen `Privacy`.
4. Check the saved value and restore the original value.
5. Insert and activate the SIM. Return to Messaging and open `Settings`.
6. Open `Advanced` when it appears. Check the settings in the `MMS` and `Advanced` sections.
7. Disable or remove the SIM. Open `Settings` in Messaging.

#### Expected Result

- With no active SIMs, `Default SMS app`, `Notifications`, `Outgoing message sounds`, `In-conversation message sounds`, `Privacy`, and `Open source licenses` are available. `Advanced` and individual SIM rows are absent.
- The change in `Privacy` is preserved.
- After one SIM is inserted and activated, `Advanced` appears in `Settings`.
- On the `Advanced` screen, the `MMS` section shows `Group messaging`, `Your phone number`, `Auto-retrieve`, and `Roaming auto-retrieve`. The lower `Advanced` section shows `SMS delivery reports` and `Wireless alerts`.
- After the last active SIM is disabled or removed, `Advanced` disappears and general settings remain available.

---

### Opening Android default app settings from Messaging

#### Preconditions

- Initial setup is complete and Messaging is the default SMS app. Record the current SMS app in Android `Settings > Apps > Default apps > SMS app`.
- The test conversation has a saved text draft and known history. If supported, run separate variants with no SIM, one SIM, and multiple SIMs. Restore the original configuration after the test.

#### Steps

1. Open `Settings` in Messaging. Select `General` if individual SIM rows are shown. Check the name under `Default SMS app`.
2. Tap `Default SMS app`. On the Android default apps screen, open the SMS app setting and check the selected app without changing it.
3. Use Android Back to return to Messaging. Check the general settings and the `Default SMS app` value.
4. Return to the test conversation and compare its saved draft and history with the initial state.

#### Expected Result

- The SMS app name matches Android settings.
- Tapping the setting opens Android default app settings, with Messaging selected for SMS. The role remains unchanged if no different app is selected.
- Messaging settings are available after returning, and the draft and history remain unchanged.

---

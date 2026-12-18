# Sms Mms Settings

**General conditions**

- Unless specified otherwise, Messaging initial setup is complete and Messaging is the default SMS app.
- Use separate test data and profiles for deletion, clearing app data, updates, and other actions that may change messages or settings.
- Record original settings and data before making changes. Restore modified settings, permissions, contacts, SIM configurations, and default apps after the test.
- UI labels refer to the English interface.
- Establish an observation period for message delivery, synchronization, and widget refresh for the device and network in use. This is not a performance requirement.

## Canceling changes to the device's phone number

### Preconditions

- One SIM is active and Messaging is the default SMS app. A known valid number is shown under `Settings > Advanced > Your phone number`. Record it.

### Steps

1. Open `Settings > Advanced > Your phone number` in Messaging.
2. Replace the number with another valid number and tap `Cancel`.
3. Verify that `Your phone number` still shows the original number.
4. Reopen the editor, clear the field, and tap `Cancel`.
5. Close Messaging by swiping away its card in Recent Apps.
6. Launch Messaging.
7. Open `Settings > Advanced` and verify that the original phone number is shown.

### Expected Result

- The original number is shown after each cancellation.
- Neither the replacement number nor the empty value is saved.

---

## Advanced settings after clearing app data with an active SIM

### Preconditions

- One SIM is active.
- On a dedicated test device or in an Owner test profile, clear Messaging data through `Settings > Apps > Messaging > Storage & cache > Clear storage`, complete initial setup, and set Messaging as the default SMS app.
- The carrier configuration supports group MMS, SMS delivery reports, and wireless emergency alerts. The Android emergency alerts app is enabled.

### Steps

1. Open `Settings > Advanced` in Messaging.
2. Verify that the `MMS` section contains `Group messaging`, `Your phone number`, `Auto-retrieve`, and `Roaming auto-retrieve`.
3. Verify that group messaging is set to `Send a single MMS to all recipients`, automatic retrieval is on, and roaming retrieval is off.
4. Verify that the lower `Advanced` section contains `SMS delivery reports` and `Wireless alerts`, and that delivery reports are off.
5. Close and reopen Messaging. Return to `Settings > Advanced` and verify that the checked settings remain unchanged.

### Expected Result

- The `MMS` section shows `Group messaging`, `Your phone number`, `Auto-retrieve`, and `Roaming auto-retrieve`.
- `Group messaging` is set to `Send a single MMS to all recipients`.
- `Auto-retrieve` is on and `Roaming auto-retrieve` is off.
- The lower `Advanced` section shows `SMS delivery reports` and `Wireless alerts`. Delivery reports are off.
- The values remain unchanged after reopening Messaging.

---

## Independent settings for two active SIMs

### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS.
- Messaging is the default SMS app in the Owner profile. `Auto-retrieve` and `SMS delivery reports` are available for both SIMs. Record all four original values.

### Steps

1. Open `Settings` in Messaging and select SIM A.
2. Turn off `Auto-retrieve` and turn on `SMS delivery reports` for SIM A.
3. Return to `Settings` and open SIM B. Turn on `Auto-retrieve` and turn off `SMS delivery reports`. Reopen the settings for SIM A and check its values.
4. Restart Messaging and check both combinations. Restore all four original values even if the test ends early.

### Expected Result

- SIM A retains `Auto-retrieve` off and `SMS delivery reports` on. SIM B retains `Auto-retrieve` on and `SMS delivery reports` off.
- Changing settings for one SIM does not affect the other.

---

## Roaming auto-retrieve depends on Auto-retrieve

### Preconditions

- One SIM is active. Messaging is the default SMS app in the device owner profile.

### Steps

1. Open `Settings > Advanced` and record the original values of `Auto-retrieve` and `Roaming auto-retrieve`.
2. Turn on both toggles in the `MMS` section.
3. Turn off `Auto-retrieve`. Try to change `Roaming auto-retrieve`.
4. Turn `Auto-retrieve` back on.
5. Verify that `Roaming auto-retrieve` is still on, then turn it off.
6. After recording the result, restore the original `Roaming auto-retrieve` value while `Auto-retrieve` is on, then restore the original `Auto-retrieve` value.
7. Restore both values even if the test ends early.

### Expected Result

- When `Auto-retrieve` is off, `Roaming auto-retrieve` cannot be changed.
- Turning `Auto-retrieve` on makes the roaming toggle available again and preserves its previous value.

---

## Extra Coverage

### Opening Android Wireless alerts and returning to SIM settings

#### Preconditions

- One SIM is active.
- `Wireless alerts` is available in the SIM settings. Record the original SIM setting values.

#### Steps

1. Open `Settings > Advanced` in Messaging.
2. Tap `Wireless alerts` in the lower `Advanced` section.
3. Verify that the Android emergency alerts screen opens.
4. Return to Messaging without changing Android alert settings and check the recorded SIM settings.

#### Expected Result

- The Android emergency alerts screen opens.
- Returning to Messaging shows `Advanced`. The SIM settings remain unchanged.

---

### Updating the Settings SIM list when active SIMs change

#### Preconditions

- Two SIMs with different numbers are active. Both can send and receive SMS, and Messaging is the default SMS app.
- Both SIMs support delivery reports. Record the original `SMS delivery reports` settings, both SIMs' active states, and the default SMS SIM. If the report settings match, set them to different values and record the test values. Restore the original settings after the test, even if it fails.

#### Steps

1. Open `Settings` in Messaging.
2. Verify that the `General` row and both SIM rows are shown.
3. Open the settings for the SIM that will be disabled and record its delivery report setting.
4. In Android, open `Settings > Network & internet > SIMs` and disable that SIM. The toggle label may vary by OS version. Leave the other SIM active.
5. Return to Messaging from Recent Apps without opening settings manually.
6. Wait for Android to confirm the change and check whether the disabled SIM's settings page closed.
7. Open `Advanced` and check the remaining SIM's settings.
8. Re-enable the disabled SIM in Android settings.
9. Return to Messaging. Close `Advanced` and reopen `Settings` if needed, then check both SIM rows and their settings.

#### Expected Result

- With two active SIMs, individual SIM rows and the `General` row are displayed.
- The disabled SIM's settings page closes instead of switching to the other SIM in place. With one active SIM, general settings include `Advanced` and there are no individual SIM rows.
- After re-enabling the SIM, both rows are shown again and their settings are preserved.

---

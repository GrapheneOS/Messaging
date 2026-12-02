# Sms Mms Settings

## Canceling edits to Your phone number preserves the saved value

### Preconditions

- One SIM card is active on the device.
- `Settings > Advanced > Your phone number` displays the valid test SIM number.

### Steps

1. Open `Settings > Advanced > Your phone number` in Messaging.
2. Replace the number with another valid test number and tap `Cancel`.
3. Check the number shown under `Your phone number`.
4. Reopen `Your phone number`, clear the value and tap `Cancel`.
5. Close and reopen Messaging. Check the number in `Settings > Advanced`.

### Expected Result

- After each cancellation, the original number is displayed.
- Neither the changed nor empty value is saved.

---

## Advanced settings after clearing app data with an active SIM

### Preconditions

- One SIM card is active on the device.
- Messaging data has been cleared through `Settings > Apps > Messaging > Storage & cache > Clear storage`; onboarding is complete in the owner profile.
- The carrier supports group MMS and delivery reports; the system supports Wireless alerts.

### Steps

1. Open `Settings > Advanced` in Messaging.
2. Check the options and values in the `MMS` section.
3. Check the options and values in the lower `Advanced` section.
4. Close and reopen Messaging, then return to `Settings > Advanced`.

### Expected Result

- The `MMS` section displays `Group messaging`, `Your phone number`, `Auto-retrieve` and `Roaming auto-retrieve`.
- `Send a single MMS to all recipients` is selected in `Group messaging`.
- `Auto-retrieve` is enabled and `Roaming auto-retrieve` is disabled.
- The lower `Advanced` section displays `SMS delivery reports` and `Wireless alerts`; `SMS delivery reports` is disabled.
- Values do not change after reopening.

---

## Entering an invalid number and clearing Your phone number

### Preconditions

- One SIM card is active on the device.
- `Settings > Advanced > Your phone number` contains a manually entered number different from the number provided by the system.

### Test Data

- `abc`, `+`, a valid test number with an added letter.
- An empty field.

### Steps

1. Open `Settings > Advanced > Your phone number` in Messaging.
2. Enter an invalid value and tap `OK`. Check the saved number. Repeat for the other invalid values.
3. Reopen `Your phone number`, delete all text and tap `OK`.
4. Check the number on the `Advanced` screen and after reopening Messaging.

### Expected Result

- Invalid values are not saved. If entering an invalid value is possible, an error appears.
- Saving an empty field removes the manually specified number. The SIM number or `Unknown` is displayed if the number is unavailable.

---

## Independent settings for two active SIMs

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- `Auto-retrieve` and `SMS delivery reports` are available on both SIMs.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Disable `Auto-retrieve` and enable `SMS delivery reports` on one SIM.
3. Set opposite values on the other SIM.
4. Restart Messaging and open settings for each SIM.

### Expected Result

- Each SIM retains its own combination of settings.
- Changing one SIM's settings does not affect the other.

---

## Roaming auto-retrieve dependency on Auto-retrieve

### Preconditions

- One SIM card is active on the device.
- Messaging is the default SMS app in the owner profile.

### Steps

1. Open `Settings > Advanced` in Messaging.
2. In the `MMS` section, enable `Auto-retrieve` and `Roaming auto-retrieve`.
3. Disable `Auto-retrieve`. Try changing `Roaming auto-retrieve`.
4. Enable `Auto-retrieve` again.

### Expected Result

- With `Auto-retrieve` disabled, the `Roaming auto-retrieve` switch cannot be changed.
- After enabling `Auto-retrieve`, the switch becomes available again.

---

## A SIM's phone number setting is saved independently of another SIM

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Each SIM has its test number saved; another valid test number is available.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Open `Your phone number` for one SIM, enter another valid test number and tap `OK`.
3. Open settings for the other SIM and check its number.
4. Restart Messaging and check both SIM numbers.
5. Restore the original number.

### Expected Result

- The new number is saved only for the modified SIM.
- The other SIM's number does not change.
- Values are preserved after restarting.

---

## Wireless alerts opens the system screen and returns to SIM settings

### Preconditions

- One SIM card is active on the device.
- `Wireless alerts` is available in SIM settings.

### Steps

1. Open `Settings > Advanced` in Messaging.
2. Tap `Wireless alerts` in the lower `Advanced` section.
3. Check the system alerts screen that opens.
4. Go back to Messaging.

### Expected Result

- The system emergency alerts screen opens.
- After returning, the `Advanced` screen in Messaging appears; SIM settings are unchanged.

---

## Changing the own phone number for group MMS on one SIM

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Both SIMs support group MMS and have group mode enabled. One SIM has a number set; the other shows `Unknown` under `Your phone number`.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Open settings for the SIM with the unknown number. Set its valid number through `Your phone number` and confirm.
3. Check that the other SIM's number has not changed.
4. Send a group MMS from the SIM whose number was just set.
5. Send another group MMS from the other SIM.

### Expected Result

- The manually entered number is saved only for the selected SIM.
- Both group messages are sent from the corresponding numbers without a missing-number error.

---

## Updating the SIM list in the main Settings section when the active SIM changes

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- Both SIMs support delivery reports; `SMS delivery reports` has different values.

### Steps

1. Open `Settings` in Messaging and check the `General` row and both SIM rows.
2. In system settings `Settings > Network & internet > SIMs`, disable one SIM (the switch label depends on the OS).
3. Return to Messaging and open `Settings`.
4. Open `Advanced` and check settings for the remaining SIM.
5. Enable the disabled SIM again through system settings, return to Messaging and check both SIM rows and their settings.

### Expected Result

- With multiple active SIMs, separate SIM rows and `General` are displayed.
- With one active SIM, general Settings opens directly with `Advanced`; separate SIM rows are absent.
- After re-enabling, both SIMs are displayed and their previously configured settings are preserved.

---

## Availability of Group messaging and Delivery reports depending on the carrier

### Preconditions

- Two SIM cards with different numbers are active; SMS sending and receiving are available on both.
- One SIM supports `Group messaging` and `SMS delivery reports`; the other supports neither feature. Support has been confirmed for the test carriers.

### Steps

1. In Messaging, open `Settings` and select the relevant SIM entry.
2. Open settings for the SIM supporting both features and check the options.
3. Open settings for the other SIM.
4. Return to the first SIM, change `Group messaging`, then check settings for the other SIM.

### Expected Result

- Both options are available for the supported SIM.
- For the unsupported SIM, both options are absent rather than displayed as disabled switches.
- Changing the first SIM's setting does not add missing options to the second SIM.

---

## Displaying the lower Advanced category depending on available features

### Preconditions

- Two SIMs are active on the device.
- Delivery reports and Wireless alerts are unavailable for one SIM; delivery reports are available for the other, but Wireless alerts are not.

### Steps

1. Open `Settings` in Messaging and select the SIM for which neither feature is available.
2. Check the `MMS` section and whether the lower `Advanced` category is present.
3. Return to `Settings` and open settings for the other SIM.

### Expected Result

- For the SIM without both features, `Your phone number` and `Auto-retrieve` are displayed; the lower `Advanced` category is absent.
- For the other SIM, the lower `Advanced` category contains `SMS delivery reports` but not `Wireless alerts`.

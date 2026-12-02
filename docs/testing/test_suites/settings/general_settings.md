# General Settings

## Default settings after clearing app data

### Preconditions

- On a separate test device, clear Messaging data using `Settings > Apps > Messaging > Storage & cache > Clear storage` and complete onboarding.

### Steps

1. Open `Settings` in Messaging (with multiple SIMs, select `General`).
2. Check `Outgoing message sounds` and `In-conversation message sounds`.
3. Open `Privacy` and check `YouTube link previews`.

### Expected Result

- `Outgoing message sounds` is enabled.
- `In-conversation message sounds` is disabled.
- `YouTube link previews` is disabled.

---

## Preserving general settings after reboot

### Preconditions

- Initial setup is complete.

### Steps

1. Open `Settings` (with multiple SIMs, select `General`).
2. Disable `Outgoing message sounds` and enable `In-conversation message sounds`.
3. In `Privacy`, enable `YouTube link previews`.
4. Close Messaging and reboot the device.
5. Check the settings again.

### Expected Result

- All changed settings are preserved after reboot.

---

## Messaging settings without a SIM and after inserting a SIM

### Preconditions

- The device has no active SIM.
- Messaging is set as the default SMS app and onboarding is complete.
- A SIM supporting MMS, group MMS and delivery reports is available; the system supports Wireless alerts.

### Steps

1. Open `Settings` in Messaging without a SIM.
2. Check that general settings are available and `Advanced` is absent.
3. Open `Privacy`, change an available switch, return to `Settings`, then reopen `Privacy`. Check the value and restore the original.
4. Insert and activate a SIM. Return to Messaging and open `Settings`.
5. Open the newly available `Advanced` option. Check the settings in the `MMS` and `Advanced` sections.
6. Disable or remove the SIM. Reopen `Settings` in Messaging.

### Expected Result

- Without an active SIM, `Default SMS app`, `Notifications`, `Outgoing message sounds`, `In-conversation message sounds`, `Privacy` and `Open source licenses` are available. `Advanced` and separate SIM rows are absent.
- Changes to the general `Privacy` setting are preserved.
- After inserting and activating one SIM, `Advanced` appears in `Settings`.
- On the `Advanced` screen, the `MMS` section shows `Group messaging`, `Your phone number`, `Auto-retrieve` and `Roaming auto-retrieve`; the lower `Advanced` category shows `SMS delivery reports` and `Wireless alerts`.
- After disabling or removing the last active SIM, `Advanced` disappears and general settings remain available.

---

## Settings when the emergency alerts app is unavailable

### Preconditions

- An active SIM is available and `Wireless alerts` is available in Messaging settings.
- On a separate test device, the system emergency alerts app can be disabled and re-enabled through `Settings > Apps`.

### Steps

1. Open SIM settings in Messaging and check that `Wireless alerts` is available.
2. Through `Settings > Apps`, open the system emergency alerts app info and disable the app.
3. Reopen SIM settings in Messaging.
4. Enable the system app through the same system settings and check SIM settings in Messaging.

### Expected Result

- With the system app enabled, `Wireless alerts` is displayed.
- With the system app disabled, the option is absent.
- After restoring the app, the option appears again.

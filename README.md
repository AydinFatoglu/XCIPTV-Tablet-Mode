# XCIPTV Tablet UI Mode

An app-scoped LSPosed module that makes XCIPTV open in **tablet/normal UI mode** on Android TV and hybrid Android devices. It affects only the `com.nathnetwork.xciptv` package.

## What problem does it solve?

Some hybrid Android devices provide both TV features and a touchscreen. When the system reports `UI_MODE_TYPE_TELEVISION`, XCIPTV selects its TV interface. That interface is designed primarily for remote-control navigation, so touch interaction may be limited or inconvenient on certain screens.

This module changes the result of the following call only inside XCIPTV:

```java
UiModeManager.getCurrentModeType()
```

XCIPTV receives `UI_MODE_TYPE_NORMAL` and treats the device as a normal/tablet Android device. The device's global TV mode, the system interface, and all other applications remain unchanged.

## Features

- Runs only inside `com.nathnetwork.xciptv`.
- Does not modify or repackage the XCIPTV APK.
- Does not access or alter XCIPTV user data or settings.
- Does not change the device-wide `uiMode` value.
- Remains active after reboots through LSPosed.
- Restores the original behavior completely when the module is disabled.

## Requirements

- Root access
- A working LSPosed installation (Zygisk or Riru, depending on the device)
- XCIPTV (`com.nathnetwork.xciptv`)

> This project does not include XCIPTV or a modified XCIPTV APK. It only changes an Android API result at runtime for the selected application.

## Installation

1. Download the module APK from [Releases](https://github.com/AydinFatoglu/XCIPTV-Tablet-Mode/releases).
2. Install the APK as a normal Android application.
3. Open LSPosed Manager and enable **XCIPTV Tablet UI Mode**.
4. Select only **XCIPTV (`com.nathnetwork.xciptv`)** as the module scope.
5. Force-stop and reopen XCIPTV. Reboot the device if necessary.

## Uninstallation

Disable the module in LSPosed Manager or uninstall the module APK. Then force-stop and reopen XCIPTV. The application will use the device's real TV mode again.

## How it works

When the XCIPTV process loads, the module hooks `UiModeManager.getCurrentModeType()` through the Xposed API and replaces its return value with `Configuration.UI_MODE_TYPE_NORMAL`. The package-name check and LSPosed scope work together to ensure that the hook is not applied to other processes.

Main hook implementation: [`XCIPTVTabletMode.java`](src/com/aydinfatoglu/xciptvtabletuimode/XCIPTVTabletMode.java)

## Tested environment

- Android 11 / API 30
- 32-bit ARM userspace
- Magisk + Riru + LSPosed
- XCIPTV 7.0
- The device-wide mode remained TV (`UI_MODE_TYPE_TELEVISION`) during testing.

Behavior may differ with other Android, LSPosed, or XCIPTV versions.

## Verification

The SHA-256 checksum for each published APK is included with the corresponding GitHub release and in [`release/SHA256SUMS.txt`](release/SHA256SUMS.txt).

## Safety and disclaimer

Root and LSPosed make system-level changes. Keep a restorable backup of your device before installation. This is an independent community project and is not affiliated with XCIPTV or the LSPosed developers.

## License

[MIT](LICENSE)

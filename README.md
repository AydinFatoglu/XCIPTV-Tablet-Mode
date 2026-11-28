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

- An unlocked bootloader and root access through Magisk
- Zygisk (preferred) or Riru (legacy) as the runtime injection layer
- A working LSPosed installation matching the selected injection layer
- XCIPTV (`com.nathnetwork.xciptv`)

> This project does not include XCIPTV or a modified XCIPTV APK. It only changes an Android API result at runtime for the selected application.

Installing the module APK by itself is not enough. Without active Magisk, Zygisk/Riru, and LSPosed, Android installs it as an application but never loads its hook code.

## Prerequisites setup

If Magisk and LSPosed are already installed and LSPosed reports **Activated**, skip to [Module installation](#module-installation).

### 1. Install Magisk and obtain root

> **Warning:** Bootloader unlocking commonly erases user data. Flashing the wrong partition image can prevent the device from booting. Keep the original firmware and a tested recovery method before proceeding.

1. Unlock the bootloader using the instructions published for your exact device model.
2. Download the matching stock firmware and identify the image required by that device, such as `boot.img`, `init_boot.img`, `vendor_boot.img`, or `recovery.img`.
3. Install the official [Magisk app](https://github.com/topjohnwu/Magisk/releases).
4. In Magisk, select **Install → Patch firmware/image** and patch the image on the same device on which it will be used.
5. Transfer the patched image to a computer and flash it to the correct partition using the device manufacturer's procedure or the appropriate bootloader tool.
6. Reboot, open Magisk, complete any requested additional setup, and confirm that Magisk is installed.

Partition choice and flashing procedure are device-specific. Follow the [official Magisk installation guide](https://topjohnwu.github.io/Magisk/install.html); never flash a patched image downloaded from another person, even if the device model appears identical.

### 2. Enable Zygisk (recommended)

1. Open Magisk and go to **Settings**.
2. Enable **Zygisk**.
3. Reboot the device.
4. Open Magisk again and confirm that the home screen reports Zygisk as active.

If Zygisk is unavailable or does not work on a legacy/custom ROM, use the Riru route below instead. Do not install the Zygisk and Riru variants of LSPosed at the same time.

### 3. Legacy alternative: install Riru

Riru is deprecated and should only be used when the Zygisk route is incompatible with the device.

1. Download Riru 26.1.7 or later from the official [Riru releases](https://github.com/RikkaApps/Riru/releases).
2. Open Magisk and select **Modules → Install from storage**.
3. Select the Riru module ZIP and reboot.
4. Confirm in Magisk that the Riru module is enabled.

### 4. Install LSPosed

1. Download LSPosed from the official [LSPosed releases](https://github.com/LSPosed/LSPosed/releases).
2. Choose the package matching the injection layer enabled above: **Zygisk** for Zygisk or **Riru** for Riru.
3. In Magisk, select **Modules → Install from storage**, select the LSPosed ZIP, and reboot.
4. Open LSPosed from its notification, manager shortcut, or manager APK and confirm that its status is **Activated**.

Refer to the official [LSPosed installation and module guide](https://github.com/LSPosed/LSPosed/wiki/How-to-use-it) if the manager does not report an active framework.

## Module installation

1. Download the module APK from [Releases](https://github.com/AydinFatoglu/XCIPTV-Tablet-Mode/releases).
2. Install the APK as a normal Android application.
3. Open LSPosed Manager and enable **XCIPTV Tablet UI Mode**.
4. Select only **XCIPTV (`com.nathnetwork.xciptv`)** as the module scope.
5. Force-stop and reopen XCIPTV. Reboot the device if necessary.

## Troubleshooting

If XCIPTV still opens in TV mode:

1. Confirm that Magisk is active after boot.
2. Confirm that Zygisk or Riru is active.
3. Confirm that LSPosed reports **Activated**.
4. Confirm that **XCIPTV Tablet UI Mode** is enabled in LSPosed.
5. Confirm that only the installed XCIPTV package (`com.nathnetwork.xciptv`) is selected in the module scope.
6. Force-stop XCIPTV and reopen it, or reboot once after changing the scope.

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

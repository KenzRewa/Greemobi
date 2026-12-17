# GREEMOBI

GREEMOBI is an Android desktop environment prototype designed to make a phone feel more like a Windows-style laptop workspace.

## Project status

Version: `1.0.0-dev`

This repository starts with the Android desktop shell and CI build pipeline. The first milestone includes a touch-friendly desktop UI, taskbar, app launcher, resizable in-app windows, and a terminal preview. Linux userspace and Shizuku integration are separate milestones and are not represented as complete yet.

## Requirements

- Android 10 (API 29) or newer
- ARM64 devices are the primary target; Android Gradle builds may also produce other supported ABIs
- Root is not required
- Shizuku is optional and will only be used for supported privileged Android operations

## Build

Open this project in Android Studio, or run:

```bash
gradle :app:assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Important technical notes

- The desktop shell runs as a normal Android application.
- Floating windows inside GREEMOBI do not require the Android overlay permission.
- Drawing over other apps requires the user to grant Android's `SYSTEM_ALERT_WINDOW` permission.
- A normal APK cannot replace the device's Android Linux kernel. Linux command execution will require a userspace environment; Shizuku does not grant kernel access or root.

## License

All rights reserved until a license is added by the project owner.

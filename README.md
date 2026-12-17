# GREEMOBI

GREEMOBI is an Android desktop-shell project with a touch-friendly, Windows-inspired workspace.

## Current implementation (1.0.0 development)

- Android app hosting a bundled desktop UI.
- Start menu, taskbar, clock, app shortcuts, and in-app windows.
- Touch-dragging and maximize/minimize/close controls for app windows.
- Android Storage Access Framework file picker (the user selects each file).
- Android device information and overlay-permission status.
- Preview terminal with demo-only commands.

## Not implemented yet

- A real Linux userspace / package manager / executable shell.
- Shizuku service integration.
- A system-wide floating window service over other Android apps.
- Full file manager operations (copy, move, delete, directory browsing).
- Multi-window persistence, keyboard shortcuts, and production accessibility testing.

The terminal is deliberately labelled as a preview. It does not execute operating-system commands.

## Requirements

- Android 10 (API 29) or newer.
- Root is not required.
- ARM64 is the primary target.
- Shizuku is optional and is not connected in this version.

## Build

GitHub Actions builds a debug APK on pushes to `main` and on manual workflow dispatch. The artifact is named `GREEMOBI-1.0.0-debug`.

Local build:

```bash
gradle --no-daemon :app:assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`.

## Technical limits

A normal APK cannot replace Android's Linux kernel. Linux command execution needs a userspace runtime (for example, a separately packaged or downloaded rootless userspace). Shizuku can expose selected Android service operations with user authorization; it does not grant root or kernel replacement.

The Android overlay permission only authorizes drawing over other apps. This build checks the permission but does not yet implement a foreground overlay service.

## Security

The WebView loads only the bundled local desktop page. Its JavaScript bridge is intended for this trusted page. File selection uses Android's system document picker and does not request broad storage access.

## License

All rights reserved until a license is added by the project owner.

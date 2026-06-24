# DeMaK — Deteksi Mata dan Kepala

An Android accessibility app that lets people who can't use their hands operate a
phone using **eye tracking** and **head movements** — no touch required. Built for
penyandang tunadaksa, using only the front camera.

## Team — Kelompok 04

| Name | NRP |
|---|---|
| Andie Azril Alfrianto | 5025241054 |
| Adrian Afzal Zaidana | 5025241151 |
| Delta Bintang Permana | 5025241154 |
| Rafi Aqila Maulana | 5025241165 |

## Features

- **Hands-free cursor** — move the pointer with head movement + gaze
- **Click** — hold both eyes closed for 2 seconds
- **Scroll** — hold one eye closed (right = up, left = down)
- **Quick fling** — a quick wink (left = up, right = down)
- **Swipe pages** — turn your head left / right
- **Zoom** — tilt your head left / right
- **Calibration** — 3-step, screen-relative, with live feedback
- **Floating menu** — volume, notifications, SOS call, pause, lock screen, app shortcuts
- **Dwell keyboard** — type by gaze, with predictive text & voice-to-text
- **Emergency SOS** — one-tap call to a saved contact
- **Bilingual** — Indonesian & English
- **Built-in tutorial** for every gesture

## Gesture cheat-sheet

| Gesture | Action |
|---|---|
| Move head / look around | Move cursor |
| Hold **both** eyes closed 2s | Click |
| Hold **right** eye closed | Scroll up |
| Hold **left** eye closed | Scroll down |
| Quick **left** wink | Fling up |
| Quick **right** wink | Fling down |
| Turn head **left / right** | Previous / next page |
| Tilt head **left / right** | Zoom out / in |

## Tech stack

- **Kotlin** · **Jetpack Compose** (Material 3)
- **MediaPipe Face Landmarker** + **CameraX** for detection
- **Hilt** (DI) · **DataStore** (settings) · Accessibility Service · Foreground overlay services
- `minSdk 26` · `targetSdk 36`

## Build & run

```bash
git clone <your-repo-url>
cd DeMaK
./gradlew assembleDebug
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`. Open the
project in Android Studio and Run, or install the APK directly on a device with a
front camera (Android 8.0+).

## Team — Kelompok 04

| Name | NRP |
|---|---|
| Andie Azril Alfrianto | 5025241054 |
| Adrian Afzal Zaidana | 5025241151 |
| Delta Bintang Permana | 5025241154 |
| Rafi Aqila Maulana | 5025241165 |

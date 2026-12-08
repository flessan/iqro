# Product scope

## Current prototype status

The Android launcher opens a reading-first screen with one locally bundled sample ayah (Al-'Alaq 96:1). The user can voluntarily confirm completion; the date is stored locally using the device's local calendar date. The data provider can select one ayah from a larger bundled dataset, but the current asset contains only one sample.

The Android reading gate, automatic first-unlock detection, emergency bypass, and full Qur'an dataset are not implemented yet.

## Purpose

Create a small, respectful interruption that invites the user to read one ayah before beginning ordinary device use each day.

## Core experience

- One ayah per local calendar day.
- Arabic text is the primary content.
- Indonesian translation and surah/ayah reference are visible.
- The user dismisses the gate by confirming that they have read the ayah.
- Completion is stored locally.
- No account, network connection, streak, leaderboard, or social feature is required for the MVP.

## Content integrity

- Do not invent, paraphrase, or silently modify Qur'anic Arabic text.
- Record the source, edition/version, and attribution for every bundled translation.
- Review reuse and redistribution terms before including text in the app.
- Keep Arabic text and translations as separate fields.
- Display the surah and ayah number clearly.
- Handle right-to-left shaping and diacritics correctly.
- Provide a way to report a content issue.

## Daily state

The completion key must use the device's local calendar date, not a rolling 24-hour timer. The ayah selected for a day must remain stable throughout that day, including after process death or reboot.

Changing the device date or timezone must not cause duplicate completion records or silently replace an already completed reading.

## Reading gate behavior

- It appears at most once per local day after the device has been unlocked.
- It must not claim to replace Android's secure lock screen.
- The user must be able to reach emergency calling and essential accessibility functions.
- Permission explanations must be clear and the feature must remain disabled until the user explicitly enables it.
- Provide an emergency bypass that does not punish or shame the user.
- Do not use microphone, camera, eye tracking, biometrics, or other invasive methods to verify reading.

## Explicitly out of scope for MVP

- Automatic verification that the user actually read the ayah.
- Streaks, scores, rewards, leaderboards, or guilt-based reminders.
- Cloud accounts or synchronization.
- Audio recitation, tafsir, memorization tools, or full mushaf browsing.
- Linux, Windows, and macOS implementations.

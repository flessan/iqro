# iqro

**One ayah before the digital day begins.**

iqro is an Android-first open-source project exploring a simple daily habit: before starting the day's digital activities, read one ayah of the Qur'an.

The intention is to create a quiet moment with the Qur'an, not another productivity tracker or streak-based challenge.

## How it should work

1. The user unlocks their device normally.
2. On the first device-use session of the local calendar day, iqro presents one ayah.
3. The screen displays the Arabic text, an Indonesian translation, and the surah/ayah reference.
4. The user confirms that they have finished reading.
5. The daily reading gate stays dismissed until the next local day.

Confirmation is based on the user's honesty. iqro does not claim to detect, measure, or prove that someone has actually read an ayah.

## Project status

**Early adaptation. Not ready for daily use yet.**

This repository is currently being adapted from [DaKlok/BibleLockScreen](https://github.com/DaKlok/BibleLockScreen). The inherited codebase contains a daily verse wallpaper workflow; that workflow is not the intended core experience of iqro and will be reviewed, reused selectively, or removed as the Android implementation evolves.

Planned work:

- [ ] Replace the inherited Bible-specific identity and terminology.
- [ ] Introduce a Qur'an-specific local data model and provider.
- [ ] Select and document trustworthy Arabic text and Indonesian translation sources, including their reuse terms.
- [ ] Build the single-ayah daily reading screen.
- [ ] Add a reliable local-day completion state.
- [ ] Prototype the Android reading gate with clear permissions and an emergency bypass.
- [ ] Test behavior across Android versions and device manufacturers.

Features listed above are plans, not claims about the current build.

## Android limitations

A normal Android application cannot replace the secure system lock screen or guarantee an absolute device lock. The intended MVP will work after the user has unlocked the device, using an explicitly enabled Android mechanism to present the reading screen. It must not interfere with emergency calls, accessibility needs, or essential device functions.

## Platform direction

Android is the first target. Linux, Windows, and macOS are future platform targets and are not part of the current implementation.

## Development

The Android application is built with Kotlin, Jetpack Compose, and Material 3.

The inherited Android application ID and internal package names are temporary and will be migrated in a dedicated change before distributing iqro builds. Do not publish the current fork as an iqro release.

## Upstream and attribution

iqro is an independent derivative project based on [DaKlok/BibleLockScreen](https://github.com/DaKlok/BibleLockScreen), originally developed by DaKlok.

The inherited source is licensed under the Apache License 2.0. The original `LICENSE` is retained. See [docs/UPSTREAM.md](docs/UPSTREAM.md) for the scope of the adaptation and attribution notes.

iqro is not affiliated with or endorsed by the upstream project's developer.

## License

The project currently retains the upstream Apache License 2.0 terms for the inherited code. New contributions should preserve applicable upstream notices and clearly mark modified inherited files as required by the license. Quran text and translation assets may carry separate terms and will be documented individually before being bundled.

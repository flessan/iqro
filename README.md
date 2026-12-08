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

## Current Android prototype

The launcher now opens a reading-first screen with one bundled sample, **Al-'Alaq 96:1**. The user can confirm completion, and that confirmation is stored locally against the device's current calendar date.

The bundled dataset intentionally contains only one sample ayah. It is not the complete Qur'an dataset, and therefore the current build repeats the same sample. The provider is structured to select one entry from a larger local dataset once a complete, reviewed dataset is added.

The prototype does **not** yet show automatically when the device is first unlocked, block other apps, or replace Android's system lock screen.

## Project status

**Early adaptation. Not ready for daily use yet.**

This repository is currently being adapted from [DaKlok/BibleLockScreen](https://github.com/DaKlok/BibleLockScreen). The inherited codebase contains a daily verse wallpaper workflow; that workflow is no longer part of the launcher experience and will be removed or reused selectively as the Android implementation evolves.

- [x] Replace the launcher screen with a one-ayah reading experience.
- [x] Add a local Quran data model and daily ayah provider.
- [x] Add a local-calendar completion state.
- [x] Document the source and reuse terms for the initial Indonesian translation sample.
- [ ] Replace remaining Bible-specific legacy source files and internal package names.
- [ ] Add a complete, reviewed offline Qur'an dataset.
- [ ] Prototype the Android reading gate with clear permissions and an emergency bypass.
- [ ] Test behavior across Android versions and device manufacturers.

Features listed above are plans, not claims about the current build.

## Android limitations

A normal Android application cannot replace the secure system lock screen or guarantee an absolute device lock. The intended MVP will work after the user has unlocked the device, using an explicitly enabled Android mechanism to present the reading screen. It must not interfere with emergency calls, accessibility needs, or essential device functions.

## Platform direction

Android is the first target. Linux, Windows, and macOS are future platform targets and are not part of the current implementation.

## Development

The Android application uses Kotlin, Jetpack Compose, and Material 3.

The installable application ID is `id.flessan.iqro`. The Gradle namespace and some internal Kotlin package names still use the upstream namespace temporarily so inherited source files remain buildable during the migration. Do not publish a release until that cleanup and a full Android build are complete.

## Quran data and attribution

The current sample uses the Indonesian Ministry of Religious Affairs translation distributed through QuranEnc.com, translation ID `indonesian_affairs`, version `1.0.1`. Its required transcript and source details are kept inside the bundled JSON asset. See [docs/QURAN_DATA.md](docs/QURAN_DATA.md).

The source's terms prohibit modifying the translation and require publisher/source credit, the version number, transcript information, and ongoing updates. See the [QuranEnc terms](https://quranenc.com/id/home/about/terms-of-use).

## Upstream and attribution

iqro is an independent derivative project based on [DaKlok/BibleLockScreen](https://github.com/DaKlok/BibleLockScreen), originally developed by DaKlok.

The inherited source is licensed under the Apache License 2.0. The original `LICENSE` is retained. See [docs/UPSTREAM.md](docs/UPSTREAM.md) for the scope of the adaptation and attribution notes.

iqro is not affiliated with or endorsed by the upstream project's developer.

## License

The project currently retains the upstream Apache License 2.0 terms for the inherited code. New contributions should preserve applicable upstream notices and clearly mark modified inherited files as required by the license. Quran text and translation assets may carry separate terms and are documented individually.

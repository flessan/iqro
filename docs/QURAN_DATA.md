# Quran data sources

The current bundled asset, `app/src/main/assets/quran_id_sample.json`, is a **one-ayah prototype sample**, not a complete Quran dataset.

## Arabic text sample

- Source: QuranEnc.com
- Surah: Al-'Alaq (96), ayah 1
- Source page: https://quranenc.com/id/browse/indonesian_affairs/96

## Indonesian translation sample

- Title: Terjemahan Berbahasa Indonesia - Kementerian Agama
- Publisher: Kementerian Agama Republik Indonesia
- Translation ID: `indonesian_affairs`
- Version: `1.0.1`
- Last update: 23 June 2025
- Source: https://quranenc.com/en/browse/indonesian_affairs
- Update check: https://quranenc.com/check/indonesian_affairs/v1.0.1-csv.1
- Terms: https://quranenc.com/id/home/about/terms-of-use

QuranEnc permits republishing translation content subject to its terms: do not modify, add to, or delete the translation text; clearly credit the publisher and QuranEnc.com; include the version number; retain the transcript information in the document; notify QuranEnc about translation notes; keep the copy updated with the latest issued version; and do not include inappropriate advertisements alongside the translation.

The complete transcript is kept in the JSON asset. Do not remove it.

## Dataset expansion

Before bundling the full set of ayat, verify the source revision, download the current official dataset, preserve every verse exactly as supplied, record its version and update timestamp, and validate all 6,236 ayat against the publisher's source. Do not normalize, retype, or silently change the Arabic or translation text.

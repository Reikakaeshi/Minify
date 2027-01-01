# Changelog — Minify

All notable changes to Minify (`com.reikakaeshi.minify`) are recorded
in this file.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and version numbering follows [Semantic Versioning](https://semver.org/)
with a pre-release label (for example, `-beta.1`) while the app is not
yet stable.

> Honesty note: `0.1.0-beta.2` has been built and measured, but it has
> **not yet been tested on a phone**, and it is not yet published as a
> GitHub release asset (the APK is currently shared as an attachment in
> chat; release pending). Implemented features must not be read as
> proven to work on a real device, some songs may fail because of
> YouTube PO-token requirements, and no audio quality or bitrate
> (including 320 kbps) is promised.

Minify is an independent project and is not affiliated with, endorsed
by, or sponsored by Spotify, YouTube, Google, or their affiliates.
Spotify and YouTube are trademarks of their respective owners.

## [Unreleased]

### Planned

- On-phone testing of `0.1.0-beta.2`: install (after uninstalling
  beta.1), search, Piped/Invidious streaming, video, LRCLIB lyrics
  sync, downloads, playlist import, background playback, and
  per-section customization.
- Reducing PO-token playback failures, with honest per-track/instance
  error messages when a song cannot play.
- Publishing the beta.2 APK as a GitHub release asset (currently shared
  as a chat attachment only) and manually uploading the PNG files under
  `docs/assets/` (logo, wordmarks, design previews), which could not be
  pushed through the connector used for the text files.
- Replacing design v7 mockups with real screenshots from the tested
  build.

### Requirements Before a Wider Release

- An audit of dependencies, manifest permissions, and contacted domains
  to substantiate the intended privacy policy (no advertising or
  third-party analytics/tracking added by the developer). Until that
  audit exists, the policy is a goal, not a proven absolute claim.
- A clean-room log for any implementation of BloomeeTunes concepts, and
  fulfillment of the attribution/GPL-3.0 obligations as a derivative
  work of ViMusic (see `LICENSE` and `NOTICE`), including making the
  corresponding source code available when the APK is distributed.

## [0.1.0-beta.2] — January 1, 2027 (built, not yet phone-tested)

The first Minify build with online features implemented. The APK has
been built and measured, but **it has not yet been tested on a phone**,
and there is **no GitHub release asset yet**: the APK is currently
shared as an attachment in chat, and publishing the release is pending.
Do not download files claiming to be Minify from unofficial sources.

- App name: Minify
- `versionName`: `0.1.0-beta.2`
- Package name: `com.reikakaeshi.minify`
- Minimum Android version: Android 5.0 (Lollipop) and above
- APK variant: universal (single APK, no per-architecture split)
- APK size: 754,537 bytes (737 KiB)
- APK SHA-256:
  `122f0b3932a838c4cbdb8f9fabdd873217b64c47bd9ac3c441e88fa63969e4c6`
- Developer: Reika — Instagram
  [@vel.euphoria](https://www.instagram.com/vel.euphoria), Facebook
  Rei Ka, email reikakaeshi@gmail.com

### Added

- Online streaming: search and playback through public Piped instances,
  with Invidious instances as a fallback path.
- Video playback inside the app where the source provides a video for
  the song.
- Synchronized lyrics from LRCLIB when available for a track, following
  the playback position.
- Downloads for offline playback, only for content the user has the
  right to download and in accordance with the source service's terms;
  download quality/bitrate depend on the source and are not promised
  (including no promise of 320 kbps).
- Playlist import into the local library, alongside custom albums and
  playlists and playlist renaming stored locally.
- Background playback with media notification controls.
- Per-section custom UI settings for parts of the app such as home,
  player, library, and lyrics.

### Changed

- `README.md` and this changelog updated from the pre-release
  "no APK exists" status to the measured beta.2 status above, including
  the exact APK size and SHA-256.
- Installation instructions now state that **beta.1 must be
  uninstalled before installing beta.2**.

### Known Issues

- **Not yet tested on a phone.** Installation and every feature above
  still need on-device confirmation; nothing in this entry is a claim
  that beta.2 already works on a real device.
- **Some songs may fail to play because of YouTube PO-token
  requirements** on certain tracks/instances. Search and other songs
  may work while affected tracks fail; availability through public
  Piped/Invidious instances is not promised for every song.
- **No GitHub release asset yet** — the APK is attached in chat only,
  and the release is pending, so there is no official download link in
  this repository yet.
- The PNG files under `docs/assets/` (logo, wordmarks, design v7
  previews) still need a manual upload, so README images may not render
  until then.

## [0.1.0-beta.1] — January 1, 2027 (initial project milestone, not a release)

The initial marker version for Minify's development. On this date the
project officially began: the name, identity, design v7, and initial
documentation were established. **No APK was built or released in this
version**, and no feature has been tested on a device.

- App name: Minify
- `versionName`: `0.1.0-beta.1`
- `versionCode`: `1`
- Package name: `com.reikakaeshi.minify`
- Planned minimum Android version: Android 5.0 (Lollipop),
  `minSdk 21` (untested)
- Architectures under consideration: universal, `arm64-v8a`,
  `armeabi-v7a`, `x86_64` (not final)
- Developer: Reika — Instagram
  [@vel.euphoria](https://www.instagram.com/vel.euphoria), Facebook
  Rei Ka, email reikakaeshi@gmail.com

### Added

- Initial repository documentation: `README.md`, `CHANGELOG.md`,
  `docs/FEATURES.md`, `docs/ABOUT.md`.
- A `LICENSE` file containing the full text of the GNU General Public
  License v3.0 (GPL-3.0) and a `NOTICE` file containing the
  attribution notice.
- Design v7 preview placeholders in `docs/assets/` (design mockups,
  not app screenshots).
- An explicit attribution statement: Minify is planned as a derivative
  work/modification of ViMusic by vfsfitvnm and contributors
  (GPL-3.0), with the original copyright/license notices required to
  be retained, changes required to be marked, and the corresponding
  source obligation applying when a binary/APK is distributed.
- A clean-room statement: BloomeeTunes (GPL-2.0) is a concept reference
  only; none of its code, file structure, strings, or assets may be
  copied, and any implementation of a general concept must be written
  independently and recorded in a clean-room log before release.
- A disclaimer of non-affiliation with Spotify, YouTube, and Google in
  the README, ABOUT, FEATURES, and this changelog.
- The intended privacy policy, written as a goal that must be audited
  for every release — not as a proven absolute claim of no advertising
  or trackers.

### Changed (document-honesty corrections)

- Absolute claims of "no ads, no trackers" (including "forever") were
  replaced with wording describing an unaudited project policy/goal,
  with an explanation of the third-party connections that may occur.
- Estimated APK size figures were removed; the size is stated as
  unknown until a build has been measured.
- No audio quality/bitrate is promised; explicitly, there is no
  promise of 320 kbps.
- Wording such as "inspired by the ViMusic ecosystem / if any code is
  used" was replaced with a statement that Minify is planned as a
  derivative work/modification of ViMusic.
- Untested build instructions (including JDK versions that conflicted
  between documents) were replaced with a statement that this
  repository cannot yet be built and the toolchain is not yet locked.

### Notes

- At that milestone, APK size, audio quality, and bitrate were unknown
  because there was no build yet; measured figures were first published
  with `0.1.0-beta.2` above.

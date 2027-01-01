# Changelog — Minify

## 0.1.0-beta.11 — 1 January 2027

- Plugin system replaces the old "extension": download at least 3 plugins on
  first run (ytmusic + ytvideo + lrcnet recommended); 12 declarative plugin
  manifests in `plugins/` (content-resolver, lyrics-provider, chart-provider,
  search-suggestion-provider, content-importer), clean-room concepts.
- Plugin menu: Discover Source (Automatic / ytmusic / ytvideo) and Resolver
  Priority, like Bloomee's Plugin Defaults.
- Search redesigned: All / Track / Album / Artist / Playlist chips and a
  Sources card (ytmusic / ytvideo).
- YouTube Music InnerTube search gateway raced against fallbacks; optional
  custom gateway (e.g. your own WA-bot API) in Settings > Sumber & Gateway.
- Settings split into separate menus: Plugin, Customize, Playback, Sources &
  Gateway, Storage, Backup & Restore, About.
- Unused files removed; APK is smaller than beta.9.
- 12,075,938 bytes (11.5 MiB), Android 5.0+, same certificate; installs
  over beta.9. Not yet phone-verified.


## 0.1.0-beta.9 — 1 January 2027

Fixes from the beta.8 phone test (screenshots 21:56-21:59 WITA):
- Simple Spotify-style Next-up queue (one next track, expandable); giant
  arrow/close pills removed.
- Playback gateway rebuilt: VISIONOS InnerTube client first (no PO token,
  direct URLs), then ANDROID_VR, on-device extractor, public fallbacks —
  raced in parallel with an anti-stuck watchdog and next-track prefetch.
  "Loading stream" wording removed.
- HD cover art (maxres with fallback); lyrics now overlay inside the cover
  (tap cover), active line fades/slides like Spotify.
- Liked Songs customization (name, cover colour, icon); new Customize menu
  (logo background, accent/font colour, app/player/lyrics backgrounds,
  23 bundled fonts); own About, Sources and Storage menus with plain
  explanations; SHA/technical text removed from About.
- Song menu is now a rounded iOS-style spring pop-up with pill items;
  press animations across rows.
- Discover Weekly prefetched with local-collection fallback so shelves
  never render empty.
- 12,214,786 bytes (11.6 MiB), Android 5.0+, same certificate; installs
  over beta.8. Not yet phone-verified.

## 0.1.0-beta.8 — 1 January 2027

- Bloomee-inspired features (concepts only, clean-room): Charts
  (Top Indonesia / Global Top / Trending), recommendation algorithm from
  real play counts + recency + likes + artist affinity with diversity cap
  and seeded Discover Weekly / Daily Mix, On Repeat by actual play count,
  search suggestions, playlist pinning + reorder, queue reorder/remove/
  dedupe + queue restore, bulk playlist download, Smart Replace for dead
  playlist tracks, lyrics offset per song, crossfade, skip silence,
  built-in equalizer presets, repeat off/all/one, shuffle bag, sleep
  timer end-of-track, autoplay radio toggle, full backup/restore JSON,
  listening history/stats page, real cache clear + cache limit applied.
- APK: 11,001,538 bytes (10.5 MiB), Android 5.0+, universal,
  SHA-256 2cb41e66b8b55716a386ec4a138b3e18f104ea39f49c073f4f84207d64f55761.
  Same certificate as beta.2-beta.7; installs over beta.7.
- Not yet verified on a real phone.

## 0.1.0-beta.6 — 1 January 2027

- Music-source extension is now mandatory on first launch / first online
  play, with a short in-app guide (declarative manifest, no third-party code).
- Fixed beta.5 crash-on-open: that build was missing library/desugar dex
  files; beta.6 ships the complete dex set again, plus a crash-recovery
  screen that clears corrupted app data instead of crash-looping.
- Signed v1+v2+v3 with the original developer certificate
  (CN=Reika, O=Minify, C=ID; SHA-256
  b580eed43292f22a6728b6112754cc5d278a96ed045b89c78f0b3ddbe99362a9).
  Play Protect warnings on sideloaded installs are expected until Minify
  is published through Google Play Console.
- APK: 10,345,044 bytes (9.9 MiB), Android 5.0+, universal.

All notable changes to Minify (`com.reikakaeshi.minify`) are recorded
in this file.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and version numbering follows [Semantic Versioning](https://semver.org/)
with a pre-release label (for example, `-beta.1`) while the app is not
yet stable.

> Honesty note: `0.1.0-beta.4` has been built and measured, but it has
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

- On-phone testing of `0.1.0-beta.4`: install (over beta.2/beta.3;
  uninstall beta.1 first), search, on-device-extraction streaming, video, LRCLIB lyrics
  sync, downloads, playlist import, background playback, and
  per-section customization.
- Reducing PO-token playback failures, with honest per-track/instance
  error messages when a song cannot play.
- Publishing the beta.4 APK (10,371,365 bytes / 9.9 MiB) as a GitHub
  release asset (currently shared as a chat attachment only).
- Replacing design v7 mockups with real screenshots from the tested
  build.

### Requirements Before a Wider Release

- An audit of dependencies, manifest permissions, and contacted domains
  to substantiate the intended privacy policy (no advertising or
  third-party analytics/tracking added by the developer). Until that
  audit exists, the policy is a goal, not a proven absolute claim.
- Making the corresponding source code available under GPL-3.0
  (see `LICENSE` and `NOTICE`) when the APK is distributed.

## [0.1.0-beta.4] — January 1, 2027 (built, not yet phone-tested)

- Mature Gradle build (Gradle 8.7 / AGP 8.5.2): **10,371,365 bytes
  (9.9 MiB)** universal APK, Android 5.0+, same signing key as
  beta.2/beta.3 (installs over them), SHA-256
  `b4aa74e08c7058c0a61854d867e72fb77a46e47ca610f0a480039bba1707840a`.
- Size is real library weight, not padding: ExoPlayer
  (core/HLS/DASH/SmoothStreaming/RTSP/UI/media-session/OkHttp),
  NewPipeExtractor v0.27.3 for on-device stream extraction,
  OkHttp, Glide cover-art cache, AppCompat/Material UI.
- Streaming path changed: on-device extraction first (user's own
  connection), Piped/Invidious only as fallback — public instances
  were verified bot-blocked (LOGIN_REQUIRED) for streams while
  search and LRCLIB lyrics still responded.
- Launcher icon fixed in beta.3 (separate adaptive foreground/
  monochrome, all densities, round icon) and carried into beta.4.
- Honesty note: not yet verified on a real phone; on-device
  extraction still needs on-phone confirmation.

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
- Repository images are provided as SVG files under `docs/assets/`
  with the logo, wordmarks, and design v7 previews embedded.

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
- A project notice in `NOTICE` alongside the GPL-3.0 license.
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
- Untested build instructions (including JDK versions that conflicted
  between documents) were replaced with a statement that this
  repository cannot yet be built and the toolchain is not yet locked.

### Notes

- At that milestone, APK size, audio quality, and bitrate were unknown
  because there was no build yet; measured figures were first published
  with `0.1.0-beta.2` above.

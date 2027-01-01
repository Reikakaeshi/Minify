# Minify Feature Map

This document is Minify's feature map: what is implemented in the
current build, what is still planned, and how far each item has
progressed.

> **Honesty status:** Minify `0.1.0-beta.2` (`com.reikakaeshi.minify`,
> Android 5.0+, universal APK, 754,537 bytes / 737 KiB, SHA-256
> `122f0b3932a838c4cbdb8f9fabdd873217b64c47bd9ac3c441e88fa63969e4c6`)
> has been built and measured, but it **has not yet been tested on a
> phone**. There is no GitHub release asset yet — the APK is shared as
> an attachment in chat, and publishing the release is pending. If
> `0.1.0-beta.1` is installed, uninstall it before installing beta.2.
> Audio quality and bitrate depend on the source and are not promised
> (including no promise of 320 kbps). Some songs may fail to play
> because of YouTube PO-token requirements on certain
> tracks/instances.
>
> - **Planned** — on the feature map, not yet implemented.
> - **In design** — the appearance/concept has been drawn (design v7).
> - **Implemented in beta.2** — present in the beta.2 build, but not
>   yet verified on a real phone.
> - **Tested** — proven to work on a real device.
>
> A feature may only move to "Tested" status after it has genuinely
> been proven on a device, not merely because its code has been
> written. Nothing in beta.2 is "Tested" yet.

Minify is an independent project and is **not affiliated with,
endorsed by, or sponsored by Spotify, YouTube, Google, or their
affiliates**. Spotify and YouTube are trademarks of their respective
owners. The availability of content, lyrics, video, and downloads
from third-party services is not promised and is subject to those
services' terms and applicable copyright.

## Status Summary

| # | Feature | Status |
|---|---|---|
| 1 | Privacy policy: goal of no developer-created advertising/analytics | Policy (not yet audited) |
| 2 | Online streaming via Piped / Invidious (search and playback) | Implemented in beta.2, not phone-tested |
| 3 | Core player and background playback with media notifications | Implemented in beta.2, not phone-tested |
| 4 | Synchronized lyrics via LRCLIB | Implemented in beta.2, not phone-tested |
| 5 | Scrolling lyrics background | In design |
| 6 | In-app video playback | Implemented in beta.2, not phone-tested |
| 7 | Custom albums and playlists, playlist renaming | Implemented in beta.2, not phone-tested |
| 8 | Playlist import | Implemented in beta.2, not phone-tested |
| 9 | Offline downloads | Implemented in beta.2, not phone-tested |
| 10 | Per-section custom UI settings | Implemented in beta.2, not phone-tested |
| 11 | Multi-client backend path (concept) | Partially realized as Piped + Invidious fallback (clean-room concept) |

## 1. Privacy Policy (Goal, Not Yet Audited)

- **Status:** Project policy. This is **not** a proven absolute claim
  until the audit below has been completed for the release.
- Project goal: do not add advertising, analytics SDKs, or behavioral
  tracking by the developer; playlists, settings, and preferences are
  stored locally on the device.
- Beta.2's online features contact third-party services: public
  Piped/Invidious instances for search, streaming, and video, and
  LRCLIB for synchronized lyrics (a lyrics lookup may send
  title/artist/duration). Those third parties may receive request
  data and are subject to their own privacy policies — this document
  does not claim otherwise.
- Pre-release requirement: an audit of transitive dependencies,
  merged-manifest permissions, and the list of contacted domains, with
  the results recorded in the release changelog. Without that audit,
  the policy above must not be marketed as proven fact.

## 2. Online Streaming via Piped / Invidious

- **Status:** Implemented in beta.2, not yet phone-tested.
- Search and playback use public Piped instances, with Invidious
  instances as a fallback path, so playback does not depend on a
  single instance.
- Availability depends on those third-party instances and on the
  source service's terms; it is **not promised** for every song.
- **Known limitation (PO-token):** YouTube increasingly requires a PO
  token for certain tracks/clients; when an instance cannot satisfy
  that requirement, affected songs will fail even though search and
  other songs work. Reducing these failures, with honest
  per-track/instance error messages, is on the roadmap.
- Stream quality/bitrate depend on the source instance and are not
  promised.

## 3. Core Player and Background Playback

- **Status:** Implemented in beta.2, not yet phone-tested.
- Playback continues in the background with media notification
  controls.
- Beta.2 targets Android 5.0 and above as a universal APK; install
  and playback still need on-device confirmation. If beta.1 is
  installed, uninstall it before installing beta.2.

## 4. Synchronized Lyrics via LRCLIB

- **Status:** Implemented in beta.2, not yet phone-tested.
- Synced lyrics are fetched from LRCLIB when available for a track and
  follow the playback position.
- Availability and accuracy for any given song are not promised.
  Automatic captions are not synchronized lyrics and will not be
  labeled as synchronized lyrics.
- A lyrics lookup may send the title, artist, and duration to LRCLIB,
  which has its own privacy policy.
- If synchronized lyrics are unavailable or inaccurate, the app must
  show plain lyrics or a clear message — it must not invent lyrics or
  present another song's lyrics as certain.

## 5. Scrolling Lyrics Background

- **Status:** In design; depends on synchronized-lyrics availability
  (feature 4). This is not claimed as implemented in beta.2.
- Concept: the lyrics become a living part of the player screen's
  background and move along with the song, blending with the
  background effects, with lines already passed shown dimmer or
  blurred in line with the design v7 direction.
- A plain-display option / option to disable the effect is planned,
  among other reasons for readability and battery savings; performance
  and battery impact have not been measured.

## 6. In-App Video Playback

- **Status:** Implemented in beta.2, not yet phone-tested.
- Play a song's accompanying video from within the app where the
  source provides one.
- Video availability, quality, and data usage depend on the source
  and are not promised.

## 7. Custom Albums and Playlists, Playlist Renaming

- **Status:** Implemented in beta.2, not yet phone-tested.
- Custom albums and playlists and playlist renaming are stored
  locally on the device.
- Playlist loss during updates must be prevented and tested before
  the feature is claimed to be ready.

## 8. Playlist Import

- **Status:** Implemented in beta.2, not yet phone-tested.
- Import existing playlists into Minify's local library.
- Songs with no match found must be reported as they are. Import
  files are untrusted input and must be validated; a failed import
  must not damage the existing library. Import still needs testing
  with real files on a device.

## 9. Offline Downloads

- **Status:** Implemented in beta.2, not yet phone-tested.
- Download audio for offline playback, only for content the user has
  the right to download and in accordance with the source service's
  terms and creators' copyright. This feature is not marketed as a
  way to freely download copyrighted content.
- Download quality/bitrate depend on the source and are **not
  promised** (including no promise of 320 kbps).

## 10. Per-Section Custom UI Settings

- **Status:** Implemented in beta.2, not yet phone-tested.
- The appearance of sections such as home, player, library, and
  lyrics can be customized separately.
- Corrupted settings must not prevent the app from opening; this
  still needs on-device confirmation.
- Minify's visual identity must remain its own; Spotify's or any
  other third party's assets/icons are not used. The design v7 images
  in `docs/assets/` are mockups, not screenshots, and are pending
  manual upload.

## 11. Multi-Client Backend Path (Clean-Room Concept)

- **Status:** Partially realized in beta.2 as the Piped + Invidious
  fallback path (feature 2), not yet phone-tested.
- General idea: the app does not depend on a single client path; if
  one path runs into trouble, the app can switch to another available
  path, with reasonable retry limits and honest error messages. If
  every path fails, the local library and existing downloads are
  planned to remain accessible (degraded mode), not an empty screen.
- This concept is inspired by the general approach of
  **BloomeeTunes** (GPL-2.0) as a **concept reference only**. No
  BloomeeTunes code, file structure, strings, or assets may be
  copied; Minify's implementation must be written independently on a
  **clean-room** basis and recorded in a clean-room log before
  release.
- Minify is a derivative work/modification of **ViMusic** (vfsfitvnm
  and contributors, GPL-3.0); its attribution and GPL-3.0 obligations
  are explained in [`../README.md`](../README.md),
  [`../LICENSE`](../LICENSE), and [`../NOTICE`](../NOTICE). When a
  Minify APK/binary is distributed, the corresponding source code
  must be made available as required by GPL-3.0; this documentation
  repository snapshot does not contain that application code.

## Not Yet Decided / Not Claimed

- Recommendation screens such as Daily Mix/Discover/Charts/Radio/Blend:
  no decision has been made about their data source. Such screens
  must not be shown with fake data or claimed to work; the decision
  to show, hide, or label them "coming soon" awaits the developer.
- In-app advertising or a paid model, a Minify account/cloud sync of
  the developer's own, and social features are not currently planned.
  If this direction changes, the change and its reasons will be
  recorded in [`../CHANGELOG.md`](../CHANGELOG.md).

## About the Developer

Minify is developed by **Reika** — Instagram
[@vel.euphoria](https://www.instagram.com/vel.euphoria), Facebook
Rei Ka, email reikakaeshi@gmail.com. See [`ABOUT.md`](ABOUT.md) for
more.

## Related Documents

- [`../README.md`](../README.md) — overview, status, roadmap, and license.
- [`ABOUT.md`](ABOUT.md) — about Minify and its developer.
- [`../CHANGELOG.md`](../CHANGELOG.md) — changes by version.
- [`../LICENSE`](../LICENSE) — full GPL-3.0 text.
- [`../NOTICE`](../NOTICE) — attribution and license notice.

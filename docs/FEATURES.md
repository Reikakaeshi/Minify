# Minify Feature Map

This document is Minify's feature map: what is implemented in the
current build, what is still planned, and how far each item has
progressed.

> **Honesty status:** Minify `0.1.0-beta.10` (`com.reikakaeshi.minify`,
> Android 5.0+, universal APK, 10,371,365 bytes / 9.9 MiB, SHA-256
> `2cb41e66b8b55716a386ec4a138b3e18f104ea39f49c073f4f84207d64f55761`)
> has been built and measured, but it **has not yet been tested on a
> phone**. There is no GitHub release asset yet — the APK is shared as
> an attachment in chat, and publishing the release is pending. If
> `0.1.0-beta.1` is installed, uninstall it before installing beta.10 (beta.10 installs over beta.2/beta.3).
> Audio quality and bitrate depend on the source and are not promised
> (including no promise of 320 kbps). Some songs may fail to play
> because of YouTube PO-token requirements on certain
> tracks/instances.
>
> - **Planned** — on the feature map, not yet implemented.
> - **In design** — the appearance/concept has been drawn (design v7).
> - **Implemented in beta.10** — present in the beta.10 build, but not
>   yet verified on a real phone.
> - **Tested** — proven to work on a real device.
>
> A feature may only move to "Tested" status after it has genuinely
> been proven on a device, not merely because its code has been
> written. Nothing in beta.10 is "Tested" yet.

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
| 2 | Online streaming, on-device extraction first, Piped / Invidious fallback | Implemented in beta.10, not phone-tested |
| 3 | Core player and background playback with media notifications | Implemented in beta.10, not phone-tested |
| 4 | Synchronized lyrics via LRCLIB | Implemented in beta.10, not phone-tested |
| 5 | Scrolling lyrics background | In design |
| 6 | In-app video playback | Implemented in beta.10, not phone-tested |
| 7 | Custom albums and playlists, playlist renaming | Implemented in beta.10, not phone-tested |
| 8 | Playlist import | Implemented in beta.10, not phone-tested |
| 9 | Offline downloads | Implemented in beta.10, not phone-tested |
| 10 | Per-section custom UI settings | Implemented in beta.10, not phone-tested |
| 11 | Multi-client backend path | Partially realized as Piped + Invidious fallback |

## 1. Privacy Policy (Goal, Not Yet Audited)

- **Status:** Project policy. This is **not** a proven absolute claim
  until the audit below has been completed for the release.
- Project goal: do not add advertising, analytics SDKs, or behavioral
  tracking by the developer; playlists, settings, and preferences are
  stored locally on the device.
- Beta.4's online features contact third-party services: public
  Piped/Invidious instances for search, streaming, and video, and
  LRCLIB for synchronized lyrics (a lyrics lookup may send
  title/artist/duration). Those third parties may receive request
  data and are subject to their own privacy policies — this document
  does not claim otherwise.
- Pre-release requirement: an audit of transitive dependencies,
  merged-manifest permissions, and the list of contacted domains, with
  the results recorded in the release changelog. Without that audit,
  the policy above must not be marketed as proven fact.

## 2. Online Streaming (On-Device Extraction First)

- **Status:** Implemented in beta.10, not yet phone-tested.
- Stream resolution runs on the device first using the
  NewPipeExtractor library (GPL-3.0, credited in `../NOTICE`), so
  playback uses the user's own connection; public Piped instances
  provide search and Piped/Invidious stream paths remain fallbacks.
  Playback uses ExoPlayer with a 128 MB stream cache.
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

- **Status:** Implemented in beta.10, not yet phone-tested.
- Playback continues in the background with media notification
  controls.
- Beta.4 targets Android 5.0 and above as a universal APK; install
  and playback still need on-device confirmation. If beta.1 is
  installed, uninstall it before installing beta.10 (beta.10 installs over beta.2/beta.3).

## 4. Synchronized Lyrics via LRCLIB

- **Status:** Implemented in beta.10, not yet phone-tested.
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
  (feature 4). This is not claimed as implemented in beta.10.
- Concept: the lyrics become a living part of the player screen's
  background and move along with the song, blending with the
  background effects, with lines already passed shown dimmer or
  blurred in line with the design v7 direction.
- A plain-display option / option to disable the effect is planned,
  among other reasons for readability and battery savings; performance
  and battery impact have not been measured.

## 6. In-App Video Playback

- **Status:** Implemented in beta.10, not yet phone-tested.
- Play a song's accompanying video from within the app where the
  source provides one.
- Video availability, quality, and data usage depend on the source
  and are not promised.

## 7. Custom Albums and Playlists, Playlist Renaming

- **Status:** Implemented in beta.10, not yet phone-tested.
- Custom albums and playlists and playlist renaming are stored
  locally on the device.
- Playlist loss during updates must be prevented and tested before
  the feature is claimed to be ready.

## 8. Playlist Import

- **Status:** Implemented in beta.10, not yet phone-tested.
- Import existing playlists into Minify's local library.
- Songs with no match found must be reported as they are. Import
  files are untrusted input and must be validated; a failed import
  must not damage the existing library. Import still needs testing
  with real files on a device.

## 9. Offline Downloads

- **Status:** Implemented in beta.10, not yet phone-tested.
- Download audio for offline playback, only for content the user has
  the right to download and in accordance with the source service's
  terms and creators' copyright. This feature is not marketed as a
  way to freely download copyrighted content.
- Download quality/bitrate depend on the source and are **not
  promised** (including no promise of 320 kbps).

## 10. Per-Section Custom UI Settings

- **Status:** Implemented in beta.10, not yet phone-tested.
- The appearance of sections such as home, player, library, and
  lyrics can be customized separately.
- Corrupted settings must not prevent the app from opening; this
  still needs on-device confirmation.
- Minify's visual identity must remain its own; Spotify's or any
  other third party's assets/icons are not used. The design v7 images
  in `docs/assets/` are SVG-embedded mockups, not screenshots.

## 11. Multi-Client Backend Path

- **Status:** Partially realized in beta.10 as on-device extraction
  first with Piped + Invidious fallback paths (feature 2), not yet
  phone-tested.
- General idea: the app does not depend on a single client path; if
  one path runs into trouble, the app can switch to another available
  path, with reasonable retry limits and honest error messages. If
  every path fails, the local library and existing downloads are
  planned to remain accessible (degraded mode), not an empty screen.
- Minify's implementation is written independently for this
  project; the GPL-3.0 terms are in [`../LICENSE`](../LICENSE) and
  [`../NOTICE`](../NOTICE).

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

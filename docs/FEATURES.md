# Minify Feature Map

This document is Minify's feature map: what is planned, what the
concept is, and how far each item has progressed.

> **Honesty status:** Minify `0.1.0-beta.1` (`com.reikakaeshi.minify`)
> is still in the design and preparation stage. The APK **has not been
> built**, so no feature has been tested on a device. APK size, audio
> quality, and bitrate are unknown and are not promised (including no
> promise of 320 kbps).
>
> - **Planned** — on the feature map, not yet started.
> - **In design** — the appearance/concept has been drawn (design v7).
> - **In development** — code is being written.
> - **Tested** — proven to work on a real device.
>
> A feature may only move to "Tested" status after it has genuinely
> been proven on a device, not merely because its code has been
> written.

Minify is an independent project and is **not affiliated with, endorsed
by, or sponsored by Spotify, YouTube, Google, or their affiliates**.
Spotify and YouTube are trademarks of their respective owners. The
availability of content, lyrics, video, and downloads from third-party
services is not promised and is subject to those services' terms and
applicable copyright.

## Status Summary

| # | Feature | Status |
|---|---|---|
| 1 | Privacy policy: goal of no developer-created advertising/analytics | Planned (policy; not yet audited) |
| 2 | Core player (play/pause, queue, background playback, notifications) | Planned |
| 3 | Lyrics auto-sync | In design (lyrics source not yet decided) |
| 4 | Scrolling lyrics background | In design |
| 5 | Video extension | Planned (definition not yet decided) |
| 6 | Custom albums and playlists | In design |
| 7 | ViMusic playlist import | Planned (format not yet decided) |
| 8 | Playlist renaming | Planned |
| 9 | Offline downloads | Planned |
| 10 | Per-section custom UI settings | In design |
| 11 | Multi-client backend path (concept) | Planned (clean-room concept) |

## 1. Privacy Policy (Goal, Not Yet Audited)

- **Status:** Planned as a project policy. This is **not** a proven
  absolute claim, because neither the APK nor the final dependency
  list exists yet.
- Project goal: do not add advertising, analytics SDKs, or behavioral
  tracking by the developer; playlists, settings, and preferences are
  planned to be stored locally.
- If networking features are implemented, the app may need to contact
  content source services, cover-art/lyrics providers if enabled by
  the user, and the authentication/token infrastructure required by
  the source service. Prefetching, if present, must be disclosed
  openly. Those third parties may receive request data (for example, a
  title/artist for a lyrics search) and are subject to their own
  privacy policies — this document does not claim otherwise.
- Pre-release requirement: an audit of transitive dependencies,
  merged-manifest permissions, and the list of contacted domains, with
  the results recorded in the release changelog.
- Technical plans inherited from the upstream project that must be
  substantiated during implementation: removing the `whatever.social`
  fallback, disabling `allowBackup`, and making third-party lyrics
  sources such as KuGou opt-in (the opt-in decision is still awaiting
  the developer).

## 2. Core Player

- **Status:** Planned.
- Play, pause, next/previous track, seek, shuffle, and repeat.
- A song queue that can be viewed and reordered.
- Background playback and notification/lock-screen controls.
- The planned minimum Android target of 5.0 (`minSdk 21`) is untested
  and may change depending on dependencies and device-testing results.
- Stream quality/bitrate will depend on the source and implementation;
  no quality figures are promised in this document.

## 3. Lyrics Auto-Sync

- **Status:** In design; the final lyrics source has not yet been
  decided.
- Concept: the line currently being sung is highlighted and scrolled
  in step with the playback position, with lines already passed shown
  dimmer or blurred in line with the design v7 direction.
- The availability of synchronized lyrics for any given song and any
  given service (including content originating from YouTube) is **not
  promised**. Automatic captions are not synchronized lyrics and will
  not be labeled as synchronized lyrics.
- Any third-party lyrics source (for example, KuGou or LRCLIB) may only
  be used after its terms of service have been read, source attribution
  is displayed, and the developer has made the opt-in decision. A
  lyrics query may send the title, artist, and duration to that
  provider.
- If synchronized lyrics are unavailable or inaccurate, the app must
  show plain lyrics or a clear message — it must not invent lyrics or
  present another song's lyrics as certain.

## 4. Scrolling Lyrics Background

- **Status:** In design; depends on synchronized-lyrics availability
  (feature 3). Behavior when lyrics are unavailable is not final and
  must be honest, not an empty screen that feels broken.
- Concept: the lyrics become a living part of the player screen's
  background and move along with the song, blending with the
  background effects.
- A plain-display option / option to disable the effect is planned,
  among other reasons for readability and battery savings; performance
  and battery impact have not been measured.

## 5. Video Extension

- **Status:** Planned; its technical definition has **not yet been
  decided** (for example, an in-app audio/video toggle or some other
  form). This document does not claim support for external
  plugins/code.
- Concept: display/play a song's accompanying video from within the
  app, where the content and the source service's terms allow it.
- Video availability, quality, data usage, and audio ↔ video switching
  behavior are untested and are not promised.

## 6. Custom Albums and Playlists

- **Status:** In design.
- Concept: users create their own albums/playlists (name, cover art,
  contents, order), planned to be stored locally.
- The database schema, migration between versions, and behavior for
  song entries whose source disappears or changes are not final;
  playlist loss during updates must be prevented and tested before the
  feature is claimed to be ready.

## 7. ViMusic Playlist Import

- **Status:** Planned; the supported file format/import path has **not
  yet been decided** and has not been tested with real files.
- Concept: bring existing playlists from ViMusic into Minify
  (`com.reikakaeshi.minify`), with a preview before confirmation.
- Songs with no match found must be reported as they are. Import files
  are untrusted input and must be validated; a failed import must not
  damage the existing library.

## 8. Playlist Renaming

- **Status:** Planned.
- Concept: rename a playlist (including imported ones) without
  changing its contents or song order. The naming rules (length, empty
  names, duplicates, system playlists) are not final.

## 9. Offline Downloads

- **Status:** Planned.
- Concept: download songs for listening without a connection, only for
  content the user has the right to download and in accordance with
  the source service's terms and creators' copyright. This feature is
  not marketed as a way to freely download copyrighted content.
- Download format, quality, and bitrate are **not promised** (including
  no promise of 320 kbps); they will depend on the source, the
  applicable rights, and the implementation once it has been tested.
- A planned default cache limit of 128 MB was recorded in the
  implementation plan, but its scope (stream cache, downloads, cover
  art, lyrics, database) and eviction policy have **not yet been
  finally defined**. That figure is not a promise about total storage
  usage. User management and deletion of downloads/cache are planned
  to be presented clearly.

## 10. Per-Section Custom UI Settings

- **Status:** In design.
- Concept: the appearance of the home screen, player, lyrics, library,
  and mini-player/navigation can be adjusted separately and stored per
  section.
- The settings schema, migration, reset, and safe fallback if settings
  are corrupted are not final; corrupted settings must not prevent the
  app from opening.
- Minify's visual identity must remain its own; Spotify's or any other
  third party's assets/icons are not used.

## 11. Multi-Client Backend Path (Clean-Room Concept)

- **Status:** Planned (architecture concept); no path has yet been
  proven to work.
- General idea: the app does not depend on a single client path; if one
  path runs into trouble, the app can switch to another available path,
  with reasonable retry limits and honest error messages. If every path
  fails, the local library and existing downloads are planned to remain
  accessible (degraded mode), not an empty screen.
- This concept is inspired by the general approach of **BloomeeTunes**
  (GPL-2.0) as a **concept reference only**. No BloomeeTunes code, file
  structure, strings, or assets may be copied; Minify's implementation
  must be written independently on a **clean-room** basis and recorded
  in a clean-room log before release.
- Minify is planned as a derivative work/modification of **ViMusic**
  (vfsfitvnm and contributors, GPL-3.0); its attribution and GPL-3.0
  obligations are explained in [`../README.md`](../README.md),
  [`../LICENSE`](../LICENSE), and [`../NOTICE`](../NOTICE).

## Not Yet Decided / Not Claimed

- Recommendation screens such as Daily Mix/Discover/Charts/Radio/Blend:
  no decision has been made about their data source. Such screens must
  not be shown with fake data or claimed to work; the decision to show,
  hide, or label them "coming soon" awaits the developer.
- In-app advertising or a paid model, a Minify account/cloud sync of the
  developer's own, and social features are not currently planned. If
  this direction changes, the change and its reasons will be recorded
  in [`../CHANGELOG.md`](../CHANGELOG.md).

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

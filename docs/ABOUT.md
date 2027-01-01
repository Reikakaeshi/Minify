# About Minify

**Minify** is an Android music player designed to be personal and
customizable section by section, with an intended privacy policy of
not adding advertising or third-party analytics/tracking by the
developer. That policy remains a project goal that must be
substantiated through an audit of dependencies, the manifest, and
contacted domains for every release — not a proven absolute claim.

The name "Minify" reflects its intent — to shrink away what is not
needed and keep what matters: the music, the lyrics, and the feeling of
ownership. The measured beta.12 APK is 11,001,538 bytes (10.5 MiB); audio
quality and bitrate depend on the source and are not promised
(including no promise of 320 kbps).

> **Current status: `0.1.0-beta.12` has been built and measured, but it
> has not yet been tested on a phone.** Treat it as an early test
> build, not a stable release. There is **no GitHub release asset
> yet** — the beta.12 APK is currently shared as an attachment in chat,
> and publishing it as a GitHub release is still pending. Do not
> download files claiming to be Minify from unofficial sources. If
> `0.1.0-beta.1` is installed, **uninstall beta.1 first**; beta.12 installs over
> beta.2/beta.3. Some songs may fail to play because of YouTube PO-token
> requirements on certain tracks/instances.

## Project Identity

| Item | Details |
|---|---|
| App name | Minify |
| Version | `0.1.0-beta.12` |
| Package name | `com.reikakaeshi.minify` |
| Minimum Android version | Android 5.0 (Lollipop) and above |
| APK variant | Universal (single APK, no per-architecture split) |
| APK size | 11,001,538 bytes (10.5 MiB) |
| APK SHA-256 | `2cb41e66b8b55716a386ec4a138b3e18f104ea39f49c073f4f84207d64f55761` |
| Project creation date | January 1, 2027 |
| License | GNU General Public License v3.0 (GPL-3.0) — full text in [`../LICENSE`](../LICENSE), attribution in [`../NOTICE`](../NOTICE) |
| Developer | Reika |

The images under `docs/assets/` are SVG files with the logo,
wordmarks, and design v7 previews embedded, so they render directly
in this repository. The design v7 images are mockups, not screenshots
of the running application.

## What Beta.4 Implements

The following are implemented in the beta.12 build, but **none of them
has been verified on a real phone yet**, so "implemented" must not be
read as "proven to work on your device". The full feature map and its
honest status are in [`FEATURES.md`](FEATURES.md):

- Online streaming with on-device extraction first (NewPipeExtractor,
  credited in `NOTICE`), public Piped search, and Piped/Invidious
  stream paths as fallbacks (availability is not promised for every
  song; see the PO-token limitation above). ExoPlayer playback with a
  128 MB stream cache.
- In-app video playback where the source provides a video.
- Synchronized lyrics via LRCLIB when available for a track.
- Downloads for offline playback, only for content the user has the
  right to download and in accordance with the source service's terms.
- Playlist import into the local library, custom albums and
  playlists, and playlist renaming, stored locally.
- Background playback with media notification controls.
- Per-section custom UI for sections such as home, player, library,
  and lyrics.

## Developer

Minify is created and developed by **Reika**.

| Channel | Details |
|---|---|
| Instagram | [@vel.euphoria](https://www.instagram.com/vel.euphoria) |
| Facebook | Rei Ka |
| Email | reikakaeshi@gmail.com |

For questions, bug reports, or feature suggestions, email is the
channel most certain to be read. When reporting a bug, include the
Minify version, Android version, device model, and steps to reproduce
the problem — screenshots help a great deal.

## Why Minify Is Being Built

Minify starts from a desire for a music player that:

- **Respects its users** — its project goal is to add no advertising,
  analytics, or behavioral tracking by the developer, and to
  substantiate that policy through an audit for every release before
  claiming it as fact. Third-party source services remain subject to
  their own privacy policies.
- **Is personal** — albums, playlists, and the appearance of each
  section of the app can be adjusted by the user.
- **Considers older devices** — beta.12 targets Android 5.0 and above
  as a universal APK, but this still needs confirmation through
  on-device testing.
- **Is open** — released under GPL-3.0 so its source code can be
  inspected, studied, and developed further in accordance with the
  license terms.

## License

The full GPL-3.0 text is in [`../LICENSE`](../LICENSE), and the
project notice is in [`../NOTICE`](../NOTICE).

## Privacy in One Paragraph

The intended policy: Minify adds no advertising, analytics, or
behavioral tracking by the developer, and playlists and settings are
stored on the user's device. This is not yet an audit result,
however. Beta.4's online features contact third-party services:
public Piped/Invidious instances for search, streaming, and video,
and LRCLIB for synchronized lyrics (a lyrics lookup may send
title/artist/duration). Those third parties have their own privacy
policies, and this document does **not** claim that they do not
collect data under their own policies. An audit of transitive
dependencies, merged-manifest permissions, and contacted domains is
required before any wider release, with the results recorded in the
changelog.

## Disclaimer

Minify is an independent project and is **not affiliated with,
endorsed by, or sponsored by Spotify, YouTube, Google, or their
affiliates**. Spotify and YouTube are trademarks of their respective
owners; references to those services are made only to explain
compatibility or context. Content played through Minify comes from
third-party services and is subject to those services' terms and
applicable copyright; use Minify responsibly, only download and keep
content you have the right to download, and respect the rights of
music creators. This software is provided "as is" without warranty of
any kind, in accordance with GPL-3.0.

## Related Documents

- [`../README.md`](../README.md) — overview, status, roadmap, and license.
- [`FEATURES.md`](FEATURES.md) — complete feature map and status.
- [`../CHANGELOG.md`](../CHANGELOG.md) — changes by version.
- [`../LICENSE`](../LICENSE) — full GPL-3.0 text.
- [`../NOTICE`](../NOTICE) — attribution and license notice.

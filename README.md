<p align="center">
  <img src="docs/assets/minify-icon.svg" alt="Minify logo" width="200">
</p>

<p align="center">
  <img src="docs/assets/minify-wordmark.svg" alt="minify" width="150">
</p>

<p align="center"><strong>An Android music player designed to be personal and customizable section by section.</strong></p>

<p align="center">
  <code>com.reikakaeshi.minify</code> · <code>0.1.0-beta.10</code> · Android 5.0+ · universal APK · GPL-3.0
</p>

> ⚠️ **Current status: `0.1.0-beta.10` has been built, but it has not yet
> been tested on a phone.** Treat it as an early test build, not a stable
> release. Some songs may fail to play because of YouTube PO-token
> requirements on certain tracks/instances (see Known Limitations).
>
> **Download:** there is **no GitHub release asset yet** — the beta.10 APK
> is currently shared as an attachment in chat, and publishing it as a
> GitHub release is still pending. Do not download files claiming to be
> Minify from unofficial sources.
>
> **Upgrading:** beta.10 is signed with the same key as beta.2/beta.3 and installs
> over them; if `0.1.0-beta.1` is installed, **uninstall beta.1
> first**.
>

## Project Information

| Item | Details |
|---|---|
| App name | Minify |
| Version | `0.1.0-beta.10` |
| Package name | `com.reikakaeshi.minify` |
| Minimum Android version | Android 5.0 (Lollipop) and above |
| APK variant | Universal (single APK, no per-architecture split) |
| APK size | 12,075,938 bytes (11.5 MiB) |
| APK SHA-256 | `7d9d241f27d22f7db12ec96d937b4e247e0e674b19fa4ec15d49827d914f90ca` |
| Project creation date | January 1, 2027 |
| License | GNU General Public License v3.0 (GPL-3.0) — full text in [`LICENSE`](LICENSE), attribution in [`NOTICE`](NOTICE) |
| Developer | Reika |

## Design Preview (Placeholder)

The images below are **design v7 mockups**, not screenshots of the
running application. The final appearance may change during development.

| Design v7 — Sheet 1 | Design v7 — Sheet 2 |
|---|---|
| ![Minify design v7, sheet 1](docs/assets/design-v7-1.svg) | ![Minify design v7, sheet 2](docs/assets/design-v7-2.svg) |

Once beta.10 has been tested on a phone, these placeholders are planned
to be replaced with real screenshots.

## Features in Beta.4

The feature map and its honest status are documented in
[`docs/FEATURES.md`](docs/FEATURES.md). The following are implemented in
the beta.10 build, but **none of them has been verified on a real phone
yet**, so "implemented" must not be read as "proven to work on your
device":

- **Online streaming, on-device extraction first** — stream resolution
  runs on the device itself using the NewPipeExtractor library
  (GPL-3.0, credited in [`NOTICE`](NOTICE)), so playback uses the
  user's own connection instead of depending on public instances whose
  IPs are bot-blocked; public Piped instances (search) and
  Piped/Invidious stream paths remain as fallbacks. Playback uses
  ExoPlayer (progressive/HLS/DASH) with a 128 MB stream cache.
  Availability still depends on the source service's terms and is
  **not promised** for every song (see the PO-token limitation below).
- **Video** — play a song's accompanying video from within the app
  where the source provides one.
- **Synchronized lyrics via LRCLIB** — synced lyrics are fetched from
  LRCLIB when available for a track and follow the playback position.
  Availability and accuracy for any given song are not promised;
  automatic captions are not described as synchronized lyrics.
- **Downloads** — download audio for offline playback, only for content
  the user has the right to download and in accordance with the source
  service's terms. Download quality/bitrate depend on the source and are
  **not promised** (including no promise of 320 kbps).
- **Playlist import** — import existing playlists into Minify's local
  library.
- **Background playback** — playback continues in the background with
  media notification controls.
- **Per-section custom UI** — the appearance of sections such as home,
  player, library, and lyrics can be customized separately.
- **Custom albums and playlists, playlist renaming** — stored locally
  on the device.
- **Intended privacy policy** — Minify is designed without
  developer-created advertising and without third-party analytics or
  tracking deliberately added by the developer. This remains a project
  policy/goal that must be substantiated through an audit of
  dependencies, the manifest, and contacted domains for every release;
  third-party source services (Piped/Invidious instances, LRCLIB, and
  the underlying content services) retain their own privacy policies.

## Known Limitations

- **Not yet phone-tested.** Beta.4 was built and measured, but has not
  yet been installed and verified on a real phone. Installation,
  playback, video, lyrics sync, downloads, import, background playback,
  and customization all still need on-device confirmation.
- **Some songs may fail to play (PO-token).** YouTube increasingly
  requires a PO token for certain tracks/clients; when an instance
  cannot satisfy that requirement, affected songs will fail even though
  search and other songs work. This is a known, honest limitation of
  beta.10, not a guarantee that every track plays.
- **No GitHub release yet.** The APK is shared as a chat attachment for
  now; a GitHub release asset is pending, so there is no official
  download link in this repository yet.
- Stream/download quality and bitrate depend on the source instance and
  are not promised.

## Installation

1. Beta.4 installs over beta.2/beta.3 (same signing key). If
   `0.1.0-beta.1` is installed, **uninstall it first**.
2. Get the beta.10 APK from the chat attachment shared by the developer
   (GitHub release pending — there is no official download link yet).
3. Optionally verify the file before installing: it should be
   **12,075,938 bytes (11.5 MiB)** with SHA-256
   `7d9d241f27d22f7db12ec96d937b4e247e0e674b19fa4ec15d49827d914f90ca`.
4. Install it on a device running **Android 5.0 or above**. The APK is
   universal, so there is no architecture variant to choose.

Because beta.10 has not yet been tested on a phone, please report what
actually happens on your device (Android version, device model, and the
exact error or screenshot) instead of assuming a feature works.

## APK Size

Measured from the actual beta.10 build:

| Variant | Size | SHA-256 |
|---|---|---|
| Universal (`0.1.0-beta.10`) | 12,075,938 bytes (11.5 MiB) | `7d9d241f27d22f7db12ec96d937b4e247e0e674b19fa4ec15d49827d914f90ca` |

## Building

The application source code is not included in this documentation
repository snapshot, so **this repository cannot currently be built**
as-is, and no build command is claimed here as tested for Minify. When
a Minify APK/binary is distributed, the corresponding source code must
be made available as required by GPL-3.0 (see License and Attribution).
Never commit a keystore, password, or any credential to the repository.

## Privacy (Intended Policy, Not Yet Audited)

- Project goal: do not add advertising, analytics SDKs, or behavioral
  tracking by the developer.
- Project goal: store playlists, settings, and preferences locally on
  the device.
- Beta.4's online features contact third-party services: public
  Piped/Invidious instances for search/streaming/video, and LRCLIB for
  synchronized lyrics (a lyrics lookup may send title/artist/duration).
  Those third parties have their own privacy policies, and this
  document does **not** claim that they do not collect data under their
  own policies.
- Release requirement: audit transitive dependencies, merged-manifest
  permissions, and the list of contacted domains, and record the
  results in the release changelog. Without that audit, the policy
  above must not be marketed as proven fact.

## Roadmap

The roadmap is a direction, not a schedule or a release promise:

1. Test beta.10 on a real phone: install (over beta.2/beta.3; uninstall beta.1 first),
   search, streaming, video, LRCLIB lyrics sync, download, import,
   background playback, and per-section customization.
2. Reduce PO-token playback failures and make failure messages honest
   per track/instance.
3. Publish the APK as a GitHub release asset with its measured size
   and SHA-256.
4. Replace design mockups with real screenshots from the tested build.
5. Complete the privacy/dependency audit and record it in the
   changelog before any wider release.

## About the Developer

Minify is created and developed by **Reika**. See
[`docs/ABOUT.md`](docs/ABOUT.md) for more.

| Channel | Details |
|---|---|
| Instagram | [@vel.euphoria](https://www.instagram.com/vel.euphoria) |
| Facebook | Rei Ka |
| Email | reikakaeshi@gmail.com |

## License

Minify is released under the **GNU General Public License v3.0
(GPL-3.0)**. The full license text is in the [`LICENSE`](LICENSE) file,
and the project notice is in [`NOTICE`](NOTICE).

Third-party names, logos, and trademarks belong to their respective
owners.

## Disclaimer

Minify is an independent project and is **not affiliated with,
endorsed by, or sponsored by Spotify, YouTube, Google, or their
affiliates**. Spotify and YouTube are trademarks of their respective
owners. References to those services are made only to explain
compatibility or context, not to imply approval or partnership.

Content played through Minify comes from third-party services and is
subject to those services' terms and applicable copyright. Use Minify
responsibly: only download and keep content you have the right to
download, and respect the rights of music creators.

This software is provided "as is" without warranty of any kind, in
accordance with GPL-3.0.

## Further Documentation

- [`docs/FEATURES.md`](docs/FEATURES.md) — feature map and status.
- [`docs/ABOUT.md`](docs/ABOUT.md) — about Minify and its developer.
- [`CHANGELOG.md`](CHANGELOG.md) — changes by version.
- [`LICENSE`](LICENSE) — full GPL-3.0 text.
- [`NOTICE`](NOTICE) — attribution and license notice.

## Plugins

Minify's online sources are plugins (not an add-on extension): download at least 3 on first run (recommended `ytmusic` + `ytvideo` + `lrcnet`). Twelve declarative plugin manifests live in [`plugins/`](plugins/catalog.json) — content resolvers, lyrics, charts, search suggestions and importers. Manifests are data only; the gateway runs inside Minify. Search offers All / Track / Album / Artist / Playlist with selectable Sources (ytmusic / ytvideo), and Settings > Plugin has Discover Source + Resolver Priority.

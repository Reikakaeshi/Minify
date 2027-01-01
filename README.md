<p align="center">
  <img src="docs/assets/minify-icon.png" alt="Minify logo" width="200">
</p>

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/assets/minify-wordmark-dark.png">
    <source media="(prefers-color-scheme: light)" srcset="docs/assets/minify-wordmark-light.png">
    <img src="docs/assets/minify-wordmark-light.png" alt="minify" width="150">
  </picture>
</p>

<p align="center"><strong>An Android music player designed to be personal and customizable section by section.</strong></p>

<p align="center">
  <code>com.reikakaeshi.minify</code> · <code>0.1.0-beta.2</code> · Android 5.0+ · universal APK · GPL-3.0
</p>

> ⚠️ **Current status: `0.1.0-beta.2` has been built, but it has not yet
> been tested on a phone.** Treat it as an early test build, not a stable
> release. Some songs may fail to play because of YouTube PO-token
> requirements on certain tracks/instances (see Known Limitations).
>
> **Download:** there is **no GitHub release asset yet** — the beta.2 APK
> is currently shared as an attachment in chat, and publishing it as a
> GitHub release is still pending. Do not download files claiming to be
> Minify from unofficial sources.
>
> **Upgrading:** if `0.1.0-beta.1` is installed, **uninstall beta.1
> first**, then install beta.2.
>
> **Images:** the PNG files under `docs/assets/` (logo, wordmarks, and
> design previews) are pending manual upload, so the images referenced
> in this README may not render until that upload is done.

## Project Information

| Item | Details |
|---|---|
| App name | Minify |
| Version | `0.1.0-beta.2` |
| Package name | `com.reikakaeshi.minify` |
| Minimum Android version | Android 5.0 (Lollipop) and above |
| APK variant | Universal (single APK, no per-architecture split) |
| APK size | 754,537 bytes (737 KiB) |
| APK SHA-256 | `122f0b3932a838c4cbdb8f9fabdd873217b64c47bd9ac3c441e88fa63969e4c6` |
| Project creation date | January 1, 2027 |
| License | GNU General Public License v3.0 (GPL-3.0) — full text in [`LICENSE`](LICENSE), attribution in [`NOTICE`](NOTICE) |
| Developer | Reika |

## Design Preview (Placeholder)

The images below are **design v7 mockups**, not screenshots of the
running application. The final appearance may change during development.
These PNG files are pending manual upload to `docs/assets/`.

| Design v7 — Sheet 1 | Design v7 — Sheet 2 |
|---|---|
| ![Minify design v7, sheet 1](docs/assets/design-v7-1.png) | ![Minify design v7, sheet 2](docs/assets/design-v7-2.png) |

Once beta.2 has been tested on a phone, these placeholders are planned
to be replaced with real screenshots.

## Features in Beta.2

The feature map and its honest status are documented in
[`docs/FEATURES.md`](docs/FEATURES.md). The following are implemented in
the beta.2 build, but **none of them has been verified on a real phone
yet**, so "implemented" must not be read as "proven to work on your
device":

- **Online streaming via Piped / Invidious** — search and playback use
  public Piped instances with Invidious instances as a fallback path, so
  playback does not depend on a single instance. Availability depends on
  those third-party instances and on the source service's terms; it is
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

- **Not yet phone-tested.** Beta.2 was built and measured, but has not
  yet been installed and verified on a real phone. Installation,
  playback, video, lyrics sync, downloads, import, background playback,
  and customization all still need on-device confirmation.
- **Some songs may fail to play (PO-token).** YouTube increasingly
  requires a PO token for certain tracks/clients; when an instance
  cannot satisfy that requirement, affected songs will fail even though
  search and other songs work. This is a known, honest limitation of
  beta.2, not a guarantee that every track plays.
- **No GitHub release yet.** The APK is shared as a chat attachment for
  now; a GitHub release asset is pending, so there is no official
  download link in this repository yet.
- **Repository images pending.** The PNG assets in `docs/assets/` still
  need a manual upload; image links in this README may appear broken
  until then.
- Stream/download quality and bitrate depend on the source instance and
  are not promised.

## Installation

1. If `0.1.0-beta.1` is installed, **uninstall it first**.
2. Get the beta.2 APK from the chat attachment shared by the developer
   (GitHub release pending — there is no official download link yet).
3. Optionally verify the file before installing: it should be
   **754,537 bytes (737 KiB)** with SHA-256
   `122f0b3932a838c4cbdb8f9fabdd873217b64c47bd9ac3c441e88fa63969e4c6`.
4. Install it on a device running **Android 5.0 or above**. The APK is
   universal, so there is no architecture variant to choose.

Because beta.2 has not yet been tested on a phone, please report what
actually happens on your device (Android version, device model, and the
exact error or screenshot) instead of assuming a feature works.

## APK Size

Measured from the actual beta.2 build:

| Variant | Size | SHA-256 |
|---|---|---|
| Universal (`0.1.0-beta.2`) | 754,537 bytes (737 KiB) | `122f0b3932a838c4cbdb8f9fabdd873217b64c47bd9ac3c441e88fa63969e4c6` |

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
- Beta.2's online features contact third-party services: public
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

1. Test beta.2 on a real phone: install (after uninstalling beta.1),
   search, streaming, video, LRCLIB lyrics sync, download, import,
   background playback, and per-section customization.
2. Reduce PO-token playback failures and make failure messages honest
   per track/instance.
3. Upload the `docs/assets/` PNG files and publish the APK as a GitHub
   release asset with its measured size and SHA-256.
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

## License and Attribution

Minify is released under the **GNU General Public License v3.0
(GPL-3.0)**. The full license text is in the [`LICENSE`](LICENSE) file,
and the attribution notice is in [`NOTICE`](NOTICE).

- **ViMusic** by [vfsfitvnm](https://github.com/vfsfitvnm/ViMusic) and
  its contributors, licensed under GPL-3.0. Minify is a derivative
  work/modification of ViMusic, not merely "inspired by its ecosystem."
  The original ViMusic copyright and license notices must therefore be
  retained in derivative files, changes made for Minify must be marked,
  and when a Minify APK/binary is distributed, the corresponding source
  code must be provided as required by GPL-3.0. This documentation
  repository snapshot does not contain that application code.
- **BloomeeTunes**
  ([HemantKArya/BloomeeTunes](https://github.com/HemantKArya/BloomeeTunes)),
  licensed under GPL-2.0, is used only as a **concept reference**. No
  BloomeeTunes code, file structure, strings, or assets may be copied
  into Minify. Any implementation of a general concept (such as a
  multi-client backend) must be written independently on a
  **clean-room** basis and recorded in a clean-room log before release.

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

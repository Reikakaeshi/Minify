# About Minify

**Minify** is an Android music player project designed to be personal:
each section of the app is planned to be customizable by its user, with
an intended privacy policy of not adding advertising or third-party
analytics/tracking by the developer. That policy is a project goal that
must be substantiated through an audit of dependencies, the manifest,
and contacted domains for every release — not a proven absolute claim,
because the APK does not exist yet.

The name "Minify" reflects its intent — to shrink away what is not
needed and keep what matters: the music, the lyrics, and the feeling of
ownership. "Lightweight" is a design goal, not a measurement result;
APK size, audio quality, and bitrate are unknown and are not promised
(including no promise of 320 kbps) until a build has been measured and
tested.

> **Current status:** design and preparation stage. The Minify APK
> **has not been built and has not been released**; there is no official
> file available to download, and no feature has been tested on a
> device. The project's initial marker version is `0.1.0-beta.1`
> (`versionCode 1`).

## Project Identity

| Item | Details |
|---|---|
| App name | Minify |
| Marker version | `0.1.0-beta.1` |
| Marker versionCode | `1` |
| Package name | `com.reikakaeshi.minify` |
| Planned minimum Android version | Android 5.0 (Lollipop) — `minSdk 21` (untested; may change) |
| Architectures under consideration | Universal, `arm64-v8a`, `armeabi-v7a`, `x86_64` (not final) |
| Creation date | January 1, 2027 |
| License | GNU General Public License v3.0 (GPL-3.0) — full text in [`../LICENSE`](../LICENSE), attribution in [`../NOTICE`](../NOTICE) |
| Developer | Reika |

## Developer

Minify is created and developed by **Reika**.

| Channel | Details |
|---|---|
| Instagram | [@vel.euphoria](https://www.instagram.com/vel.euphoria) |
| Facebook | Rei Ka |
| Email | reikakaeshi@gmail.com |

For questions, bug reports, or feature suggestions, email is the
channel most certain to be read. When reporting a bug (once a beta
release is available), include the Minify version, Android version,
device model, and steps to reproduce the problem — screenshots help a
great deal.

## Why Minify Is Being Built

Minify starts from a desire for a music player that:

- **Respects its users** — its project goal is to add no advertising,
  analytics, or behavioral tracking by the developer, and to
  substantiate that policy through an audit for every release before
  claiming it as fact. Third-party source services remain subject to
  their own privacy policies.
- **Is personal** — albums, playlists, and the appearance of each
  section of the app are designed to be adjustable by the user,
  including the concept of a lyrics background that scrolls along with
  the song.
- **Considers older devices** — `minSdk 21` is a planning target, not a
  support promise, until a device-testing matrix and the final
  dependencies substantiate it.
- **Is open** — released under GPL-3.0 so its source code can be
  inspected, studied, and developed further in accordance with the
  license terms.

## Roots and Attribution

- **ViMusic** by [vfsfitvnm](https://github.com/vfsfitvnm/ViMusic) and
  its contributors (GPL-3.0) — Minify is **planned as a derivative
  work/modification of ViMusic**. The original ViMusic copyright and
  license notices must be retained in derivative files, changes made
  for Minify must be marked, and distribution of a Minify APK/binary
  must be accompanied by the corresponding source code as required by
  GPL-3.0. A ViMusic playlist import path is planned so existing users
  can bring their collections with them, but its format and success
  have not been tested. Thank you to the ViMusic developers and
  contributors.
- **BloomeeTunes** by
  [HemantKArya](https://github.com/HemantKArya/BloomeeTunes) (GPL-2.0)
  — a **concept reference** only, for example the idea of a
  multi-client backend. No BloomeeTunes code, file structure, strings,
  or assets may be copied into Minify; any implementation must be
  written independently on a **clean-room** basis and recorded in a
  clean-room log before release.

The full GPL-3.0 text is in [`../LICENSE`](../LICENSE), and the
attribution notice is in [`../NOTICE`](../NOTICE).

## Privacy in One Paragraph

The intended policy: Minify adds no advertising, analytics, or
behavioral tracking by the developer, and playlists and settings are
planned to stay on the user's device. This is not yet an audit result,
however — neither the APK nor the final dependencies exist yet. If
networking features are implemented, the app may need to contact
content source services, cover-art/lyrics providers if enabled by the
user, and the source service's authentication/token infrastructure;
those third parties have their own privacy policies. Minify therefore
does not make an absolute claim that no data is ever received by third
parties.

## Disclaimer

Minify is an independent project and is **not affiliated with, endorsed
by, or sponsored by Spotify, YouTube, Google, or their affiliates**.
Spotify and YouTube are trademarks of their respective owners;
references to them are made only for planned-compatibility context.
Content that may eventually be played comes from third-party services
and is subject to those services' terms and applicable copyright; use
Minify responsibly and respect the rights of music creators. This
software is provided "as is" without warranty of any kind, in
accordance with GPL-3.0.

## Related Documents

- [`../README.md`](../README.md) — overview, status, roadmap, and license.
- [`FEATURES.md`](FEATURES.md) — complete feature map and status.
- [`../CHANGELOG.md`](../CHANGELOG.md) — changes by version.
- [`../LICENSE`](../LICENSE) — full GPL-3.0 text.
- [`../NOTICE`](../NOTICE) — attribution and license notice.

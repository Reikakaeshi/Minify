<div align="center">
    <img src="./app/src/main/ic_launcher-playstore.png" width="128" height="128" style="display: block; margin: 0 auto"/>
    <h1>Minify — Modified Version</h1>
    <p>An Android music player by Reika, modified from the abandoned ViMusic project</p>
    <p><code>com.reikakaeshi.minify.mod</code> · <code>0.1.0-beta.1</code> · Android 5.0+ · universal APK · GPL-3.0</p>
</div>

---

## About

Minify (modified version) is Reika's revival of ViMusic, an open-source
Android YouTube Music client that has been unmaintained since 2023. This
version keeps the original streaming engine and feature set, rebranded as
Minify with a new package name, logo, and About page, so it can be installed
alongside the clean-room Minify build (`com.reikakaeshi.minify`).

| Item | Details |
|---|---|
| App name | Minify (Modified) |
| Version | `0.1.0-beta.1` |
| Package name | `com.reikakaeshi.minify.mod` |
| Minimum Android | Android 5.0 (Lollipop) and above |
| APK variant | Universal (ARM64 / ARMv7 / x86_64, single APK) |
| Created | 1 January 2027 |
| Developer | Reika — Instagram [@vel.euphoria](https://www.instagram.com/vel.euphoria) · Facebook: Rei Ka · reikakaeshi@gmail.com |
| APK size | 2,813,749 bytes (2.68 MiB), release build, R8 minified |
| APK SHA-256 | `5f725069d0a8a619d0567c1e02d1aae563f56c41f1d88508f10b1b429e7b4f05` |
| License | GPL-3.0 (see `LICENSE` and `NOTICE`) |

## Features (inherited from ViMusic)

- Stream songs and videos from YouTube Music, background playback
- Cache audio for offline playback (default cache limit lowered to 128 MB)
- Search songs, albums, artists, videos and playlists
- Bookmark artists and albums, import playlists
- Synchronized lyrics, local playlist management, queue reordering
- Light / dark / dynamic themes, skip silence, sleep timer
- Audio normalization, Android Auto, persistent queue
- Open YouTube / YouTube Music links

## Known limitations

ViMusic's backend has been dead in three layers since 2023: the frozen 2022
client identity, YouTube's PO-token (BotGuard) requirement, and the SABR
streaming protocol. Search and browsing may partly work, but some or all
songs may fail to play until the backend is revived. This is an early test
build, not a stable release, and it has not yet been verified on a phone.

## Changes from ViMusic

- Rebranded to Minify: name, logo, package `com.reikakaeshi.minify.mod`,
  internal packages renamed, About page by Reika
- Default song cache limit lowered from 2 GB to 128 MB
- Removed the dead `watchapi.whatever.social` (Piped) fallback and the
  age-restriction bypass path
- `allowBackup` disabled
- Version reset to `0.1.0-beta.1`

## License and attribution

Minify (modified version) is a derivative work of
[ViMusic](https://github.com/vfsfitvnm/ViMusic) by vfsfitvnm and
contributors, licensed under the GNU General Public License v3.0.
Original copyright and license notices are preserved; see `LICENSE` and
`NOTICE`. BloomeeTunes is a concept reference only — no BloomeeTunes code
is included.

Minify is not affiliated with, endorsed by, or sponsored by Spotify,
YouTube, or Google.

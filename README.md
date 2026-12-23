# Layered Block Slopes

An optional add-on for [Layered Blocks](https://github.com/brooswit-minecraft/layered-blocks)
(NeoForge 1.21.1). It turns on slopes: neighboring layered blocks share corner heights, so they
render and collide as smooth slopes instead of flat steps.

While this add-on is installed on the server, slopes are on, in new and existing worlds, with no
setup step. It does not turn on or edit Layered Blocks' server setting `enableSlantedSlopes`, and it
writes no config: Layered Blocks treats slopes as on when that setting is `true` **or** this add-on
is installed on the server, and tells every current client so what players see matches what the
server collides against. Remove the add-on and the saved `enableSlantedSlopes` value is in charge
again. It adds no blocks, items, config or world data. The slope geometry, collision, rendering and
all blocks live in Layered Blocks.

## Requirements

- Minecraft 1.21.1, NeoForge 21.1.250 or newer
- Layered Blocks (mod id `layeredslopes`) **0.8.0 or newer**: the first release with
  `LayeredBlockSlopes.registerActivation`. *(Placeholder until that release is published. The
  exact minimum is set in `gradle.properties` before the first add-on release.)*

## Install

Put the jar where the server runs:

- **Dedicated server:** in the server's `mods/` folder. Players don't need it, but they need a
  Layered Blocks version with the add-on support (0.8.0 or newer). A player on an older Layered
  Blocks is refused with "This server uses Layered Block Slopes. Update Layered Blocks to join.",
  unless the server also has `enableSlantedSlopes = true`.
- **Singleplayer, or hosting LAN:** in your own `mods/` folder (your game is the server).

## What happens to existing worlds

`enableSlantedSlopes` lives in `config/layeredslopes-server.toml` (in the dedicated server's folder,
or in your game folder for singleplayer and LAN; a world with its own
`<world>/serverconfig/layeredslopes-server.toml` uses that file instead). The add-on never reads
the file to decide anything and never writes it.

| Situation | `enableSlantedSlopes` in the file | Slopes | Player on an older Layered Blocks |
|---|---|---|---|
| Layered Blocks only | `false` | flat | joins |
| Add-on installed, new or existing world, file `false` | stays `false` | sloped, no setup | refused with the update message |
| File `true`, with or without the add-on | stays `true` | sloped | joins |
| Add-on removed again | unchanged | whatever the file says | joins |
| You have the add-on and join a server without it | the server's | follows the server | n/a |

To keep slopes on without the add-on, set `enableSlantedSlopes = true`. Blocks and saves are the
same either way.

## For developers

The whole mod is one call in its constructor:

```java
LayeredBlockSlopes.registerActivation("layeredblockslopes");
```

See Layered Blocks' `docs/layered-block-slopes.md` for the API and the client/server behavior.
Layered Blocks' `slanted-layered-slopes-prototype/` (which registers its own
`layeredslopesslanted:slanted_layered_dirt` block) is a historical prototype, not this add-on;
nothing here uses it.

Build: `./gradlew build` downloads the pinned Layered Blocks release (`layeredslopes_version`,
`layeredslopes_sha256` and `layeredslopes_sha512` in `gradle.properties`). Pass `-PlayeredslopesLocalJar=<path>` to build
against a local Layered Blocks jar instead. GameTests: `./gradlew runGameTestServer
-PaddonGameTests`. The tests live in `src/gametest` and never ship in the jar.

CI (`.github/workflows/ci.yml`):

- `build`: unit tests for the scripts, the NeoForge floor check, the jar-contents check (one mod
  class plus `META-INF`), and the add-on's 3 GameTests (activation registered, slopes on with the
  config left `false`, a real `layered_dirt` cell collides as a slope).
- `without-addon`: Layered Blocks' own GameTests and activation unit tests without the add-on (flat).
- `join-check`: a real dedicated server and a real client joining over the network, then
  reconnecting, using Layered Blocks' `tools/client-smoke/join_check.py`. It checks the client's
  rendered geometry and collision agree with the server's collision at a sloped cell, and that the
  config file was not rewritten, for: a fresh world with the add-on and a current client (with and
  without the add-on); an existing world whose file says `false` with the add-on added (sloped);
  a Layered Blocks v0.7.0 client refused with the update message; a v0.7.0 client admitted where
  the file says `true`; uninstall (sloped, then flat after the server restarts without the add-on);
  and a client with the add-on on a server without it (flat).

## CurseForge and Nexus Mods

GitHub releases are the original; other sites only get the same jar. A workflow for each site can send a new
release there by itself. Both are off (`curseforge_publishing` and `nexus_publishing` in
`distribution.properties`) until the steps in [docs/publishing-setup.md](docs/publishing-setup.md) are done. More:
[CurseForge](docs/curseforge-publishing.md), [Nexus Mods by hand](docs/nexus-release-checklist.md),
[Nexus page text](docs/nexus-listing.md).

Layered Block Slopes is also on [Nexus Mods](https://www.nexusmods.com/minecraft/mods/1625).

## License

MIT

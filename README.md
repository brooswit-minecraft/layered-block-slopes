# Layered Block Slopes

An optional add-on for [Layered Blocks](https://github.com/brooswit-minecraft/layered-blocks)
(NeoForge 1.21.1). It turns on slopes: neighboring layered blocks share corner heights, so they
render and collide as smooth slopes instead of flat steps.

Slopes have one switch: Layered Blocks' server setting `enableSlantedSlopes` in
`config/layeredslopes-server.toml` (in the dedicated server's folder, or in your game folder for
singleplayer and LAN; a world with its own `<world>/serverconfig/layeredslopes-server.toml` uses
that file instead). The server sends that setting to every player, so what players see always
matches what the server collides against. This add-on only changes the setting's default: when
that file is first created with the add-on installed, it gets `enableSlantedSlopes = true`, so
slopes are on with no setup step. It adds no blocks, items,
config or world data. The slope geometry, collision, rendering and all blocks live in Layered
Blocks.

## Requirements

- Minecraft 1.21.1, NeoForge 21.1.250 or newer
- Layered Blocks (mod id `layeredslopes`) **0.8.0 or newer**: the first release with
  `LayeredBlockSlopes.enableSlopesByDefault`. *(Placeholder until that release is published. The
  exact minimum is set in `gradle.properties` before the first add-on release.)*

## Install

Put the jar where the server runs:

- **Dedicated server:** in the server's `mods/` folder. Players don't need it: every client,
  including clients on older Layered Blocks versions, gets the server's setting.
- **Singleplayer, or hosting LAN:** in your own `mods/` folder (your game is the server).

## What happens to existing installs

Layered Blocks never rewrites a setting that is already in the file, so the add-on only decides
the value when the file is first created ("install" below is the dedicated server's folder, or
your game folder for singleplayer and LAN):

| Situation | `enableSlantedSlopes` in the file | Slopes |
|---|---|---|
| New install, Layered Blocks only | created as `false` | flat |
| New install, Layered Blocks + this add-on | created as `true` | sloped, no setup |
| Existing install or world whose file says `true` | stays `true` | sloped, with or without the add-on |
| Existing install whose file says `false`, then you add the add-on | stays `false` | flat until you set `enableSlantedSlopes = true` |
| Install created with the add-on, then you remove the add-on | stays `true` | sloped until you set `enableSlantedSlopes = false` |
| You have the add-on and join a server without it | the server's `false` | flat |

**Adding the add-on to an existing install** (a server or game folder that already ran Layered
Blocks) needs one edit: set `enableSlantedSlopes = true` in `config/layeredslopes-server.toml`
(or in the world's `serverconfig/` override, if it has one). Layered Blocks wrote `false` there on
its first start, and it never rewrites configs.

**Turning slopes off** in an install created with the add-on: set `enableSlantedSlopes = false`.
Removing the add-on alone doesn't change it. Blocks and saves are the same either way.

## For developers

The whole mod is one call in its constructor:

```java
LayeredBlockSlopes.enableSlopesByDefault("layeredblockslopes");
```

See Layered Blocks' `docs/layered-block-slopes.md` for the API and the client/server behavior.
Layered Blocks' `slanted-layered-slopes-prototype/` (which registers its own
`layeredslopesslanted:slanted_layered_dirt` block) is a historical prototype, not this add-on;
nothing here uses it.

Build: `./gradlew build` downloads the pinned Layered Blocks release (`layeredslopes_version` and
`layeredslopes_sha512` in `gradle.properties`). Pass `-PlayeredslopesLocalJar=<path>` to build
against a local Layered Blocks jar instead. GameTests: `./gradlew runGameTestServer
-PaddonGameTests`. The tests live in `src/gametest` and never ship in the jar.

CI (`.github/workflows/ci.yml`):

- `build`: unit tests for the scripts, the NeoForge floor check, the jar-contents check (one mod
  class plus `META-INF`), and the add-on's 3 GameTests (fresh install is created with `true`, slopes
  in effect, a real `layered_dirt` cell collides as a slope).
- `without-addon`: Layered Blocks' own GameTests and default unit test without the add-on (flat).
- `join-check`: a real dedicated server and a real client joining over the network, then
  reconnecting, using Layered Blocks' `tools/client-smoke/join_check.py`. It checks the client's
  rendered geometry and collision agree with the server's collision at a sloped cell for: a fresh
  install with the add-on and a current client (with and without the add-on) or a Layered Blocks
  v0.7.0 client; an existing install whose file says `false` with the add-on added (stays flat);
  and a client with the add-on on a server without it (flat).

## License

MIT

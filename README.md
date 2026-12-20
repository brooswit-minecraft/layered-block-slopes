# Layered Block Slopes

An optional add-on for [Layered Blocks](https://github.com/brooswit-minecraft/layered-blocks)
(NeoForge 1.21.1). It turns on slopes: neighboring layered blocks share corner heights, so they
render and collide as smooth slopes instead of flat steps.

Installing the add-on is the switch. It adds no blocks, items, config or world data, and it needs
no setup. The slope geometry, collision, rendering and all blocks live in Layered Blocks. This mod
only tells Layered Blocks to switch them on.

## Requirements

- Minecraft 1.21.1, NeoForge 21.1.250 or newer
- Layered Blocks (mod id `layeredslopes`) **0.8.0 or newer**: the first release with the
  activation API. *(Placeholder until that release is published. The exact minimum is set in
  `gradle.properties` before the first add-on release.)*

## Install

Put the jar where the server runs:

- **Dedicated server:** in the server's `mods/` folder. Players don't need it. The server tells
  each client whether slopes are on, and clients follow it. Players do need a Layered Blocks
  version with the activation API, as usual.
- **Singleplayer, or hosting LAN:** in your own `mods/` folder (your game is the server).

A client that has the add-on but joins a server without it sees flat layers, matching that
server.

## Turning slopes off

Remove the add-on and restart. Layers go back to flat, with nothing to migrate: blocks and saves
are the same either way.

## Older packs: the `enableSlantedSlopes` setting

Before this add-on existed, slopes were turned on with `enableSlantedSlopes = true` in Layered
Blocks' server config (`<world>/serverconfig/layeredslopes-server.toml`). Layered Blocks still
honors that setting and never rewrites it:

| `enableSlantedSlopes` | this add-on installed | slopes |
|---|---|---|
| `false` (default) | no | off |
| `false` (default) | yes | on |
| `true` | no | on |
| `true` | yes | on |

So updating Layered Blocks alone never changes an existing world. A pack that set `true` keeps its
slopes with or without the add-on. To keep a world flat, leave the setting at `false` and don't
install the add-on. Setting it to `false` doesn't override the add-on.

## For developers

The whole mod is one call in its constructor:

```java
LayeredBlockSlopes.registerActivation("layeredblockslopes");
```

See Layered Blocks' `docs/layered-block-slopes.md` for the API and the client/server behavior.

Build: `./gradlew build` downloads the pinned Layered Blocks release (`layeredslopes_version` and
`layeredslopes_sha512` in `gradle.properties`). Pass `-PlayeredslopesLocalJar=<path>` to build
against a local Layered Blocks jar instead. GameTests: `./gradlew runGameTestServer
-PaddonGameTests`. The tests live in `src/gametest` and never ship in the jar.

## License

MIT

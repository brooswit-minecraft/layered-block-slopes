# Nexus Mods listing: Layered Block Slopes

Text for the [Nexus page, mod 1625](https://www.nexusmods.com/minecraft/mods/1625), which the account's owner
published by hand on December 23, 2026. Follow [nexus-release-checklist.md](nexus-release-checklist.md) for the
order, the terms, the AI tags and the checks. The live page may be worded differently.
New files can be sent there by a
workflow that is off, see [publishing-setup.md](publishing-setup.md). It never changes the page's text.

`scripts/test_nexus_listing.py` fails if the requirements below stop matching the mod's own metadata.

## Fields

| Field | Value |
| --- | --- |
| Game | Minecraft |
| Name | Layered Block Slopes |
| Version | 0.1.0 |
| File | `layeredblockslopes-0.1.0.jar` from the [GitHub release](https://github.com/brooswit-minecraft/layered-block-slopes/releases/tag/v0.1.0), untouched |
| File's SHA-256 | `a24f6d85f9f6e9de0c1a7fc69d195813a40bcb40074608ffc0d34dbebfee5ccc` |
| File type | Main file |
| Install on | The server, or your own game for singleplayer and LAN. Players who join don't need it |
| License | MIT |
| Source | https://github.com/brooswit-minecraft/layered-block-slopes |
| Tags | AI-Generated Content, and AI Media because this text was written with AI. Not AI Assisted |

The version, file and SHA-256 were the newest on December 23, 2026. For a later release, copy them from GitHub.

## Requirements

| Mod | Mod ID | Oldest version | Add it as |
| --- | --- | --- | --- |
| Layered Blocks | `layeredslopes` | 0.8.0 | Nexus requirement: https://www.nexusmods.com/minecraft/mods/1624 |

Layered Blocks 0.8.0 is on Nexus as mod 1624. Don't upload another mod's jar to this page.

## Summary

```text
Turns the flat steps of Layered Blocks into smooth slopes you see and walk on. No setup, works in existing worlds. Needs Layered Blocks 0.8.0 or newer.
```

## Description

Nexus formats descriptions with BBCode.

```bbcode
An add-on for [url=https://www.nexusmods.com/minecraft/mods/1624]Layered Blocks[/url]. While it's installed, neighboring layered blocks share their corner heights, so they look and collide as smooth slopes instead of flat steps. It adds no blocks, items or settings of its own.

[b]Requirements[/b]
[list]
[*]Minecraft 1.21.1 with NeoForge 21.1.250 or newer
[*][url=https://www.nexusmods.com/minecraft/mods/1624]Layered Blocks[/url] 0.8.0 or newer, on the server and on every player's game
[/list]

[b]Install[/b]
[list]
[*]Dedicated server: put the jar in the server's mods folder. Players don't need this add-on.
[*]Singleplayer or hosting on LAN: put it in your own mods folder.
[/list]

[b]Good to know[/b]
[list]
[*]Slopes turn on in new and existing worlds, with no setup.
[*]A player with a Layered Blocks older than 0.8.0 is refused with a message to update it, unless the server sets enableSlantedSlopes = true in layeredslopes-server.toml.
[*]The add-on never changes that setting. Remove the add-on and the setting is back in charge.
[/list]

[b]Source and license[/b]
MIT licensed. Source code, issues and original releases: [url=https://github.com/brooswit-minecraft/layered-block-slopes]GitHub[/url]. The file here is the same jar as on GitHub.

[b]AI use[/b]
Most of this mod's code and this page's text were written with AI coding tools, directed and tested by the author.
```

The account's owner changes the AI sentence if it isn't accurate, and checks every other claim before publishing.

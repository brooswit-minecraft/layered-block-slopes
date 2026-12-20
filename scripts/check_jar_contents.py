#!/usr/bin/env python3
"""Fail if the built add-on jar carries anything beyond the activation switch.

Layered Block Slopes must stay a tiny add-on: every block, model, texture, shape and data file
belongs to Layered Blocks. This guard allows only the one mod class and jar metadata, so a
copied implementation, a block registration with its assets, or a stray GameTest (those live in
src/gametest and are folded in only with -PaddonGameTests) cannot slip into a release.

Usage: check_jar_contents.py <path/to/layeredblockslopes-<version>.jar>
"""
import sys
import zipfile

ALLOWED_CLASSES = {
    "io/github/brooswitminecraft/layeredblockslopes/LayeredBlockSlopesMod.class",
}


class JarContentsError(ValueError):
    """The jar holds something the add-on must not ship."""


def check_names(names):
    files = [name for name in names if not name.endswith("/")]
    if "META-INF/neoforge.mods.toml" not in files:
        raise JarContentsError("missing META-INF/neoforge.mods.toml")
    missing = ALLOWED_CLASSES.difference(files)
    if missing:
        raise JarContentsError(f"missing {sorted(missing)}")
    unexpected = [name for name in files
                  if name not in ALLOWED_CLASSES and not name.startswith("META-INF/")]
    if unexpected:
        raise JarContentsError(f"unexpected entries (the add-on ships only its activation class): {unexpected}")
    return files


def main(argv):
    if len(argv) != 2:
        raise SystemExit(f"usage: {argv[0]} <jar>")
    try:
        with zipfile.ZipFile(argv[1]) as jar:
            files = check_names(jar.namelist())
    except (OSError, zipfile.BadZipFile, JarContentsError) as error:
        raise SystemExit(f"jar contents guard failed: {error}") from error
    print(f"jar contents guard passed: {len(files)} entries")


if __name__ == "__main__":
    main(sys.argv)

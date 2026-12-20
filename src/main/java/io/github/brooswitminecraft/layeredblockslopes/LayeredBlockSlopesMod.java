package io.github.brooswitminecraft.layeredblockslopes;

import net.neoforged.fml.common.Mod;

import io.github.brooswitminecraft.layeredslopes.slanted.LayeredBlockSlopes;

/**
 * Layered Block Slopes: turns on the slopes Layered Blocks already implements, for new worlds,
 * with no setup step. Slopes have one switch, Layered Blocks' synchronized SERVER config key
 * {@code enableSlantedSlopes}; this mod only makes that key default to {@code true} when Layered
 * Blocks creates a world's server config. It adds no blocks, geometry, config, network channel or
 * copied code, and never changes a value already in a world's file. Every client follows the
 * server's synced value, so clients don't need this mod.
 */
@Mod(LayeredBlockSlopesMod.MODID)
public final class LayeredBlockSlopesMod {
    public static final String MODID = "layeredblockslopes";

    public LayeredBlockSlopesMod() {
        LayeredBlockSlopes.enableSlopesByDefault(MODID);
    }
}

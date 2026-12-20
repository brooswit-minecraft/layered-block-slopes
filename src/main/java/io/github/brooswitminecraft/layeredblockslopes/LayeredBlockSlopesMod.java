package io.github.brooswitminecraft.layeredblockslopes;

import net.neoforged.fml.common.Mod;

import io.github.brooswitminecraft.layeredslopes.slanted.LayeredBlockSlopes;

/**
 * Layered Block Slopes: installing this mod is the switch that turns on the slopes Layered Blocks
 * already implements. It registers one activation with Layered Blocks' API and does nothing else
 * -- no blocks, no geometry, no config, no copied code. Remove the mod to go back to flat layers
 * (unless the world's legacy {@code enableSlantedSlopes} Layered Blocks setting is {@code true}).
 */
@Mod(LayeredBlockSlopesMod.MODID)
public final class LayeredBlockSlopesMod {
    public static final String MODID = "layeredblockslopes";

    public LayeredBlockSlopesMod() {
        LayeredBlockSlopes.registerActivation(MODID);
    }
}

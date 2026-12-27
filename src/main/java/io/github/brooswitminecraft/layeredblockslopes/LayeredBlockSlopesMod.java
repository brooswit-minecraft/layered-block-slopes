package io.github.brooswitminecraft.layeredblockslopes;

import net.neoforged.fml.common.Mod;

import io.github.brooswitminecraft.layeredslopes.slanted.LayeredBlockSlopes;

/**
 * Layered Block Slopes: turns on the slopes Layered Blocks already implements, while it is
 * installed on the server, with no setup step. It registers an activation with Layered Blocks,
 * which then treats slopes as on (its {@code enableSlantedSlopes} setting OR this activation) and
 * tells every current client. It writes no config: the saved {@code enableSlantedSlopes} value is
 * never changed, so removing this mod leaves that setting in charge again. It adds no blocks,
 * geometry, config, network channel or copied code. Clients don't need this mod; older Layered
 * Blocks clients are refused by the server only when this add-on alone turns slopes on.
 */
@Mod(LayeredBlockSlopesMod.MODID)
public final class LayeredBlockSlopesMod {
    public static final String MODID = "layeredblockslopes";

    public LayeredBlockSlopesMod() {
        LayeredBlockSlopes.registerActivation(MODID);
    }
}

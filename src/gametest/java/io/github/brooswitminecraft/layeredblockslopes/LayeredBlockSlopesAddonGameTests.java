package io.github.brooswitminecraft.layeredblockslopes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import io.github.brooswitminecraft.layeredslopes.LayeredBlock;
import io.github.brooswitminecraft.layeredslopes.LayeredSlopesMod;
import io.github.brooswitminecraft.layeredslopes.slanted.LayeredBlockSlopes;
import io.github.brooswitminecraft.layeredslopes.slanted.SlantedSlopesConfig;

/**
 * Real-server evidence that installing this add-on turns slopes on through Layered Blocks' own
 * implementation, with the legacy {@code enableSlantedSlopes} key left at its default. Lives in
 * src/gametest (folded in only with {@code -PaddonGameTests}) so the shipped jar stays one class.
 * The flat case (Layered Blocks without this add-on) is Layered Blocks' own
 * {@code LayeredBlockSlopesGameTests}, run by this repo's {@code without-addon} CI job.
 */
@GameTestHolder(LayeredBlockSlopesMod.MODID)
@PrefixGameTestTemplate(false)
public final class LayeredBlockSlopesAddonGameTests {
    private LayeredBlockSlopesAddonGameTests() {}

    @GameTest(template = "flat_platform")
    public static void addonRegisteredItsActivation(GameTestHelper helper) {
        helper.assertTrue(LayeredBlockSlopes.isActive(), "no activation registered");
        helper.assertTrue(LayeredBlockSlopes.activations().contains(LayeredBlockSlopesMod.MODID),
                "expected an activation from " + LayeredBlockSlopesMod.MODID + ", got " + LayeredBlockSlopes.activations());
        helper.succeed();
    }

    @GameTest(template = "flat_platform")
    public static void slopesAreOnWithTheLegacyKeyAtItsDefault(GameTestHelper helper) {
        helper.assertTrue(!SlantedSlopesConfig.legacyEnabled(),
                "a fresh GameTest world should have the legacy enableSlantedSlopes key at its default (false)");
        helper.assertTrue(LayeredBlockSlopes.isEnabled(),
                "with the add-on installed slopes must be on without any config step");
        helper.succeed();
    }

    /**
     * Same fixture as Layered Blocks' own GameTest: a 4-layer floor cell with full stone to its
     * east rises toward the stone when slopes are on (its east corners touch a FULL cell), so its
     * collision top is above the flat 4/16.
     */
    @GameTest(template = "flat_platform")
    public static void layeredBlockCollisionIsSlantedWithTheAddon(GameTestHelper helper) {
        BlockPos pos = new BlockPos(1, 1, 1);
        helper.setBlock(pos, LayeredSlopesMod.LAYERED_DIRT.get().defaultBlockState().setValue(LayeredBlock.LAYERS, 4));
        helper.setBlock(pos.east(), Blocks.STONE.defaultBlockState());
        helper.setBlock(pos.west(), Blocks.AIR.defaultBlockState());
        helper.setBlock(pos.north(), Blocks.AIR.defaultBlockState());
        helper.setBlock(pos.south(), Blocks.AIR.defaultBlockState());

        BlockPos absolute = helper.absolutePos(pos);
        VoxelShape collision = helper.getLevel().getBlockState(absolute).getCollisionShape(helper.getLevel(), absolute);
        double top = collision.max(Direction.Axis.Y);
        helper.assertTrue(top > 4 / 16.0 + 1.0e-6,
                "collision should rise above the flat 4/16 top toward the full neighbor, got " + top);
        helper.succeed();
    }
}

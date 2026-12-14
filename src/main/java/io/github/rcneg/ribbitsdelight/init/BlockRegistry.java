package io.github.rcneg.ribbitsdelight.init;

import io.github.rcneg.ribbitsdelight.block.SwampStewBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;

public class BlockRegistry {
   public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("ribbits_delight");
   public static final DeferredBlock<CuttingBoardBlock> RIBBITS_CUTTING_BOARD = BLOCKS.register(
      "ribbits_cutting_board", () -> new CuttingBoardBlock(Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F).sound(SoundType.WOOD))
   );
   public static final DeferredBlock<SwampStewBlock> SWAMP_STEW = BLOCKS.register(
      "swamp_stew", () -> new SwampStewBlock(Properties.ofFullCopy(Blocks.CAULDRON), ItemRegistry.BOWL_OF_SWAMP_STEW, true)
   );
}

package io.github.rcneg.ribbitsdelight.init;

import io.github.rcneg.ribbitsdelight.RibbitsDelight;
import io.github.rcneg.ribbitsdelight.block.SwampStewBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, RibbitsDelight.MODID);

    public static final RegistryObject<Block> RIBBITS_CUTTING_BOARD = BLOCKS.register("ribbits_cutting_board", () -> new CuttingBoardBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F).sound(SoundType.WOOD)));

    public static final RegistryObject<Block> SWAMP_STEW = BLOCKS.register("swamp_stew",
            () -> new SwampStewBlock(BlockBehaviour.Properties.copy(Blocks.CAULDRON), ItemRegistry.BOWL_OF_SWAMP_STEW, true)
    );
}

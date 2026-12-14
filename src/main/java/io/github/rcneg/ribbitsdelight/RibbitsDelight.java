package io.github.rcneg.ribbitsdelight;

import com.google.common.collect.ImmutableSet;
import com.yungnickyoung.minecraft.ribbits.data.RibbitProfession;
import com.yungnickyoung.minecraft.ribbits.entity.trade.ItemListing;
import com.yungnickyoung.minecraft.ribbits.entity.trade.ItemsForAmethysts;
import com.yungnickyoung.minecraft.ribbits.module.RibbitProfessionModule;
import com.yungnickyoung.minecraft.ribbits.module.RibbitTradeModule;
import io.github.rcneg.ribbitsdelight.init.*;
import io.github.rcneg.ribbitsdelight.mixin.BlockEntityTypeAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.Arrays;
import java.util.Set;

// The value here should match an entry in the META-INF/mods.toml file
@SuppressWarnings("removal")
@Mod(RibbitsDelight.MODID)
public class RibbitsDelight
{
    public static final String MODID = "ribbits_delight";

    public RibbitsDelight()
    {
        //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.COMMON_CONFIG);
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        ItemRegistry.ITEMS.register(modEventBus);
        BlockRegistry.BLOCKS.register(modEventBus);
        TabRegistry.CREATIVE_MODE_TABS.register(modEventBus);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
            applyBlockEntity(BlockRegistry.RIBBITS_CUTTING_BOARD.get(), ModBlockEntityTypes.CUTTING_BOARD.get());
            addRibbitTrade(RibbitProfessionModule.FISHERMAN,
                    new ItemsForAmethysts(
                            ItemRegistry.RIBBITS_KNIFE.get(),
                            1, 3,
                            1, 1,
                            3
                    )
            );
            addRibbitTrade(RibbitProfessionModule.MERCHANT,
                    new ItemsForAmethysts(
                            ItemRegistry.RIBBIT_PUDDING.get(),
                            1, 3,
                            1, 2,
                            8
                    )
            );
            addRibbitTrade(RibbitProfessionModule.MERCHANT,
                    new ItemsForAmethysts(
                            ItemRegistry.RIBBITS_CUTTING_BOARD.get(),
                            24, 32,
                            1, 1,
                            3
                    )
            );
        });
    }

    private void clientSetup(FMLClientSetupEvent event) {
    }

    public void applyBlockEntity(Block block, BlockEntityType blockEntityType){
        BlockEntityTypeAccessor accessor = (BlockEntityTypeAccessor) blockEntityType;
        Set<Block> originalBlocks = accessor.$getValidBlocks();
        Set<Block> newBlocks = ImmutableSet.<Block>builder().addAll(originalBlocks).add(block).build();
        accessor.lmd$setValidBlocks(newBlocks);
    }

    public static void addRibbitTrade(RibbitProfession profession, ItemListing trade) {
        RibbitTradeModule.TRADES_BY_PROFESSION.compute(
                profession,
                (key, oldTrades) -> {
                    if (oldTrades == null) {
                        return new ItemListing[]{trade};
                    }
                    ItemListing[] newTrades = Arrays.copyOf(oldTrades, oldTrades.length + 1);
                    newTrades[oldTrades.length] = trade;
                    return newTrades;
                }
        );
    }
}

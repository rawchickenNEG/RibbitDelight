package io.github.rcneg.ribbitsdelight;

import com.yungnickyoung.minecraft.ribbits.data.RibbitProfession;
import com.yungnickyoung.minecraft.ribbits.entity.trade.ItemListing;
import com.yungnickyoung.minecraft.ribbits.entity.trade.ItemsForAmethysts;
import com.yungnickyoung.minecraft.ribbits.module.RibbitProfessionModule;
import com.yungnickyoung.minecraft.ribbits.module.RibbitTradeModule;
import io.github.rcneg.ribbitsdelight.init.BlockRegistry;
import io.github.rcneg.ribbitsdelight.init.ItemRegistry;
import io.github.rcneg.ribbitsdelight.init.TabRegistry;
import java.util.Arrays;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

@Mod("ribbits_delight")
public class RibbitsDelight {
   public static final String MODID = "ribbits_delight";

   public RibbitsDelight(IEventBus modEventBus) {
      modEventBus.addListener(this::commonSetup);
      modEventBus.addListener(this::addCuttingBoardBlockEntityBlock);
      ItemRegistry.ITEMS.register(modEventBus);
      BlockRegistry.BLOCKS.register(modEventBus);
      TabRegistry.CREATIVE_MODE_TABS.register(modEventBus);
   }

   private void commonSetup(FMLCommonSetupEvent event) {
      event.enqueueWork(() -> {
         addRibbitTrade(RibbitProfessionModule.FISHERMAN, new ItemsForAmethysts(ItemRegistry.RIBBITS_KNIFE.get(), 1, 3, 1, 1, 3));
         addRibbitTrade(RibbitProfessionModule.MERCHANT, new ItemsForAmethysts(ItemRegistry.RIBBIT_PUDDING.get(), 1, 3, 1, 2, 8));
         addRibbitTrade(RibbitProfessionModule.MERCHANT, new ItemsForAmethysts(ItemRegistry.RIBBITS_CUTTING_BOARD.get(), 24, 32, 1, 1, 3));
      });
   }

   private void addCuttingBoardBlockEntityBlock(BlockEntityTypeAddBlocksEvent event) {
      event.modify(ModBlockEntityTypes.CUTTING_BOARD.get(), BlockRegistry.RIBBITS_CUTTING_BOARD.get());
   }

   public static void addRibbitTrade(RibbitProfession profession, ItemListing trade) {
      RibbitTradeModule.TRADES_BY_PROFESSION.compute(profession, (key, oldTrades) -> {
         if (oldTrades == null) {
            return new ItemListing[]{trade};
         }

         ItemListing[] newTrades = Arrays.copyOf(oldTrades, oldTrades.length + 1);
         newTrades[oldTrades.length] = trade;
         return newTrades;
      });
   }
}

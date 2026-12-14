package io.github.rcneg.ribbitsdelight.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class TabRegistry {
   public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "ribbits_delight");
   public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register(
      "ribbits_delight",
      () -> CreativeModeTab.builder()
         .title(Component.translatable("itemGroup.ribbits_delight"))
         .icon(() -> new ItemStack(ItemRegistry.RIBBIT_PUDDING.get()))
         .displayItems((parameters, output) -> {
            for (DeferredHolder<Item, ? extends Item> item : ItemRegistry.ITEMS.getEntries()) {
               output.accept(item.get());
            }
         })
         .build()
   );
}

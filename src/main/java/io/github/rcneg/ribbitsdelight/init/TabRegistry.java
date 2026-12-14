package io.github.rcneg.ribbitsdelight.init;

import io.github.rcneg.ribbitsdelight.RibbitsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class TabRegistry {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RibbitsDelight.MODID);

    public static final RegistryObject<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register(RibbitsDelight.MODID, () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.ribbits_delight"))
            .icon(() -> new ItemStack(ItemRegistry.RIBBIT_PUDDING.get()))
            .displayItems((parameters, output) -> {
                for(RegistryObject<Item> item: ItemRegistry.ITEMS.getEntries()){
                    output.accept(item.get());
                }
            }).build());
}

package io.github.rcneg.ribbitsdelight.item;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class TippedBlockItems extends BlockItem {
   public TippedBlockItems(Block block, Properties properties) {
      super(block, properties);
   }

   @Override
   @OnlyIn(Dist.CLIENT)
   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flagIn) {
      String string = "tooltip.ribbits_delight." + BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
      tooltip.add(Component.translatable(string).withStyle(ChatFormatting.BLUE));
   }
}

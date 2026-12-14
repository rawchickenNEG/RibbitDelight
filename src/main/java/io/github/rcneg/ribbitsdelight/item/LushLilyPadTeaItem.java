package io.github.rcneg.ribbitsdelight.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.DrinkableItem;

public class LushLilyPadTeaItem extends DrinkableItem {
   public LushLilyPadTeaItem(Properties properties) {
      super(properties, false, true);
   }

   public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
      if (consumer instanceof ServerPlayer player) {
         Stat<?> stat = Stats.CUSTOM.get(Stats.TIME_SINCE_REST);
         player.getStats().setValue(player, stat, 0);
      }
   }
}

package io.github.rcneg.ribbitsdelight.item;

import java.util.ArrayList;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.DrinkableItem;

public class DaisyMilkTeaItem extends DrinkableItem {
   public DaisyMilkTeaItem(Properties properties) {
      super(properties, false, true);
   }

   @Override
   public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
      for (MobEffectInstance ins : new ArrayList<>(consumer.getActiveEffects())) {
         if (ins.getEffect().value().getCategory() == MobEffectCategory.HARMFUL) {
            consumer.removeEffect(ins.getEffect());
         }
      }
   }
}

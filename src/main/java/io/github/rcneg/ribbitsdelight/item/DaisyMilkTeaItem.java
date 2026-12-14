package io.github.rcneg.ribbitsdelight.item;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.ArrayList;
import java.util.List;

public class DaisyMilkTeaItem extends DrinkableItem {
    public DaisyMilkTeaItem(Properties properties) {
        super(properties, false, true);
    }

    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        List<MobEffectInstance> list = new ArrayList<>(consumer.getActiveEffects());
        for (MobEffectInstance ins : list) {
            if(ins.getEffect().getCategory()== MobEffectCategory.HARMFUL){
                consumer.removeEffect(ins.getEffect());
            }
        }
    }
}

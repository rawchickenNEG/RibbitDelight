package io.github.rcneg.ribbitsdelight.init;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.FoodProperties.Builder;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class RDFoodValues {
   public static final FoodProperties BOWL_OF_SWAMP_STEW = new Builder()
      .nutrition(14)
      .saturationModifier(0.85F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000), 1.0F)
      .build();
   public static final FoodProperties TOADSTOOL_CARROT_PASTA = new Builder()
      .nutrition(14)
      .saturationModifier(0.85F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000), 1.0F)
      .build();
   public static final FoodProperties LUSH_LILY_PAD_STEAMED_SALMON = new Builder()
      .nutrition(14)
      .saturationModifier(0.85F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000), 1.0F)
      .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 3600), 1.0F)
      .build();
   public static final FoodProperties TOADSTOOL_CREAM_SOUP = new Builder()
      .nutrition(12)
      .saturationModifier(0.65F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600), 1.0F)
      .build();
   public static final FoodProperties TOADSTOOL_STEW = new Builder()
      .nutrition(10)
      .saturationModifier(0.65F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600), 1.0F)
      .build();
   public static final FoodProperties TOADSTOOL_RISOTTO = new Builder()
      .nutrition(12)
      .saturationModifier(0.85F)
      .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600), 1.0F)
      .build();
   public static final FoodProperties TOADSTOOL_DUMPLINGS = new Builder().nutrition(12).saturationModifier(0.85F).build();
   public static final FoodProperties CHOCOBOY = new Builder().nutrition(5).saturationModifier(0.65F).build();
   public static final FoodProperties DAISY_COOKIE = new Builder().nutrition(2).saturationModifier(0.5F).build();
   public static final FoodProperties DAISY_HONEY_ROLL = new Builder().nutrition(6).saturationModifier(0.5F).build();
   public static final FoodProperties DAISY_JELLY = new Builder().nutrition(8).saturationModifier(0.5F).build();
   public static final FoodProperties DAISY_PETALS_SALAD = new Builder().nutrition(8).saturationModifier(0.65F).build();
   public static final FoodProperties LUSH_LILY_PAD_RICE_ROLL = new Builder().nutrition(8).saturationModifier(0.85F).build();
   public static final FoodProperties RIBBIT_PUDDING = new Builder()
      .nutrition(10)
      .saturationModifier(0.85F)
      .effect(() -> new MobEffectInstance(MobEffects.LUCK, 3600, 2), 1.0F)
      .build();
   public static final FoodProperties POPSPORES = new Builder().nutrition(6).saturationModifier(0.85F).build();
   public static final FoodProperties TOADSTOOL_ON_A_STICK = new Builder().nutrition(6).saturationModifier(0.5F).build();
   public static final FoodProperties UMBRELLA_LEAVES_CHEESE_RICE_CAKE = new Builder().nutrition(7).saturationModifier(0.65F).build();
   public static final FoodProperties UMBRELLA_LEAVES_HONEY_GLAZED_LAMB_RIBS = new Builder().nutrition(10).saturationModifier(0.85F).build();
   public static final FoodProperties UMBRELLA_LEAVES_ORCHID_SALAD = new Builder().nutrition(6).saturationModifier(0.65F).build();
}

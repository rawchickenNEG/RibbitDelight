package io.github.rcneg.ribbitsdelight.init;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class RDFoodValues {
    public static final FoodProperties BOWL_OF_SWAMP_STEW = (new FoodProperties.Builder()).nutrition(14).saturationMod(0.85F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 6000), 1F).build();
    public static final FoodProperties TOADSTOOL_CARROT_PASTA = (new FoodProperties.Builder()).nutrition(14).saturationMod(0.85F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 6000), 1F).build();
    public static final FoodProperties LUSH_LILY_PAD_STEAMED_SALMON = (new FoodProperties.Builder()).nutrition(14).saturationMod(0.85F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 6000), 1F)
            .effect(new MobEffectInstance(MobEffects.WATER_BREATHING, 3600), 1F).build();
    public static final FoodProperties TOADSTOOL_CREAM_SOUP = (new FoodProperties.Builder()).nutrition(12).saturationMod(0.65F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 3600), 1F).build();
    public static final FoodProperties TOADSTOOL_STEW = (new FoodProperties.Builder()).nutrition(10).saturationMod(0.65F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 3600), 1F).build();
    public static final FoodProperties TOADSTOOL_RISOTTO = (new FoodProperties.Builder()).nutrition(12).saturationMod(0.85F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 3600), 1F).build();
    public static final FoodProperties TOADSTOOL_DUMPLINGS = (new FoodProperties.Builder()).nutrition(12).saturationMod(0.85F).build();
    public static final FoodProperties CHOCOBOY = (new FoodProperties.Builder()).nutrition(5).saturationMod(0.65F).build();
    public static final FoodProperties DAISY_COOKIE = (new FoodProperties.Builder()).nutrition(2).saturationMod(0.5F).build();
    public static final FoodProperties DAISY_HONEY_ROLL = (new FoodProperties.Builder()).nutrition(6).saturationMod(0.5F).build();
    public static final FoodProperties DAISY_JELLY = (new FoodProperties.Builder()).nutrition(8).saturationMod(0.5F).build();
    public static final FoodProperties DAISY_PETALS_SALAD = (new FoodProperties.Builder()).nutrition(8).saturationMod(0.65F).build();
    public static final FoodProperties LUSH_LILY_PAD_RICE_ROLL = (new FoodProperties.Builder()).nutrition(8).saturationMod(0.85F).build();
    public static final FoodProperties RIBBIT_PUDDING = (new FoodProperties.Builder()).nutrition(10).saturationMod(0.85F)
            .effect(new MobEffectInstance(MobEffects.LUCK, 3600, 2), 1F).build();
    public static final FoodProperties POPSPORES = (new FoodProperties.Builder()).nutrition(6).saturationMod(0.85F).build();
    public static final FoodProperties TOADSTOOL_ON_A_STICK = (new FoodProperties.Builder()).nutrition(6).saturationMod(0.5F).build();
    public static final FoodProperties UMBRELLA_LEAVES_CHEESE_RICE_CAKE = (new FoodProperties.Builder()).nutrition(7).saturationMod(0.65F).build();
    public static final FoodProperties UMBRELLA_LEAVES_HONEY_GLAZED_LAMB_RIBS = (new FoodProperties.Builder()).nutrition(10).saturationMod(0.85F).build();
    public static final FoodProperties UMBRELLA_LEAVES_ORCHID_SALAD = (new FoodProperties.Builder()).nutrition(6).saturationMod(0.65F).build();


}

package io.github.rcneg.ribbitsdelight.init;

import io.github.rcneg.ribbitsdelight.item.DaisyMilkTeaItem;
import io.github.rcneg.ribbitsdelight.item.LushLilyPadTeaItem;
import io.github.rcneg.ribbitsdelight.item.TippedBlockItems;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;

public class ItemRegistry {
   public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("ribbits_delight");
   public static final DeferredItem<Item> RIBBITS_KNIFE = ITEMS.register(
      "ribbits_knife", () -> new KnifeItem(Tiers.IRON, defaultBuilder().attributes(KnifeItem.createAttributes(Tiers.IRON, -0.5F, -2.0F)))
   );
   public static final DeferredItem<Item> RIBBITS_CUTTING_BOARD = ITEMS.register(
      "ribbits_cutting_board", () -> new TippedBlockItems(BlockRegistry.RIBBITS_CUTTING_BOARD.get(), defaultBuilder())
   );
   public static final DeferredItem<Item> CHOPPED_LEAVES = ITEMS.register("chopped_leaves", () -> new Item(defaultBuilder()));
   public static final DeferredItem<Item> DAISY_PETALS = ITEMS.register("daisy_petals", () -> new Item(defaultBuilder()));
   public static final DeferredItem<Item> TOADSTOOL_SPORES = ITEMS.register("toadstool_spores", () -> new Item(defaultBuilder()));
   public static final DeferredItem<Item> SWAMP_STEW = ITEMS.register(
      "swamp_stew", () -> new PlaceableItem(BlockRegistry.SWAMP_STEW.get(), defaultBuilder().stacksTo(1))
   );
   public static final DeferredItem<Item> BOWL_OF_SWAMP_STEW = ITEMS.register(
      "bowl_of_swamp_stew", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.BOWL_OF_SWAMP_STEW), true)
   );
   public static final DeferredItem<Item> CHOCOBOY = ITEMS.register("chocoboy", () -> new ConsumableItem(foodBuilder(RDFoodValues.CHOCOBOY), true));
   public static final DeferredItem<Item> DAISY_COOKIE = ITEMS.register(
      "daisy_cookie", () -> new ConsumableItem(foodBuilder(RDFoodValues.DAISY_COOKIE), true)
   );
   public static final DeferredItem<Item> DAISY_HONEY_ROLL = ITEMS.register(
      "daisy_honey_roll", () -> new ConsumableItem(foodBuilder(RDFoodValues.DAISY_HONEY_ROLL), true)
   );
   public static final DeferredItem<Item> DAISY_JELLY = ITEMS.register("daisy_jelly", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.DAISY_JELLY), true));
   public static final DeferredItem<Item> DAISY_MILK_TEA = ITEMS.register(
      "daisy_milk_tea", () -> new DaisyMilkTeaItem(new Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16))
   );
   public static final DeferredItem<Item> DAISY_PETALS_SALAD = ITEMS.register(
      "daisy_petals_salad", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.DAISY_PETALS_SALAD), true)
   );
   public static final DeferredItem<Item> LUSH_LILY_PAD_RICE_ROLL = ITEMS.register(
      "lush_lily_pad_rice_roll", () -> new ConsumableItem(foodBuilder(RDFoodValues.LUSH_LILY_PAD_RICE_ROLL), true)
   );
   public static final DeferredItem<Item> LUSH_LILY_PAD_STEAMED_SALMON = ITEMS.register(
      "lush_lily_pad_steamed_salmon", () -> new ConsumableItem(foodBuilder(RDFoodValues.LUSH_LILY_PAD_STEAMED_SALMON), true)
   );
   public static final DeferredItem<Item> LUSH_LILY_PAD_TEA = ITEMS.register(
      "lush_lily_pad_tea", () -> new LushLilyPadTeaItem(new Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16))
   );
   public static final DeferredItem<Item> POPSPORES = ITEMS.register("popspores", () -> new ConsumableItem(foodBuilder(RDFoodValues.POPSPORES), true));
   public static final DeferredItem<Item> RIBBIT_PUDDING = ITEMS.register(
      "ribbit_pudding", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.RIBBIT_PUDDING), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_CARROT_PASTA = ITEMS.register(
      "toadstool_carrot_pasta", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.TOADSTOOL_CARROT_PASTA), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_CREAM_SOUP = ITEMS.register(
      "toadstool_cream_soup", () -> new ConsumableItem(foodBuilder(RDFoodValues.TOADSTOOL_CREAM_SOUP), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_ON_A_STICK = ITEMS.register(
      "toadstool_on_a_stick", () -> new ConsumableItem(foodBuilder(RDFoodValues.TOADSTOOL_ON_A_STICK), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_DUMPLINGS = ITEMS.register(
      "toadstool_dumplings", () -> new ConsumableItem(foodBuilder(RDFoodValues.TOADSTOOL_DUMPLINGS), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_RISOTTO = ITEMS.register(
      "toadstool_risotto", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.TOADSTOOL_RISOTTO), true)
   );
   public static final DeferredItem<Item> TOADSTOOL_STEW = ITEMS.register(
      "toadstool_stew", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.TOADSTOOL_STEW), true)
   );
   public static final DeferredItem<Item> UMBRELLA_LEAVES_CHEESE_RICE_CAKE = ITEMS.register(
      "umbrella_leaves_cheese_rice_cake", () -> new ConsumableItem(foodBuilder(RDFoodValues.UMBRELLA_LEAVES_CHEESE_RICE_CAKE), true)
   );
   public static final DeferredItem<Item> UMBRELLA_LEAVES_HONEY_GLAZED_LAMB_RIBS = ITEMS.register(
      "umbrella_leaves_honey_glazed_lamb_ribs", () -> new ConsumableItem(foodBuilder(RDFoodValues.UMBRELLA_LEAVES_HONEY_GLAZED_LAMB_RIBS), true)
   );
   public static final DeferredItem<Item> UMBRELLA_LEAVES_ORCHID_SALAD = ITEMS.register(
      "umbrella_leaves_orchid_salad", () -> new ConsumableItem(bowlFoodBuilder(RDFoodValues.UMBRELLA_LEAVES_ORCHID_SALAD), true)
   );

   private static Properties defaultBuilder() {
      return new Properties();
   }

   public static Properties foodBuilder(FoodProperties food) {
      return defaultBuilder().food(food);
   }

   private static Properties bowlFoodBuilder(FoodProperties food) {
      return defaultBuilder().craftRemainder(Items.BOWL).stacksTo(16).food(food);
   }

   private static Properties drinkBuilder(FoodProperties food) {
      return defaultBuilder().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16).food(food);
   }

   private static Properties bucketFoodBuilder(FoodProperties food) {
      return defaultBuilder().craftRemainder(Items.BUCKET).stacksTo(1).food(food);
   }

   private static Properties customContainerFoodBuilder(FoodProperties food, Item item) {
      return defaultBuilder().craftRemainder(item).stacksTo(16).food(food);
   }
}

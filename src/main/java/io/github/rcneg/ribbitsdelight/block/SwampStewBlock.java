package io.github.rcneg.ribbitsdelight.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.registry.ModSounds;
import vectorwing.farmersdelight.common.utility.TextUtils;

public class SwampStewBlock extends FeastBlock {
   private static final VoxelShape INSIDE = box(2.0, 4.0, 2.0, 14.0, 16.0, 14.0);
   protected static final VoxelShape SHAPE = Shapes.join(
      Shapes.block(),
      Shapes.or(
         box(0.0, 0.0, 4.0, 16.0, 3.0, 12.0),
         box(4.0, 0.0, 0.0, 12.0, 3.0, 16.0),
         box(2.0, 0.0, 2.0, 14.0, 3.0, 14.0),
         INSIDE
      ),
      BooleanOp.ONLY_FIRST
   );

   public SwampStewBlock(Properties properties, Supplier<Item> servingItem, boolean hasLeftovers) {
      super(properties, servingItem, hasLeftovers, true);
   }

   @Override
   public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPE;
   }

   @Override
   protected ItemInteractionResult takeServing(LevelAccessor level, BlockPos pos, BlockState state, Player player, InteractionHand hand) {
      int servings = state.getValue(this.getServingsProperty());
      ItemStack serving = this.getServingItem(state);
      ItemStack heldStack = player.getItemInHand(hand);
      if (servings > 0) {
         if (!serving.hasCraftingRemainingItem() || ItemStack.isSameItem(heldStack, serving.getCraftingRemainingItem())) {
            level.setBlock(pos, state.setValue(this.getServingsProperty(), servings - 1), 3);
            player.awardStat(Stats.ITEM_USED.get(heldStack.getItem()));
            if (!player.getAbilities().instabuild && serving.hasCraftingRemainingItem()) {
               heldStack.shrink(1);
            }

            if (!player.getInventory().add(serving)) {
               player.drop(serving, false);
            }

            if (level.getBlockState(pos).getValue(this.getServingsProperty()) == 0) {
               level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
            }

            level.playSound(null, pos, ModSounds.BLOCK_FOOD_TAKE_PORTION.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            if (this.hasServingParticles && level instanceof ServerLevel serverLevel) {
               serverLevel.sendParticles(
                  new BlockParticleOption(ParticleTypes.BLOCK, state),
                  pos.getX() + 0.5,
                  pos.getY() + 0.5,
                  pos.getZ() + 0.5,
                  3,
                  0.1,
                  0.1,
                  0.1,
                  0.001
               );
            }

            return ItemInteractionResult.SUCCESS;
         }

         player.displayClientMessage(TextUtils.block("feast.use_container", serving.getCraftingRemainingItem().getHoverName()), true);
      }

      return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
   }
}

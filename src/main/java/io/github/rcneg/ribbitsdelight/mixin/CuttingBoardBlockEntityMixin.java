package io.github.rcneg.ribbitsdelight.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import io.github.rcneg.ribbitsdelight.init.BlockRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;

@Mixin(CuttingBoardBlockEntity.class)
public class CuttingBoardBlockEntityMixin {
    @ModifyExpressionValue(
            method = "lambda$processStoredItemUsingTool$2",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getTagEnchantmentLevel(Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I",
                    remap = true
            ),
            remap = false
    )
    private int lmd$addCuttingBoardFortuneLevelNew(int originalLevel) {
        CuttingBoardBlockEntity blockEntity = (CuttingBoardBlockEntity) (Object) this;
        boolean flag = blockEntity.getBlockState().is(BlockRegistry.RIBBITS_CUTTING_BOARD.get());
        return flag ? originalLevel + 3 : originalLevel;
    }
}


package com.example.riptidecontrol.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {

    @Inject(
        method = "useRiptide",
        at = @At("HEAD"),
        cancellable = true
    )
    private void riptideControl$blockRiptide(
        int riptideTicks,
        float riptideAttackDamage,
        ItemStack stack,
        CallbackInfo ci
    ) {
        ci.cancel();
    }
}

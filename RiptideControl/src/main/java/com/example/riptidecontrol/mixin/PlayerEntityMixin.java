package com.example.riptidecontrol.mixin;

import com.example.riptidecontrol.RiptideControl;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Inject(method = "useRiptide", at = @At("HEAD"), cancellable = true)
    private void riptideControl$blockRiptide(int riptideTicks, float riptideAttackDamage, ItemStack stack, CallbackInfo ci) {
        if (!RiptideControl.isRiptideEnabled()) {
            PlayerEntity player = (PlayerEntity) (Object) this;
            if (!player.getWorld().isClient) {
                player.sendMessage(Text.literal("Riptide is disabled on this server."), true);
            }
            ci.cancel();
        }
    }
}

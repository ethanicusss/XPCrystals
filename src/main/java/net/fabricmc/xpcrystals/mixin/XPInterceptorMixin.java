package net.fabricmc.xpcrystals.mixin;

import net.fabricmc.xpcrystals.XPCrystals;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(PlayerEntity.class)
public abstract class XPInterceptorMixin {


    @ModifyVariable(method = "addExperience", at = @At("HEAD"), ordinal = 0)
    private int injected(int x) {
        if ( ((PlayerEntity)(Object)this).hasStatusEffect(XPCrystals.XP_BOOST) ) {
            return (int)(x * XPCrystals.XP_BOOST.getAmount() + (((PlayerEntity)(Object)this).getStatusEffect(XPCrystals.XP_BOOST).getAmplifier() + 1)/2);
        }
        else{
            return x;
        }
    }
}

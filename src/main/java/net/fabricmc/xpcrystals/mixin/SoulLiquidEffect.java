package net.fabricmc.xpcrystals.mixin;

import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import net.fabricmc.xpcrystals.registry.ModFluids;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.fluid.Fluid;
import net.minecraft.tag.TagKey;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(Entity.class)
public class SoulLiquidEffect {

    @Inject(method = "baseTick", at = @At("HEAD"))
    public void baseTick(CallbackInfo ci) {
        boolean firstUpdate = ((EntityAccessor) (Entity) (Object) this).getFirstUpdate();
        Object2DoubleMap<TagKey<Fluid>> fluidHeight = ((EntityAccessor) (Entity) (Object) this).getFluidHeight();
        World world = ((Entity)(Object)this).getWorld();
        if (!firstUpdate && world.getBlockState(((Entity)(Object)this).getBlockPos()).isOf(ModFluids.SOUL)){
            if (((Entity)(Object)this) instanceof LivingEntity le) {
                le.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 80, 1, false, false));
            }
        }
    }
}

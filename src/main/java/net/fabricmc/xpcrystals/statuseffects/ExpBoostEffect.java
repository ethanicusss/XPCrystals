package net.fabricmc.xpcrystals.statuseffects;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;

public class ExpBoostEffect extends StatusEffect {

    private float amount = 1.5f;

    public ExpBoostEffect(int color) {
        super(StatusEffectCategory.BENEFICIAL, color);
    }

    public float getAmount(){
        return amount;
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier){
        return true;
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier){
    }
}

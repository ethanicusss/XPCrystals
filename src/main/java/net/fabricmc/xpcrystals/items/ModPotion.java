package net.fabricmc.xpcrystals.items;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class ModPotion extends Item {
    private static final int MAX_USE_TIME = 40;

    private StatusEffect potionEffect;
    private StatusEffectInstance potionEffectInstance;
    private MutableText tooltipText;

    public ModPotion(StatusEffect effect, Integer time, Integer amp, MutableText descrip, Item.Settings settings){
        super(settings);
        potionEffect = effect;
        potionEffectInstance = new StatusEffectInstance(potionEffect, time, amp, false, true);
        tooltipText = descrip;
    }

    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user){
        ItemStack itemStack = super.finishUsing(stack, world, user);
        if (!world.isClient) {
            PlayerEntity player = (PlayerEntity)user;
            player.addStatusEffect(potionEffectInstance);
            player.playSound(SoundEvents.ENTITY_PLAYER_LEVELUP, SoundCategory.AMBIENT, 0.95f, 0.9f);
            return user instanceof PlayerEntity && ((PlayerEntity) user).getAbilities().creativeMode ? itemStack : new ItemStack(Items.GLASS_BOTTLE);
        }

        return itemStack;
    }
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(tooltipText);
    }

    public int getMaxUseTime(ItemStack stack) {
        return 40;
    }

    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }

    public SoundEvent getDrinkSound() {
        return SoundEvents.ENTITY_GENERIC_DRINK;
    }

    public SoundEvent getEatSound() {
        return SoundEvents.ENTITY_GENERIC_DRINK;
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        return ItemUsage.consumeHeldItem(world, user, hand);
    }
}

package net.fabricmc.xpcrystals.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class XPFood extends Item{
    private final int xp;
    private final boolean bowl;
    public XPFood(int xpAmount, boolean giveBowl, Item.Settings settings) {
        super(settings);
        xp = xpAmount;
        bowl = giveBowl;
    }

    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack itemStack = super.finishUsing(stack, world, user);
        if (!world.isClient) {
            PlayerEntity player = (PlayerEntity)user;
            player.addExperience(xp);
            player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.AMBIENT, 0.8f, 0.75f + world.random.nextFloat()/2);
            if (bowl) {
                if (user instanceof PlayerEntity && !((PlayerEntity) user).getAbilities().creativeMode){
                    ((PlayerEntity) user).giveItemStack(Items.BOWL.getDefaultStack());
                }
            }
        }

        return itemStack;
    }
}

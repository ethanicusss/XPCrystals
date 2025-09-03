package net.fabricmc.xpcrystals.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.xpcrystals.XPCrystals;
import net.fabricmc.xpcrystals.items.ModPotion;
import net.fabricmc.xpcrystals.items.XPFood;
import net.fabricmc.xpcrystals.statuseffects.ExpBoostEffect;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.registry.Registry;

public class ModItems {
    public static final Item XP_CRYSTAL = new XPFood(2, false, new FabricItemSettings().group(ItemGroup.FOOD).food(new FoodComponent.Builder().snack().hunger(0).saturationModifier(0.0f).alwaysEdible().build()));
    public static final Item SOUL_COMPOUND = new Item(new FabricItemSettings().group(ItemGroup.MISC));
    public static final Item CRYSTAL_BROTH = new XPFood(40, true, new FabricItemSettings().group(ItemGroup.FOOD).food(new FoodComponent.Builder().hunger(6).saturationModifier(0.5f).alwaysEdible().build()).maxCount(16));
    public static final Item STICKY_CRYSTAL_PUDDING = new XPFood(80, false, new FabricItemSettings().group(ItemGroup.FOOD).food(new FoodComponent.Builder().hunger(7).saturationModifier(0.8f).alwaysEdible().build()).maxCount(64));
    public static final Item XP_BOOST_POTION = new ModPotion(XPCrystals.XP_BOOST, 3600, 0, new TranslatableText("Multiplies XP gain by 1.5 (3:00)").formatted(Formatting.BLUE), new FabricItemSettings().group(ItemGroup.BREWING).maxCount(1).rarity(Rarity.UNCOMMON));
    public static void registerItems() {
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_crystal"), XP_CRYSTAL);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "soul_compound"), SOUL_COMPOUND);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "crystal_broth"), CRYSTAL_BROTH);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "sticky_crystal_pudding"), STICKY_CRYSTAL_PUDDING);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_boost_potion"), XP_BOOST_POTION);
    }
}

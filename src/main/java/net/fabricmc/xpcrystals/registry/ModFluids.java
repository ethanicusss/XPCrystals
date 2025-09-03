package net.fabricmc.xpcrystals.registry;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.xpcrystals.XPCrystals;
import net.fabricmc.xpcrystals.fluids.SoulFluid;
import net.minecraft.block.Block;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.Material;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.item.BucketItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class ModFluids {
    public static FlowableFluid STILL_SOUL;
    public static FlowableFluid FLOWING_SOUL;
    public static Item SOUL_BUCKET;
    public static Block SOUL;

    public static void registerFluids() {
        STILL_SOUL = Registry.register(Registry.FLUID, new Identifier(XPCrystals.MOD_ID, "soul"), new SoulFluid.Still());
        FLOWING_SOUL = Registry.register(Registry.FLUID, new Identifier(XPCrystals.MOD_ID, "flowing_soul"), new SoulFluid.Flowing());
        SOUL_BUCKET = Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "soul_bucket"),
                new BucketItem(STILL_SOUL, new Item.Settings().recipeRemainder(Items.BUCKET).maxCount(1).group(ItemGroup.MISC)));
        SOUL = Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "soul"), new FluidBlock(STILL_SOUL, FabricBlockSettings.of(Material.WATER).noCollision().ticksRandomly().strength(1.0F).luminance((state) -> 7).dropsNothing()));
    }
}

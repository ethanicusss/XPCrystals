package net.fabricmc.xpcrystals;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.xpcrystals.fluids.ModFluid;
import net.fabricmc.xpcrystals.fluids.SoulFluid;
import net.fabricmc.xpcrystals.registry.ModBlocks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.xpcrystals.registry.ModFluids;
import net.fabricmc.xpcrystals.registry.ModItems;
import net.fabricmc.xpcrystals.statuseffects.ExpBoostEffect;
import net.minecraft.block.Block;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.Material;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.item.BucketItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class XPCrystals implements ModInitializer {
	public static final String MOD_ID = "xpcrystals";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	public static final ExpBoostEffect XP_BOOST = new ExpBoostEffect(0x77FF88);

	@Override
	public void onInitialize() {
		Registry.register(Registry.STATUS_EFFECT, new Identifier(MOD_ID, "xp_boost"), XP_BOOST);

		ModFluids.registerFluids();
		ModBlocks.registerBlocks();
		ModItems.registerItems();
		LOGGER.info("XPCrystals is active!");
	}
}

package net.fabricmc.xpcrystals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.xpcrystals.registry.ModBlocks;
import net.fabricmc.xpcrystals.registry.ModFluids;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public class XPCrystalsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModBlocks.registerBlockRenderLayerMap();

        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.STILL_SOUL, ModFluids.FLOWING_SOUL, new SimpleFluidRenderHandler(
                new Identifier("xpcrystals:block/soul"),
                new Identifier("xpcrystals:block/soul"),
                0xFFFFFF//0x55EEEE
        ));

        BlockRenderLayerMap.INSTANCE.putFluids(RenderLayer.getTranslucent(), ModFluids.STILL_SOUL, ModFluids.FLOWING_SOUL);
    }
}

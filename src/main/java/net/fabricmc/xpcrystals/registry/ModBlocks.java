package net.fabricmc.xpcrystals.registry;

import com.mojang.datafixers.types.Type;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.mixin.object.builder.AbstractBlockSettingsAccessor;
import net.fabricmc.xpcrystals.XPCrystals;
import net.fabricmc.xpcrystals.blocks.BuddingXPCrystal;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.xpcrystals.blocks.XPCrystalCluster;
import net.fabricmc.xpcrystals.blocks.XPSyphon;
import net.fabricmc.xpcrystals.blocks.XPSyphonEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.BlockView;

import java.util.function.ToIntFunction;

public class ModBlocks {
    private static ToIntFunction<BlockState> createLightLevelFromLitBlockState(int litLevel) {
        return (state) -> {
            return (Boolean)state.get(Properties.LIT) ? litLevel : 0;
        };
    }
    private static boolean never(BlockState blockState, BlockView blockView, BlockPos blockPos, EntityType<?> entityType) {return false;}

    private static boolean never(BlockState blockState, BlockView blockView, BlockPos blockPos) {return false;}

    public static final Block BUDDING_XP_CRYSTAL = new BuddingXPCrystal(AbstractBlock.Settings.of(Material.AMETHYST).ticksRandomly().strength(5.0F).sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool());
    public static final BlockItem BUDDING_XP_CRYSTAL_ITEM = new BlockItem(BUDDING_XP_CRYSTAL, new FabricItemSettings().group(ItemGroup.DECORATIONS));
    public static final Block XP_CRYSTAL_BLOCK = new Block(Block.Settings.of(Material.AMETHYST).sounds(BlockSoundGroup.AMETHYST_BLOCK).strength(2.0F));
    public static final BlockItem XP_CRYSTAL_BLOCK_ITEM = new BlockItem(XP_CRYSTAL_BLOCK, new FabricItemSettings().group(ItemGroup.DECORATIONS));
    public static final Block XP_SYPHON = new XPSyphon(AbstractBlock.Settings.of(Material.AMETHYST).strength(7.0F).sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool());
    public static final BlockItem XP_SYPHON_ITEM = new BlockItem(XP_SYPHON, new FabricItemSettings().group(ItemGroup.DECORATIONS));
    public static final BlockEntityType<XPSyphonEntity> XP_SYPHON_BLOCKENTITY =
            Registry.register(Registry.BLOCK_ENTITY_TYPE, new Identifier(XPCrystals.MOD_ID, "xp_syphon"), FabricBlockEntityTypeBuilder.create(XPSyphonEntity::new, XP_SYPHON).build());

    public static final Block XP_CRYSTAL_CLUSTER = new XPCrystalCluster(7, 3, FabricBlockSettings.of(Material.AMETHYST).nonOpaque().ticksRandomly().sounds(BlockSoundGroup.AMETHYST_CLUSTER).strength(1.5f).luminance((state) -> {
        return 6;
    }));
    public static final Block XP_CRYSTAL_MED = new XPCrystalCluster(5, 3, FabricBlockSettings.of(Material.AMETHYST).nonOpaque().ticksRandomly().sounds(BlockSoundGroup.AMETHYST_CLUSTER).strength(1.0F).luminance((state) -> {
        return 4;
    }));
    public static final Block XP_CRYSTAL_SMALL = new XPCrystalCluster(3, 4, FabricBlockSettings.of(Material.AMETHYST).nonOpaque().ticksRandomly().sounds(BlockSoundGroup.AMETHYST_CLUSTER).strength(0.8F).luminance((state) -> {
        return 2;
    }));
    public static final BlockItem XP_CRYSTAL_CLUSTER_ITEM = new BlockItem(XP_CRYSTAL_CLUSTER, new FabricItemSettings().group(ItemGroup.DECORATIONS));
    public static final BlockItem XP_CRYSTAL_MED_ITEM = new BlockItem(XP_CRYSTAL_MED, new FabricItemSettings().group(ItemGroup.DECORATIONS));
    public static final BlockItem XP_CRYSTAL_SMALL_ITEM = new BlockItem(XP_CRYSTAL_SMALL, new FabricItemSettings().group(ItemGroup.DECORATIONS));

    public static void registerBlocks(){
        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "budding_xp_crystal"), BUDDING_XP_CRYSTAL);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "budding_xp_crystal"), BUDDING_XP_CRYSTAL_ITEM);

        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "xp_crystal_block"), XP_CRYSTAL_BLOCK);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_crystal_block"), XP_CRYSTAL_BLOCK_ITEM);

        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "xp_syphon"), XP_SYPHON);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_syphon"), XP_SYPHON_ITEM);

        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "xp_crystal_cluster"), XP_CRYSTAL_CLUSTER);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_crystal_cluster"), XP_CRYSTAL_CLUSTER_ITEM);

        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "xp_crystal_med"), XP_CRYSTAL_MED);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_crystal_med"), XP_CRYSTAL_MED_ITEM);

        Registry.register(Registry.BLOCK, new Identifier(XPCrystals.MOD_ID, "xp_crystal_small"), XP_CRYSTAL_SMALL);
        Registry.register(Registry.ITEM, new Identifier(XPCrystals.MOD_ID, "xp_crystal_small"), XP_CRYSTAL_SMALL_ITEM);
    }
    public static void registerBlockRenderLayerMap(){
        BlockRenderLayerMap.INSTANCE.putBlock(XP_CRYSTAL_CLUSTER, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(XP_CRYSTAL_MED, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(XP_CRYSTAL_SMALL, RenderLayer.getCutout());
    }
}

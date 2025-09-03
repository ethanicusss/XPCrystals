package net.fabricmc.xpcrystals.blocks;

import net.fabricmc.xpcrystals.registry.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.fluid.WaterFluid;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.lwjgl.system.CallbackI;

import java.util.Random;

public class BuddingXPCrystal extends AmethystBlock{

    public BuddingXPCrystal(AbstractBlock.Settings settings) {
        super(settings);
    }

    public void neighborUpdate(BlockState state, World world, BlockPos pos, Block block, BlockPos fromPos, boolean notify) {
        if (world.isClient) {
            return;
        }
        eatResource(pos, world);
    }

    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int time = 5;

        if (random.nextInt(time) == 0) {
            Direction direction;
            int i = Math.round(random.nextFloat());
            if (i == 0) {
                direction = Direction.UP;
            } else {
                direction = Direction.DOWN;
            }
            BlockPos blockPos = pos.offset(direction);
            BlockState blockState = world.getBlockState(blockPos);
            Block block = null;
            if (canGrowIn(blockState)) {
                block = ModBlocks.XP_CRYSTAL_SMALL;
            } else if (blockState.isOf(ModBlocks.XP_CRYSTAL_SMALL) && blockState.get(XPCrystalCluster.FACING) == direction) {
                block = ModBlocks.XP_CRYSTAL_MED;
            } else if (blockState.isOf(ModBlocks.XP_CRYSTAL_MED) && blockState.get(XPCrystalCluster.FACING) == direction) {
                block = ModBlocks.XP_CRYSTAL_CLUSTER;
            }

            if (block != null) {
                BlockState blockState2 = (BlockState) ((BlockState) block.getDefaultState().with(XPCrystalCluster.FACING, direction)).with(XPCrystalCluster.WATERLOGGED, blockState.getFluidState().getFluid() == Fluids.WATER);
                world.setBlockState(blockPos, blockState2);
            }
        }
        eatResource(pos, world);
    }

    private static void eatResource(BlockPos pos, World world){
        int soul = 0;

        Random random = new Random();

        Direction dir = Direction.NORTH;
        switch (Math.round(random.nextFloat()*3)){
            case 0 -> dir = Direction.NORTH;
            case 1 -> dir = Direction.SOUTH;
            case 2 -> dir = Direction.EAST;
            case 3 -> dir = Direction.WEST;
        }
        BlockPos bp = pos.offset(dir);
        BlockState bs = world.getBlockState(bp);
        String bn = bs.getBlock().toString();
        switch (bn) {
            case "Block{minecraft:soul_sand}" -> {
                soul = 1;
            }
            case "Block{xpcrystals:soul}" -> {
                if (bs.getFluidState().isStill()) {
                    soul = 6;
                }
            }
        }
        if (soul > 0) {
            world.setBlockState(bp, Blocks.AIR.getDefaultState());

            Direction direction;
            for (int _i = 0; _i < soul; _i++) {
                int i = Math.round(random.nextFloat());
                if (i == 0) {
                    direction = Direction.UP;
                } else {
                    direction = Direction.DOWN;
                }
                BlockPos blockPos = pos.offset(direction);
                BlockState blockState = world.getBlockState(blockPos);
                Block block = null;
                if (canGrowIn(blockState)) {
                    block = ModBlocks.XP_CRYSTAL_SMALL;
                } else if (blockState.isOf(ModBlocks.XP_CRYSTAL_SMALL) && blockState.get(XPCrystalCluster.FACING) == direction) {
                    block = ModBlocks.XP_CRYSTAL_MED;
                } else if (blockState.isOf(ModBlocks.XP_CRYSTAL_MED) && blockState.get(XPCrystalCluster.FACING) == direction) {
                    block = ModBlocks.XP_CRYSTAL_CLUSTER;
                }

                if (block != null) {
                    BlockState blockState2 = (BlockState) ((BlockState) block.getDefaultState().with(XPCrystalCluster.FACING, direction)).with(XPCrystalCluster.WATERLOGGED, blockState.getFluidState().getFluid() == Fluids.WATER);
                    world.setBlockState(blockPos, blockState2);
                }
            }
            soul = 0;
        }
    }
    public static boolean canGrowIn(BlockState state) {
        return state.isAir() || state.isOf(Blocks.WATER) && state.getFluidState().getLevel() == 8;
    }
}

package net.fabricmc.xpcrystals.blocks;

import com.mojang.serialization.MapCodec;
import net.fabricmc.xpcrystals.XPCrystals;
import net.fabricmc.xpcrystals.registry.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.listener.GameEventListener;

import javax.annotation.Nullable;
import java.util.Random;

public class XPSyphon extends BlockWithEntity{
    private static final int XPMax = 32768; //500 levels

    public XPSyphon(Settings settings) {
        super(settings);
        this.setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()));
    }

    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (!(blockEntity instanceof XPSyphonEntity)){ return ActionResult.FAIL; }
        XPSyphonEntity xps = (XPSyphonEntity) blockEntity;
        if (player.getAbilities().allowModifyWorld) {
            if (world.isClient()) {
                player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.AMBIENT, 0.7f, 0.25f + world.random.nextFloat() / 2);
            }
            if (player.isSneaking()) {
                while (player.experienceLevel >= 10 && xps.xp_bits+1<XPMax) {
                    player.addExperience((int)Math.round(-160.0 / (1.0 + 0.5 * (player.hasStatusEffect(XPCrystals.XP_BOOST) ? 1 : 0))));
                    xps.xp_bits++;
                    xps.markDirty();
                }
            } else {
                if (player.experienceLevel >= 10 && xps.xp_bits+1<XPMax) {
                    player.addExperience((int)Math.round(-160.0 / (1.0 + 0.5 * (player.hasStatusEffect(XPCrystals.XP_BOOST) ? 1 : 0))));
                    xps.xp_bits++;
                    xps.markDirty();
                }
            }
        }
        return ActionResult.SUCCESS;
    }

    public void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (!(blockEntity instanceof XPSyphonEntity xps)){ return; }
        if (player.getAbilities().allowModifyWorld) {
            if (world.isClient()) {
                player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.AMBIENT, 0.7f, 0.75f + world.random.nextFloat() / 2);
            }
            if (player.isSneaking()) {
                while (xps.xp_bits >= 1) {
                    player.addExperience((int)Math.round(160.0 / (1.0 + 0.5 * (player.hasStatusEffect(XPCrystals.XP_BOOST) ? 1 : 0))));
                    xps.xp_bits--;
                    xps.markDirty();
                }
            } else {
                if (xps.xp_bits >= 1) {
                    player.addExperience((int)Math.round(160.0 / (1.0 + 0.5 * (player.hasStatusEffect(XPCrystals.XP_BOOST) ? 1 : 0))));
                    xps.xp_bits--;
                    xps.markDirty();
                }
            }
        }
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new XPSyphonEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}

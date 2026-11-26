package com.example.sneakgrow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.Fertilizable;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.StemBlock;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/** Crouching near crops or saplings gives them a chance to grow, like a tiny bit of bone meal. */
public class SneakGrow implements ModInitializer {
    private static final int RADIUS = 3;             // blocks around the player
    private static final float GROW_CHANCE = 0.15f;  // chance per plant each check
    private static final int CHECK_EVERY_TICKS = 10; // 2 checks per second

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTicks() % CHECK_EVERY_TICKS != 0) return;
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                if (player.isSneaking()) growAround(player);
            }
        });
    }

    private static void growAround(ServerPlayerEntity player) {
        ServerWorld world = player.getServerWorld();
        BlockPos center = player.getBlockPos();
        for (BlockPos pos : BlockPos.iterate(center.add(-RADIUS, -1, -RADIUS), center.add(RADIUS, 1, RADIUS))) {
            BlockState state = world.getBlockState(pos);
            if (!(state.getBlock() instanceof CropBlock
                    || state.getBlock() instanceof SaplingBlock
                    || state.getBlock() instanceof StemBlock)) continue;
            Fertilizable plant = (Fertilizable) state.getBlock();
            if (world.random.nextFloat() < GROW_CHANCE
                    && plant.isFertilizable(world, pos, state)
                    && plant.canGrow(world, world.random, pos, state)) {
                BlockPos target = pos.toImmutable();
                plant.grow(world, world.random, target, state);
                world.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                        target.getX() + 0.5, target.getY() + 0.5, target.getZ() + 0.5,
                        5, 0.3, 0.3, 0.3, 0.0);
            }
        }
    }
}

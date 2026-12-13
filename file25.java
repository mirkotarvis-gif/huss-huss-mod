package com.bugtest.nuke;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;

import java.util.random.RandomGenerator;

/**
 * Core nuke logic: flatten a circular area, leave a crater, etc.
 */
public class NukeEffects {
    private static final RandomGenerator RNG = java.util.Random.class.cast(null); // use simple random

    /**
     * Nukes an area around the player: removes blocks, leaves air.
     */
    public static void nukeArea(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;

        BlockPos center = client.player.getBlockPos();
        int minY = center.getY() - 10;
        int maxY = center.getY() + 30;

        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                double distSq = (x - center.getX()) * (x - center.getX()) + (z - center.getZ()) * (z - center.getZ());
                if (distSq <= radius * radius) {
                    for (int y = maxY; y >= minY; y--) {
                        BlockPos pos = new BlockPos(x, y, z);
                        if (!client.world.getBlockState(pos).isAir()) {
                            client.world.setBlockState(pos, Blocks.AIR.getDefaultState());
                        }
                    }
                }
            }
        }
    }

    /**
     * Creates a crater: removes blocks in a bowl shape.
     */
    public static void crater(MinecraftClient client, int radius, int depth) {
        if (client.player == null || client.world == null) return;

        BlockPos center = client.player.getBlockPos();

        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                double distSq = (x - center.getX()) * (x - center.getX()) + (z - center.getZ()) * (z - center.getZ());
                double dist = Math.sqrt(distSq);
                if (dist <= radius) {
                    int craterY = center.getY() - (int)(depth * (1.0 - dist / radius));
                    for (int y = center.getY() + 10; y >= craterY; y--) {
                        BlockPos pos = new BlockPos(x, y, z);
                        if (!client.world.getBlockState(pos).isAir()) {
                            client.world.setBlockState(pos, Blocks.AIR.getDefaultState());
                        }
                    }
                    // Fill bottom with lava
                    BlockPos lavaPos = new BlockPos(x, craterY - 1, z);
                    client.world.setBlockState(lavaPos, Blocks.LAVA.getDefaultState());
                }
            }
        }
    }

    /**
     * Fills the nuked area with lava (floors it).
     */
    public static void fillLava(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;

        BlockPos center = client.player.getBlockPos();
        int y = center.getY() - 5;

        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                double distSq = (x - center.getX()) * (x - center.getX()) + (z - center.getZ()) * (z - center.getZ());
                if (distSq <= radius * radius) {
                    BlockPos pos = new BlockPos(x, y, z);
                    client.world.setBlockState(pos, Blocks.LAVA.getDefaultState());
                    // Also clear above
                    for (int yy = y + 1; yy <= y + 20; yy++) {
                        client.world.setBlockState(new BlockPos(x, yy, z), Blocks.AIR.getDefaultState());
                    }
                }
            }
        }
    }
}
package com.bugtest.nuke;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

/**
 * Utility methods for world manipulation: flatten, op, etc.
 */
public class WorldManipulator {

    public static void crater(MinecraftClient client, int radius, int depth) {
        NukeEffects.crater(client, radius, depth);
    }

    public static void fillLava(MinecraftClient client, int radius) {
        NukeEffects.fillLava(client, radius);
    }

    /**
     * Super flat: flattens a huge area to bedrock level.
     */
    public static void superFlat(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;

        BlockPos center = client.player.getBlockPos();
        int flatY = 63; // sea level

        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                BlockPos top = new BlockPos(x, flatY, z);
                BlockPos bottom = new BlockPos(x, 0, z);

                // Clear everything above flatY
                for (int y = flatY + 1; y < flatY + 128; y++) {
                    client.world.setBlockState(new BlockPos(x, y, z), Blocks.AIR.getDefaultState());
                }

                // Set surface
                client.world.setBlockState(top, Blocks.GRASS_BLOCK.getDefaultState());

                // Fill below with stone down to bedrock
                for (int y = flatY - 1; y > 0; y--) {
                    if (y <= 1) {
                        client.world.setBlockState(new BlockPos(x, y, z), Blocks.BEDROCK.getDefaultState());
                    } else {
                        client.world.setBlockState(new BlockPos(x, y, z), Blocks.STONE.getDefaultState());
                    }
                }
            }
        }
    }

    /**
     * OPs the current player via command.
     */
    public static void opSelf(MinecraftClient client) {
        if (client.player == null) return;
        String name = client.player.getName().getString();
        client.player.networkHandler.sendCommand("op " + name);
    }
}
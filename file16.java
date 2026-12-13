package com.bugtest.nuke;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;

/**
 * World Manipulator: destroy chunks, flatten terrain, 
 * fill with lava/water/air — OP world destruction.
 */
public class WorldManipulator {

    /**
     * Flatten a massive area around the player.
     */
    public static void flattenArea(MinecraftClient client, int radius, int yLevel) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;
        BlockPos center = player.getBlockPos();

        String cmd = "fill " +
                (center.getX() - radius) + " " + yLevel + " " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " " + yLevel + " " + (center.getZ() + radius) +
                " air replace #minecraft:leaves";
        player.networkHandler.sendCommand(cmd);
    }

    /**
     * Nuke an entire chunk column — destroy everything down to bedrock.
     */
    public static void nukeChunk(MinecraftClient client, int chunkX, int chunkZ) {
        if (client.player == null) return;
        String cmd = "fill " +
                (chunkX * 16) + " -64 " + (chunkZ * 16) + " " +
                (chunkX * 16 + 15) + " 320 " + (chunkZ * 16 + 15) +
                " air";
        client.player.networkHandler.sendCommand(cmd);
    }

    /**
     * Fill area with lava — classic destruction.
     */
    public static void fillLava(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;
        BlockPos center = player.getBlockPos();
        int y = center.getY() - 1;

        String cmd = "fill " +
                (center.getX() - radius) + " " + y + " " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " " + y + " " + (center.getZ() + radius) +
                " lava";
        player.networkHandler.sendCommand(cmd);
    }

    /**
     * Create a massive crater.
     */
    public static void crater(MinecraftClient client, int radius, int depth) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;
        BlockPos center = player.getBlockPos();

        // Sphere of air
        String cmd = "fill " +
                (center.getX() - radius) + " " + (center.getY() - depth) + " " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " " + (center.getY() + radius) + " " + (center.getZ() + radius) +
                " air";
        player.networkHandler.sendCommand(cmd);
    }

    /**
     * Super flat world: set entire loaded area to y=64 bedrock with dirt on top.
     */
    public static void superFlat(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;
        BlockPos center = player.getBlockPos();

        // Remove everything above 64
        String above = "fill " +
                (center.getX() - radius) + " 65 " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " 320 " + (center.getZ() + radius) +
                " air";
        player.networkHandler.sendCommand(above);

        // Floor at 63 = dirt
        String floor = "fill " +
                (center.getX() - radius) + " 63 " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " 63 " + (center.getZ() + radius) +
                " dirt";
        player.networkHandler.sendCommand(floor);

        // Bedrock at 62
        String bedrock = "fill " +
                (center.getX() - radius) + " 62 " + (center.getZ() - radius) + " " +
                (center.getX() + radius) + " 62 " + (center.getZ() + radius) +
                " bedrock";
        player.networkHandler.sendCommand(bedrock);
    }

    /**
     * Op yourself — simple utility command.
     */
    public static void opSelf(MinecraftClient client) {
        if (client.player == null) return;
        String name = client.player.getName().getString();
        client.player.networkHandler.sendCommand("op " + name);
    }

    /**
     * Deop self.
     */
    public static void deopSelf(MinecraftClient client) {
        if (client.player == null) return;
        String name = client.player.getName().getString();
        client.player.networkHandler.sendCommand("deop " + name);
    }
}
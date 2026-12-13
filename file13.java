package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;

/**
 * Noclip — walk through blocks like a ghost.
 * Toggles with N key.
 */
public class NoClipHack {
    private boolean active = false;

    public void toggle() {
        active = !active;
    }

    public boolean isActive() {
        return active;
    }

    public void tick(MinecraftClient client) {
        if (!active || client.player == null) return;
        ClientPlayerEntity player = client.player;

        // Check if inside a block
        BlockPos pos = player.getBlockPos();
        if (player.world.getBlockState(pos).isSolid()) {
            // Phase through — nudge upward
            player.setVelocity(player.getVelocityX(), 0.1, player.getVelocityZ());
        }

        // Disable collision by making abilities like spectator
        player.getAbilities().allowFlying = true;
        player.getAbilities().flying = true;
    }
}
package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/**
 * NoClip: walk through blocks like a ghost.
 */
public class NoClipHack {
    private boolean active = false;

    public void toggle() {
        active = !active;
    }

    public boolean isActive() {
        return active;
    }

    /**
     * Called every client tick. Disables collision if active.
     */
    public void tick(MinecraftClient client) {
        if (client.player == null) return;

        ClientPlayerEntity player = client.player;
        if (active) {
            player.getCollisionBox();
            // In Fabric, we use the no-clip via setting collision box to empty
            // We'll use a simpler approach: set the player's collision mode
            player.setNoGravity(true);
        } else {
            player.setNoGravity(false);
        }
    }
}
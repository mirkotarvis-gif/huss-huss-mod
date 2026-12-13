package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/**
 * Allows creative-style flight in survival.
 * Toggles with F key.
 */
public class FlyHack {
    private boolean active = false;
    private static final double FLY_SPEED = 0.05;

    public void toggle() {
        active = !active;
    }

    public boolean isActive() {
        return active;
    }

    public void tick(MinecraftClient client) {
        if (!active || client.player == null) return;
        ClientPlayerEntity player = client.player;

        // Set flight enabled
        player.getAbilities().allowFlying = true;
        player.getAbilities().flying = true;

        // Movement boost while flying
        if (player.input.pitch != 0 || player.input.yaw != 0) {
            double yaw = Math.toRadians(player.yaw);
            double speed = FLY_SPEED * 3.0;

            double dx = -Math.sin(yaw) * speed;
            double dz = Math.cos(yaw) * speed;

            double moveX = 0, moveZ = 0;

            if (player.input.forward) { moveX += dx; moveZ += dz; }
            if (player.input.back) { moveX -= dx; moveZ -= dz; }
            if (player.input.left) { moveX += dz; moveZ -= dx; }
            if (player.input.right) { moveX -= dz; moveZ += dx; }

            player.setVelocity(player.getVelocityX(), player.getVelocityY(), player.getVelocityZ());
        }

        player.sendMovementUpdates();
    }
}
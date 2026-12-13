package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/**
 * Toggleable fly hack with optional infinite flight (no elytra needed).
 */
public class FlyHack {
    private boolean active = false;
    private boolean infinite = false;
    private static final double FLY_SPEED = 0.08;

    public void toggle() {
        active = !active;
    }

    public void toggleInfinite() {
        infinite = !infinite;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isInfinite() {
        return infinite;
    }

    /**
     * Called every client tick. Handles movement while fly is on.
     */
    public void tick(MinecraftClient client) {
        if (!active || client.player == null) return;

        ClientPlayerEntity player = client.player;
        double dy = 0;

        if (client.options.jumpKey.isPressed()) {
            dy = FLY_SPEED;
        }
        if (client.options.sneakKey.isPressed()) {
            dy = -FLY_SPEED;
        }

        // Horizontal boost when flying
        double hSpeed = FLY_SPEED * 1.5;
        if (client.options.forwardKey.isPressed()) {
            dy += 0.01;
        }

        player.setVelocity(
            player.getVelocityX(),
            dy,
            player.getVelocityZ()
        );

        // Prevent fall damage while flying
        if (!player.isOnGround()) {
            player.fallDistance = 0;
        }

        // Infinite fly: cancel gravity
        if (infinite && !player.isOnGround()) {
            player.fallDistance = 0;
        }
    }
}
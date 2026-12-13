package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;

/**
 * Speed hack — multiplies walk speed.
 * Toggles with G key.
 */
public class SpeedHack {
    private boolean active = false;
    private float multiplier = 3.0f;

    public void toggle() {
        active = !active;
    }

    public boolean isActive() {
        return active;
    }

    public void setMultiplier(float m) {
        this.multiplier = m;
    }

    public void tick(MinecraftClient client) {
        if (!active || client.player == null) return;
        client.player.getAbilities().walkingSpeed = 0.1f * multiplier;
    }
}
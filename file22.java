package com.bugtest.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

/**
 * Speed / Jump boost toggles. Supports named modes ("speed", "jump").
 */
public class SpeedHack {
    private final java.util.Map<String, Boolean> modes = new java.util.HashMap<>();

    public SpeedHack() {
        modes.put("speed", false);
        modes.put("jump", false);
    }

    public void toggle() {
        toggle("speed");
    }

    public void toggle(String mode) {
        modes.put(mode, !modes.getOrDefault(mode, false));
    }

    public boolean isActive() {
        return isActive("speed");
    }

    public boolean isActive(String mode) {
        return modes.getOrDefault(mode, false);
    }

    /**
     * Applies potion-like effects each tick if active.
     */
    public void tick(MinecraftClient client) {
        if (client.player == null) return;

        if (isActive("speed")) {
            client.player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 40, 2, false, false, false));
        }
        if (isActive("jump")) {
            client.player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 40, 1, false, false, false));
        }
    }
}
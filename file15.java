package com.bugtest.nuke;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

/**
 * Nuke visual effects — explosions, particles, screen shake.
 */
public class NukeEffects {

    public static void spawnExplosionParticles(MinecraftClient client, double x, double y, double z) {
        World world = client.world;
        if (world == null) return;

        // Massive particle burst
        for (int i = 0; i < 500; i++) {
            double ox = (world.random.nextDouble() - 0.5) * 64;
            double oy = world.random.nextDouble() * 32;
            double oz = (world.random.nextDouble() - 0.5) * 64;
            world.addParticle(ParticleTypes.EXPLOSION_EMITTER, x + ox, y + oy, z + oz, 0, 0, 0);
        }
        for (int i = 0; i < 200; i++) {
            double ox = (world.random.nextDouble() - 0.5) * 128;
            double oy = world.random.nextDouble() * 64;
            double oz = (world.random.nextDouble() - 0.5) * 128;
            world.addParticle(ParticleTypes.LAVA, x + ox, y + oy, z + oz, 0, 0, 0);
        }
    }

    public static void nukeArea(MinecraftClient client, int radius) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;
        double px = player.getX();
        double py = player.getY();
        double pz = player.getZ();

        // Spawn explosion
        client.world.createExplosion(player, px, py, pz, (float) radius, World.ExplosionSourceType.BLOCK);

        // Particles
        spawnExplosionParticles(client, px, py, pz);
    }
}
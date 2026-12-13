package com.bugtest.mixin;

import com.bugtest.BugTestingMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin into ClientPlayerEntity to inject tick-based hack logic.
 */
@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) return;

        // Fly hack tick
        BugTestingMod.flyHack.tick(client);

        // Speed hack tick
        BugTestingMod.speedHack.tick(client);

        // NoClip hack tick
        BugTestingMod.noClipHack.tick(client);

        // Meteor-style hacks tick
        BugTestingMod.meteorStyle.tick(client);
    }
}
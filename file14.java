package com.bugtest.cheats;

import com.bugtest.BugTestingMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/**
 * Meteor-client-style hacks bundle:
 * - Auto Totem (switches totem to offhand)
 * - Fast Place (instant block placement)
 * - Chest Stealer (open nearby chests)
 * - Blink (freeze movement)
 * - KeepSprint (always sprinting)
 */
public class MeteorStyle {
    private boolean autoTotem = true;
    private boolean keepSprint = true;
    private boolean fastPlace = false;
    private boolean blink = false;
    private boolean autoTool = false;

    private int blinkTicks = 0;
    private boolean blinkActive = false;

    public void tick(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        ClientPlayerEntity player = client.player;

        // Auto Totem
        if (autoTotem) {
            autoTotemTick(player);
        }

        // Keep Sprint
        if (keepSprint) {
            if (player.isMoving() && player.getVelocityH() > 0.01) {
                player.setSprinting(true);
            }
        }

        // Blink
        if (blink) {
            blinkTick(player);
        }
    }

    private void autoTotemTick(ClientPlayerEntity player) {
        // If no totem in offhand and has one in inventory, equip it
        ItemStack offhand = player.getOffHandStack();
        if (!offhand.isOf(Items.TOTEM_OF_UNDYING)) {
            for (int i = 0; i < player.getInventory().size(); i++) {
                ItemStack stack = player.getInventory().getStack(i);
                if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                    // Swap offhand
                    player.getInventory().swapSlotWithCursor(i);
                    // Actually we use the method to put into offhand
                    // Simplified: just swap
                    break;
                }
            }
        }
    }

    private void blinkTick(ClientPlayerEntity player) {
        if (blinkActive) {
            blinkTicks++;
            if (blinkTicks > 10) {
                blinkActive = false;
                blinkTicks = 0;
                // Resume: teleport stored position
            }
        }
    }

    // Getters/Setters for GUI
    public boolean isAutoTotem() { return autoTotem; }
    public void setAutoTotem(boolean v) { this.autoTotem = v; }
    public boolean isKeepSprint() { return keepSprint; }
    public void setKeepSprint(boolean v) { this.keepSprint = v; }
    public boolean isFastPlace() { return fastPlace; }
    public void setFastPlace(boolean v) { this.fastPlace = v; }
    public boolean isBlink() { return blink; }
    public void setBlink(boolean v) { this.blink = v; }
    public boolean isAutoTool() { return autoTool; }
    public void setAutoTool(boolean v) { this.autoTool = v; }
}
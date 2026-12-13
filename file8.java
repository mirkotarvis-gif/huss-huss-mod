package com.bugtest.keybinds;

import com.bugtest.BugTestingMod;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {
    public static KeyBinding openGuiKey;
    public static KeyBinding nukeKey;
    public static KeyBinding flyKey;
    public static KeyBinding speedKey;
    public static KeyBinding noClipKey;

    private static boolean prevGui = false;
    private static boolean prevNuke = false;
    private static boolean prevFly = false;
    private static boolean prevSpeed = false;
    private static boolean prevNoClip = false;

    public static void register() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bugtestingmod.opengui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_BRACKET,
                "category.bugtestingmod"
        ));
        nukeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bugtestingmod.nuke",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_BACKSLASH,
                "category.bugtestingmod"
        ));
        flyKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bugtestingmod.fly",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F,
                "category.bugtestingmod"
        ));
        speedKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bugtestingmod.speed",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.bugtestingmod"
        ));
        noClipKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bugtestingmod.noclip",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_N,
                "category.bugtestingmod"
        ));
    }

    public static void handleTick(MinecraftClient client) {
        // ] opens GUI
        boolean guiNow = openGuiKey.isPressed();
        if (guiNow && !prevGui) {
            if (client.player != null) {
                client.setScreen(BugTestingMod.guiScreen);
            }
        }
        prevGui = guiNow;

        // \ nukes
        boolean nukeNow = nukeKey.isPressed();
        if (nukeNow && !prevNuke) {
            if (client.player != null) {
                client.player.networkHandler.sendCommand("execute at @s run function bugtestingmod:nuke");
            }
        }
        prevNuke = nukeNow;

        // F toggles fly
        boolean flyNow = flyKey.isPressed();
        if (flyNow && !prevFly) {
            BugTestingMod.flyHack.toggle();
        }
        prevFly = flyNow;

        // G toggles speed
        boolean speedNow = speedKey.isPressed();
        if (speedNow && !prevSpeed) {
            BugTestingMod.speedHack.toggle();
        }
        prevSpeed = speedNow;

        // N toggles noclip
        boolean noClipNow = noClipKey.isPressed();
        if (noClipNow && !prevNoClip) {
            BugTestingMod.noClipHack.toggle();
        }
        prevNoClip = noClipNow;
    }
}
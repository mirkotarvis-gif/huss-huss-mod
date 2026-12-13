package com.bugtest;

import com.bugtest.cheats.FlyHack;
import com.bugtest.cheats.SpeedHack;
import com.bugtest.cheats.NoClipHack;
import com.bugtest.cheats.MeteorStyle;
import com.bugtest.gui.GuiScreen;
import com.bugtest.keybinds.ModKeyBindings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BugTestingMod implements ModInitializer, ClientModInitializer {
    public static final String MOD_ID = "bugtestingmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static CommandVariants commandVariants;
    public static BugTester bugTester;
    public static FlyHack flyHack;
    public static SpeedHack speedHack;
    public static NoClipHack noClipHack;
    public static MeteorStyle meteorStyle;
    public static GuiScreen guiScreen;

    @Override
    public void onInitialize() {
        LOGGER.info("[BugTestingMod] Initializing server-side...");
        commandVariants = new CommandVariants();
        bugTester = new BugTester();
        LOGGER.info("[BugTestingMod] Server init complete.");
    }

    @Override
    public void onInitializeClient() {
        LOGGER.info("[BugTestingMod] Initializing client-side...");

        flyHack = new FlyHack();
        speedHack = new SpeedHack();
        noClipHack = new NoClipHack();
        meteorStyle = new MeteorStyle();
        guiScreen = new GuiScreen();

        ModKeyBindings.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            ModKeyBindings.handleTick(client);
            flyHack.tick(client);
            speedHack.tick(client);
            noClipHack.tick(client);
            meteorStyle.tick(client);
            bugTester.clientTick(client);
        });

        LOGGER.info("[BugTestingMod] Client init complete. Press ] to open GUI.");
    }
}
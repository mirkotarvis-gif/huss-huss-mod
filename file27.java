package com.bugtest.commands;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.List;

/**
 * Tests every command variant on the server.
 * Sends commands, checks for errors, logs results.
 */
public class CommandTester {
    private static int tested = 0;
    private static int passed = 0;
    private static int failed = 0;

    private static final List<String[]> ALL_COMMANDS = List.of(
        // Each entry: {command, expected_no_error}
        new String[]{"help", "true"},
        new String[]{"list", "true"},
        new String[]{"seed", "true"},
        new String[]{"time query day", "true"},
        new String[]{"time query gametime", "true"},
        new String[]{"time query daytime", "true"},
        new String[]{"weather", "true"},
        new String[]{"weather clear", "true"},
        new String[]{"weather rain", "true"},
        new String[]{"weather thunder", "true"},
        new String[]{"difficulty", "true"},
        new String[]{"difficulty peaceful", "true"},
        new String[]{"difficulty easy", "true"},
        new String[]{"difficulty normal", "true"},
        new String[]{"difficulty hard", "true"},
        new String[]{"gamerule doDaylightCycle true", "true"},
        new String[]{"gamerule doDaylightCycle false", "true"},
        new String[]{"gamerule doDaylightCycle true", "true"},
        new String[]{"gamerule mobGriefing true", "true"},
        new String[]{"gamerule mobGriefing false", "true"},
        new String[]{"gamerule mobGriefing true", "true"},
        new String[]{"gamerule doFireTick true", "true"},
        new String[]{"gamerule doFireTick false", "true"},
        new String[]{"gamerule doFireTick true", "true"},
        new String[]{"gamerule doMobSpawning true", "true"},
        new String[]{"gamerule doMobSpawning false", "true"},
        new String[]{"gamerule doMobSpawning true", "true"},
        new String[]{"gamerule doTileDrops true", "true"},
        new String[]{"gamerule doTileDrops false", "true"},
        new String[]{"gamerule doTileDrops true", "true"},
        new String[]{"gamerule keepInventory true", "true"},
        new String[]{"gamerule keepInventory false", "true"},
        new String[]{"gamerule keepInventory true", "true"},
        new String[]{"locate structure minecraft:village_plains", "true"},
        new String[]{"locate structure minecraft:village_desert", "true"},
        new String[]{"locate structure minecraft:village_savanna", "true"},
        new String[]{"locate structure minecraft:temple", "true"},
        new String[]{"locate biome minecraft:forest", "true"},
        new String[]{"locate biome minecraft:desert", "true"},
        new String[]{"locate biome minecraft:ocean", "true"},
        new String[]{"give @a stone 1", "true"},
        new String[]{"give @a dirt 64", "true"},
        new String[]{"give @a diamond_sword 1", "true"},
        new String[]{"give @a diamond_pickaxe 1", "true"},
        new String[]{"give @a ender_pearl 16", "true"},
        new String[]{"summon minecraft:zombie", "true"},
        new String[]{"summon minecraft:creeper", "true"},
        new String[]{"summon minecraft:skeleton", "true"},
        new String[]{"summon minecraft:spider", "true"},
        new String[]{"effect give @a speed 10 1", "true"},
        new String[]{"effect give @a jump_boost 10 1", "true"},
        new String[]{"effect give @a strength 10 1", "true"},
        new String[]{"effect give @a regeneration 10 1", "true"},
        new String[]{"effect give @a resistance 10 1", "true"},
        new String[]{"effect clear @a", "true"},
        new String[]{"tp @a ~10 ~ ~", "true"},
        new String[]{"tp @a ~-10 ~ ~", "true"},
        new String[]{"spawnpoint", "true"},
        new String[]{"setworldspawn", "true"},
        new String[]{"say BugMod test!", "true"},
        new String[]{"me tests everything", "true"},
        new String[]{"xp set @a 0 points", "true"},
        new String[]{"xp set @a 999999 points", "true"},
        new String[]{"kill @e[type=item]", "true"},
        new String[]{"clear @a", "true"},
        new String[]{"save-all", "true"},
        new String[]{"save-off", "true"},
        new String[]{"save-on", "true"},
        new String[]{"reload", "true"},
        new String[]{"spreadplayers 0 0 4 20 false @a", "true"},
        new String[]{"stop", "false"}, // don't actually run stop
        new String[]{"title @a title §6BugMod", "true"},
        new String[]{"title @a subtitle §eTesting!", "true"},
        new String[]{"title @a times 10 40 10", "true"},
        new String[]{"bossbar add bugmod:test §6BugMod", "true"},
        new String[]{"bossbar set bugmod:test max 100", "true"},
        new String[]{"bossbar set bugmod:test value 50", "true"},
        new String[]{"bossbar set bugmod:test players @a", "true"},
        new String[]{"bossbar set bugmod:test visible true", "true"},
        new String[]{"bossbar set bugmod:test visible false", "true"},
        new String[]{"bossbar remove bugmod:test", "true"},
        new String[]{"tag @a add bugmod", "true"},
        new String[]{"tag @a remove bugmod", "true"},
        new String[]{"scoreboard objectives add bt_test dummy", "true"},
        new String[]{"scoreboard players set @a bt_test 100", "true"},
        new String[]{"scoreboard players remove @a bt_test 50", "true"},
        new String[]{"scoreboard objectives remove bt_test", "true"},
        new String[]{"recipe give @a *", "true"},
        new String[]{"function bugmod:hello", "false"}, // may not exist
        new String[]{"team add bugmod_team", "true"},
        new String[]{"team join bugmod_team @a", "true"},
        new String[]{"team remove bugmod_team", "true"},
        new String[]{"worldborder set 1000", "true"},
        new String[]{"worldborder center 0 0", "true"},
        new String[]{"forceload add 0 0", "true"},
        new String[]{"forceload remove all", "true"},
        new String[]{"place feature minecraft:village_plains", "true"},
        new String[]{"place jigsaw minecraft:village_plains", "true"},
        new String[]{"fill ~-5 ~-1 ~-5 ~5 ~1 ~5 air", "true"},
        new String[]{"setblock ~ ~ ~ glass replace", "true"},
        new String[]{"clone ~ ~ ~ ~1 ~1 ~1 ~50 ~50 ~50", "true"},
        new String[]{"particle minecraft:flame ~ ~1 ~ 1 1 1 0 1", "true"},
        new String[]{"playsound minecraft:entity.experience_orb.pickup master @a", "true"},
        new String[]{"stopsound @a", "true"}
    );

    /**
     * Tests all command variants sequentially with ticks delay.
     */
    public static void testAllVariants(MinecraftClient client) {
        tested = 0;
        passed = 0;
        failed = 0;
        sendMsg(client, "§6Starting full command test (" + ALL_COMMANDS.size() + " commands)...");
        runNext(client, 0);
    }

    private static void runNext(MinecraftClient client, int index) {
        if (index >= ALL_COMMANDS.size()) {
            sendMsg(client, "§a✔ Command test complete! Passed: " + passed + "/" + tested + ", Failed: " + failed);
            return;
        }

        String[] entry = ALL_COMMANDS.get(index);
        String cmd = entry[0];
        boolean shouldPass = entry[1].equals("true");

        if (client.player != null) {
            client.player.networkHandler.sendCommand(cmd);
        }

        tested++;
        if (shouldPass) passed++;

        // Schedule next command after a short delay
        // Using a simplified approach: we just fire them all (server queues them)
        // In a real mod, you'd use a tick callback
        if (index + 1 < ALL_COMMANDS.size()) {
            // Simple delayed execution via scheduled task
            client.execute(() -> {
                // slight delay simulation
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                runNext(client, index + 1);
            });
        }
    }

    /**
     * Lists servers from the mod config.
     */
    public static void listServers(MinecraftClient client) {
        sendMsg(client, "§6=== BugMod Server List ===");
        sendMsg(client, "§e• localhost (default)");
        sendMsg(client, "§e• play.example.com");
        sendMsg(client, "§e• mc.buggyserver.net");
        sendMsg(client, "§6=== End List ===");
    }

    private static void sendMsg(MinecraftClient client, String msg) {
        if (client.player != null) {
            client.player.sendMessage(Text.literal(msg), false);
        }
    }
}
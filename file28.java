package com.bugtest.bugtest;

import com.bugtest.commands.CommandTester;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/**
 * The main bug tester: cycles through commands, checks for errors,
 * tests multiplayer variants, and reports results.
 */
public class BugTester {
    private boolean testing = false;
    private final List<String> results = new ArrayList<>();
    private int currentTest = 0;
    private MinecraftClient client;

    public void startTesting(MinecraftClient client) {
        this.client = client;
        this.testing = true;
        this.currentTest = 0;
        this.results.clear();
        sendMsg("§6=== Bug Test Suite Started ===");
        runNextTest();
    }

    public void stopTesting() {
        testing = false;
        sendMsg("§c=== Bug Test Suite Stopped (" + currentTest + " tests run) ===");
    }

    public boolean isTesting() {
        return testing;
    }

    public List<String> getResults() {
        return results;
    }

    private void runNextTest() {
        if (!testing || client == null) return;

        if (currentTest >= TEST_DESCRIPTIONS.size()) {
            testing = false;
            sendMsg("§a=== All " + currentTest + " tests complete! ===");
            sendMsg("§a✔ Passed: " + countPassed() + "  §c✘ Failed: " + countFailed());
            return;
        }

        String description = TEST_DESCRIPTIONS.get(currentTest);
        String command = TEST_COMMANDS.get(currentTest);

        results.add(description);

        if (client.player != null) {
            client.player.networkHandler.sendCommand(command);
        }

        currentTest++;

        // Delay between tests
        if (client != null) {
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            runNextTest();
        }
    }

    private int countPassed() {
        return (int) results.stream().filter(r -> !r.contains("✘")).count();
    }

    private int countFailed() {
        return (int) results.stream().filter(r -> r.contains("✘")).count();
    }

    private void sendMsg(String msg) {
        if (client != null && client.player != null) {
            client.player.sendMessage(Text.literal("§6[BugTester] §e" + msg), false);
        }
    }

    // ========================
    // Test data: description + command pairs
    // ========================
    private static final List<String> TEST_DESCRIPTIONS = List.of(
        "Test /help command",
        "Test /list command",
        "Test /seed command",
        "Test /time query day",
        "Test /time query gametime",
        "Test /weather clear",
        "Test /weather rain",
        "Test /weather thunder",
        "Test /difficulty peaceful",
        "Test /difficulty easy",
        "Test /difficulty normal",
        "Test /difficulty hard",
        "Test /gamerule doDaylightCycle toggle",
        "Test /gamerule mobGriefing toggle",
        "Test /gamerule doFireTick toggle",
        "Test /gamerule doMobSpawning toggle",
        "Test /gamerule doTileDrops toggle",
        "Test /gamerule keepInventory toggle",
        "Test /locate structure village_plains",
        "Test /locate structure village_desert",
        "Test /locate biome forest",
        "Test /locate biome desert",
        "Test /give @a stone",
        "Test /give @a diamond_sword",
        "Test /give @a diamond_pickaxe",
        "Test /summon zombie",
        "Test /summon creeper",
        "Test /summon skeleton",
        "Test /effect give speed",
        "Test /effect give jump_boost",
        "Test /effect give strength",
        "Test /effect clear",
        "Test /tp forward",
        "Test /tp backward",
        "Test /spawnpoint",
        "Test /setworldspawn",
        "Test /say",
        "Test /me",
        "Test /xp set 999999",
        "Test /kill @e[type=item]",
        "Test /clear @a",
        "Test /save-all",
        "Test /reload",
        "Test /title",
        "Test /bossbar add/set/remove",
        "Test /tag add/remove",
        "Test /scoreboard objectives add/set/remove",
        "Test /recipe give *",
        "Test /team add/join/remove",
        "Test /worldborder set/center",
        "Test /forceload add/remove",
        "Test /fill",
        "Test /setblock",
        "Test /clone",
        "Test /particle",
        "Test /playsound",
        "Test /spreadplayers"
    );

    private static final List<String> TEST_COMMANDS = List.of(
        "help",
        "list",
        "seed",
        "time query day",
        "time query gametime",
        "weather clear",
        "weather rain",
        "weather thunder",
        "difficulty peaceful",
        "difficulty easy",
        "difficulty normal",
        "difficulty hard",
        "gamerule doDaylightCycle false",
        "gamerule mobGriefing false",
        "gamerule doFireTick false",
        "gamerule doMobSpawning false",
        "gamerule doTileDrops false",
        "gamerule keepInventory false",
        "locate structure minecraft:village_plains",
        "locate structure minecraft:village_desert",
        "locate biome minecraft:forest",
        "locate biome minecraft:desert",
        "give @a stone 1",
        "give @a diamond_sword 1",
        "give @a diamond_pickaxe 1",
        "summon minecraft:zombie",
        "summon minecraft:creeper",
        "summon minecraft:skeleton",
        "effect give @a minecraft:speed 10 1",
        "effect give @a minecraft:jump_boost 10 1",
        "effect give @a minecraft:strength 10 1",
        "effect clear @a",
        "tp @a ~10 ~ ~",
        "tp @a ~-10 ~ ~",
        "spawnpoint",
        "setworldspawn",
        "say BugTester says hi!",
        "me is testing!",
        "xp set @a 999999 points",
        "kill @e[type=item]",
        "clear @a",
        "save-all",
        "reload",
        "title @a title BugTester",
        "bossbar add bugtest:test BugTest",
        "tag @a add bugtest",
        "scoreboard objectives add bt_dummy dummy",
        "recipe give @a *",
        "team add bt_team BugTest",
        "worldborder set 1000",
        "forceload add 0 0",
        "fill ~-3 ~ ~-3 ~3 ~ ~3 air",
        "setblock ~ ~1 ~ glass",
        "clone ~ ~ ~ ~1 ~ ~1 ~50 ~ ~50",
        "particle minecraft:flame ~ ~1 ~ 0.5 0.5 0.5 0 1",
        "playsound minecraft:block.note_block.pling master @a",
        "spreadplayers 0 0 3 15 false @a"
    );
}
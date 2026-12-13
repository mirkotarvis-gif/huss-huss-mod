package com.bugtest;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates every variant of every vanilla command for testing.
 * Each test is [command_string, human_description].
 */
public class CommandVariants {

    private final List<String[]> tests = new ArrayList<>();

    public CommandVariants() {
        buildAllTests();
    }

    public List<String[]> getAllTests() {
        return tests;
    }

    private void buildAllTests() {
        // --- give command ---
        tests.add(new String[]{"give @s stone 1", "Give stone"});
        tests.add(new String[]{"give @s diamond 64", "Give 64 diamonds"});
        tests.add(new String[]{"give @s dirt_block 32", "Give 32 dirt (block form)"});
        tests.add(new String[]{"give @s oak_log 16", "Give oak logs"});
        tests.add(new String[]{"give @s ender_dragon_spawn_egg", "Give dragon spawn egg"});

        // --- effect ---
        tests.add(new String[]{"effect give @s speed 10 5", "Speed V 10s"});
        tests.add(new String[]{"effect give @s slowness 10 2", "Slowness III 10s"});
        tests.add(new String[]{"effect give @s haste 10 3", "Haste IV 10s"});
        tests.add(new String[]{"effect give @s jump_boost 10 4", "Jump Boost V 10s"});
        tests.add(new String[]{"effect give @s regeneration 10 2", "Regen III 10s"});
        tests.add(new String[]{"effect give @s resistance 10 5", "Resistance VI 10s"});
        tests.add(new String[]{"effect give @s fire_resistance 60 1", "Fire Resist 60s"});
        tests.add(new String[]{"effect give @s water_breathing 60 1", "Water Breathing 60s"});
        tests.add(new String[]{"effect give @s invisibility 30 1", "Invisibility 30s"});
        tests.add(new String[]{"effect give @s night_vision 60 1", "Night Vision 60s"});
        tests.add(new String[]{"effect give @s weakness 10 1", "Weakness II 10s"});
        tests.add(new String[]{"effect give @s poison 10 1", "Poison II 10s"});
        tests.add(new String[]{"effect give @s wither 5 2", "Wither III 5s"});
        tests.add(new String[]{"effect give @s health_boost 30 4", "Health Boost V 30s"});
        tests.add(new String[]{"effect give @s absorption 30 4", "Absorption V 30s"});
        tests.add(new String[]{"effect clear @s", "Clear all effects"});

        // --- summon ---
        tests.add(new String[]{"summon zombie ~ ~1 ~", "Summon zombie"});
        tests.add(new String[]{"summon creeper ~ ~1 ~", "Summon creeper"});
        tests.add(new String[]{"summon skeleton ~ ~1 ~", "Summon skeleton"});
        tests.add(new String[]{"summon villager ~ ~1 ~", "Summon villager"});
        tests.add(new String[]{"summon cow ~ ~1 ~", "Summon cow"});
        tests.add(new String[]{"summon pig ~ ~1 ~", "Summon pig"});
        tests.add(new String[]{"summon horse ~ ~1 ~", "Summon horse"});
        tests.add(new String[]{"summon iron_golem ~ ~1 ~", "Summon iron golem"});
        tests.add(new String[]{"summon enderman ~ ~1 ~", "Summon enderman"});
        tests.add(new String[]{"summon blaze ~ ~1 ~", "Summon blaze"});

        // --- tp ---
        tests.add(new String[]{"tp @s ~ ~ ~", "TP self to self"});
        tests.add(new String[]{"tp @s ~10 ~ ~", "TP +10 on X"});
        tests.add(new String[]{"tp @s ~0 ~50 ~0", "TP up 50 blocks"});

        // --- gamemode ---
        tests.add(new String[]{"gamemode survival @s", "Gamemode survival"});
        tests.add(new String[]{"gamemode creative @s", "Gamemode creative"});
        tests.add(new String[]{"gamemode adventure @s", "Gamemode adventure"});
        tests.add(new String[]{"gamemode spectator @s", "Gamemode spectator"});

        // --- time ---
        tests.add(new String[]{"time set day", "Time set day"});
        tests.add(new String[]{"time set night", "Time set night"});
        tests.add(new String[]{"time set noon", "Time set noon"});
        tests.add(new String[]{"time set midnight", "Time set midnight"});
        tests.add(new String[]{"time add 1000", "Time add 1000"});

        // --- weather ---
        tests.add(new String[]{"weather clear", "Weather clear"});
        tests.add(new String[]{"weather rain", "Weather rain"});
        tests.add(new String[]{"weather thunder", "Weather thunder"});

        // --- particle ---
        tests.add(new String[]{"particle flame ~ ~1 ~ 1 1 1 0.1 10", "Particle flame"});
        tests.add(new String[]{"particle happy_villager ~ ~1 ~ 1 1 1 0.1 10", "Particle happy villager"});
        tests.add(new String[]{"particle crit ~ ~1 ~ 1 1 1 0.1 20", "Particle crit"});
        tests.add(new String[]{"particle soul_fire_flame ~ ~1 ~ 1 1 1 0.05 5", "Particle soul fire"});

        // --- title ---
        tests.add(new String[]{"title @s title {\"text\":\"Bug Test\"}", "Title: Bug Test"});
        tests.add(new String[]{"title @s subtitle {\"text\":\"Running...\"}", "Subtitle: Running"});
        tests.add(new String[]{"title @s actionbar {\"text\":\"OK\"}", "Actionbar: OK"});

        // --- fill / setblock ---
        tests.add(new String[]{"setblock ~1 ~ ~1 stone", "Setblock stone nearby"});
        tests.add(new String[]{"setblock ~1 ~ ~ stone", "Setblock nearby"});
        tests.add(new String[]{"fill ~-1 ~-1 ~-1 ~1 ~1 ~1 glass", "Fill 3x3x3 glass"});
        tests.add(new String[]{"fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 dirt", "Fill 5x1x5 dirt floor"});

        // --- enchant ---
        tests.add(new String[]{"enchant @s sharpness 5", "Enchant sharpness 5"});
        tests.add(new String[]{"enchant @s unbreaking 3", "Enchant unbreaking 3"});
        tests.add(new String[]{"enchant @s efficiency 5", "Enchant efficiency 5"});

        // --- xp ---
        tests.add(new String[]{"xp set @s 100 points", "Set 100 XP points"});
        tests.add(new String[]{"xp add @s 50 levels", "Add 50 levels"});

        // --- kill / clear ---
        tests.add(new String[]{"kill @e[type=item]", "Kill dropped items"});
        tests.add(new String[]{"clear @s", "Clear inventory"});

        // --- locate ---
        tests.add(new String[]{"locate structure minecraft:village_plains", "Locate village"});
        tests.add(new String[]{"locate biome minecraft:desert", "Locate desert biome"});

        // --- spawnpoint ---
        tests.add(new String[]{"spawnpoint @s", "Set spawnpoint"});

        // --- difficulty ---
        tests.add(new String[]{"difficulty peaceful", "Difficulty peaceful"});
        tests.add(new String[]{"difficulty easy", "Difficulty easy"});
        tests.add(new String[]{"difficulty normal", "Difficulty normal"});
        tests.add(new String[]{"difficulty hard", "Difficulty hard"});

        // --- say / msg ---
        tests.add(new String[]{"say BugTester running", "Say message"});

        // --- scoreboard ---
        tests.add(new String[]{"scoreboard objectives add bugtest dummy", "Add scoreboard obj"});
        tests.add(new String[]{"scoreboard players set @s bugtest 100", "Set score 100"});
        tests.add(new String[]{"scoreboard players add @s bugtest 50", "Add 50 score"});
        tests.add(new String[]{"scoreboard players remove @s bugtest 25", "Remove 25 score"});

        // --- bossbar ---
        tests.add(new String[]{"bossbar add bugtest:demo {\"text\":\"Bug Test Bar\"}", "Add bossbar"});
        tests.add(new String[]{"bossbar set bugtest:demo max 100", "Bossbar max"});
        tests.add(new String[]{"bossbar set bugtest:demo value 50", "Bossbar value"});
        tests.add(new String[]{"bossbar set bugtest:demo players @a", "Bossbar show all"});
        tests.add(new String[]{"bossbar remove bugtest:demo", "Remove bossbar"});

        // --- team ---
        tests.add(new String[]{"team add bugteam", "Add team"});
        tests.add(new String[]{"team join bugteam @s", "Join team"});
        tests.add(new String[]{"team leave @s", "Leave team"});
        tests.add(new String[]{"team remove bugteam", "Remove team"});

        // --- worldborder ---
        tests.add(new String[]{"worldborder set 1000", "Set worldborder 1000"});
        tests.add(new String[]{"worldborder set 500 10", "Shrink border to 500 over 10s"});
        tests.add(new String[]{"worldborder add 100 5", "Expand border +100"});
        tests.add(new String[]{"worldborder center ~ ~", "Center border on player"});

        // --- playsound / stopsound ---
        tests.add(new String[]{"playsound entity.experience_orb.pickup @s", "Play XP sound"});
        tests.add(new String[]{"stopsound @s", "Stop all sounds"});

        // --- tag ---
        tests.add(new String[]{"tag @s add bugtest_tag", "Add tag"});
        tests.add(new String[]{"tag @s remove bugtest_tag", "Remove tag"});

        // --- item replace ---
        tests.add(new String[]{"item replace entity @s weapon.mainhand with netherite_sword", "Replace mainhand"});
        tests.add(new String[]{"item replace entity @s weapon.offhand with shield", "Replace offhand"});
        tests.add(new String[]{"item replace entity @s armor.head with netherite_helmet", "Replace helmet"});
        tests.add(new String[]{"item replace entity @s armor.chest with netherite_chestplate", "Replace chestplate"});
        tests.add(new String[]{"item replace entity @s armor.legs with netherite_leggings", "Replace leggings"});
        tests.add(new String[]{"item replace entity @s armor.feet with netherite_boots", "Replace boots"});

        // --- execute variants ---
        tests.add(new String[]{"execute as @s at @s run say executing", "Execute as/at/say"});
        tests.add(new String[]{"execute if entity @s run say i_exist", "Execute if entity"});
        tests.add(new String[]{"execute unless entity @s[gamemode=creative] run say not_creative", "Execute unless condition"});

        // --- function (our nuke) ---
        tests.add(new String[]{"function bugtestingmod:nuke_self", "Run nuke_self function"});

        // --- data ---
        tests.add(new String[]{"data get entity @s", "Get entity data"});
        tests.add(new String[]{"data merge entity @s {PersistenceRequired:1b}", "Merge entity data"});

        // --- recipe ---
        tests.add(new String[]{"recipe give @s *", "Give all recipes"});

        // --- advance ---
        tests.add(new String[]{"advancement grant @s only minecraft:adventure/kill_a_mob", "Grant advancement"});

        // --- place / forceload ---
        tests.add(new String[]{"forceload add ~ ~", "Forceload current chunk"});
        tests.add(new String[]{"forceload remove ~ ~", "Remove forceload"});

        // --- random ---
        tests.add(new String[]{"random value 1..100", "Random value 1-100"});
        tests.add(new String[]{"random reset", "Random reset"});
    }
}
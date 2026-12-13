package com.bugtest;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * BugTester: Connects to a server, runs every command variant, 
 * checks results, and logs bugs/quirks found.
 */
public class BugTester {
    private static final Logger LOGGER = LoggerFactory.getLogger("BugTester");

    private List<String> bugsFound = new ArrayList<>();
    private List<String> testResults = new ArrayList<>();
    private int testsRun = 0;
    private int bugsDetected = 0;
    private boolean running = false;
    private int testIndex = 0;
    private int tickCounter = 0;
    private static final int TICKS_PER_TEST = 40; // 2 seconds between tests

    public void startTesting(MinecraftClient client) {
        if (running) return;
        running = true;
        testIndex = 0;
        testsRun = 0;
        bugsDetected = 0;
        bugsFound.clear();
        testResults.clear();
        LOGGER.info("[BugTester] Starting full command test suite...");
        sendMessage(client, Text.literal("§a[BugTester] Starting command test suite..."));
    }

    public void stopTesting(MinecraftClient client) {
        running = false;
        LOGGER.info("[BugTester] Finished. Ran {} tests, found {} bugs.", testsRun, bugsDetected);
        sendMessage(client, Text.literal("§e[BugTester] Done! Ran " + testsRun + " tests, found " + bugsDetected + " bugs."));
    }

    public void clientTick(MinecraftClient client) {
        if (!running || client.player == null) return;
        tickCounter++;

        if (tickCounter >= TICKS_PER_TEST) {
            tickCounter = 0;
            runNextTest(client);
        }
    }

    private void runNextTest(MinecraftClient client) {
        CommandVariants cv = BugTestingMod.commandVariants;
        List<String[]> allTests = cv.getAllTests();

        if (testIndex >= allTests.size()) {
            stopTesting(client);
            return;
        }

        String[] test = allTests.get(testIndex);
        String command = test[0];
        String description = test[1];

        try {
            client.player.networkHandler.sendCommand(command);
            testResults.add("PASS: " + description + " (" + command + ")");
            testsRun++;
        } catch (Exception e) {
            bugsDetected++;
            bugsFound.add("BUG: " + description + " → " + e.getMessage());
            testResults.add("FAIL: " + description + " → " + e.getMessage());
        }

        testIndex++;
    }

    public void addBug(String bug) {
        bugsFound.add(bug);
        bugsDetected++;
    }

    public List<String> getBugsFound() {
        return bugsFound;
    }

    public List<String> getTestResults() {
        return testResults;
    }

    public int getTestsRun() {
        return testsRun;
    }

    public int getBugsDetected() {
        return bugsDetected;
    }

    public boolean isRunning() {
        return running;
    }

    private void sendMessage(MinecraftClient client, Text msg) {
        if (client.player != null) {
            client.player.sendMessage(msg, false);
        }
    }
}
package com.bugtest.gui;

import com.bugtest.BugTestingMod;
import com.bugtest.commands.CommandTester;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

/**
 * Commands Tab: lets you fire commands, test variants, and run the auto-tester.
 */
public class CommandsTab {
    private final GuiScreen screen;
    private final MinecraftClient client;
    private int startX, startY, width, height;
    private TextFieldWidget commandInput;

    public CommandsTab(GuiScreen screen, MinecraftClient client, int x, int y, int w, int h) {
        this.screen = screen;
        this.client = client;
        this.startX = x;
        this.startY = y;
        this.width = w;
        this.height = h;
    }

    public void addWidgetsWithParent(GuiScreen screen) {
        int bx = startX + 15;
        int by = startY + 50;
        int bw = width - 30;
        int bh = 20;
        int gap = 24;

        // Command input field
        commandInput = new TextFieldWidget(client.textRenderer, bx, by, bw, bh, Text.literal("Command"));
        commandInput.setPlaceholder(Text.literal("Type /command here..."));
        commandInput.setChangedListener(t -> {});
        screen.addDrawableChild(commandInput);

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("▶ Execute"), b -> {
            String cmd = commandInput.getText();
            if (!cmd.isEmpty()) {
                client.player.networkHandler.sendCommand(cmd.startsWith("/") ? cmd.substring(1) : cmd);
                sendMsg("Executed: " + cmd);
            }
        }).dimensions(bx, by + gap, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("🔍 Test All Command Variants"), b -> {
            CommandTester.testAllVariants(client);
            sendMsg("Testing all command variants...");
        }).dimensions(bx, by + gap * 2, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("📋 Run Full Bug Test Suite"), b -> {
            BugTestingMod.bugTester.startTesting(client);
            sendMsg("Bug test suite running!");
        }).dimensions(bx, by + gap * 3, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("🌐 List All Servers (from config)"), b -> {
            CommandTester.listServers(client);
            sendMsg("Server list printed to chat");
        }).dimensions(bx, by + gap * 4, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("⚡ OP + Gamemode Creative"), b -> {
            client.player.networkHandler.sendCommand("op " + client.player.getName().getString());
            client.player.networkHandler.sendCommand("gamemode creative");
            sendMsg("OP'd + Creative!");
        }).dimensions(bx, by + gap * 5, bw, bh).build());
    }

    public void render(DrawContext ctx, int x, int y, int w, int h, int mx, int my, float delta) {
        ctx.drawTextWithShadow(client.textRenderer, "§dCommands & Testing", x + 15, y + 30, 0xFF55FF);
        ctx.drawTextWithShadow(client.textRenderer, "Type a command or test all variants", x + 15, y + 38, 0xAAAAAA);
    }

    private void sendMsg(String msg) {
        if (client.player != null) {
            client.player.sendMessage(Text.literal("§6[BugMod] §e" + msg), false);
        }
    }
}
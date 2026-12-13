package com.bugtest.gui;

import com.bugtest.BugTestingMod;
import com.bugtest.nuke.NukeEffects;
import com.bugtest.nuke.WorldManipulator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * Nuke Tab: buttons for world destruction actions.
 */
public class NukeTab {
    private final GuiScreen screen;
    private final MinecraftClient client;
    private int startX, startY, width, height;

    private int nukeRadius = 50;
    private int craterDepth = 30;

    public NukeTab(GuiScreen screen, MinecraftClient client, int x, int y, int w, int h) {
        this.screen = screen;
        this.client = client;
        this.startX = x;
        this.startY = y;
        this.width = w;
        this.height = h;
    }

    public void addWidgetsWithParent(GuiScreen screen) {
        int bx = startX + 15;
        int by = startY + 40;
        int bw = width - 30;
        int bh = 20;
        int gap = 24;

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("§c☢ NUKE Area (radius 50)"), b -> {
            NukeEffects.nukeArea(client, nukeRadius);
            sendMsg("Nuked radius " + nukeRadius);
        }).dimensions(bx, by, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("💥 Crater"), b -> {
            WorldManipulator.crater(client, nukeRadius, craterDepth);
            sendMsg("Crater created");
        }).dimensions(bx, by + gap, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("🔥 Fill Lava"), b -> {
            WorldManipulator.fillLava(client, nukeRadius);
            sendMsg("Lava placed");
        }).dimensions(bx, by + gap * 2, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("⬛ Super Flat"), b -> {
            WorldManipulator.superFlat(client, nukeRadius * 2);
            sendMsg("Super flat done");
        }).dimensions(bx, by + gap * 3, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("⭐ OP Myself"), b -> {
            WorldManipulator.opSelf(client);
            sendMsg("OP'd!");
        }).dimensions(bx, by + gap * 4, bw, bh).build());

        screen.addDrawableChild(ButtonWidget.builder(Text.literal("Run Full Bug Test"), b -> {
            BugTestingMod.bugTester.startTesting(client);
            sendMsg("Bug test started!");
        }).dimensions(bx, by + gap * 5, bw, bh).build());
    }

    public void render(DrawContext ctx, int x, int y, int w, int h, int mx, int my, float delta) {
        int ty = y + 40;
        ctx.drawTextWithShadow(client.textRenderer, "§cNuke & World Destruction", x + 15, ty, 0xFF5555);
        ctx.drawTextWithShadow(client.textRenderer, "Radius: " + nukeRadius, x + 15, ty + 100, 0xAAAAAA);
        ctx.drawTextWithShadow(client.textRenderer, "Crater Depth: " + craterDepth, x + 15, ty + 112, 0xAAAAAA);
    }

    private void sendMsg(String msg) {
        if (client.player != null) {
            client.player.sendMessage(Text.literal("§6[BugMod] §e" + msg), false);
        }
    }
}
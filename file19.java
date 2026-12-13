package com.bugtest.gui;

import com.bugtest.BugTestingMod;
import com.bugtest.cheats.FlyHack;
import com.bugtest.cheats.SpeedHack;
import com.bugtest.cheats.NoClipHack;
import com.bugtest.cheats.MeteorStyle;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * Cheats Tab: toggles for Fly, Speed, NoClip, and Meteor-style hacks.
 */
public class CheatsTab {
    private final GuiScreen screen;
    private final MinecraftClient client;
    private int startX, startY, width, height;

    public CheatsTab(GuiScreen screen, MinecraftClient client, int x, int y, int w, int h) {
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
        int bw = (width - 40) / 2;
        int bh = 20;
        int gap = 24;
        int gapX = bw + 10;

        // Fly
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Fly", BugTestingMod.flyHack.isActive()), b -> {
            BugTestingMod.flyHack.toggle();
            b.setMessage(buildToggleText("Fly", BugTestingMod.flyHack.isActive()));
        }).dimensions(bx, by, bw, bh).build());

        // Speed
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Speed", BugTestingMod.speedHack.isActive()), b -> {
            BugTestingMod.speedHack.toggle();
            b.setMessage(buildToggleText("Speed", BugTestingMod.speedHack.isActive()));
        }).dimensions(bx + gapX, by, bw, bh. build());

        // NoClip
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("NoClip", BugTestingMod.noClipHack.isActive()), b -> {
            BugTestingMod.noClipHack.toggle();
            b.setMessage(buildToggleText("NoClip", BugTestingMod.noClipHack.isActive()));
        }).dimensions(bx, by + gap, bw, bh).build());

        // Speed Boost
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Speed Boost", BugTestingMod.speedHack.isActive("speed")), b -> {
            BugTestingMod.speedHack.toggle("speed");
            b.setMessage(buildToggleText("Speed Boost", BugTestingMod.speedHack.isActive("speed")));
        }).dimensions(bx + gapX, by + gap, bw, bh).build());

        // Jump Boost
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Jump Boost", BugTestingMod.speedHack.isActive("jump")), b -> {
            BugTestingMod.speedHack.toggle("jump");
            b.setMessage(buildToggleText("Jump Boost", BugTestingMod.speedHack.isActive("jump")));
        }).dimensions(bx, by + gap * 2, bw, bh).build());

        // Infinite Fly
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Inf Fly", BugTestingMod.flyHack.isInfinite()), b -> {
            BugTestingMod.flyHack.toggleInfinite();
            b.setMessage(buildToggleText("Inf Fly", BugTestingMod.flyHack.isInfinite()));
        }).dimensions(bx + gapX, by + gap * 2, bw, bh).build());

        // Meteor-style: Scaffold
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Scaffold", BugTestingMod.meteorStyle.isActive("scaffold")), b -> {
            BugTestingMod.meteorStyle.toggle("scaffold");
            b.setMessage(buildToggleText("Scaffold", BugTestingMod.meteorStyle.isActive("scaffold")));
        }).dimensions(bx, by + gap * 3, bw, bh).build());

        // Meteor-style: Auto Tool
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Auto Tool", BugTestingMod.meteorStyle.isActive("autotool")), b -> {
            BugTestingMod.meteorStyle.toggle("autotool");
            b.setMessage(buildToggleText("Auto Tool", BugTestingMod.meteorStyle.isActive("autotool")));
        }).dimensions(bx + gapX, by + gap * 3, bw, bh).build());

        // Meteor-style: Fast Place
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Fast Place", BugTestingMod.meteorStyle.isActive("fastplace")), b -> {
            BugTestingMod.meteorStyle.toggle("fastplace");
            b.setMessage(buildToggleText("Fast Place", BugTestingMod.meteorStyle.isActive("fastplace")));
        }).dimensions(bx, by + gap * 4, bw, bh).build());

        // Meteor-style: Freecam
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Freecam", BugTestingMod.meteorStyle.isActive("freecam")), b -> {
            BugTestingMod.meteorStyle.toggle("freecam");
            b.setMessage(buildToggleText("Freecam", BugTestingMod.meteorStyle.isActive("freecam")));
        }).dimensions(bx + gapX, by + gap * 4, bw, bh).build());

        // X-Ray
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("X-Ray", BugTestingMod.meteorStyle.isActive("xray")), b -> {
            BugTestingMod.meteorStyle.toggle("xray");
            b.setMessage(buildToggleText("X-Ray", BugTestingMod.meteorStyle.isActive("xray")));
        }).dimensions(bx, by + gap * 5, bw, bh).build());

        // Kill Aura
        screen.addDrawableChild(ButtonWidget.builder(buildToggleText("Kill Aura", BugTestingMod.meteorStyle.isActive("killaura")), b -> {
            BugTestingMod.meteorStyle.toggle("killaura");
            b.setMessage(buildToggleText("Kill Aura", BugTestingMod.meteorStyle.isActive("killaura")));
        }).dimensions(bx + gapX, by + gap * 5, bw, bh).build());
    }

    public void render(DrawContext ctx, int x, int y, int w, int h, int mx, int my, float delta) {
        ctx.drawTextWithShadow(client.textRenderer, "§bCheats & Hacks", x + 15, y + 30, 0x55FFFF);
    }

    private Text buildToggleText(String label, boolean active) {
        return Text.literal((active ? "§a✔ " : "§8✘ ") + label);
    }
}
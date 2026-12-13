package com.bugtest.gui;

import com.bugtest.BugTestingMod;
import com.bugtest.nuke.NukeEffects;
import com.bugtest.nuke.WorldManipulator;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

/**
 * Main GUI Screen — opened with ] key.
 * Contains tabs: Nuke, Cheats, Bug Report.
 */
public class GuiScreen extends Screen {
    private static final int GUI_WIDTH = 300;
    private static final int GUI_HEIGHT = 220;

    private Tab currentTab = Tab.NUKE;
    private int guiLeft;
    private int guiTop;

    private NukeTab nukeTab;
    private CheatsTab cheatsTab;
    private BugReportTab bugReportTab;

    public enum Tab {
        NUKE("Nuke"),
        CHEATS("Cheats"),
        BUGS("Bug Report");

        final String displayName;
        Tab(String name) { this.displayName = name; }
    }

    public GuiScreen() {
        super(Text.literal("Bug Testing Mod"));
    }

    @Override
    protected void init() {
        guiLeft = (this.width - GUI_WIDTH) / 2;
        guiTop = (this.height - GUI_HEIGHT) / 2;

        nukeTab = new NukeTab(this, client, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT);
        cheatsTab = new CheatsTab(this, client, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT);
        bugReportTab = new BugReportTab(this, client, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT);

        rebuildTabButtons();
    }

    private void rebuildTabButtons() {
        this.clearChildren();
        int tabIndex = 0;
        for (Tab tab : Tab.values()) {
            ButtonWidget btn = ButtonWidget.builder(
                    Text.literal(tab.displayName),
                    b -> { currentTab = tab; rebuildTabButtons(); }
            ).dimensions(guiLeft + 10 + tabIndex * 95, guiTop + 10, 90, 20).build();
            this.addDrawableChild(btn);
            tabIndex++;
        }

        // Add active tab's widgets
        switch (currentTab) {
            case NUKE -> nukeTab.addWidgetsWithParent(this);
            case CHEATS -> cheatsTab.addWidgetsWithParent(this);
            case BUGS -> bugReportTab.addWidgetsWithParent(this);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        // Background panel
        context.fill(guiLeft, guiTop, guiLeft + GUI_WIDTH, guiTop + GUI_HEIGHT, 0xCC1A1A2E);
        context.fill(guiLeft + 1, guiTop + 35, guiLeft + GUI_WIDTH - 1, guiTop + GUI_HEIGHT - 1, 0xFF16213E);

        // Title
        context.drawCenteredTextWithShadow(this.textRenderer,
                "Bug Testing Mod §7(]", guiLeft + GUI_WIDTH / 2, guiTop - 12, 0xFFFFFF);

        // Tab labels
        super.render(context, mouseX, mouseY, delta);

        // Active tab content
        switch (currentTab) {
            case NUKE -> nukeTab.render(context, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT, mouseX, mouseY, delta);
            case CHEATS -> cheatsTab.render(context, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT, mouseX, mouseY, delta);
            case BUGS -> bugReportTab.render(context, guiLeft, guiTop, GUI_WIDTH, GUI_HEIGHT, mouseX, mouseY, delta);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    public Tab getCurrentTab() { return currentTab; }
    public int getGuiLeft() { return guiLeft; }
    public int getGuiTop() { return guiTop; }
    public int getGuiWidth() { return GUI_WIDTH; }
    public int getGuiHeight() { return GUI_HEIGHT; }
}
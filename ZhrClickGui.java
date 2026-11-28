package com.zhr.free;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class ZhrClickGui extends Screen {
    private static final int PANEL = 0xFF050505;   // fully opaque black
    private static final int PANEL_ALT = 0xFF0B0B0B;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFFBDBDBD;

    private static final String[][] CATEGORIES = {
            {"Combat", "Anti Bot", "Attack Aura", "Auto Swap", "Auto Totem", "Hit Boxes"},
            {"Movement", "Auto Jump", "Flight", "Free Camera", "Gui Move", "Sprint", "Strafe"},
            {"Visuals", "Ambience", "Arrows", "Block ESP", "Entity ESP", "Full Bright", "Interface"},
            {"Player", "Anti AFK", "Auto Armor", "Auto Eat", "Auto Respawn", "Auto Tool"},
            {"Miscellaneous", "Auction Helper", "Chat Helper", "Click Friend", "Discord Activity"}
    };

    private int guiX, guiY, panelWidth, panelHeight;
    private String search = "";

    public ZhrClickGui() {
        super(new LiteralText("ZHR FREE"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        int width = 174;
        int gap = 10;
        int total = width * 5 + gap * 4;
        guiX = (this.width - total) / 2;
        guiY = Math.max(24, (this.height - 330) / 2);
        panelWidth = width;
        panelHeight = 300;

        for (int c = 0; c < CATEGORIES.length; c++) {
            int x = guiX + c * (width + gap);
            fill(matrices, x, guiY, x + width, guiY + panelHeight, PANEL);
            drawCenteredText(matrices, CATEGORIES[c][0], x + width / 2, guiY + 10, WHITE);
            fill(matrices, x + 10, guiY + 32, x + width - 10, guiY + 33, 0xFF242424);

            int rowY = guiY + 43;
            for (int i = 1; i < CATEGORIES[c].length; i++) {
                String module = CATEGORIES[c][i];
                if (!search.isEmpty() && !module.toLowerCase().contains(search.toLowerCase())) {
                    continue;
                }
                boolean hovered = mouseX >= x + 5 && mouseX <= x + width - 5
                        && mouseY >= rowY - 3 && mouseY <= rowY + 17;
                if (hovered) {
                    fill(matrices, x + 5, rowY - 3, x + width - 5, rowY + 17, PANEL_ALT);
                }
                textRenderer.draw(matrices, module, x + 12, rowY + 2, MUTED);
                textRenderer.draw(matrices, "...", x + width - 25, rowY + 2, MUTED);
                rowY += 25;
            }
        }

        int searchW = 230;
        int searchY = guiY + panelHeight + 12;
        fill(matrices, this.width / 2 - searchW / 2, searchY,
                this.width / 2 + searchW / 2, searchY + 28, PANEL);
        String shown = search.isEmpty() ? "Search modules..." : search;
        textRenderer.draw(matrices, shown, this.width / 2 - searchW / 2 + 10, searchY + 10, MUTED);

        textRenderer.draw(matrices, "ZHR FREE", 10, 10, WHITE);
        super.render(matrices, mouseX, mouseY, delta);
    }

    private void drawCenteredText(MatrixStack matrices, String text, int centerX, int y, int color) {
        textRenderer.draw(matrices, text, centerX - textRenderer.getWidth(text) / 2, y, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int searchW = 230;
        int searchY = guiY + panelHeight + 12;
        if (button == 0 && mouseX >= this.width / 2 - searchW / 2
                && mouseX <= this.width / 2 + searchW / 2
                && mouseY >= searchY && mouseY <= searchY + 28) {
            // Search box visual is in place; keyboard input is added in the next iteration.
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            if (client != null) client.openScreen(null);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

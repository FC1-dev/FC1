package com.flonker.fc1.gui;

import com.flonker.fc1.FC1;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class FC1ClickGui extends GuiScreen {
    private int centerX;

    @Override
    public void initGui() {
        centerX = width / 2;
        buttonList.clear();
        int y = height / 2 - 85;
        addToggle(0, "Keystrokes HUD", FC1.keystrokes, y); y += 22;
        addToggle(1, "CPS Counter", FC1.cps, y); y += 22;
        addToggle(2, "FPS Counter", FC1.fps, y); y += 22;
        addToggle(3, "Armor HUD", FC1.armorHud, y); y += 22;
        addToggle(4, "Custom Crosshair", FC1.customCrosshair, y); y += 22;
        buttonList.add(new GuiButton(5, centerX - 90, y, 180, 20, "Close"));
    }

    private void addToggle(int id, String name, boolean enabled, int y) {
        buttonList.add(new GuiButton(id, centerX - 90, y, 180, 20, name + ": " + (enabled ? "ON" : "OFF")));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: FC1.keystrokes = !FC1.keystrokes; break;
            case 1: FC1.cps = !FC1.cps; break;
            case 2: FC1.fps = !FC1.fps; break;
            case 3: FC1.armorHud = !FC1.armorHud; break;
            case 4: FC1.customCrosshair = !FC1.customCrosshair; break;
            case 5: mc.displayGuiScreen(null); return;
        }
        initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(centerX - 105, height / 2 - 112, centerX + 105, height / 2 + 112, 0xEE090909);
        drawRect(centerX - 105, height / 2 - 112, centerX + 105, height / 2 - 110, 0xFFFF3030);
        drawCenteredString(fontRendererObj, "FC1 - FLONKER CLIENT 1", centerX, height / 2 - 103, 0xFFFF5555);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

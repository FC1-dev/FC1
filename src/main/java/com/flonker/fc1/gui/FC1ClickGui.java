package com.flonker.fc1.gui;

import com.flonker.fc1.FC1;
import com.flonker.fc1.FC1OptimizationSettings;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

/**
 * Compact, touch-friendly FC1 red/black control center.
 */
public class FC1ClickGui extends GuiScreen {
    private int left;
    private int top;
    private int buttonWidth;

    @Override
    public void initGui() {
        buttonList.clear();
        buttonWidth = Math.min(210, Math.max(150, width - 24));
        left = (width - buttonWidth) / 2;
        top = Math.max(12, height / 2 - 105);

        add(0, "PROFILE: " + FC1OptimizationSettings.getProfileName(), top);
        add(1, "Entity distance culling: " + onOff(FC1OptimizationSettings.entityDistanceCulling), top + 24);
        add(2, "Particle quality: " + particleName(), top + 48);
        add(3, "Performance HUD: " + onOff(FC1OptimizationSettings.performanceHud), top + 72);
        add(4, "Keystrokes: " + onOff(FC1.keystrokes), top + 96);
        add(5, "CPS counter: " + onOff(FC1.cps), top + 120);
        add(6, "FPS counter: " + onOff(FC1.fps), top + 144);
        add(7, "Armor HUD: " + onOff(FC1.armorHud), top + 168);
        add(8, "Custom crosshair: " + onOff(FC1.customCrosshair), top + 192);
        buttonList.add(new GuiButton(10, left, top + 216, buttonWidth, 20, "EDIT HUD"));
        buttonList.add(new GuiButton(9, left, top + 240, buttonWidth, 20, "DONE"));
    }

    private void add(int id, String label, int y) {
        buttonList.add(new GuiButton(id, left, y, buttonWidth, 20, label));
    }

    private String onOff(boolean value) {
        return value ? "ON" : "OFF";
    }

    private String particleName() {
        if (FC1OptimizationSettings.particleMode == 2) return "MINIMAL";
        if (FC1OptimizationSettings.particleMode == 1) return "DECREASED";
        return "ALL";
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                FC1OptimizationSettings.applyProfile(
                    (FC1OptimizationSettings.profile + 1) % 5);
                applyParticleSetting();
                break;
            case 1:
                FC1OptimizationSettings.entityDistanceCulling =
                    !FC1OptimizationSettings.entityDistanceCulling;
                FC1OptimizationSettings.profile = FC1OptimizationSettings.CUSTOM;
                break;
            case 2:
                FC1OptimizationSettings.particleMode =
                    (FC1OptimizationSettings.particleMode + 1) % 3;
                FC1OptimizationSettings.profile = FC1OptimizationSettings.CUSTOM;
                applyParticleSetting();
                break;
            case 3: FC1OptimizationSettings.performanceHud = !FC1OptimizationSettings.performanceHud; break;
            case 4: FC1.keystrokes = !FC1.keystrokes; break;
            case 5: FC1.cps = !FC1.cps; break;
            case 6: FC1.fps = !FC1.fps; break;
            case 7: FC1.armorHud = !FC1.armorHud; break;
            case 8: FC1.customCrosshair = !FC1.customCrosshair; break;
            case 10:
                mc.displayGuiScreen(new FC1HudEditor());
                return;
            case 9:
                mc.displayGuiScreen(null);
                return;
        }
        initGui();
    }

    private void applyParticleSetting() {
        if (mc != null && mc.gameSettings != null) {
            mc.gameSettings.particleSetting = FC1OptimizationSettings.particleMode;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(left - 7, top - 22, left + buttonWidth + 7, top + 265, 0xEE080808);
        drawRect(left - 7, top - 22, left + buttonWidth + 7, top - 20, 0xFFFF3030);
        drawCenteredString(fontRendererObj, "FC1 PERFORMANCE CONTROL",
            width / 2, top - 15, 0xFFFF5555);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

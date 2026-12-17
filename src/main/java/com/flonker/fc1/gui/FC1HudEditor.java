package com.flonker.fc1.gui;

import com.flonker.fc1.FC1Hud;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class FC1HudEditor extends GuiScreen {
    private int dragging = -1;
    private int offsetX, offsetY;

    private int getX(int id) {
        switch (id) {
            case 0: return FC1Hud.brandX;
            case 1: return FC1Hud.fpsX;
            case 2: return FC1Hud.performanceX;
            case 3: return FC1Hud.cpsX;
            case 4: return FC1Hud.keysX;
            default: return FC1Hud.armorX;
        }
    }

    private int getY(int id) {
        switch (id) {
            case 0: return FC1Hud.brandY;
            case 1: return FC1Hud.fpsY;
            case 2: return FC1Hud.performanceY;
            case 3: return FC1Hud.cpsY;
            case 4: return FC1Hud.keysY;
            default: return FC1Hud.armorY;
        }
    }

    private void move(int id, int x, int y) {
        switch (id) {
            case 0: FC1Hud.brandX=x; FC1Hud.brandY=y; break;
            case 1: FC1Hud.fpsX=x; FC1Hud.fpsY=y; break;
            case 2: FC1Hud.performanceX=x; FC1Hud.performanceY=y; break;
            case 3: FC1Hud.cpsX=x; FC1Hud.cpsY=y; break;
            case 4: FC1Hud.keysX=x; FC1Hud.keysY=y; break;
            case 5: FC1Hud.armorX=x; FC1Hud.armorY=y; break;
        }
    }

    private int getWidth(int id) {
        return id == 4 ? 90 : id == 5 ? 20 : 150;
    }

    private int getHeight(int id) {
        return id == 2 ? 52 : id == 4 ? 27 : id == 5 ? 72 : 14;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(0, width / 2 - 65,
            height - 27, 130, 20, "DONE"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) {
            mc.displayGuiScreen(new FC1ClickGui());
        }
    }

    @Override
    protected void mouseClicked(int x, int y, int button) throws IOException {
        super.mouseClicked(x, y, button);
        if (button != 0) return;

        for (int id = 5; id >= 0; id--) {
            int px = getX(id);
            int py = getY(id);
            if (x >= px && x <= px + getWidth(id)
                    && y >= py && y <= py + getHeight(id)) {
                dragging = id;
                offsetX = x - px;
                offsetY = y - py;
                return;
            }
        }
    }

    @Override
    protected void mouseClickMove(int x, int y, int button, long time) {
        if (dragging >= 0 && button == 0) {
            int nx = Math.max(0, Math.min(width - getWidth(dragging), x - offsetX));
            int ny = Math.max(0, Math.min(height - getHeight(dragging), y - offsetY));
            move(dragging, nx, ny);
        }
        super.mouseClickMove(x, y, button, time);
    }

    @Override
    protected void mouseReleased(int x, int y, int state) {
        dragging = -1;
        super.mouseReleased(x, y, state);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        String[] labels = {
            "FC1 BRAND", "FPS", "PERFORMANCE",
            "CPS", "KEYSTROKES", "ARMOR"
        };

        for (int id = 0; id < 6; id++) {
            int x = getX(id);
            int y = getY(id);
            Gui.drawRect(x - 2, y - 2,
                x + getWidth(id) + 2, y + getHeight(id) + 2, 0x55303030);
            Gui.drawRect(x - 2, y - 2,
                x + getWidth(id) + 2, y - 1, 0xFFFF3030);
            fontRendererObj.drawString(labels[id], x, y, 0xFFFFFFFF);
        }

        drawCenteredString(fontRendererObj,
            "HUD EDITOR - DRAG TO MOVE", width / 2, 8, 0xFFFF5555);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

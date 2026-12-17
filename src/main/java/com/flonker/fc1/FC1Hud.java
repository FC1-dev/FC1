
package com.flonker.fc1;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Mouse;
import java.util.ArrayDeque;
import java.util.Deque;

public class FC1Hud {
    private final Minecraft mc = Minecraft.getMinecraft();
    private final Deque<Long> leftClicks = new ArrayDeque<Long>();
    private final Deque<Long> rightClicks = new ArrayDeque<Long>();
    private boolean oldLeft;
    private boolean oldRight;

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event) {
        if (mc.thePlayer == null || mc.theWorld == null) return;

        long now = System.currentTimeMillis();
        boolean left = Mouse.isButtonDown(0);
        boolean right = Mouse.isButtonDown(1);

        if (left && !oldLeft) leftClicks.addLast(now);
        if (right && !oldRight) rightClicks.addLast(now);

        oldLeft = left;
        oldRight = right;

        trim(leftClicks, now);
        trim(rightClicks, now);

        FontRenderer fr = mc.fontRendererObj;
        int y = 6;

        drawPanel(5, 5, 105,
            17 + (FC1.keystrokes ? 39 : 0)
            + (FC1.cps ? 12 : 0)
            + (FC1.fps ? 12 : 0));

        fr.drawString("§cFC1 §7| §fFlonker Client 1", 10, y, 0xFFFFFF);
        y += 13;

        if (FC1.fps) {
            fr.drawString("§cFPS: §f" + Minecraft.getDebugFPS(), 10, y, 0xFFFFFF);
            y += 12;
        }

        if (FC1.cps) {
            fr.drawString("§cCPS: §f" + leftClicks.size() + " §7/ §f" + rightClicks.size(), 10, y, 0xFFFFFF);
            y += 12;
        }

        if (FC1.keystrokes) drawKeys(fr, 10, y);

        if (FC1.armorHud) drawArmor();
    }

    private void drawKeys(FontRenderer fr, int x, int y) {
        keyBox(x + 22, y, "W", mc.gameSettings.keyBindForward.isKeyDown());
        keyBox(x, y + 13, "A", mc.gameSettings.keyBindLeft.isKeyDown());
        keyBox(x + 22, y + 13, "S", mc.gameSettings.keyBindBack.isKeyDown());
        keyBox(x + 44, y + 13, "D", mc.gameSettings.keyBindRight.isKeyDown());
        keyBox(x + 68, y, "L", Mouse.isButtonDown(0));
        keyBox(x + 68, y + 13, "R", Mouse.isButtonDown(1));
    }

    private void keyBox(int x, int y, String label, boolean active) {
        Gui.drawRect(x, y, x + 20, y + 11,
            active ? 0xCCB51E2B : 0xAA111111);

        mc.fontRendererObj.drawString(label, x + 6, y + 2, 0xFFFFFF);
    }

    private void drawPanel(int x, int y, int w, int h) {
        Gui.drawRect(x, y, x + w, y + h, 0x99000000);
        Gui.drawRect(x, y, x + w, y + 1, 0xFFFF3030);
    }

    private void drawArmor() {
        int x = 5;

        ScaledResolution resolution = new ScaledResolution(mc);
        int y = resolution.getScaledHeight() / 2 - 30;

        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.enableRescaleNormal();

        try {
            for (int i = 3; i >= 0; i--) {
                ItemStack stack = mc.thePlayer.inventory.armorInventory[i];

                if (stack != null) {
                    mc.getRenderItem().renderItemAndEffectIntoGUI(stack, x, y);
                    mc.getRenderItem().renderItemOverlays(mc.fontRendererObj, stack, x, y);
                }

                y += 18;
            }
        } finally {
            GlStateManager.disableRescaleNormal();
            RenderHelper.disableStandardItemLighting();
        }
    }

    private void trim(Deque<Long> clicks, long now) {
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) {
            clicks.removeFirst();
        }
    }
}

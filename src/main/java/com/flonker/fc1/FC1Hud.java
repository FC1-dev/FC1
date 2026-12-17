package com.flonker.fc1;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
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

    // HUD positions, in scaled screen coordinates.
    public static int brandX = 5, brandY = 5;
    public static int fpsX = 5, fpsY = 20;
    public static int performanceX = 5, performanceY = 35;
    public static int cpsX = 5, cpsY = 95;
    public static int keysX = 5, keysY = 115;
    public static int armorX = 180, armorY = 5;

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

        fr.drawString("§cFC1 §7| §fFlonker Client 1",
            brandX, brandY, 0xFFFFFF);

        if (FC1.fps) {
            fr.drawString("§cFPS §f" + Minecraft.getDebugFPS(),
                fpsX, fpsY, 0xFFFFFF);
        }

        if (FC1OptimizationSettings.performanceHud) {
            int y = performanceY;
            if (FC1.PERFORMANCE.hasSamples()) {
                fr.drawString("§cAverage §f" + FC1.PERFORMANCE.getEstimatedFps() + " FPS",
                    performanceX, y, 0xFFFFFF);
                y += 12;
                fr.drawString("§c1% Low §f" + FC1.PERFORMANCE.getOnePercentLowFps() + " FPS",
                    performanceX, y, 0xFFFFFF);
                y += 12;
                fr.drawString("§cFrame §f"
                    + String.format(java.util.Locale.ROOT, "%.2f",
                    FC1.PERFORMANCE.getAverageMs()) + " ms",
                    performanceX, y, 0xFFFFFF);
                y += 12;
            } else {
                fr.drawString("§cPerformance §fSampling...",
                    performanceX, y, 0xFFFFFF);
                y += 12;
            }
            fr.drawString("§cProfile §f" + FC1OptimizationSettings.getProfileName(),
                performanceX, y, 0xFFFFFF);
        }

        if (FC1.cps) {
            fr.drawString("§cCPS §f" + leftClicks.size()
                + " §7/ §f" + rightClicks.size(),
                cpsX, cpsY, 0xFFFFFF);
        }

        if (FC1.keystrokes) drawKeys(fr, keysX, keysY);
        if (FC1.armorHud) drawArmor(armorX, armorY);
    }

    private void drawKeys(FontRenderer fr, int x, int y) {
        keyBox(fr, x + 22, y, "W", mc.gameSettings.keyBindForward.isKeyDown());
        keyBox(fr, x, y + 13, "A", mc.gameSettings.keyBindLeft.isKeyDown());
        keyBox(fr, x + 22, y + 13, "S", mc.gameSettings.keyBindBack.isKeyDown());
        keyBox(fr, x + 44, y + 13, "D", mc.gameSettings.keyBindRight.isKeyDown());
        keyBox(fr, x + 68, y, "L", Mouse.isButtonDown(0));
        keyBox(fr, x + 68, y + 13, "R", Mouse.isButtonDown(1));
    }

    private void keyBox(FontRenderer fr, int x, int y, String label, boolean active) {
        Gui.drawRect(x, y, x + 20, y + 11,
            active ? 0xCCB51E2B : 0x66000000);
        fr.drawString(label, x + 6, y + 2, 0xFFFFFF);
    }

    private void drawArmor(int x, int y) {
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

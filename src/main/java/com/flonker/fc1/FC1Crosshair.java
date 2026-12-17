
package com.flonker.fc1;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FC1Crosshair {
    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onCrosshair(RenderGameOverlayEvent.Pre event) {
        if (event.type != RenderGameOverlayEvent.ElementType.CROSSHAIRS
                || !FC1.customCrosshair) return;

        event.setCanceled(true);

        if (mc.gameSettings.thirdPersonView != 0
                || mc.gameSettings.hideGUI
                || mc.thePlayer == null) return;

        int scale = mc.gameSettings.guiScale;

        if (scale == 0) {
            scale = 1;
        }

        int x = mc.displayWidth / 2 / scale;
        int y = mc.displayHeight / 2 / scale;

        Gui.drawRect(x - 5, y, x + 6, y + 1, 0xFFFF3333);
        Gui.drawRect(x, y - 5, x + 1, y + 6, 0xFFFF3333);
    }
}

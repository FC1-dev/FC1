package com.flonker.fc1;

import com.flonker.fc1.gui.FC1ClickGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FC1Phase2 {
    private static final int FC1_BUTTON_ID = 18421;

    @SubscribeEvent
    public void onPauseMenuInit(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!(event.gui instanceof GuiIngameMenu)) return;

        int x = (event.gui.width - 200) / 2;
        int y = event.gui.height - 28;

        event.buttonList.add(new GuiButton(
            FC1_BUTTON_ID, x, y, 200, 20, "FC1 CLIENT"
        ));
    }

    @SubscribeEvent
    public void onPauseMenuButton(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!(event.gui instanceof GuiIngameMenu)) return;

        if (event.button.id == FC1_BUTTON_ID) {
            event.setCanceled(true);
            Minecraft.getMinecraft().displayGuiScreen(new FC1ClickGui());
        }
    }
}

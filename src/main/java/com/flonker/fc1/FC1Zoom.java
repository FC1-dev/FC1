package com.flonker.fc1;

import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FC1Zoom {
    @SubscribeEvent
    public void onFov(EntityViewRenderEvent.FOVModifier event) {
        if (FC1.zoom) event.setFov(event.getFov() * 0.25F);
    }
}


package com.flonker.fc1;

import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FC1Zoom {

    @SubscribeEvent
    public void onFOVUpdate(FOVUpdateEvent event) {
        if (FC1.zoom) {
            event.newfov = event.newfov * 0.25F;
        }
    }
}

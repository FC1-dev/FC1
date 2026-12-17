package com.flonker.fc1;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Conservative render-time optimization.
 *
 * Minecraft/Forge already perform camera-frustum checks. This class only adds
 * an optional distance limit for NON-PLAYER living entities. It never removes
 * entities, changes their updates, or changes server/gameplay state.
 */
public class FC1OptimizationEngine {
    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderLiving(RenderLivingEvent.Pre event) {
        if (!FC1OptimizationSettings.entityDistanceCulling) return;
        if (mc.thePlayer == null || event.entity == null) return;

        Entity entity = event.entity;

        // PvP safety: never cull players, including invisible/incoming enemies.
        if (entity instanceof EntityPlayer) return;

        double limit = FC1OptimizationSettings.getEntityDistance();
        if (entity.getDistanceSqToEntity(mc.thePlayer) > limit * limit) {
            event.setCanceled(true);
        }
    }
}

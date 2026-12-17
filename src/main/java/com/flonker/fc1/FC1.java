package com.flonker.fc1;

import com.flonker.fc1.gui.FC1ClickGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = FC1.MODID, name = FC1.NAME, version = FC1.VERSION, acceptedMinecraftVersions = "[1.8.9]")
public class FC1 {
    public static final String MODID = "fc1";
    public static final String NAME = "Flonker Client 1";
    public static final String VERSION = "1.0.0-phase2";

    public static KeyBinding toggleSprintKey;
    public static KeyBinding zoomKey;
    public static KeyBinding clickGuiKey;

    public static boolean toggleSprint = false;
    public static boolean zoom = false;
    public static boolean customCrosshair = true;
    public static boolean keystrokes = true;
    public static boolean cps = true;
    public static boolean fps = true;
    public static boolean armorHud = true;

    public static final FC1PerformanceMonitor PERFORMANCE = new FC1PerformanceMonitor();

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        toggleSprintKey = new KeyBinding("key.fc1.togglesprint", Keyboard.KEY_R, "key.categories.fc1");
        zoomKey = new KeyBinding("key.fc1.zoom", Keyboard.KEY_C, "key.categories.fc1");
        clickGuiKey = new KeyBinding("key.fc1.clickgui", Keyboard.KEY_RSHIFT, "key.categories.fc1");

        ClientRegistry.registerKeyBinding(toggleSprintKey);
        ClientRegistry.registerKeyBinding(zoomKey);
        ClientRegistry.registerKeyBinding(clickGuiKey);

        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new FC1Phase2());
        MinecraftForge.EVENT_BUS.register(new FC1Hud());
        MinecraftForge.EVENT_BUS.register(new FC1Crosshair());
        MinecraftForge.EVENT_BUS.register(new FC1Zoom());
        MinecraftForge.EVENT_BUS.register(new FC1OptimizationEngine());
        MinecraftForge.EVENT_BUS.register(PERFORMANCE);
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (toggleSprintKey.isPressed()) toggleSprint = !toggleSprint;
        zoom = zoomKey.isKeyDown();
        if (clickGuiKey.isPressed() && mc.currentScreen == null) {
            mc.displayGuiScreen(new FC1ClickGui());
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;

        if (toggleSprint && mc.thePlayer.getFoodStats().getFoodLevel() > 6) {
            mc.thePlayer.setSprinting(mc.thePlayer.moveForward > 0.0F);
        }
    }
}

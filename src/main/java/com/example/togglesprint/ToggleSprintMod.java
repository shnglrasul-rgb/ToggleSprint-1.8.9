package com.example.togglesprint;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

/** Toggle Sprint for Minecraft 1.8.9 / Forge 11.15.1.x. */
@Mod(modid = ToggleSprintMod.MODID,
     name = ToggleSprintMod.NAME,
     version = ToggleSprintMod.VERSION,
     clientSideOnly = true,
     acceptedMinecraftVersions = "[1.8.9]")
public class ToggleSprintMod {

    public static final String MODID = "togglesprint";
    public static final String NAME = "Toggle Sprint";
    public static final String VERSION = "1.1.0";

    private static KeyBinding toggleKey;
    private boolean toggled;
    private boolean forcingSprintKey;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        toggleKey = new KeyBinding("Toggle Sprint", Keyboard.KEY_R, "Toggle Sprint");
        ClientRegistry.registerKeyBinding(toggleKey);
        MinecraftForge.EVENT_BUS.register(this);
    }

    /** Toggle only during gameplay; typing in chat or using a menu must not flip it. */
    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen != null) {
            return;
        }
        while (toggleKey.isPressed()) {
            toggled = !toggled;
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) {
            releaseSprintKey(mc);
            toggled = false;
            return;
        }

        if (toggled && mc.currentScreen == null) {
            KeyBinding sprintKey = mc.gameSettings.keyBindSprint;
            KeyBinding.setKeyBindState(sprintKey.getKeyCode(), true);
            forcingSprintKey = true;
        } else {
            releaseSprintKey(mc);
        }
    }

    /** Release our synthetic key state without cancelling a real physical key press. */
    private void releaseSprintKey(Minecraft mc) {
        if (!forcingSprintKey) {
            return;
        }

        KeyBinding sprintKey = mc.gameSettings.keyBindSprint;
        if (!GameSettings.isKeyDown(sprintKey)) {
            KeyBinding.setKeyBindState(sprintKey.getKeyCode(), false);
        }
        forcingSprintKey = false;
    }

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (!toggled || mc.thePlayer == null || mc.gameSettings.showDebugInfo) {
            return;
        }

        String label = mc.thePlayer.isSprinting()
                ? "[Sprinting (Toggled)]"
                : "[Sprint (Toggled)]";
        mc.fontRendererObj.drawStringWithShadow(label, 4, 4, 0xFFFFFF);
    }
}

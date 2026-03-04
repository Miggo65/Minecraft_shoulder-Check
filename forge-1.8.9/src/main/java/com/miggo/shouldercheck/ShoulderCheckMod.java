package com.miggo.shouldercheck;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = ShoulderCheckMod.MOD_ID, name = ShoulderCheckMod.NAME, version = ShoulderCheckMod.VERSION, clientSideOnly = true)
public class ShoulderCheckMod {
    public static final String MOD_ID = "shouldercheck";
    public static final String NAME = "Shoulder Check";
    public static final String VERSION = "1.0.0";

    private static final KeyBinding LOOK_BEHIND = new KeyBinding("key.shouldercheck.look_behind", Keyboard.KEY_X, "category.shouldercheck");

    private boolean wasPressed;
    private boolean changedPerspective;
    private int previousPerspective;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientRegistry.registerKeyBinding(LOOK_BEHIND);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.thePlayer == null || minecraft.theWorld == null) {
            wasPressed = false;
            changedPerspective = false;
            return;
        }

        boolean pressed = LOOK_BEHIND.isKeyDown();
        if (pressed && !wasPressed) {
            previousPerspective = minecraft.gameSettings.thirdPersonView;
            changedPerspective = previousPerspective != 1;
            minecraft.gameSettings.thirdPersonView = 1;
        } else if (!pressed && wasPressed && changedPerspective) {
            minecraft.gameSettings.thirdPersonView = previousPerspective;
            changedPerspective = false;
        }

        wasPressed = pressed;
    }
}

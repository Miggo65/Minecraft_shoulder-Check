package com.miggo.shouldercheck;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.lwjgl.glfw.GLFW;

public final class ShoulderCheckClient {
    private static final KeyMapping LOOK_BEHIND = new KeyMapping("key.shouldercheck.look_behind", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_X, "category.shouldercheck");

    private static boolean wasPressed;
    private static boolean changedPerspective;
    private static CameraType previousPerspective = CameraType.FIRST_PERSON;

    private ShoulderCheckClient() {
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(ShoulderCheckClient::registerKeyMappings);
        MinecraftForge.EVENT_BUS.addListener(ShoulderCheckClient::onClientTick);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(LOOK_BEHIND);
    }

    private static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            wasPressed = false;
            changedPerspective = false;
            return;
        }

        boolean pressed = LOOK_BEHIND.isDown();
        if (pressed && !wasPressed) {
            previousPerspective = minecraft.options.getCameraType();
            changedPerspective = previousPerspective != CameraType.THIRD_PERSON_BACK;
            minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
        } else if (!pressed && wasPressed && changedPerspective) {
            minecraft.options.setCameraType(previousPerspective);
            changedPerspective = false;
        }

        wasPressed = pressed;
    }
}

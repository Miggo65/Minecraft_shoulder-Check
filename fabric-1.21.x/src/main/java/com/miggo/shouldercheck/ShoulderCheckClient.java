package com.miggo.shouldercheck;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ShoulderCheckClient implements ClientModInitializer {
    private static final KeyBinding LOOK_BEHIND = KeyBindingHelper.registerKeyBinding(
        new KeyBinding("key.shouldercheck.look_behind", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_X, "category.shouldercheck")
    );

    private static boolean wasPressed;
    private static boolean changedPerspective;
    private static Perspective previousPerspective = Perspective.FIRST_PERSON;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) {
                wasPressed = false;
                changedPerspective = false;
                return;
            }

            boolean pressed = LOOK_BEHIND.isPressed();
            if (pressed && !wasPressed) {
                previousPerspective = client.options.getPerspective();
                changedPerspective = previousPerspective != Perspective.THIRD_PERSON_BACK;
                client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            } else if (!pressed && wasPressed && changedPerspective) {
                client.options.setPerspective(previousPerspective);
                changedPerspective = false;
            }

            wasPressed = pressed;
        });
    }
}

package com.zimberkik.memepanicbutton;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MemePanicButton1214 implements ClientModInitializer {
    public static final String MOD_ID = "memepanicbutton";
    public static KeyBinding panicKey;
    public static MemeOverlay overlayHandler = new MemeOverlay();

    @Override
    public void onInitializeClient() {
        // ИСПРАВЛЕНО: для 1.21.4 категория задается строкой (translation key)
        panicKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.memepanicbutton.panic",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                "category.memepanicbutton.keys"
        ));

        PanicKeyHandler.register();
    }
}
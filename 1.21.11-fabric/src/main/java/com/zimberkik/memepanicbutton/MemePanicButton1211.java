package com.zimberkik.memepanicbutton;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class MemePanicButton1211 implements ClientModInitializer {
    public static final String MOD_ID = "memepanicbutton";
    public static KeyBinding panicKey;
    public static MemeOverlay overlayHandler = new MemeOverlay();

    @Override
    public void onInitializeClient() {
        // Создаем категорию для кнопки
        KeyBinding.Category category = KeyBinding.Category.create(
            Identifier.of(MOD_ID, "keys")
        );

        panicKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.memepanicbutton.panic",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                category
        ));

        PanicKeyHandler.register();
        // Строка MemeOverlay.register() удалена, так как теперь работает через Mixin
    }
}
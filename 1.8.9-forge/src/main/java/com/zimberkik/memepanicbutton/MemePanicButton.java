package com.zimberkik.memepanicbutton;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

@Mod(modid = MemePanicButton.MODID, version = MemePanicButton.VERSION, name = "Meme Panic Button")
public class MemePanicButton {
    public static final String MODID = "memepanicbutton";
    public static final String VERSION = "2.0";
    
    public static KeyBinding panicKey;
    public static MemeOverlay overlayHandler = new MemeOverlay();

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (event.getSide().isClient()) {
            panicKey = new KeyBinding("key.panic", Keyboard.KEY_P, "key.categories.gameplay");
            ClientRegistry.registerKeyBinding(panicKey);
            MinecraftForge.EVENT_BUS.register(new PanicKeyHandler());
            MinecraftForge.EVENT_BUS.register(overlayHandler);
        }
    }
}
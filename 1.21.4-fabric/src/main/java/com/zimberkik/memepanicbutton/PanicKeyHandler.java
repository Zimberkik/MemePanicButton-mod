package com.zimberkik.memepanicbutton;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import java.util.Random;

public class PanicKeyHandler {
    private static final Random random = new Random();
    private static long lastPressTime = 0;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && MemePanicButton1214.panicKey.wasPressed()) {
                long currentTime = System.currentTimeMillis();

                if (currentTime - lastPressTime >= 15000) {
                    lastPressTime = currentTime;
                    int roll = random.nextInt(3);
                    
                    if (roll == 0) {
                        playSound(client, "audio1");
                    } else if (roll == 1) {
                        playSound(client, "audio2");
                    } else {
                        playSound(client, "panic_sound");
                        MemePanicButton1214.overlayHandler.showMeme();
                    }
                }
            }
        });
    }

    private static void playSound(MinecraftClient client, String soundName) {
        Identifier soundId = Identifier.of(MemePanicButton1214.MOD_ID, soundName);
        SoundEvent soundEvent = SoundEvent.of(soundId);
        client.getSoundManager().play(PositionedSoundInstance.master(soundEvent, 1.0F));
    }
}
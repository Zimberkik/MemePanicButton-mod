package com.zimberkik.memepanicbutton;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import java.util.Random;

public class PanicKeyHandler {
    
    private final Random random = new Random();
    private long lastPressTime = 0; // Переменная для хранения времени последнего нажатия

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (MemePanicButton.panicKey.isPressed()) {
            long currentTime = System.currentTimeMillis();
            
            // Проверяем, прошло ли 15000 миллисекунд (15 секунд) с прошлого раза
            if (currentTime - lastPressTime >= 15000) {
                lastPressTime = currentTime; // Запоминаем время нажатия
                
                Minecraft mc = Minecraft.getMinecraft();
                
                if (mc.thePlayer != null) {
                    int roll = random.nextInt(3);
                    String sound = "";
                    
                    if (roll == 0) {
                        sound = "memepanicbutton:audio1";
                    } else if (roll == 1) {
                        sound = "memepanicbutton:audio2";
                    } else {
                        sound = "memepanicbutton:panic_sound";
                        MemePanicButton.overlayHandler.showMeme();
                    }
                    
                    mc.getSoundHandler().playSound(
                        PositionedSoundRecord.create(new ResourceLocation(sound), 1.0F)
                    );
                }
            }
        }
    }
}
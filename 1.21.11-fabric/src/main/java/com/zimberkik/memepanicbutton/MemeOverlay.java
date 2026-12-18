package com.zimberkik.memepanicbutton;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class MemeOverlay {
    private static final Identifier PANIC_IMAGE = Identifier.of(MemePanicButton1211.MOD_ID, "textures/panic.png");
    private long showUntil = 0;

    public void showMeme() {
        this.showUntil = System.currentTimeMillis() + 3000;
    }

    // ИСПРАВЛЕНО: теперь метод public, чтобы Mixin мог его вызвать
    public void render(DrawContext context) {
        if (System.currentTimeMillis() > showUntil) return;

        int width = 128;
        int height = 128;
        
        int x = (context.getScaledWindowWidth() - width) / 2;
        int y = (context.getScaledWindowHeight() - height) / 2;

        context.drawTexture(
            RenderPipelines.GUI_TEXTURED, 
            PANIC_IMAGE, 
            x, y, 
            0, 0, 
            width, height, 
            width, height
        );
    }
}
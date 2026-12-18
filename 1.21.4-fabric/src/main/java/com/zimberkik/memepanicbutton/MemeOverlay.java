package com.zimberkik.memepanicbutton;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public class MemeOverlay {
    private static final Identifier PANIC_IMAGE = Identifier.of(MemePanicButton1214.MOD_ID, "textures/panic.png");
    private long showUntil = 0;

    public void showMeme() {
        this.showUntil = System.currentTimeMillis() + 3000;
    }

    public void render(DrawContext context) {
        if (System.currentTimeMillis() > showUntil) return;

        int width = 128;
        int height = 128;
        
        int x = (context.getScaledWindowWidth() - width) / 2;
        int y = (context.getScaledWindowHeight() - height) / 2;

        // ИСПРАВЛЕНО: добавлен RenderLayer::getGuiTextured для 1.21.4
        context.drawTexture(
            RenderLayer::getGuiTextured,
            PANIC_IMAGE, 
            x, y, 
            0.0F, 0.0F, 
            width, height, 
            width, height
        );
    }
}
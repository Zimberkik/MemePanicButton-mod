package com.zimberkik.memepanicbutton;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class MemeOverlay extends Gui {
    private static final ResourceLocation PANIC_IMAGE = new ResourceLocation("memepanicbutton:textures/panic.png");
    private long showUntil = 0;

    public void showMeme() {
        this.showUntil = System.currentTimeMillis() + 3000;
    }

    // ИСПРАВЛЕНО: Слушаем ALL (самое начало отрисовки HUD), чтобы прицел и хотбар были ПОВЕРХ картинки
    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Pre event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) return;
        if (System.currentTimeMillis() > showUntil) return;

        Minecraft mc = Minecraft.getMinecraft();
        
        // Сохраняем состояние матрицы, чтобы не сломать отрисовку HUD
        GlStateManager.pushMatrix();
        GlStateManager.enableBlend();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(PANIC_IMAGE);
        
        int width = 128;
        int height = 128;
        int x = (event.resolution.getScaledWidth() - width) / 2;
        int y = (event.resolution.getScaledHeight() - height) / 2;
        
        drawModalRectWithCustomSizedTexture(x, y, 0, 0, width, height, width, height);
        
        // Восстанавливаем состояние
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableBlend();
        GlStateManager.popMatrix();
    }
}
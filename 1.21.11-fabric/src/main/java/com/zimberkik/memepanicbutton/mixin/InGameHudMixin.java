package com.zimberkik.memepanicbutton.mixin;

import com.zimberkik.memepanicbutton.MemePanicButton1211;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    // Внедряемся прямо ПЕРЕД отрисовкой прицела
    @Inject(method = "renderCrosshair", at = @At("HEAD"))
    private void drawMemeBeforeCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        MemePanicButton1211.overlayHandler.render(context);
    }
}
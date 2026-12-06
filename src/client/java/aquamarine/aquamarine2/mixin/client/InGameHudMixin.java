package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Crosshair;
import aquamarine.aquamarine2.client.hud.HudManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hides the vanilla sidebar, effect icons and crosshair while Aquamarine draws its own versions. */
@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideSidebar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (HudManager.replacesScoreboard()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideEffects(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (HudManager.replacesEffects()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Crosshair.replacesVanilla()) {
            ci.cancel();
        }
    }
}

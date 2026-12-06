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

/** Hides the vanilla sidebar, effect icons, crosshair and hotbar while Aquamarine draws its own versions. */
@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideSidebar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (HudManager.replacesScoreboard()) {
            ci.cancel();
        }
    }

    /** Our blocks are laid out at the end of the vanilla HUD pass and add their vanilla pieces there. */
    @Inject(method = "render", at = @At("TAIL"))
    private void aquamarine$hudUpdate(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        HudManager.update(net.minecraft.client.MinecraftClient.getInstance(), context);
    }

    @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideHotbar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (HudManager.replacesHotbar()) {
            ci.cancel();
        }
    }

    /** Hearts, hunger, armor, the experience bar and the item name follow our hotbar. */
    @Inject(method = "renderMainHud", at = @At("HEAD"))
    private void aquamarine$shiftBarsStart(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        context.getMatrices().pushMatrix();
        HudManager.fitStatusBars(context);
    }

    @Inject(method = "renderMainHud", at = @At("RETURN"))
    private void aquamarine$shiftBarsEnd(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        context.getMatrices().popMatrix();
    }

    /** The action bar message keeps its distance above the hotbar too. */
    @Inject(method = "renderOverlayMessage", at = @At("HEAD"))
    private void aquamarine$shiftOverlayStart(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        context.getMatrices().pushMatrix();
        HudManager.fitStatusBars(context);
    }

    @Inject(method = "renderOverlayMessage", at = @At("RETURN"))
    private void aquamarine$shiftOverlayEnd(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        context.getMatrices().popMatrix();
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

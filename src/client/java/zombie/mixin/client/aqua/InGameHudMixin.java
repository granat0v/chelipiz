package zombie.mixin.client.aqua;

import zombie.client.module.impl.Hud;
import zombie.client.module.impl.Scoreboard;
import zombie.client.module.impl.visual.Crosshair;
import zombie.client.render.fx.FxOverlay;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideVanillaPotions(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Hud.INSTANCE.isEnabled() && Hud.INSTANCE.showPotions.getValue()) {
            ci.cancel();
        }
    }

    @Inject(
            method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void aquamarine$hideVanillaScoreboard(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Scoreboard.INSTANCE.isEnabled()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderBossBarHud", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideVanillaBossBar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Hud.INSTANCE.isEnabled()
                && Hud.INSTANCE.showIsland.getValue()
                && Hud.INSTANCE.islandBossBar.getValue()) {
            ci.cancel();
        }
    }

    /** Records this frame's screen-space FX (our crosshair, tags, damage numbers) into the overlay canvas. */
    @Inject(method = "render", at = @At("HEAD"))
    private void aquamarine$recordFxOverlay(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        FxOverlay.record(context);
    }

    /** Our crosshair replaces the vanilla one whenever it would actually draw. */
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideVanillaCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        Crosshair active = Crosshair.active();
        if (active != null && active.overlayActive()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideVanillaHotbar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Hud.INSTANCE.isEnabled() && Hud.INSTANCE.showHotbar.getValue()) {
            ci.cancel();
        }
    }
}

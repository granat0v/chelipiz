package zombie.mixin.client.aqua;

import zombie.client.module.impl.Hud;
import zombie.client.module.impl.Scoreboard;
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

    @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hideVanillaHotbar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (Hud.INSTANCE.isEnabled() && Hud.INSTANCE.showHotbar.getValue()) {
            ci.cancel();
        }
    }
}

package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.ui.pvz.PvzSplashRenderer;

/**
 * Replaces the red Mojang loading splash with the animated Plants vs. Zombies themed {@link PvzSplashRenderer}.
 */
@Mixin(SplashOverlay.class)
public abstract class SplashOverlayMixin {
    @Shadow
    @Final
    private MinecraftClient client;
    @Shadow
    private float progress;
    @Shadow
    private long reloadCompleteTime;
    @Shadow
    private long reloadStartTime;
    @Shadow
    @Final
    private boolean reloading;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void zombie$renderPvzSplash(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        long now = Util.getMeasuringTimeMs();
        if (reloading && reloadStartTime == -1L) {
            reloadStartTime = now;
        }
        float out = reloadCompleteTime > -1L ? (now - reloadCompleteTime) / 1000.0f : -1.0f;
        float in = reloadStartTime > -1L ? (now - reloadStartTime) / 500.0f : -1.0f;

        if (out >= 2.0f) {
            PvzSplashRenderer.hide();
            this.client.setOverlay(null);
            ci.cancel();
            return;
        }

        float fade;
        if (out >= 1.0f) {
            fade = 1.0f - MathHelper.clamp(out - 1.0f, 0.0f, 1.0f);
        } else if (reloading) {
            fade = MathHelper.clamp(in, 0.0f, 1.0f);
        } else {
            fade = 1.0f;
        }

        // dark earthy fallback under the Canvas pass so no Mojang red ever flashes before the first UI flush
        if (out < 1.0f) {
            context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(), 0xFF0A140F);
        }

        // make sure the underlying screen is initialized during fade-out
        if (this.client.currentScreen != null && out >= 1.0f) {
            this.client.currentScreen.renderWithTooltip(context, mouseX, mouseY, deltaTicks);
        }

        PvzSplashRenderer.update(progress, fade);
        ci.cancel();
    }
}

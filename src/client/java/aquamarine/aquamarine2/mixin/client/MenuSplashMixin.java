package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop;
import aquamarine.aquamarine2.client.ui.mainmenu.MenuScene;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Overlay;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The resource loading screen (game start, resource pack changes) drawn as our dark room with the logo growing out of
 * its outline and a hairline of progress; when loading ends the menu fades in under it. Ticking and error handling
 * stay vanilla.
 */
@Mixin(SplashOverlay.class)
public abstract class MenuSplashMixin {
    @Shadow
    @Final
    private MinecraftClient client;
    @Shadow
    @Final
    private ResourceReload reload;
    @Shadow
    @Final
    private boolean reloading;
    @Shadow
    private float progress;
    @Shadow
    private long reloadCompleteTime;
    @Shadow
    private long reloadStartTime;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void aquamarine$splash(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        if (!MainMenu.loadersOn() || MenuScene.broken()) {
            return;
        }
        // Keep vanilla's loading renderer active until the initial resource reload has finished. The Canvas pipeline
        // and GUI sprite atlas are not ready before then, so flushing our splash here can crash during startup.
        if (reloadCompleteTime < 0L) {
            return;
        }
        ci.cancel();
        long now = Util.getMeasuringTimeMs();
        if (reloading && reloadStartTime == -1L) {
            reloadStartTime = now;
        }
        float done = reloadCompleteTime > -1L ? (now - reloadCompleteTime) / 1400.0f : -1.0f;
        float start = reloadStartTime > -1L ? (now - reloadStartTime) / 500.0f : -1.0f;
        progress = MathHelper.clamp(progress * 0.95f + reload.getProgress() * 0.050000012f, 0.0f, 1.0f);
        float fadeIn = reloading ? MathHelper.clamp(start, 0f, 1f) : 1f;
        MenuBackdrop.requestSplash(progress, fadeIn, done, !reloading);
        // the screen underneath shows while the splash is not opaque
        boolean under = done >= 0.35f || reloading && start < 1f;
        if (under && client.currentScreen != null) {
            client.currentScreen.renderWithTooltip(context, done >= 0f ? mouseX : 0, done >= 0f ? mouseY : 0, deltaTicks);
        }
        if (done >= 1.0f) {
            client.setOverlay((Overlay) null);
        }
    }
}

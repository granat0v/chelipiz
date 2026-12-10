package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.visual.Crosshair;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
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

    /** The screen-space effects are recorded first, so their item icons sit under the vanilla HUD. */
    /** Under a menu we draw the world is blurred by us, without the HUD (see MenuChrome). */
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void aquamarine$underMenu(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.hidesHud(net.minecraft.client.MinecraftClient.getInstance())) {
            ci.cancel();
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void aquamarine$fxOverlay(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        aquamarine.aquamarine2.client.dev.FxProfiler.begin(aquamarine.aquamarine2.client.dev.FxProfiler.OVERLAY);
        FxOverlay.record(context);
        aquamarine.aquamarine2.client.dev.FxProfiler.end(aquamarine.aquamarine2.client.dev.FxProfiler.OVERLAY);
    }

    /** Our blocks are laid out at the end of the vanilla HUD pass and add their vanilla pieces there. */
    @Inject(method = "render", at = @At("TAIL"))
    private void aquamarine$hudUpdate(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        aquamarine.aquamarine2.client.render.text.VanillaText.captureHud(context);
        HudManager.update(net.minecraft.client.MinecraftClient.getInstance(), context);
    }

    /**
     * The vanilla vignette sits on top of everything the GUI pass draws, our blocks included (they are
     * drawn before it). While the HUD is on it is skipped here and drawn by us under the blocks, with
     * the same strength. The red world border warning (a tinted multiply) stays vanilla.
     */
    @Inject(method = "renderVignetteOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/entity/Entity;)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$vignette(DrawContext context, net.minecraft.entity.Entity camera, CallbackInfo ci) {
        net.minecraft.client.MinecraftClient client = net.minecraft.client.MinecraftClient.getInstance();
        if (!HudManager.shouldRender(client) || client.world == null) {
            return;
        }
        if (camera != null) {
            net.minecraft.world.border.WorldBorder border = client.world.getWorldBorder();
            double distance = border.getDistanceInsideBorder(camera);
            double moving = Math.min(border.getShrinkingSpeed() * border.getWarningTime(),
                    Math.abs(border.getSizeLerpTarget() - border.getSize()));
            if (distance < Math.max(border.getWarningBlocks(), moving)) {
                return;
            }
        }
        float darkness = Math.max(0f, Math.min(1f, ((InGameHud) (Object) this).vignetteDarkness));
        aquamarine.aquamarine2.client.render.AquaRenderer.queueVignette(darkness);
        ci.cancel();
    }

    /** Boss bars move into the island. */
    @Inject(method = "renderBossBarHud", at = @At("HEAD"), cancellable = true)
    private void aquamarine$bossBars(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (HudManager.replacesBossBars()) {
            ci.cancel();
        }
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
        if (Crosshair.active() != null) {
            ci.cancel();
        }
    }
}

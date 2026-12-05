package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.hud.HudRenderer;
import aquamarine.aquamarine2.client.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the vanilla HUD while the ClickGUI is open, draws the custom
 * HUD after the vanilla pass, and suppresses the vanilla scoreboard
 * (the custom sidebar is rendered by {@link HudRenderer} instead).
 */
@Mixin(InGameHud.class)
public class InGameHudMixin {
    private static final String RENDER =
        "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V";

    @Inject(method = RENDER, at = @At("HEAD"), cancellable = true)
    private void aquamarine$onRenderHead(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof ClickGuiScreen) {
            ci.cancel();
        }
    }

    @Inject(method = RENDER, at = @At("TAIL"))
    private void aquamarine$onRenderTail(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof ClickGuiScreen) return;
        if (client.player == null) return;
        HudRenderer.render();
    }

    @Inject(
        method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void aquamarine$onSidebarObjective(DrawContext context, ScoreboardObjective objective, CallbackInfo ci) {
        var hud = ModuleManager.hud();
        if (hud == null || hud.scoreboard.get()) ci.cancel();
    }

    @Inject(
        method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void aquamarine$onSidebarTick(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        var hud = ModuleManager.hud();
        if (hud == null || hud.scoreboard.get()) ci.cancel();
    }
}

package aquamarine.aquamarine2.mixin;

import aquamarine.aquamarine2.Aquamarine2Client;
import aquamarine.aquamarine2.hud.HudManager;
import aquamarine.aquamarine2.render.ShapeBatch;
import aquamarine.aquamarine2.util.GLState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Drives the custom HUD and replaces the vanilla scoreboard sidebar. */
@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    @Unique
    private static final GLState aquamarine$state = new GLState();
    @Unique
    private static ShapeBatch aquamarine$batch;
    @Unique
    private static boolean aquamarine$logged;
    @Unique
    private static boolean aquamarine$frameLogged;

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("TAIL"))
    private void aquamarine$renderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        Aquamarine2Client mod = Aquamarine2Client.get();
        if (mod == null || !mod.ready) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null && client.world == null) return;

        if (!aquamarine$frameLogged) {
            aquamarine$frameLogged = true;
            System.out.println("[aquamarine2] HUD frame #1");
        }

        boolean haveState = false;
        try {
            mod.ensureFonts();

            // finish MC's buffered geometry so our GL pass sees a complete frame
            try {
                client.getBufferBuilders().getEntityVertexConsumers().draw();
            } catch (Throwable ignored) {
            }

            int w = client.getWindow().getFramebufferWidth();
            int h = client.getWindow().getFramebufferHeight();

            aquamarine$state.save();
            haveState = true;
            if (aquamarine$batch == null) aquamarine$batch = new ShapeBatch();
            aquamarine$batch.begin(w, h);
            long now = System.currentTimeMillis();
            float time = now / 1000f;
            mod.hud().render(aquamarine$batch, mod.fonts(), mod.themes().current(), w, h, time);
            aquamarine$batch.end();
        } catch (Throwable t) {
            if (!aquamarine$logged) {
                aquamarine$logged = true;
                System.err.println("[aquamarine2] HUD render failed:");
                t.printStackTrace();
            }
            try { context.drawText(client.textRenderer,
                    "[aquamarine2] HUD error: " + t, 8, 30, 0xFFFF5555, false); } catch (Throwable ignored) {}
        } finally {
            if (haveState) {
                try {
                    aquamarine$state.restore();
                } catch (Throwable ignored) {
                }
            }
            try {
                if (aquamarine$batch != null) aquamarine$batch.end();
            } catch (Throwable ignored) {
            }
        }
    }

    @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$replaceSidebar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        Aquamarine2Client mod = Aquamarine2Client.get();
        if (mod == null || !mod.ready) return;
        HudManager hud = mod.hud();
        if (mod.config().customScoreboard && hud.scoreboard.enabled) {
            ci.cancel();
        }
    }
}

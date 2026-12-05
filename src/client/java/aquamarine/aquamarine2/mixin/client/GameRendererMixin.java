package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.hud.HudEditorScreen;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.modules.VisualModules;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void aquamarine$applyZoomFov(Camera camera, float tickProgress, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        if (Aquamarine2Client.INSTANCE != null) {
            cir.setReturnValue(Aquamarine2Client.INSTANCE.modules().zoom.applyFov(cir.getReturnValue()));
        }
    }

    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onHurtCam(MatrixStack matrices, float tickProgress, CallbackInfo ci) {
        if (Aquamarine2Client.INSTANCE == null) return;
        VisualModules.NoHurtCamModule nhc = Aquamarine2Client.INSTANCE.modules().noHurtCam;
        if (nhc.isEnabled() && nhc.factor.get() <= 1.0) {
            ci.cancel();
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void aquamarine$renderCustomShaderPipeline(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        Aquamarine2Client app = Aquamarine2Client.INSTANCE;
        if (app == null || client == null) return;

        Window window = client.getWindow();
        Framebuffer mainFb = client.getFramebuffer();
        if (window == null || mainFb == null) return;

        GpuTexture colorAttachment = mainFb.getColorAttachment();
        if (!(colorAttachment instanceof GlTexture glTex)) {
            return;
        }
        int mainColorTexId = ((GlTextureAccessor) glTex).aquamarine$getGlId();
        if (mainColorTexId <= 0) {
            return;
        }

        int fbW = window.getFramebufferWidth();
        int fbH = window.getFramebufferHeight();
        int scaledW = window.getScaledWidth();
        int scaledH = window.getScaledHeight();
        if (fbW <= 0 || fbH <= 0 || scaledW <= 0 || scaledH <= 0) {
            return;
        }

        ClientTheme theme = app.themes().getActiveTheme();
        VisualStyleSettings style = app.themes().style();

        boolean inWorld = (client.world != null && client.player != null);
        boolean clickGuiOpen = (client.currentScreen instanceof ClickGuiScreen);
        boolean hudEditorOpen = (client.currentScreen instanceof HudEditorScreen);

        if (!inWorld && !clickGuiOpen && !hudEditorOpen) {
            return;
        }

        RenderEngine r = RenderEngine.INSTANCE;
        boolean needBlur = style.blurEnabled && (clickGuiOpen || hudEditorOpen || inWorld);
        if (!r.beginFrame(needBlur, style.blurRadius)) {
            return;
        }
        try {
            float dt = r.deltaSeconds();
            app.modules().onRenderFrame(dt);

            if (inWorld && !hudEditorOpen && !client.options.hudHidden) {
                app.hud().renderInGameHud(r, theme, style, dt, false);
            }

            if (hudEditorOpen && client.currentScreen instanceof HudEditorScreen editor) {
                editor.renderCustom(r, theme, style, dt);
            } else if (clickGuiOpen && client.currentScreen instanceof ClickGuiScreen gui) {
                gui.renderCustom(r, theme, style, dt);
            }

            NotificationManager.INSTANCE.render(r, theme, style, dt);
        } finally {
            r.endFrame();
        }
    }
}

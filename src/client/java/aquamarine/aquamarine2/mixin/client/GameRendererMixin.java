package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.render.BlurRenderer;
import aquamarine.aquamarine2.client.theme.Style;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Composites the progressive blur over the world right after it finishes
 * rendering — the GUI itself draws on top of that, so it stays crisp.
 */
@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("TAIL"))
    private void aquamarine$blurWorld(RenderTickCounter counter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.getFramebuffer() == null) return;

        float fade = ClickGuiScreen.openFraction();
        if (fade <= 0.002f) return;

        var gui = ModuleManager.clickGui();
        if (gui != null && !gui.blur.get()) return;

        BlurRenderer.render(Style.blurStrength(), fade);
    }
}

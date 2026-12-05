package aquamarine.aquamarine2.client.mixin;

import aquamarine.aquamarine2.client.gui.HudRenderer;
import aquamarine.aquamarine2.client.mixininterface.IGameRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method = "render", at = @At("TAIL"))
    private void onRender(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        IGameRenderer gameRenderer = (IGameRenderer) client.gameRenderer;
        gameRenderer.aq$flushGuiState();

        context.createNewRootLayer();

        HudRenderer.INSTANCE.render(client);

        context.createNewRootLayer();
    }
}

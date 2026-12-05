package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.module.HudModule;
import aquamarine.aquamarine2.client.module.ScoreboardModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Suppresses the vanilla sidebar scoreboard when Aquamarine's custom shader Scoreboard is active.
 */
@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$hideVanillaScoreboard(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        Aquamarine aq = Aquamarine.peek();
        if (aq == null || !aq.isInitialized()) return;
        HudModule hud = aq.modules().get(HudModule.class);
        ScoreboardModule sb = aq.modules().get(ScoreboardModule.class);
        if (hud != null && hud.enabled && sb != null && sb.enabled && sb.hideVanilla.get()) {
            ci.cancel();
        }
    }
}

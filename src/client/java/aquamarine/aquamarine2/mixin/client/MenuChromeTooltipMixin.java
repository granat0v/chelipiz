package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Tooltips of the menus we draw get our panel (see {@link MenuChrome#tooltip}). */
@Mixin(TooltipBackgroundRenderer.class)
public abstract class MenuChromeTooltipMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private static void aquamarine$tooltip(DrawContext context, int x, int y, int width, int height, Identifier texture,
                                           CallbackInfo ci) {
        if (MenuChrome.tooltip(x, y, width, height)) {
            ci.cancel();
        }
    }
}

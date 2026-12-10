package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.TextGuiElementRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The text of the menus we draw goes to our renderer (see {@link MenuChrome#text}). */
@Mixin(GuiRenderState.class)
public abstract class MenuChromeTextMixin {
    @Inject(method = "addText", at = @At("HEAD"), cancellable = true)
    private void aquamarine$text(TextGuiElementRenderState state, CallbackInfo ci) {
        if (MenuChrome.active() && state.backgroundColor == 0
                && MenuChrome.text(state.textRenderer, state.orderedText, state.matrix, state.x, state.y,
                state.color, state.clipBounds)) {
            ci.cancel();
        }
    }
}

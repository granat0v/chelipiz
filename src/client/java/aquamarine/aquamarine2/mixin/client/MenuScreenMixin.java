package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.mainmenu.Loader;
import aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Menu backdrop and loading screens: the panorama of the vanilla menus becomes our dark room (without the blur that
 * would smear it), and the loading screens are drawn by {@link Loader} while the vanilla ones keep their logic.
 */
@Mixin(Screen.class)
public abstract class MenuScreenMixin {
    @Inject(method = "renderWithTooltip", at = @At("HEAD"), cancellable = true)
    private void aquamarine$loader(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        aquamarine.aquamarine2.client.ui.menu.MenuChrome.beginScreen((Screen) (Object) this);
        if (Loader.intercept((Screen) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "renderPanoramaBackground", at = @At("HEAD"), cancellable = true)
    private void aquamarine$room(DrawContext context, float deltaTicks, CallbackInfo ci) {
        if (MenuBackdrop.replacePanorama()) {
            ci.cancel();
        }
    }

    @Inject(method = "applyBlur", at = @At("HEAD"), cancellable = true)
    private void aquamarine$noBlur(DrawContext context, CallbackInfo ci) {
        if (MinecraftClient.getInstance().world == null && MenuBackdrop.roomThisFrame()
                || aquamarine.aquamarine2.client.ui.menu.MenuChrome.active()) {
            ci.cancel();
        }
    }

    /** The in-game darkening of menus we draw is ours (see MenuChrome). */
    @Inject(method = "renderInGameBackground", at = @At("HEAD"), cancellable = true)
    private void aquamarine$noDarkening(DrawContext context, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.active()) {
            ci.cancel();
        }
    }
}

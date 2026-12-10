package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Records every widget of a menu we draw, as it is drawn (see {@link MenuChrome}). */
@Mixin(ClickableWidget.class)
public abstract class MenuChromeWidgetMixin {
    @Shadow
    protected float alpha;

    @Inject(method = "render", at = @At("HEAD"))
    private void aquamarine$chromeStart(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        if (MenuChrome.active()) {
            MenuChrome.widgetStart((ClickableWidget) (Object) this);
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void aquamarine$chromeEnd(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        if (MenuChrome.active()) {
            Object self = this;
            MenuChrome.widgetEnd((ClickableWidget) self, alpha, self instanceof MenuChrome.ScrollInfo s ? s : null);
        }
    }
}

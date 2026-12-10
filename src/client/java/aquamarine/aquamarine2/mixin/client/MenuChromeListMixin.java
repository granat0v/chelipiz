package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.gui.widget.Widget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Rows of the lists of a menu we draw: the selection box and the row under the cursor (see {@link MenuChrome}). */
@Mixin(EntryListWidget.class)
public abstract class MenuChromeListMixin {
    @Inject(method = "drawSelectionHighlight", at = @At("HEAD"), cancellable = true)
    private void aquamarine$selection(DrawContext context, @Coerce Widget entry, int color, CallbackInfo ci) {
        if (MenuChrome.active()) {
            MenuChrome.selection(entry, entry.getX(), entry.getY(), entry.getWidth(), entry.getHeight(), color == -1);
            ci.cancel();
        }
    }

    @Inject(method = "renderEntry", at = @At("HEAD"))
    private void aquamarine$row(DrawContext context, int mouseX, int mouseY, float delta, @Coerce Widget entry, CallbackInfo ci) {
        if (MenuChrome.active() && entry instanceof Element e && e.isMouseOver(mouseX, mouseY)
                && context.scissorContains(mouseX, mouseY)) {
            MenuChrome.hoverRow((EntryListWidget<?>) (Object) this, entry, entry.getX(), entry.getY(), entry.getWidth(), entry.getHeight());
        }
    }
}

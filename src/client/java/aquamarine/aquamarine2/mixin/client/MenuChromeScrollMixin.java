package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.widget.ScrollableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/** Lets {@link MenuChrome} draw the scroll bar of any scrollable widget. */
@Mixin(ScrollableWidget.class)
public abstract class MenuChromeScrollMixin implements MenuChrome.ScrollInfo {
    @Shadow
    private boolean scrollbarDragged;

    @Shadow
    protected abstract boolean overflows();

    @Shadow
    protected abstract int getScrollbarX();

    @Shadow
    protected abstract int getScrollbarThumbY();

    @Shadow
    protected abstract int getScrollbarThumbHeight();

    @Override
    public boolean aquamarine$overflows() {
        return overflows();
    }

    @Override
    public int aquamarine$scrollbarX() {
        return getScrollbarX();
    }

    @Override
    public int aquamarine$thumbY() {
        return getScrollbarThumbY();
    }

    @Override
    public int aquamarine$thumbHeight() {
        return getScrollbarThumbHeight();
    }

    @Override
    public boolean aquamarine$dragging() {
        return scrollbarDragged;
    }
}

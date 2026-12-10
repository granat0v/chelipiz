package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.menu.MenuChrome;
import net.minecraft.client.gui.widget.SliderWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/** The value of a slider, for {@link MenuChrome}. */
@Mixin(SliderWidget.class)
public abstract class MenuChromeSliderMixin implements MenuChrome.SliderValue {
    @Shadow
    protected double value;

    @Override
    public float aquamarine$value() {
        return (float) value;
    }
}

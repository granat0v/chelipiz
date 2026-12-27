package zombie.mixin.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.ui.menu.AltManagerScreen;

/** Adds an AltManager button to the top-left corner of the vanilla main menu. */
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen implements AltManagerScreen.Refreshable {
    @Unique
    private ButtonWidget zombie$altButton;

    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void zombie$addAltButton(CallbackInfo ci) {
        int maxW = Math.max(92, Math.min(200, this.width / 3));
        zombie$altButton = AltManagerScreen.createMenuButton(this, this.textRenderer, 8, 8, maxW, true);
        this.addDrawableChild(zombie$altButton);
    }

    @Override
    public void zombie$refreshAltButton() {
        int maxW = Math.max(92, Math.min(200, this.width / 3));
        AltManagerScreen.refreshMenuButton(zombie$altButton, this.textRenderer, maxW, true);
    }
}

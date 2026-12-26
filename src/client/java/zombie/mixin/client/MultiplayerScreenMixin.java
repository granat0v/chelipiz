package zombie.mixin.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.ui.menu.AltManagerScreen;

/** Adds a compact AltManager button to the header of the multiplayer server list. */
@Mixin(MultiplayerScreen.class)
public abstract class MultiplayerScreenMixin extends Screen implements AltManagerScreen.Refreshable {
    @Unique
    private ButtonWidget zombie$altButton;

    protected MultiplayerScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void zombie$addAltButton(CallbackInfo ci) {
        int maxW = Math.max(76, Math.min(104, this.width / 2 - 72));
        zombie$altButton = AltManagerScreen.createMenuButton(this, this.textRenderer, 8, 6, maxW, false);
        this.addDrawableChild(zombie$altButton);
    }

    @Override
    public void zombie$refreshAltButton() {
        int maxW = Math.max(76, Math.min(104, this.width / 2 - 72));
        AltManagerScreen.refreshMenuButton(zombie$altButton, this.textRenderer, maxW, false);
    }
}

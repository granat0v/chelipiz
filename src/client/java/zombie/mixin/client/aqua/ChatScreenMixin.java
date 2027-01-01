package zombie.mixin.client.aqua;

import zombie.client.aqua.hud.HudManager;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin extends Screen {
    protected ChatScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onChatMouseClicked(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
        if (HudManager.INSTANCE.handleMouseClick(click.x(), click.y(), click.button())) {
            cir.setReturnValue(true);
        }
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (HudManager.INSTANCE.handleMouseDrag(click.x(), click.y(), this.width, this.height)) {
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (HudManager.INSTANCE.handleMouseRelease()) {
            return true;
        }
        return super.mouseReleased(click);
    }

    // ChatScreen already defines mouseScrolled (chat history), so this must be
    // an injected HEAD handler rather than a plain override.
    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onChatMouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount, CallbackInfoReturnable<Boolean> cir) {
        if (HudManager.INSTANCE.handleMouseScrolled(mouseX, mouseY, verticalAmount)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "removed", at = @At("HEAD"))
    private void aquamarine$onChatRemoved(CallbackInfo ci) {
        HudManager.INSTANCE.handleMouseRelease();
    }
}

package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.hud.HudManager;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The vanilla chat lines give way to the Aquamarine chat block, in game and with the chat open. */
@Mixin(ChatHud.class)
public abstract class ChatHudMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$hide(DrawContext context, TextRenderer textRenderer, int ticks, int mouseX, int mouseY,
                                 boolean focused, boolean insertion, CallbackInfo ci) {
        if (HudManager.replacesChat()) {
            ci.cancel();
        }
    }

    /** Clicks go to the lines of the Aquamarine chat, not to the hidden vanilla ones. */
    @Inject(method = "render(Lnet/minecraft/client/font/DrawnTextConsumer;IIZ)V", at = @At("HEAD"), cancellable = true)
    private void aquamarine$noClicks(net.minecraft.client.font.DrawnTextConsumer consumer, int height, int ticks,
                                     boolean focused, CallbackInfo ci) {
        if (HudManager.replacesChat()) {
            ci.cancel();
        }
    }
}

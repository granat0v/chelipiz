package zombie.mixin.client;

import zombie.client.hud.HudEditor;
import zombie.client.hud.HudManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Style;
import zombie.client.render.AquaRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Lets the HUD editor take clicks and scrolling over HUD blocks while the chat is open. */
@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
    @Inject(method = "mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at = @At("HEAD"), cancellable = true)
    private void zombie$hudClick(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
        if (click.button() == 0 && HudManager.replacesChat()) {
            Style style = HudManager.CHAT.styleAt(AquaRenderer.fromGuiScaled(click.x()), AquaRenderer.fromGuiScaled(click.y()));
            if (style != null && ((ChatScreenAccessor) this).zombie$handleClick(style, MinecraftClient.getInstance().isShiftPressed())) {
                cir.setReturnValue(true);
                return;
            }
        }
        if (HudEditor.CHAT.chatClick(AquaRenderer.fromGuiScaled(click.x()), AquaRenderer.fromGuiScaled(click.y()), click.button())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
    private void zombie$hudCursor(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (HudManager.replacesChat()) {
            Style style = HudManager.CHAT.styleAt(AquaRenderer.fromGuiScaled(mouseX), AquaRenderer.fromGuiScaled(mouseY));
            if (style != null) {
                if (style.getHoverEvent() != null) {
                    context.drawHoverEvent(MinecraftClient.getInstance().textRenderer, style, mouseX, mouseY);
                }
                if (style.getClickEvent() != null) {
                    context.setCursor(StandardCursors.POINTING_HAND);
                }
            }
        }
        if (HudEditor.CHAT.cursor() != StandardCursors.ARROW) {
            context.setCursor(HudEditor.CHAT.cursor());
        }
    }

    @Inject(method = "keyPressed(Lnet/minecraft/client/input/KeyInput;)Z", at = @At("HEAD"), cancellable = true)
    private void zombie$hudKey(KeyInput input, CallbackInfoReturnable<Boolean> cir) {
        if (HudEditor.CHAT.panelOpen() && HudEditor.CHAT.keyPressed(input.key())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mouseScrolled(DDDD)Z", at = @At("HEAD"), cancellable = true)
    private void zombie$hudScroll(double x, double y, double horizontal, double vertical, CallbackInfoReturnable<Boolean> cir) {
        if (HudEditor.CHAT.scroll(AquaRenderer.fromGuiScaled(x), AquaRenderer.fromGuiScaled(y), vertical)) {
            cir.setReturnValue(true);
            return;
        }
        if (HudManager.replacesChat() && HudManager.CHAT.scroll(AquaRenderer.fromGuiScaled(x), AquaRenderer.fromGuiScaled(y), vertical)) {
            cir.setReturnValue(true);
        }
    }
}

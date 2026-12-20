package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.render.UiLayer;

/**
 * Calm matte-obsidian styling for vanilla {@link PressableWidget} controls on Options / Language screens.
 */
@Mixin(PressableWidget.class)
public abstract class PvzPressableWidgetMixin extends ClickableWidget {
    private PvzPressableWidgetMixin(int x, int y, int width, int height, Text message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void zombie$pvzButton(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen == null
                || mc.currentScreen instanceof UiLayer
                || mc.currentScreen instanceof ChatScreen
                || mc.currentScreen instanceof HandledScreen<?>) {
            return;
        }
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();
        boolean active = this.active;
        boolean hovered = this.isHovered() && active;

        int border = !active ? 0x18FFFFFF : (hovered ? 0xCC4BE8B5 : 0x26FFFFFF);
        int bg = !active ? 0x660B1011 : (hovered ? 0xC8142725 : 0xA40E1416);

        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, border);
        context.fill(x, y, x + w, y + h, bg);

        TextRenderer tr = mc.textRenderer;
        Text msg = getMessage();
        int tw = tr.getWidth(msg);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 8) / 2;
        int txtCol = !active ? 0xFF5D6C6B : (hovered ? 0xFFF2FFFB : 0xFFD6E2DF);
        context.drawText(tr, msg, tx, ty, txtCol, false);
        ci.cancel();
    }
}

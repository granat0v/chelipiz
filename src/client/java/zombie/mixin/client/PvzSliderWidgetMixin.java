package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.render.UiLayer;

/**
 * Restyles vanilla {@link SliderWidget} tracks into sleek dark-graphite glass controls matching {@code ClickGui}.
 */
@Mixin(SliderWidget.class)
public abstract class PvzSliderWidgetMixin extends ClickableWidget {
    @Shadow
    protected double value;

    private PvzSliderWidgetMixin(int x, int y, int width, int height, Text message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void zombie$pvzSlider(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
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

        int border = hovered ? 0xD456E2B8 : 0x3CAAD1C2;
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, border);
        context.fillGradient(x, y, x + w, y + h, 0xB8121A17, 0xAE0D1311);

        double clamped = Math.max(0.0, Math.min(1.0, this.value));
        int fillW = (int) Math.round(clamped * w);
        if (fillW > 0) {
            context.fillGradient(x, y, x + fillW, y + h, hovered ? 0x5A56E2B8 : 0x4256E2B8, 0x2656E2B8);
        }
        context.fill(x + 2, y, x + w - 2, y + 1, hovered ? 0x28FFFFFF : 0x12FFFFFF);

        int knobW = 6;
        int kx = x + (int) Math.round(clamped * (w - knobW));
        context.fill(kx, y + 1, kx + knobW, y + h - 1, hovered ? 0xFF7CF4D0 : 0xFF56E2B8);

        TextRenderer tr = mc.textRenderer;
        Text msg = getMessage();
        int tw = tr.getWidth(msg);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 8) / 2;
        context.drawText(tr, msg, tx, ty, !active ? 0xFF66756F : (hovered ? 0xFFFFFFFF : 0xFFDCE8E2), false);
        ci.cancel();
    }
}

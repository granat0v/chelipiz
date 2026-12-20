package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.render.UiLayer;

/**
 * Restyles vanilla {@link SliderWidget} controls into calm dark-emerald tracks matching the redesigned PvZ dialogs.
 */
@Mixin(SliderWidget.class)
public abstract class PvzSliderWidgetMixin extends ClickableWidget {
    @Shadow
    protected double value;

    @Unique
    private static final Style ZOMBIE$PVZ_STYLE = Style.EMPTY.withFont(
            new StyleSpriteSource.Font(Identifier.of("zombie", "pvz")));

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

        int border = hovered ? 0xFF66E842 : 0xFF4D6B48;
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, border);
        context.fillGradient(x, y, x + w, y + h, 0xFF172019, 0xFF1D281F);

        double clamped = Math.max(0.0, Math.min(1.0, this.value));
        int fillW = (int) Math.round(clamped * w);
        if (fillW > 0) {
            context.fillGradient(x, y, x + fillW, y + h, 0xFF3E782B, 0xFF2B561E);
        }

        int knobW = 8;
        int kx = x + (int) Math.round(clamped * (w - knobW));
        context.fill(kx - 1, y, kx + knobW + 1, y + h, 0xFF141D15);
        context.fillGradient(kx, y + 1, kx + knobW, y + h - 1,
                hovered ? 0xFF8EF24E : 0xFF66C93E, hovered ? 0xFF56B828 : 0xFF3F8F20);

        Text styled = getMessage().copy().styled(s -> s.withParent(ZOMBIE$PVZ_STYLE));
        TextRenderer tr = mc.textRenderer;
        int tw = tr.getWidth(styled);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 9) / 2;
        context.drawText(tr, styled, tx, ty, !active ? 0xFF7B877C : (hovered ? 0xFFFFEE88 : 0xFFF4F1E5), true);
        ci.cancel();
    }
}

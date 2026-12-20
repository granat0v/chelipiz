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
 * Restyles vanilla {@link SliderWidget} controls (FOV, volume, graphics sliders) into recessed granite tracks with
 * a carved stone handle and the unified {@code Balsamiq Sans Bold} font.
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

        // recessed dark slate trough
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, 0xFF1B1E24);
        context.fillGradient(x, y, x + w, y + h, 0xFF28303B, 0xFF343D4B);
        context.fill(x, y, x + w, y + 1, 0xFF1A2029);
        context.fill(x, y + h - 1, x + w, y + h, 0x448E9BAC);

        // beveled granite knob
        int knobW = 9;
        double clamped = Math.max(0.0, Math.min(1.0, this.value));
        int kx = x + (int) Math.round(clamped * (w - knobW));
        int kTop = !active ? 0xFF666E79 : (hovered ? 0xFFA5B2C2 : 0xFF8C97A7);
        int kBot = !active ? 0xFF4E5560 : (hovered ? 0xFF7B8797 : 0xFF697383);
        context.fill(kx - 1, y, kx + knobW + 1, y + h, 0xFF1B1E24);
        context.fillGradient(kx, y + 1, kx + knobW, y + h - 1, kTop, kBot);
        context.fill(kx, y + 1, kx + knobW, y + 2, hovered ? 0xCCFFF6CC : 0x88CFD9E6);

        Text styled = getMessage().copy().styled(s -> s.withParent(ZOMBIE$PVZ_STYLE));
        TextRenderer tr = mc.textRenderer;
        int tw = tr.getWidth(styled);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 9) / 2;
        int textCol = !active ? 0xFFA0A8B3 : (hovered ? 0xFFFFF39C : 0xFFECF1F7);
        context.drawText(tr, styled, tx, ty, textCol, true);
        ci.cancel();
    }
}

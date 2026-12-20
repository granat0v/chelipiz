package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.render.UiLayer;

/**
 * Restyles vanilla {@link PressableWidget} buttons on Options / Create World / Disconnected / Connect / Language
 * sub-screens into unified beveled granite slabs with the same {@code Balsamiq Sans Bold} font as the PvZ menus.
 */
@Mixin(PressableWidget.class)
public abstract class PvzPressableWidgetMixin extends ClickableWidget {
    @Unique
    private static final Style ZOMBIE$PVZ_STYLE = Style.EMPTY.withFont(
            new StyleSpriteSource.Font(Identifier.of("zombie", "pvz")));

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

        int outline = 0xFF1B1E24;
        int faceTop = !active ? 0xFF666E79 : (hovered ? 0xFFA2AFBF : 0xFF8C97A7);
        int faceBot = !active ? 0xFF4F5660 : (hovered ? 0xFF7B8797 : 0xFF697383);
        int bevelHi = !active ? 0x44A8B0BC : (hovered ? 0xAAFFF6CC : 0x77CFD9E6);
        int bevelLo = !active ? 0x66292E36 : 0x77353D4A;

        context.fill(x - 1, y + 1, x + w + 1, y + h + 2, outline);
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, outline);
        context.fillGradient(x, y, x + w, y + h, faceTop, faceBot);
        context.fill(x, y, x + w, y + 2, bevelHi);
        context.fill(x, y, x + 2, y + h - 1, bevelHi);
        context.fill(x, y + h - 2, x + w, y + h, bevelLo);
        context.fill(x + w - 2, y + 1, x + w, y + h, bevelLo);

        Text styled = getMessage().copy().styled(s -> s.withParent(ZOMBIE$PVZ_STYLE));
        TextRenderer tr = mc.textRenderer;
        int tw = tr.getWidth(styled);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 9) / 2;
        if (!active) {
            context.drawText(tr, styled, tx, ty, 0xFF2D333B, false);
        } else if (hovered) {
            context.drawText(tr, styled, tx, ty, 0xFFFFF39C, true);
        } else {
            context.drawText(tr, styled, tx, ty, 0xFF1A1E25, false);
        }
        ci.cancel();
    }
}

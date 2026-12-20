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
 * Restyles vanilla {@link PressableWidget} buttons on Options / Create World / Language sub-screens
 * into clean, calm slate-emerald slabs matching the redesigned PvZ dialogs and {@code Balsamiq Sans Bold}.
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

        int border = !active ? 0xFF344036 : (hovered ? 0xFF66E842 : 0xFF4D6B48);
        int faceTop = !active ? 0xFF232B24 : (hovered ? 0xFF3E5241 : 0xFF2D3A30);
        int faceBot = !active ? 0xFF1B211C : (hovered ? 0xFF2D3C2F : 0xFF222C24);

        context.fill(x - 1, y + 1, x + w + 1, y + h + 2, 0x88081009);
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, border);
        context.fillGradient(x, y, x + w, y + h, faceTop, faceBot);
        if (active) {
            context.fill(x, y, x + w, y + 1, hovered ? 0x55D9FFBA : 0x22FFFFFF);
        }

        Text styled = getMessage().copy().styled(s -> s.withParent(ZOMBIE$PVZ_STYLE));
        TextRenderer tr = mc.textRenderer;
        int tw = tr.getWidth(styled);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 9) / 2;
        int txtCol = !active ? 0xFF7B877C : (hovered ? 0xFFFFEE88 : 0xFFF4F1E5);
        context.drawText(tr, styled, tx, ty, txtCol, active);
        ci.cancel();
    }
}

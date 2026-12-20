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
 * Restyles vanilla {@link PressableWidget} buttons on Options / Language / Pause screens
 * into crisp translucent dark-graphite slabs matching the native {@code ClickGui}.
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

        int border = !active ? 0x20AAD1C2 : (hovered ? 0xD456E2B8 : 0x3CAAD1C2);
        int bgTop = !active ? 0x77121917 : (hovered ? 0xD821332C : 0xB817211E);
        int bgBot = !active ? 0x770E1412 : (hovered ? 0xCC16241F : 0xAE111815);

        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, border);
        context.fillGradient(x, y, x + w, y + h, bgTop, bgBot);
        if (active) {
            context.fill(x + 2, y, x + w - 2, y + 1, hovered ? 0x38FFFFFF : 0x16FFFFFF);
            if (hovered) {
                context.fill(x, y + 3, x + 2, y + h - 3, 0xFF56E2B8);
            }
        }

        TextRenderer tr = mc.textRenderer;
        Text msg = getMessage();
        int tw = tr.getWidth(msg);
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 8) / 2;
        int txtCol = !active ? 0xFF66756F : (hovered ? 0xFFFFFFFF : 0xFFDCE8E2);
        context.drawText(tr, msg, tx, ty, txtCol, false);
        ci.cancel();
    }
}

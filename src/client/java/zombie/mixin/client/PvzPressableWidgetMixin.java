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
 * Restyles vanilla {@link PressableWidget} buttons on Options / Create World / Disconnected / Connect / Language
 * sub-screens into classic beveled bluish-gray stone slabs matching original Plants vs. Zombies 1 dialogs.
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

        int outline = 0xFF1B1E24;
        int faceTop = !active ? 0xFF5D646F : (hovered ? 0xFFA2AFBF : 0xFF8C97A7);
        int faceBot = !active ? 0xFF474D57 : (hovered ? 0xFF7B8797 : 0xFF697383);
        int bevelHi = !active ? 0x55A8B0BC : (hovered ? 0xAAFFF6CC : 0x88CFD9E6);
        int bevelLo = !active ? 0x77292E36 : 0x88353D4A;

        // chunky outer ink outline + 1px carved bottom lip
        context.fill(x - 1, y + 1, x + w + 1, y + h + 2, outline);
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, outline);
        // main granite slab body
        context.fillGradient(x, y, x + w, y + h, faceTop, faceBot);
        // raised 2px stone chamfer: bright top/left edges, dark bottom/right edges
        context.fill(x, y, x + w, y + 2, bevelHi);
        context.fill(x, y, x + 2, y + h - 1, bevelHi);
        context.fill(x, y + h - 2, x + w, y + h, bevelLo);
        context.fill(x + w - 2, y + 1, x + w, y + h, bevelLo);
        // subtle recessed inner seam (classic PvZ stone frame feel)
        if (w > 12 && h > 10) {
            context.fill(x + 3, y + 3, x + w - 3, y + 4, 0x331B1E24);
            context.fill(x + 3, y + h - 4, x + w - 3, y + h - 3, 0x22FFFFFF);
        }

        // centered crisp label: carved dark ink at rest, warm PvZ cream-yellow on hover
        TextRenderer tr = mc.textRenderer;
        int textColor = !active ? 0xFF333840 : (hovered ? 0xFFFFF39C : 0xFF1A1E25);
        boolean shadow = !active || hovered;
        int tw = tr.getWidth(getMessage());
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 8) / 2;
        if (!active) {
            context.drawText(tr, getMessage(), tx, ty, 0xFF343A43, false);
        } else if (hovered) {
            context.drawText(tr, getMessage(), tx, ty, textColor, true);
        } else {
            context.drawText(tr, getMessage(), tx, ty + 1, 0x44FFFFFF, false);
            context.drawText(tr, getMessage(), tx, ty, textColor, false);
        }
        ci.cancel();
    }
}

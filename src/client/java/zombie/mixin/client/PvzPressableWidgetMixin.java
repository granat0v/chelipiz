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
 * sub-screens into carved stone-and-moss PvZ slabs so every menu shares one cohesive style without breaking layout.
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

        int outline = 0xFF16130F;
        int top = !active ? 0xFF393F3C : (hovered ? 0xFF6B9953 : 0xFF6A7770);
        int bot = !active ? 0xFF222725 : (hovered ? 0xFF2F5E21 : 0xFF333B36);
        int rim = !active ? 0xFF565E5A : (hovered ? 0xFF9BFF68 : 0xFFB5C4B2);

        // outer carved stone border + shadow
        context.fill(x - 1, y + 1, x + w + 1, y + h + 2, outline);
        context.fill(x - 1, y - 1, x + w + 1, y + h + 1, outline);
        // top-to-bottom stone gradient
        context.fillGradient(x, y, x + w, y + h, top, bot);
        // inner highlight bevel
        context.fill(x + 1, y + 1, x + w - 1, y + 2, (0x66 << 24) | (rim & 0xFFFFFF));
        context.fill(x + 1, y + h - 3, x + w - 1, y + h, active ? 0xCC3B8724 : 0x44202824);

        // crisp centered label
        TextRenderer tr = mc.textRenderer;
        int textColor = !active ? 0xFF8C948E : (hovered ? 0xFFE9FFD8 : 0xFFF6F1DE);
        int tw = tr.getWidth(getMessage());
        int tx = x + (w - tw) / 2;
        int ty = y + (h - 8) / 2;
        context.drawText(tr, getMessage(), tx, ty, textColor, true);
        ci.cancel();
    }
}

package zombie.client.ui.menu;

import zombie.client.aqua.hud.HudManager;
import zombie.client.aqua.render.ColorUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Full-screen live HUD layout editor: drag panels with physical tilt & center-snap guides,
 * right-click to toggle panel headers, hover any panel to see contextual controls, ESC to return.
 */
public final class HudEditorScreen extends Screen {
    private final Screen parent;

    public HudEditorScreen(Screen parent) {
        super(Text.literal("HUD Editor"));
        this.parent = parent;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Keep game world crisp so frosted glass blur previews accurately
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.fill(0, 0, this.width, this.height, ColorUtil.withAlphaFloat(0xFF04070D, 0.20f));

        if (this.client != null) {
            HudManager.INSTANCE.renderAll(context, this.client, deltaTicks, true, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (HudManager.INSTANCE.handleMouseClick(click.x(), click.y(), click.button())) {
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (HudManager.INSTANCE.handleMouseDrag(click.x(), click.y(), this.width, this.height)) {
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (HudManager.INSTANCE.handleMouseRelease()) {
            return true;
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (HudManager.INSTANCE.handleMouseScrolled(mouseX, mouseY, verticalAmount)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_ESCAPE) {
            HudManager.INSTANCE.handleMouseRelease();
            if (this.client != null) {
                this.client.setScreen(parent);
            }
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void removed() {
        HudManager.INSTANCE.handleMouseRelease();
    }
}

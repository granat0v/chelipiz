package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.ModuleManager;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.gui.theme.ThemeManager;
import aquamarine.aquamarine2.client.modules.hud.HudElement;
import aquamarine.aquamarine2.client.modules.misc.InterfaceModule;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * Renders and manages HUD elements, including a drag-to-position editor mode.
 */
public class HudRenderer {
    public static final HudRenderer INSTANCE = new HudRenderer();

    private boolean editorMode = false;
    private HudElement dragElement;
    private double dragOffX, dragOffY;
    private double mouseX, mouseY;
    private double lastFrame = System.currentTimeMillis();

    private HudRenderer() {}

    public boolean isEditorMode() {
        return editorMode;
    }

    public void setEditorMode(boolean editorMode) {
        this.editorMode = editorMode;
    }

    public void toggleEditorMode() {
        editorMode = !editorMode;
    }

    public void render(MinecraftClient mc) {
        if (!Fonts.isReady()) return; // atlas not baked yet (or failed to load)

        InterfaceModule im = InterfaceModule.get();
        if (im != null && im.hideHudInGui.value && mc.currentScreen instanceof ClickGui) {
            return;
        }

        long now = System.currentTimeMillis();
        double delta = Math.min(50, now - lastFrame) / 1000.0;
        lastFrame = now;
        if (delta <= 0) delta = 1.0 / 60.0;

        Theme t = ThemeManager.get().current;
        Renderer2D r = Renderer2D.INSTANCE;

        r.begin();

        List<Module> huds = ModuleManager.byCategory(aquamarine.aquamarine2.client.core.Category.HUD);
        for (Module m : huds) {
            if (!(m instanceof HudElement e)) continue;

            e.vis.update(delta);

            double a = e.vis.value();
            if (a < 0.01) continue;

            double scale = e.scale.value * (0.7 + 0.3 * a);
            r.setAlpha(a);

            e.render(r, scale);
        }

        // Editor overlays
        if (editorMode) {
            for (Module m : huds) {
                if (!(m instanceof HudElement e)) continue;
                if (e.vis.value() < 0.01) continue;

                double scale = e.scale.value;
                double w = e.width(scale);
                double h = e.height(scale);

                boolean hovered = mouseX >= e.x && mouseX <= e.x + w && mouseY >= e.y && mouseY <= e.y + h;
                r.border(e.x - 2, e.y - 2, w + 4, h + 4, 4,
                    hovered ? 1.6 : 1, hovered ? new Color(t.accent.r, t.accent.g, t.accent.b, 230) : new Color(255, 255, 255, 60));
            }
        }

        r.render(null);
        r.setAlpha(1);
    }

    public void mouseMoved(double x, double y) {
        mouseX = x;
        mouseY = y;
    }

    public boolean mouseClicked(double x, double y, int button) {
        if (!editorMode || button != 0) return false;

        for (Module m : ModuleManager.byCategory(aquamarine.aquamarine2.client.core.Category.HUD)) {
            if (!(m instanceof HudElement e)) continue;

            double scale = e.scale.value;
            double w = e.width(scale);
            double h = e.height(scale);

            if (x >= e.x && x <= e.x + w && y >= e.y && y <= e.y + h) {
                dragElement = e;
                dragOffX = x - e.x;
                dragOffY = y - e.y;
                return true;
            }
        }
        return false;
    }

    public boolean mouseDragged(double x, double y) {
        if (dragElement == null) return false;
        dragElement.x = Math.max(0, x - dragOffX);
        dragElement.y = Math.max(0, y - dragOffY);
        return true;
    }

    public void mouseReleased() {
        dragElement = null;
    }
}

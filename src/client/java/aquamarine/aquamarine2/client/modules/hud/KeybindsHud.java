package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.ModuleManager;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * List of bound keys with the bound module name.
 */
public class KeybindsHud extends HudElement {
    private static KeybindsHud instance;

    public final Setting.Bool showState = add(new Setting.Bool("Статус модуля", true));

    public KeybindsHud() {
        super(Category.HUD, "Keybinds", "Список биндов");
        instance = this;
    }

    public static KeybindsHud get() {
        return instance;
    }

    private record Bind(String key, Module module) {}

    private List<Bind> binds() {
        List<Bind> out = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (m.key != GLFW.GLFW_KEY_UNKNOWN && m.key > 0) {
                out.add(new Bind(keyName(m.key), m));
            }
        }
        return out;
    }

    private String keyName(int key) {
        if (key >= GLFW.GLFW_KEY_A && key <= GLFW.GLFW_KEY_Z) return String.valueOf((char) ('A' + key - GLFW.GLFW_KEY_A));
        if (key >= GLFW.GLFW_KEY_0 && key <= GLFW.GLFW_KEY_9) return String.valueOf((char) ('0' + key - GLFW.GLFW_KEY_0));
        return switch (key) {
            case GLFW.GLFW_KEY_LEFT_SHIFT, GLFW.GLFW_KEY_RIGHT_SHIFT -> "Shift";
            case GLFW.GLFW_KEY_LEFT_CONTROL, GLFW.GLFW_KEY_RIGHT_CONTROL -> "Ctrl";
            case GLFW.GLFW_KEY_LEFT_ALT, GLFW.GLFW_KEY_RIGHT_ALT -> "Alt";
            case GLFW.GLFW_KEY_LEFT_SUPER, GLFW.GLFW_KEY_RIGHT_SUPER -> "Super";
            case GLFW.GLFW_KEY_SPACE -> "Space";
            case GLFW.GLFW_KEY_TAB -> "Tab";
            case GLFW.GLFW_KEY_GRAVE_ACCENT -> "`";
            case GLFW.GLFW_KEY_MINUS -> "-";
            case GLFW.GLFW_KEY_EQUAL -> "=";
            case GLFW.GLFW_KEY_LEFT_BRACKET -> "[";
            case GLFW.GLFW_KEY_RIGHT_BRACKET -> "]";
            case GLFW.GLFW_KEY_SEMICOLON -> ";";
            case GLFW.GLFW_KEY_APOSTROPHE -> "'";
            case GLFW.GLFW_KEY_COMMA -> ",";
            case GLFW.GLFW_KEY_PERIOD -> ".";
            case GLFW.GLFW_KEY_SLASH -> "/";
            case GLFW.GLFW_KEY_BACKSLASH -> "\\";
            default -> "[" + key + "]";
        };
    }

    @Override
    public double width(double scale) {
        var keyJob = Fonts.semiJob(11 * scale);
        var nameJob = Fonts.mainJob(11 * scale);
        double w = 0;
        for (Bind b : binds()) {
            double row = 16 * scale + keyJob.width(b.key) + nameJob.width(b.module.name);
            w = Math.max(w, row);
        }
        return w + 14 * scale;
    }

    @Override
    public double height(double scale) {
        int n = binds().size();
        if (n == 0) return 14 * scale;
        return n * 14 * scale + 8 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        Theme t = theme();
        var keyJob = Fonts.semiJob(11 * scale);
        var nameJob = Fonts.mainJob(11 * scale);

        List<Bind> binds = binds();
        double w = width(scale);
        double h = height(scale);

        if (binds.isEmpty()) return;

        panel(r, scale, x, y, w, h);

        double ty = y + 5 * scale;
        double tx = x + 7 * scale;

        for (Bind b : binds) {
            Color kc = b.module.isEnabled()
                ? new Color(t.accent.r, t.accent.g, t.accent.b, 255)
                : t.text;
            r.text(keyJob, b.key, tx, ty, kc, false);
            r.text(nameJob, b.module.name, tx + keyJob.width(b.key) + 6 * scale, ty + 0.5 * scale,
                showState.value ? t.textSecondary : t.text, false);
            ty += 14 * scale;
        }
    }
}

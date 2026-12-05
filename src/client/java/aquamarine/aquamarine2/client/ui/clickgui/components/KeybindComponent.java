package aquamarine.aquamarine2.client.ui.clickgui.components;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import org.lwjgl.glfw.GLFW;

public final class KeybindComponent implements Component {

    private final KeybindSetting setting;
    private final Anim listenAnim = new Anim(0f);

    public KeybindComponent(KeybindSetting setting) {
        this.setting = setting;
    }

    @Override
    public float height() {
        return 24f * Aquamarine.get().themes().settings().fontScale;
    }

    @Override
    public void render(float x, float y, float w, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;
        float h = height();

        listenAnim.setTarget(setting.listening ? 1f : 0f);
        float ls = listenAnim.update(ts.animSpeed * 1.4f);

        p.draw(setting.name, x, y + (h - p.height(0.86f * fs)) * 0.5f, 0.86f * fs, Color.mulAlpha(t.text2, alpha));

        String kn = setting.listening ? "Press key..." : setting.keyName();
        float bw = Math.max(44f * fs, s.width(kn, 0.82f * fs) + 14f * fs);
        float bh = 16f * fs;
        float bx = x + w - bw;
        float by = y + (h - bh) * 0.5f;

        int bg = Color.lerp(t.surface, Color.withAlpha(tm.accent(), 68), ls);
        int border = Color.lerp(t.border, tm.accent(), ls);
        if (ts.glow && ls > 0.02f) {
            Renderer.glow(bx, by, bw, bh, 4.5f, ts.glowRadius * 0.5f, Color.mulAlpha(tm.accent(), 0.35f * ls * alpha));
        }
        Renderer.roundRectBorder(bx, by, bw, bh, 4.5f, Color.mulAlpha(bg, alpha), 1f, Color.mulAlpha(border, alpha));

        int txtCol = Color.lerp(t.text, tm.accent(), ls);
        s.drawCentered(kn, bx + bw * 0.5f, by + (bh - s.height(0.82f * fs)) * 0.5f, 0.82f * fs, Color.mulAlpha(txtCol, alpha));
    }

    @Override
    public boolean mouseClicked(float x, float y, float w, double mx, double my, int button) {
        if (Maths.inBounds(mx, my, x, y, w, height())) {
            if (button == 0) {
                setting.listening = !setting.listening;
                return true;
            } else if (button == 1) {
                setting.key = GLFW.GLFW_KEY_UNKNOWN;
                setting.listening = false;
                Aquamarine.get().config().markDirty();
                return true;
            }
        } else if (setting.listening) {
            setting.listening = false;
        }
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode) {
        if (!setting.listening) return false;
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_BACKSPACE) {
            setting.key = GLFW.GLFW_KEY_UNKNOWN;
        } else {
            setting.key = keyCode;
        }
        setting.listening = false;
        Aquamarine.get().config().markDirty();
        return true;
    }
}

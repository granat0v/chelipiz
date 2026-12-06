package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BooleanSetting;
import aquamarine.aquamarine2.client.module.setting.ButtonSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.KeybindSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.module.setting.SliderSetting;
import aquamarine.aquamarine2.client.render.Font;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Render2D;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.util.Util;

/** Renders + handles input for every setting type. */
public final class SettingComponent {
    private SettingComponent() {
    }

    // drag state
    static SliderSetting dragSlider;
    static Module dragModule;
    static ColorSetting dragColor;
    static Module dragColorModule;
    static int dragChannel;
    static float dragX;
    static float dragW;
    // keybind capture
    static KeybindSetting capturing;
    static Module capturingModule;

    public static boolean isCapturing() {
        return capturing != null;
    }

    /** Returns true if the key was consumed by keybind capture. */
    public static boolean keyPressed(int key) {
        if (capturing == null) return false;
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) {
            capturing = null;
            capturingModule = null;
            return true;
        }
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_DELETE || key == org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE) {
            capturing.code = org.lwjgl.glfw.GLFW.GLFW_KEY_UNKNOWN;
        } else {
            capturing.code = key;
        }
        capturingModule.saveSetting(capturing);
        capturing = null;
        capturingModule = null;
        return true;
    }

    public static float render(Module m, Setting s, float x, float y, float w, float mx, float my, Theme theme) {
        Font f = Fonts.MAIN;
        if (s instanceof BooleanSetting b) {
            float h = 22f;
            f.draw(b.name, x, y + h / 2f - f.height(10f) / 2f, 10f, theme.text);
            float sw = 30f, sh = 16f;
            float sx = x + w - sw, sy = y + (h - sh) / 2f;
            boolean hover = Util.inRect(mx, my, sx, sy, sw, sh);
            int track = b.value ? theme.accent : Util.alpha(theme.panelAlt, 1f);
            Render2D.roundedRect(sx, sy, sw, sh, sh / 2f, hover ? Util.lerpColor(track, 0xFFFFFFFF, 0.12f) : track);
            float knobX = sx + (b.value ? sw - sh + 2f : 2f);
            Render2D.circle(sx + sh / 2f + (b.value ? sw - sh : 0f), sy + sh / 2f, sh / 2f - 2.5f, 0xFFF4F8FA);
            return h;
        }
        if (s instanceof SliderSetting sl) {
            float h = 30f;
            f.draw(sl.name, x, y, 10f, theme.text);
            String val = sl.display();
            f.draw(val, x + w - f.measure(val, 9f), y, 9f, theme.accent, false, true);
            float ty = y + 18f;
            float trackH = 4f;
            boolean hover = Util.inRect(mx, my, x, ty - 4f, w, trackH + 8f);
            Render2D.roundedRect(x, ty, w, trackH, trackH / 2f, Util.alpha(theme.panelAlt, 1f));
            float frac = sl.fraction();
            if (frac > 0.01f) Render2D.roundedRect(x, ty, Math.max(trackH, w * frac), trackH, trackH / 2f, theme.accent);
            float knobR = (dragSlider == sl || hover) ? 7f : 5.5f;
            Render2D.circle(x + w * frac, ty + trackH / 2f, knobR, theme.text);
            Render2D.circle(x + w * frac, ty + trackH / 2f, knobR - 2f, theme.accent);
            return h;
        }
        if (s instanceof ModeSetting mode) {
            float h = 22f;
            f.draw(mode.name, x, y + h / 2f - f.height(10f) / 2f, 10f, theme.text);
            String val = mode.get();
            float pw = f.measure(val, 9f) + 20f;
            float px = x + w - pw, py = y + 2f;
            boolean hover = Util.inRect(mx, my, px, py, pw, h - 4f);
            Render2D.roundedRect(px, py, pw, h - 4f, 5f, hover ? Util.alpha(theme.accent, 0.25f) : Util.alpha(theme.panelAlt, 1f));
            f.draw(val, px + 10f, py + (h - 4f) / 2f - f.height(9f) / 2f, 9f, theme.accent, true);
            return h;
        }
        if (s instanceof ColorSetting col) {
            float h = 66f;
            f.draw(col.name, x, y, 10f, theme.text);
            f.draw(Util.hex(col.value), x + w - f.measure(Util.hex(col.value), 9f), y, 9f, theme.textDim, false, true);
            float sw = 26f;
            Render2D.roundedRect(x, y + 16f, sw, sw, 6f, col.value);
            Render2D.roundedOutline(x, y + 16f, sw, sw, 6f, 1f, Util.alpha(0xFFFFFFFF, 0.15f));
            String[] labels = {"R", "G", "B"};
            int[] comps = {Util.red(col.value), Util.green(col.value), Util.blue(col.value)};
            for (int i = 0; i < 3; i++) {
                float sy = y + 16f + i * 13f;
                f.draw(labels[i], x + sw + 8f, sy + 2f, 8f, theme.textDim);
                float tx = x + sw + 22f;
                float tw = w - (sw + 22f);
                Render2D.roundedRect(tx, sy + 3f, tw, 4f, 2f, Util.alpha(theme.panelAlt, 1f));
                float frac = comps[i] / 255f;
                if (frac > 0.01f) Render2D.roundedRect(tx, sy + 3f, Math.max(4f, tw * frac), 4f, 2f, col.value);
            }
            return h;
        }
        if (s instanceof KeybindSetting kb) {
            float h = 22f;
            f.draw(kb.name, x, y + h / 2f - f.height(10f) / 2f, 10f, theme.text);
            String label = (capturing == kb) ? "..." : kb.display();
            float pw = Math.max(52f, f.measure(label, 9f) + 20f);
            float px = x + w - pw, py = y + 2f;
            boolean active = capturing == kb;
            Render2D.roundedRect(px, py, pw, h - 4f, 5f, active ? Util.alpha(theme.accent, 0.35f) : Util.alpha(theme.panelAlt, 1f));
            f.draw(label, px + pw / 2f - f.measure(label, 9f) / 2f, py + (h - 4f) / 2f - f.height(9f) / 2f, 9f, active ? theme.text : theme.accent, true);
            return h;
        }
        if (s instanceof ButtonSetting btn) {
            float h = 24f;
            boolean hover = Util.inRect(mx, my, x, y, w, h);
            Render2D.roundedRect(x, y, w, h, 6f, hover ? Util.alpha(theme.accent, 0.3f) : Util.alpha(theme.panelAlt, 1f));
            f.drawCentered(btn.name, x + w / 2f, y + h / 2f - f.height(10f) / 2f, 10f, theme.accent, true);
            return h;
        }
        return s.height();
    }

    public static boolean mouseClicked(Module m, Setting s, float x, float y, float w, float mx, float my, int button, Theme theme) {
        if (s instanceof BooleanSetting b) {
            float sw = 30f, sh = 16f;
            float sx = x + w - sw, sy = y + (22f - sh) / 2f;
            if (Util.inRect(mx, my, sx, sy, sw, sh)) {
                b.value = !b.value;
                m.saveSetting(b);
                return true;
            }
        } else if (s instanceof SliderSetting sl) {
            float ty = y + 18f;
            if (Util.inRect(mx, my, x, ty - 5f, w, 14f)) {
                dragSlider = sl;
                dragModule = m;
                dragX = x;
                dragW = w;
                updateSlider(sl, x, w, mx);
                return true;
            }
        } else if (s instanceof ModeSetting mode) {
            Font f = Fonts.MAIN;
            float pw = f.measure(mode.get(), 9f) + 20f;
            float px = x + w - pw;
            if (Util.inRect(mx, my, px, y + 2f, pw, 18f)) {
                if (button == 1) mode.index = (mode.index - 1 + mode.options.length) % mode.options.length;
                else mode.cycle();
                m.saveSetting(mode);
                return true;
            }
        } else if (s instanceof ColorSetting col) {
            float sw = 26f;
            if (Util.inRect(mx, my, x, y + 16f, sw, sw)) {
                // cycle through a small palette on click
                int[] palette = {0xFF3ED6D2, 0xFF2E9BFF, 0xFF4FE3A5, 0xFFFFC94D, 0xFFFF5C8A, 0xFF9B6DFF, 0xFFFF5C5C, 0xFFF2F6F8};
                int next = palette[0];
                for (int i = 0; i < palette.length; i++) {
                    if (palette[i] == col.value) {
                        next = palette[(i + 1) % palette.length];
                        break;
                    }
                }
                col.value = next;
                m.saveSetting(col);
                return true;
            }
            for (int i = 0; i < 3; i++) {
                float sy = y + 16f + i * 13f;
                float tx = x + sw + 22f;
                float tw = w - (sw + 22f);
                if (Util.inRect(mx, my, tx, sy, tw, 10f)) {
                    dragColor = col;
                    dragColorModule = m;
                    dragChannel = i;
                    dragX = tx;
                    dragW = tw;
                    updateColor(col, tx, tw, mx);
                    return true;
                }
            }
        } else if (s instanceof KeybindSetting kb) {
            Font f = Fonts.MAIN;
            String label = kb.display();
            float pw = Math.max(52f, f.measure(label, 9f) + 20f);
            float px = x + w - pw;
            if (Util.inRect(mx, my, px, y + 2f, pw, 18f)) {
                capturing = kb;
                capturingModule = m;
                return true;
            }
        } else if (s instanceof ButtonSetting btn) {
            if (Util.inRect(mx, my, x, y, w, 24f)) {
                btn.action.run();
                return true;
            }
        }
        return false;
    }

    public static boolean mouseDragged(Module m, Setting s, float x, float y, float w, float mx, float my) {
        if (dragSlider == s) {
            updateSlider((SliderSetting) s, dragX, dragW, mx);
            return true;
        }
        if (dragColor == s) {
            updateColor((ColorSetting) s, dragX, dragW, mx);
            return true;
        }
        return false;
    }

    public static void mouseReleased() {
        if (dragSlider != null && dragModule != null) dragModule.saveSetting(dragSlider);
        if (dragColor != null && dragColorModule != null) dragColorModule.saveSetting(dragColor);
        dragSlider = null;
        dragModule = null;
        dragColor = null;
        dragColorModule = null;
    }

    private static void updateSlider(SliderSetting sl, float x, float w, float mx) {
        float frac = Util.clamp((mx - x) / w, 0f, 1f);
        sl.set(sl.min + frac * (sl.max - sl.min));
    }

    private static void updateColor(ColorSetting col, float tx, float tw, float mx) {
        float frac = Util.clamp((mx - tx) / tw, 0f, 1f);
        int v = Math.round(frac * 255f);
        int r = Util.red(col.value), g = Util.green(col.value), b = Util.blue(col.value);
        if (dragChannel == 0) r = v;
        else if (dragChannel == 1) g = v;
        else b = v;
        col.value = Util.rgb(r, g, b);
    }
}

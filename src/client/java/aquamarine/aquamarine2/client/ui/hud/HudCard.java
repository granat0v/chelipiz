package aquamarine.aquamarine2.client.ui.hud;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.RollingCounter;

import java.util.List;

/**
 * Shared HUD card renderer with unified panel chrome (soft SDF shadow, frosted blur,
 * slightly darker toned header, subtle neon wave outline & filaments without fill)
 * and optional RollingCounter slots so numeric HUD cards never shake or resize.
 */
public final class HudCard {

    public record Line(String label, String value, boolean accentValue, RollingCounter counter) {
        public Line(String label, String value, boolean accentValue) {
            this(label, value, accentValue, null);
        }
        public static Line plain(String text) {
            return new Line(null, text, false, null);
        }
        public static Line plainCounter(String text, RollingCounter counter) {
            return new Line(null, text, false, counter);
        }
        public static Line kv(String label, String value) {
            return new Line(label, value, true, null);
        }
        public static Line kvCounter(String label, String value, RollingCounter counter) {
            return new Line(label, value, true, counter);
        }
    }

    public static float[] measure(String title, List<Line> lines) {
        ThemeSettings ts = Aquamarine.get().themes().settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float padX = 9f;
        float padY = 6f;
        float headerH = title != null ? 19f * fs : 0f;
        float lineH = s.height(0.95f * fs) + 3.5f;

        float maxW = title != null ? p.width(title, 0.92f * fs) + padX * 2f + 12f : 0f;
        for (Line l : lines) {
            float valW = l.counter != null
                    ? l.counter.width(s, l.value, 0.95f * fs)
                    : s.width(l.value, 0.95f * fs);
            float w = (l.label != null ? p.width(l.label, 0.90f * fs) + 10f : 0f) + valW + padX * 2f;
            if (w > maxW) maxW = w;
        }
        float totalH = headerH + padY * 2f + lines.size() * lineH - (lines.isEmpty() ? 0f : 3.5f);
        return new float[]{Math.ceil(maxW) == maxW ? maxW : (float) Math.ceil(maxW), (float) Math.ceil(totalH)};
    }

    public static void draw(float x, float y, float w, float h, String title, List<Line> lines, float alpha) {
        if (alpha <= 0.01f) return;
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float rad = ts.cornerRadius;
        float headerH = title != null ? 19f * fs : 0f;

        Renderer.panelChrome(x, y, w, h, rad, headerH, alpha, ts.hudBlur, 0.78f);

        if (title != null) {
            float dotY = y + headerH * 0.5f;
            Renderer.circle(x + 8.5f, dotY, 2.2f, Color.mulAlpha(tm.accent(), alpha));
            float titleScale = 0.90f * fs;
            p.draw(title, x + 15f, y + (headerH - p.height(titleScale)) * 0.5f,
                   titleScale, Color.mulAlpha(t.text, alpha));
        }

        float padX = 9f;
        float padY = 6f;
        float lineH = s.height(0.95f * fs) + 3.5f;
        float cy = y + headerH + padY;

        for (Line l : lines) {
            int valCol = Color.mulAlpha(l.accentValue ? tm.accent() : t.text, alpha);
            if (l.label != null) {
                p.draw(l.label, x + padX, cy, 0.90f * fs, Color.mulAlpha(t.text2, alpha));
                if (l.counter != null) {
                    float vw = l.counter.width(s, l.value, 0.95f * fs);
                    l.counter.draw(s, l.value, x + w - padX - vw, cy, 0.95f * fs, valCol, 14f);
                } else {
                    float vw = s.width(l.value, 0.95f * fs);
                    s.draw(l.value, x + w - padX - vw, cy, 0.95f * fs, valCol);
                }
            } else {
                if (l.counter != null) {
                    l.counter.draw(s, l.value, x + padX, cy, 0.95f * fs, valCol, 14f);
                } else {
                    s.draw(l.value, x + padX, cy, 0.95f * fs, valCol);
                }
            }
            cy += lineH;
        }
    }
}

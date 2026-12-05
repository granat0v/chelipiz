package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.Setting;
import aquamarine.aquamarine2.client.api.settings.*;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.ui.clickgui.components.*;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;

import java.util.ArrayList;
import java.util.List;

/**
 * Individual module panel inside the ClickGUI grid:
 * Features a slightly darker toned header, shader neon wave filaments + outline (zero fill),
 * smooth glowing toggle switch, and animated expandable settings body.
 */
public final class ModuleCard {

    public final Module module;
    private final List<Component> components = new ArrayList<>();
    private boolean expanded = false;
    private final Anim openAnim = new Anim(0f);
    private final Anim enableAnim;
    private final Anim hoverAnim = new Anim(0f);

    private float lastX, lastY, lastW;

    public ModuleCard(Module module) {
        this.module = module;
        this.enableAnim = new Anim(module.enabled ? 1f : 0f);
        for (Setting s : module.getSettings()) {
            if (s instanceof BooleanSetting b) components.add(new BooleanComponent(b));
            else if (s instanceof NumberSetting n) components.add(new NumberComponent(n));
            else if (s instanceof ModeSetting m) components.add(new ModeComponent(m));
            else if (s instanceof ColorSetting c) components.add(new ColorComponent(c));
            else if (s instanceof KeybindSetting k) components.add(new KeybindComponent(k));
        }
    }

    public float headerHeight() {
        float fs = Aquamarine.get().themes().settings().fontScale;
        return (!module.description.isEmpty() ? 34f : 28f) * fs;
    }

    private float bodyFullHeight() {
        if (components.isEmpty()) return 0f;
        float fs = Aquamarine.get().themes().settings().fontScale;
        float sum = 10f * fs;
        for (Component c : components) sum += c.height() + 3f * fs;
        return sum;
    }

    public float currentHeight() {
        float speed = Aquamarine.get().themes().settings().animSpeed * 1.3f;
        openAnim.setTarget(expanded && !components.isEmpty() ? 1f : 0f);
        float open = openAnim.update(speed);
        return headerHeight() + bodyFullHeight() * open;
    }

    public void render(float x, float y, float w, double mx, double my, float alpha) {
        this.lastX = x;
        this.lastY = y;
        this.lastW = w;

        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float headH = headerHeight();
        float bodyH = bodyFullHeight();
        float open = openAnim.value();
        float totalH = headH + bodyH * open;

        boolean hov = Maths.inBounds(mx, my, x, y, w, headH);
        hoverAnim.setTarget(hov ? 1f : 0f);
        float hv = hoverAnim.update(ts.animSpeed * 1.4f);

        enableAnim.setTarget(module.enabled ? 1f : 0f);
        float en = enableAnim.update(ts.animSpeed * 1.35f);

        float rad = Math.max(4f, ts.cornerRadius * 0.85f);
        float neonBoost = 0.55f + en * 0.45f + hv * 0.20f;

        // Card chrome: soft shadow, slightly darker toned header, shader neon waves & outline (zero fill)
        Renderer.panelChrome(x, y, w, totalH, rad, open > 0.02f ? headH : 0f, alpha, false, neonBoost);

        if (open <= 0.02f) {
            // Subtle darker tone across collapsed card header
            int headTint = Color.mulAlpha(tm.headerBg(), alpha * (0.45f + hv * 0.25f));
            Renderer.roundRect(x, y, w, headH, rad, headTint);
        }

        // Left status indicator dot
        int dotCol = Color.lerp(t.text2, tm.accent(), en);
        float dotX = x + 10.5f * fs;
        float dotY = y + (!module.description.isEmpty() ? 12.5f : headH * 0.5f / fs) * fs;
        if (ts.glow && en > 0.03f) {
            Renderer.glow(dotX - 3f, dotY - 3f, 6f, 6f, 3f, 6.5f, Color.mulAlpha(tm.accent(), 0.45f * en * alpha));
        }
        Renderer.circle(dotX, dotY, 2.3f * fs, Color.mulAlpha(dotCol, alpha));

        // Module Title & subtle description
        float textX = x + 18.5f * fs;
        float titleY = !module.description.isEmpty()
                ? y + 6.5f * fs
                : y + (headH - p.height(0.96f * fs)) * 0.5f;
        int titleCol = Color.mulAlpha(Color.lerp(t.text, 0xFFFFFFFF, en * 0.35f), alpha);
        p.draw(module.name, textX, titleY, 0.96f * fs, titleCol);

        if (!module.description.isEmpty()) {
            float maxDescW = w - 68f * fs;
            String trimmed = p.trimToWidth(module.description, maxDescW, 0.76f * fs);
            p.draw(trimmed, textX, y + 19.2f * fs, 0.76f * fs, Color.mulAlpha(t.text2, alpha * 0.78f));
        }

        // Toggle switch on right
        float sw = 30f * fs;
        float sh = 15f * fs;
        float sx = x + w - sw - (!components.isEmpty() ? 22f * fs : 10f * fs);
        float sy = y + (headH - sh) * 0.5f;

        int swBg = Color.lerp(t.surface, tm.accent(), en);
        if (ts.glow && en > 0.02f) {
            Renderer.glow(sx, sy, sw, sh, sh * 0.5f, ts.glowRadius * 0.55f,
                          Color.mulAlpha(tm.accent(), 0.38f * ts.glowIntensity * en * alpha));
        }
        Renderer.roundRectBorder(sx, sy, sw, sh, sh * 0.5f,
                                 Color.mulAlpha(swBg, alpha), 1f, Color.mulAlpha(t.border, alpha));
        float knobX = sx + sh * 0.5f + en * (sw - sh);
        Renderer.circle(knobX, sy + sh * 0.5f, sh * 0.5f - 2.3f * fs, Color.mulAlpha(0xFFFFFFFF, alpha));

        // Settings expand chevron
        if (!components.isEmpty()) {
            float cx = x + w - 11f * fs;
            float cy = y + headH * 0.5f;
            float dy = (open - 0.5f) * 3.2f * fs;
            int chevCol = Color.mulAlpha(Color.lerp(t.text2, tm.accent(), open), alpha);
            Renderer.line(cx - 3.2f * fs, cy - dy, cx, cy + dy, 1.35f, chevCol);
            Renderer.line(cx, cy + dy, cx + 3.2f * fs, cy - dy, 1.35f, chevCol);
        }

        // Expandable Settings Body
        if (open > 0.02f && !components.isEmpty()) {
            Renderer.pushScissor(x + 1f, y + headH, w - 2f, bodyH * open);
            float cy = y + headH + 5.5f * fs;
            float padX = 10f * fs;
            float innerW = w - padX * 2f;
            float innerAlpha = alpha * open;
            for (Component c : components) {
                c.render(x + padX, cy, innerW, mx, my, innerAlpha);
                cy += c.height() + 3f * fs;
            }
            Renderer.popScissor();
        }
    }

    public boolean mouseClicked(double mx, double my, int button) {
        float headH = headerHeight();
        float fs = Aquamarine.get().themes().settings().fontScale;
        if (Maths.inBounds(mx, my, lastX, lastY, lastW, headH)) {
            boolean onChevron = !components.isEmpty() && mx >= lastX + lastW - 22f * fs;
            if (button == 1 || (button == 0 && onChevron)) {
                if (!components.isEmpty()) expanded = !expanded;
                return true;
            }
            if (button == 0) {
                module.toggle();
                Aquamarine.get().config().markDirty();
                return true;
            }
        }
        if (expanded && openAnim.value() > 0.5f) {
            float cy = lastY + headH + 5.5f * fs;
            float padX = 10f * fs;
            float innerW = lastW - padX * 2f;
            for (Component c : components) {
                float ch = c.height();
                if (c.mouseClicked(lastX + padX, cy, innerW, mx, my, button)) {
                    return true;
                }
                cy += ch + 3f * fs;
            }
        }
        return false;
    }

    public void mouseDragged(double mx, double my) {
        if (!expanded) return;
        for (Component c : components) c.mouseDragged(mx, my);
    }

    public void mouseReleased(double mx, double my, int button) {
        for (Component c : components) c.mouseReleased(mx, my, button);
    }

    public boolean keyPressed(int keyCode) {
        if (!expanded) return false;
        for (Component c : components) {
            if (c.keyPressed(keyCode)) return true;
        }
        return false;
    }
}

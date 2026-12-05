package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clean animated Active Modules list (ArrayList) with smooth slide-in/out and accent edge bar.
 */
public final class ActiveModulesModule extends HudElement {

    public final BooleanSetting hideHudCategory = new BooleanSetting("Hide HUD Modules", true);
    public final BooleanSetting accentBar = new BooleanSetting("Accent Edge Bar", true);

    private final Map<Module, Anim> slideAnims = new HashMap<>();
    private final List<Module> sorted = new ArrayList<>();

    public ActiveModulesModule() {
        super("ActiveModules", Anchor.TOP_RIGHT, "Animated list of active client modules");
        addSetting(hideHudCategory);
        addSetting(accentBar);
        enabled = true;
    }

    @Override
    public void measure() {
        ThemeSettings ts = Aquamarine.get().themes().settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        float fs = ts.fontScale;

        sorted.clear();
        for (Module m : Aquamarine.get().modules().all()) {
            if (m == this || m instanceof ClickGuiModule) continue;
            if (hideHudCategory.get() && (m.category == Category.HUD || m instanceof HudModule || m instanceof BlurModule)) {
                continue;
            }
            Anim a = slideAnims.computeIfAbsent(m, k -> new Anim(m.enabled ? 1f : 0f));
            a.setTarget(m.enabled ? 1f : 0f);
            float v = a.update(ts.animSpeed * 1.25f);
            if (v > 0.02f) sorted.add(m);
        }

        if (sorted.isEmpty()) {
            width = 0f;
            height = 0f;
            return;
        }

        sorted.sort(Comparator.comparingDouble((Module m) -> -p.width(m.name, 0.92f * fs)));

        float maxW = 0f;
        float totalH = 0f;
        float rowH = 18f * fs;
        for (Module m : sorted) {
            float v = slideAnims.get(m).value();
            float rw = p.width(m.name, 0.92f * fs) + 18f;
            if (rw > maxW) maxW = rw;
            totalH += rowH * v + 2.5f * v;
        }
        this.width = Math.max(64f, maxW);
        this.height = Math.max(1f, totalH);
    }

    @Override
    public void renderHud(float alpha) {
        if (sorted.isEmpty()) return;
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        float fs = ts.fontScale;

        boolean rightAligned = anchor() == Anchor.TOP_RIGHT || anchor() == Anchor.BOTTOM_RIGHT
                || (anchor() == Anchor.FREE && freeX > 0.5f);

        float cy = y;
        float rowH = 18f * fs;
        int idx = 0;
        for (Module m : sorted) {
            float v = slideAnims.get(m).value();
            float rw = p.width(m.name, 0.92f * fs) + 16f;
            float rx = rightAligned ? (x + width - rw + (1f - v) * (rw + 8f)) : (x - (1f - v) * (rw + 8f));
            float a = alpha * v;

            float r = Math.min(6f, ts.cornerRadius * 0.65f);
            Renderer.themedShadow(rx, cy, rw, rowH, r, a * 0.6f);
            if (ts.hudBlur && ts.blur) {
                Renderer.blurRoundRect(rx, cy, rw, rowH, r, 0.9f * a);
            }
            Renderer.roundRectBorder(rx, cy, rw, rowH, r, Color.mulAlpha(tm.panelBg(), a), 1f, Color.mulAlpha(t.border, a));

            int barCol = Color.lerp(tm.waveA(), tm.waveB(), (idx % 5) / 4f);
            if (accentBar.get()) {
                float bx = rightAligned ? (rx + rw - 2.4f) : (rx + 0.8f);
                Renderer.roundRect(bx, cy + 3.5f, 1.8f, rowH - 7f, 0.9f, Color.mulAlpha(barCol, a));
            }

            float tx = rightAligned ? rx + 7f : rx + 8.5f;
            p.draw(m.name, tx, cy + (rowH - p.height(0.92f * fs)) * 0.5f, 0.92f * fs, Color.mulAlpha(t.text, a));

            cy += (rowH + 2.5f) * v;
            idx++;
        }
    }
}

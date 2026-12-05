package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.manager.NotificationManager;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.render.Shaders;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import aquamarine.aquamarine2.client.util.RollingCounter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Dedicated Themes & Visuals Page inside ClickGUI:
 * - 52 curated built-in themes + user-saved Custom themes, group filter pills, live search,
 *   and per-card live shader wave & palette preview.
 * - Full live tuning panel for Soft Shadow (softness, spread, offset, opacity, accent tint),
 *   Neon Wave Shader (intensity, speed, harmonics, perimeter wave), Blur, Glow, Geometry,
 *   Header Tone Contrast, Typography, and custom HSB palette overrides.
 */
public final class ThemesPage {

    private static final String[] GROUPS = {"All", "Neon", "Dark", "Minimal", "Pastel", "Light", "Custom"};
    private String selectedGroup = "All";

    private float themeScrollTarget = 0f;
    private final Anim themeScroll = new Anim(0f);
    private float lastThemesMaxScroll = 0f;

    private float settingsScrollTarget = 0f;
    private final Anim settingsScroll = new Anim(0f);
    private float lastSettingsMaxScroll = 0f;

    private final Map<String, Anim> cardHover = new HashMap<>();

    // Bounds cached per frame for click & scroll dispatch
    private float leftX, leftY, leftW, leftH;
    private float rightX, rightY, rightW, rightH;
    private float filterY, filterH;
    private float saveBtnX, saveBtnY, saveBtnW, saveBtnH;

    private record CardHit(Theme theme, float x, float y, float w, float h, float delX, float delY, float delR) {}
    private final List<CardHit> visibleCards = new ArrayList<>();

    private abstract static class SettingControl {
        float x, y, w, h;
        abstract float measure(float fs);
        abstract void render(float x, float y, float w, double mx, double my, float alpha);
        boolean mouseClicked(double mx, double my, int btn) { return false; }
        void mouseDragged(double mx, double my) {}
        void mouseReleased() {}
    }

    private final List<SettingControl> controls = new ArrayList<>();

    public ThemesPage() {
        buildControls();
    }

    private void buildControls() {
        controls.clear();
        ThemeSettings ts = Aquamarine.get().themes().settings();

        // --- Soft Shadow ---
        controls.add(section("Soft Shadow"));
        controls.add(toggle("Shadow Enabled", () -> ts.shadow, v -> ts.shadow = v));
        controls.add(slider("Shadow Softness", 2f, 40f, 0.5f, "px", () -> ts.shadowRadius, v -> ts.shadowRadius = v));
        controls.add(slider("Shadow Spread", -4f, 12f, 0.5f, "px", () -> ts.shadowSpread, v -> ts.shadowSpread = v));
        controls.add(slider("Vertical Offset", 0f, 16f, 0.5f, "px", () -> ts.shadowOffsetY, v -> ts.shadowOffsetY = v));
        controls.add(slider("Horizontal Offset", -12f, 12f, 0.5f, "px", () -> ts.shadowOffsetX, v -> ts.shadowOffsetX = v));
        controls.add(slider("Shadow Opacity", 0.05f, 0.95f, 0.02f, "", () -> ts.shadowOpacity, v -> ts.shadowOpacity = v));
        controls.add(toggle("Accent-Tinted Shadow", () -> ts.shadowAccentTint, v -> ts.shadowAccentTint = v));

        // --- Neon Wave Shader ---
        controls.add(section("Neon Wave Shader"));
        controls.add(toggle("Panel Wave Filaments", () -> ts.neon, v -> ts.neon = v));
        controls.add(toggle("Perimeter Wave Outline", () -> ts.neonBorder, v -> ts.neonBorder = v));
        controls.add(slider("Wave Intensity", 0.05f, 1.15f, 0.02f, "", () -> ts.neonIntensity, v -> ts.neonIntensity = v));
        controls.add(slider("Wave Speed", 0.15f, 3.5f, 0.05f, "x", () -> ts.neonSpeed, v -> ts.neonSpeed = v));
        controls.add(slider("Wave Harmonics", 1f, 4f, 1f, "", () -> (float) ts.neonWaves, v -> ts.neonWaves = Math.round(v)));

        // --- Blur & Glass ---
        controls.add(section("Backdrop & Glass Blur"));
        controls.add(toggle("GUI World Blur", () -> ts.blur, v -> ts.blur = v));
        controls.add(toggle("HUD Frosted Blur", () -> ts.hudBlur, v -> ts.hudBlur = v));
        controls.add(slider("Blur Radius", 2f, 24f, 0.5f, "px", () -> ts.blurRadius, v -> ts.blurRadius = v));
        controls.add(slider("Backdrop Blur Strength", 0.2f, 1.0f, 0.02f, "", () -> ts.blurOpacity, v -> ts.blurOpacity = v));

        // --- Control Glow ---
        controls.add(section("Dock & Control Glow"));
        controls.add(toggle("Luminous Glow", () -> ts.glow, v -> ts.glow = v));
        controls.add(slider("Glow Radius", 4f, 28f, 0.5f, "px", () -> ts.glowRadius, v -> ts.glowRadius = v));
        controls.add(slider("Glow Intensity", 0.1f, 1.3f, 0.05f, "", () -> ts.glowIntensity, v -> ts.glowIntensity = v));

        // --- Geometry, Header Tone & Typography ---
        controls.add(section("Geometry & Typography"));
        controls.add(slider("Corner Radius", 2f, 20f, 0.5f, "px", () -> ts.cornerRadius, v -> ts.cornerRadius = v));
        controls.add(slider("Panel Opacity", 0.35f, 0.98f, 0.02f, "", () -> ts.panelOpacity, v -> ts.panelOpacity = v));
        controls.add(slider("Header Tone Contrast", 0.04f, 0.42f, 0.02f, "", () -> ts.headerContrast, v -> ts.headerContrast = v));
        controls.add(slider("Font Scale", 0.82f, 1.28f, 0.02f, "x", () -> ts.fontScale, v -> ts.fontScale = v));
        controls.add(slider("Dock Scale", 0.80f, 1.35f, 0.02f, "x", () -> ts.dockScale, v -> ts.dockScale = v));
        controls.add(slider("Animation Speed", 5f, 24f, 0.5f, "", () -> ts.animSpeed, v -> ts.animSpeed = v));
        controls.add(toggle("Auto-Center Window", () -> ts.autoCenterGui, v -> ts.autoCenterGui = v));

        // --- Live Palette Overrides ---
        controls.add(section("Palette Overrides"));
        controls.add(hueStrip("Custom Accent", () -> Aquamarine.get().themes().accent(), c -> ts.customAccent = c));
        controls.add(hueStrip("Wave Color A", () -> Aquamarine.get().themes().waveA(), c -> ts.customWaveA = c));
        controls.add(hueStrip("Wave Color B", () -> Aquamarine.get().themes().waveB(), c -> ts.customWaveB = c));
        controls.add(actionButton("Reset Color Overrides", () -> {
            ts.customAccent = null;
            ts.customWaveA = null;
            ts.customWaveB = null;
            Aquamarine.get().config().markDirty();
        }));
    }

    public void render(float x, float y, float w, float h, String searchQuery, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme curTheme = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        // Top Filter Bar + "Save Custom" button
        filterY = y;
        filterH = 22f * fs;

        float saveLabelW = p.width("+ Save Custom", 0.84f * fs) + 16f;
        saveBtnW = saveLabelW;
        saveBtnH = 19f * fs;
        saveBtnX = x + w - saveBtnW;
        saveBtnY = y + (filterH - saveBtnH) * 0.5f;
        boolean saveHov = Maths.inBounds(mx, my, saveBtnX, saveBtnY, saveBtnW, saveBtnH);
        int saveBg = Color.lerp(Color.withAlpha(tm.accent(), 42), Color.withAlpha(tm.accent(), 88), saveHov ? 1f : 0f);
        Renderer.roundRectBorder(saveBtnX, saveBtnY, saveBtnW, saveBtnH, saveBtnH * 0.5f,
                                 Color.mulAlpha(saveBg, alpha), 1f, Color.mulAlpha(tm.accent(), alpha * 0.75f));
        p.drawCentered("+ Save Custom", saveBtnX + saveBtnW * 0.5f,
                       saveBtnY + (saveBtnH - p.height(0.84f * fs)) * 0.5f,
                       0.84f * fs, Color.mulAlpha(tm.accent(), alpha));

        float pillX = x;
        for (String grp : GROUPS) {
            boolean act = grp.equalsIgnoreCase(selectedGroup);
            String label = grp.equals("All") ? ("All · " + tm.allAvailable().size()) : grp;
            float pw = p.width(label, 0.84f * fs) + 14f * fs;
            float ph = 18.5f * fs;
            float py = y + (filterH - ph) * 0.5f;
            if (pillX + pw < saveBtnX - 8f) {
                boolean hov = Maths.inBounds(mx, my, pillX, py, pw, ph);
                int bg = act ? Color.withAlpha(tm.accent(), 68)
                        : (hov ? Color.withAlpha(curTheme.surface, 235) : Color.withAlpha(curTheme.surface, 155));
                int brd = act ? tm.accent() : curTheme.border;
                Renderer.roundRectBorder(pillX, py, pw, ph, ph * 0.5f,
                                         Color.mulAlpha(bg, alpha), 1f, Color.mulAlpha(brd, alpha));
                int tc = act ? tm.accent() : (hov ? curTheme.text : curTheme.text2);
                p.drawCentered(label, pillX + pw * 0.5f, py + (ph - p.height(0.84f * fs)) * 0.5f,
                               0.84f * fs, Color.mulAlpha(tc, alpha));
            }
            pillX += pw + 5f * fs;
        }

        // Split panes below filter bar
        float bodyY = y + filterH + 7f * fs;
        float bodyH = Math.max(40f, h - filterH - 7f * fs);
        float settingsPaneW = Math.min(228f * fs, w * 0.37f);
        float gap = 10f * fs;

        leftX = x;
        leftY = bodyY;
        leftW = w - settingsPaneW - gap;
        leftH = bodyH;

        rightX = x + leftW + gap;
        rightY = bodyY;
        rightW = settingsPaneW;
        rightH = bodyH;

        renderThemesGrid(tm, curTheme, ts, p, s, fs, searchQuery, mx, my, alpha);
        renderSettingsPane(tm, curTheme, ts, p, fs, mx, my, alpha);
    }

    private void renderThemesGrid(ThemeManager tm, Theme curTheme, ThemeSettings ts,
                                  FontRenderer p, FontRenderer s, float fs,
                                  String searchQuery, double mx, double my, float alpha) {
        visibleCards.clear();
        String q = searchQuery == null ? "" : searchQuery.trim().toLowerCase(Locale.ROOT);

        List<Theme> filtered = new ArrayList<>();
        for (Theme th : tm.allAvailable()) {
            if (!selectedGroup.equalsIgnoreCase("All") && !th.group.equalsIgnoreCase(selectedGroup)) continue;
            if (!q.isEmpty() && !th.name.toLowerCase(Locale.ROOT).contains(q)
                    && !th.group.toLowerCase(Locale.ROOT).contains(q)) continue;
            filtered.add(th);
        }

        int cols = leftW >= 340f ? 3 : 2;
        float cGap = 7.5f * fs;
        float cardW = (leftW - cGap * (cols - 1) - 4f) / cols;
        float cardH = 54f * fs;

        int rows = (filtered.size() + cols - 1) / cols;
        float contentH = rows * (cardH + cGap);
        lastThemesMaxScroll = Math.max(0f, contentH - leftH + 4f);
        themeScrollTarget = Maths.clamp(themeScrollTarget, 0f, lastThemesMaxScroll);
        themeScroll.setTarget(themeScrollTarget);
        float scrollY = themeScroll.update(ts.animSpeed * 1.5f);

        Renderer.pushScissor(leftX - 2f, leftY - 1f, leftW + 4f, leftH + 2f);

        for (int i = 0; i < filtered.size(); i++) {
            Theme item = filtered.get(i);
            int col = i % cols;
            int row = i / cols;
            float cx = leftX + col * (cardW + cGap);
            float cy = leftY + row * (cardH + cGap) - scrollY;

            if (cy + cardH < leftY - 4f || cy > leftY + leftH + 4f) continue;

            boolean isSelected = (item == curTheme);
            boolean isHov = Maths.inBounds(mx, my, cx, cy, cardW, cardH)
                    && Maths.inBounds(mx, my, leftX, leftY, leftW, leftH);

            Anim ha = cardHover.computeIfAbsent(item.id, k -> new Anim(0f));
            ha.setTarget(isHov ? 1f : 0f);
            float hv = ha.update(ts.animSpeed * 1.4f);

            float rad = Math.max(4f, ts.cornerRadius * 0.8f);
            float headH = 21f * fs;

            Renderer.themedShadow(cx, cy, cardW, cardH, rad, alpha * 0.65f);

            int cardBody = Color.mulAlpha(item.bg, alpha * 0.95f);
            int brd = isSelected ? item.accent : Color.lerp(item.border, item.accent, hv * 0.55f);
            Renderer.roundRectBorder(cx, cy, cardW, cardH, rad, cardBody,
                                     isSelected ? 1.5f : 1f, Color.mulAlpha(brd, alpha));

            // Toned darker header preview in the theme's own palette
            int itemHead = item.dark
                    ? Color.lerp(item.bg, 0xFF030508, ts.headerContrast)
                    : Color.lerp(item.bg2, 0xFFD2D8E2, ts.headerContrast);
            Renderer.topRoundRect(cx, cy, cardW, headH, rad, Color.mulAlpha(itemHead, alpha * 0.96f));
            Renderer.line(cx + 1f, cy + headH, cx + cardW - 1f, cy + headH, 1f, Color.mulAlpha(item.border, alpha));

            if (ts.neon && (isSelected || hv > 0.05f)) {
                float inten = ts.neonIntensity * (isSelected ? 0.85f : hv * 0.65f) * alpha;
                Renderer.neonWaves(cx + 1f, cy + 1f, cardW - 2f, cardH - 2f, rad - 1f,
                                   item.waveA, item.waveB, inten, Math.min(3, ts.neonWaves), ts.neonSpeed);
            }

            // Theme title + active badge dot
            float nameX = cx + 8f * fs;
            if (isSelected) {
                Renderer.circle(cx + 8f * fs, cy + headH * 0.5f, 2.3f * fs, Color.mulAlpha(item.accent, alpha));
                nameX += 6.5f * fs;
            }
            String trimmedName = p.trimToWidth(item.name, cardW - (item.custom ? 28f : 16f) * fs, 0.86f * fs);
            p.draw(trimmedName, nameX, cy + (headH - p.height(0.86f * fs)) * 0.5f,
                   0.86f * fs, Color.mulAlpha(item.text, alpha));

            // Delete button on user custom themes
            float delX = cx + cardW - 9f * fs;
            float delY = cy + headH * 0.5f;
            float delR = item.custom ? 5.5f * fs : 0f;
            if (item.custom) {
                boolean delHov = Math.hypot(mx - delX, my - delY) <= delR;
                int dc = delHov ? 0xFFF43F5E : item.text2;
                Renderer.line(delX - 2.2f, delY - 2.2f, delX + 2.2f, delY + 2.2f, 1.2f, Color.mulAlpha(dc, alpha));
                Renderer.line(delX + 2.2f, delY - 2.2f, delX - 2.2f, delY + 2.2f, 1.2f, Color.mulAlpha(dc, alpha));
            }

            // Palette swatches + group tag in lower body
            float swY = cy + headH + (cardH - headH) * 0.5f;
            int[] swatches = new int[]{item.accent, item.accent2, item.surface};
            for (int k = 0; k < swatches.length; k++) {
                float sx = cx + 10.5f * fs + k * 11.5f * fs;
                Renderer.circleBorder(sx, swY, 4.0f * fs, Color.mulAlpha(swatches[k], alpha),
                                      1f, Color.mulAlpha(item.border, alpha));
            }

            float gw = s.width(item.group, 0.74f * fs);
            s.draw(item.group, cx + cardW - 8f * fs - gw, swY - s.height(0.74f * fs) * 0.5f,
                   0.74f * fs, Color.mulAlpha(item.text2, alpha * 0.85f));

            visibleCards.add(new CardHit(item, cx, cy, cardW, cardH, delX, delY, delR));
        }

        Renderer.popScissor();

        // Subtle scrollbar on themes grid
        if (lastThemesMaxScroll > 2f) {
            float barH = Math.max(18f, leftH * (leftH / (leftH + lastThemesMaxScroll)));
            float barY = leftY + (leftH - barH) * (scrollY / lastThemesMaxScroll);
            Renderer.roundRect(leftX + leftW - 2.2f, barY, 2f, barH, 1f,
                               Color.mulAlpha(tm.accent(), 0.45f * alpha));
        }
    }

    private void renderSettingsPane(ThemeManager tm, Theme curTheme, ThemeSettings ts,
                                    FontRenderer p, float fs, double mx, double my, float alpha) {
        float rad = Math.max(5f, ts.cornerRadius * 0.85f);
        float headH = 24f * fs;
        Renderer.panelChrome(rightX, rightY, rightW, rightH, rad, headH, alpha, false, 0.75f);

        p.draw("Theme & Shader Settings", rightX + 9f * fs,
               rightY + (headH - p.height(0.88f * fs)) * 0.5f,
               0.88f * fs, Color.mulAlpha(curTheme.text, alpha));

        float viewY = rightY + headH + 2f;
        float viewH = Math.max(10f, rightH - headH - 4f);

        float contentH = 8f * fs;
        for (SettingControl sc : controls) contentH += sc.measure(fs) + 3.5f * fs;
        lastSettingsMaxScroll = Math.max(0f, contentH - viewH + 6f);
        settingsScrollTarget = Maths.clamp(settingsScrollTarget, 0f, lastSettingsMaxScroll);
        settingsScroll.setTarget(settingsScrollTarget);
        float sy = settingsScroll.update(ts.animSpeed * 1.5f);

        Renderer.pushScissor(rightX + 1f, viewY, rightW - 2f, viewH);
        float cy = viewY + 5f * fs - sy;
        float padX = 9f * fs;
        float innerW = rightW - padX * 2f - 4f;
        for (SettingControl sc : controls) {
            float ch = sc.measure(fs);
            sc.x = rightX + padX;
            sc.y = cy;
            sc.w = innerW;
            sc.h = ch;
            if (cy + ch >= viewY - 4f && cy <= viewY + viewH + 4f) {
                sc.render(sc.x, sc.y, sc.w, mx, my, alpha);
            }
            cy += ch + 3.5f * fs;
        }
        Renderer.popScissor();

        if (lastSettingsMaxScroll > 2f) {
            float barH = Math.max(16f, viewH * (viewH / (viewH + lastSettingsMaxScroll)));
            float barY = viewY + (viewH - barH) * (sy / lastSettingsMaxScroll);
            Renderer.roundRect(rightX + rightW - 3.5f, barY, 2f, barH, 1f,
                               Color.mulAlpha(tm.accent(), 0.45f * alpha));
        }
    }

    public boolean mouseClicked(double mx, double my, int button) {
        ThemeManager tm = Aquamarine.get().themes();
        FontRenderer p = Aquamarine.get().fonts().primary();
        float fs = tm.settings().fontScale;

        if (button == 0 && Maths.inBounds(mx, my, saveBtnX, saveBtnY, saveBtnW, saveBtnH)) {
            Theme created = tm.createCustomFromCurrent(null);
            selectedGroup = "Custom";
            Aquamarine.get().config().markDirty();
            Aquamarine.get().notifications().push("Themes", "Saved " + created.name, NotificationManager.Kind.SUCCESS);
            return true;
        }

        // Filter pills
        float pillX = leftX;
        for (String grp : GROUPS) {
            String label = grp.equals("All") ? ("All · " + tm.allAvailable().size()) : grp;
            float pw = p.width(label, 0.84f * fs) + 14f * fs;
            float ph = 18.5f * fs;
            float py = filterY + (filterH - ph) * 0.5f;
            if (pillX + pw < saveBtnX - 8f && Maths.inBounds(mx, my, pillX, py, pw, ph)) {
                selectedGroup = grp;
                themeScrollTarget = 0f;
                return true;
            }
            pillX += pw + 5f * fs;
        }

        // Theme cards
        if (Maths.inBounds(mx, my, leftX, leftY, leftW, leftH)) {
            for (CardHit hit : visibleCards) {
                if (Maths.inBounds(mx, my, hit.x, hit.y, hit.w, hit.h)) {
                    if (hit.theme.custom && Math.hypot(mx - hit.delX, my - hit.delY) <= hit.delR + 2f) {
                        tm.removeCustomTheme(hit.theme);
                        Aquamarine.get().config().markDirty();
                        return true;
                    }
                    tm.setCurrent(hit.theme);
                    // Clear custom overrides so the chosen theme's native palette shines immediately
                    tm.settings().customAccent = null;
                    tm.settings().customWaveA = null;
                    tm.settings().customWaveB = null;
                    Aquamarine.get().config().markDirty();
                    return true;
                }
            }
        }

        // Settings pane controls
        float headH = 24f * fs;
        if (Maths.inBounds(mx, my, rightX, rightY + headH, rightW, rightH - headH)) {
            for (SettingControl sc : controls) {
                if (sc.mouseClicked(mx, my, button)) {
                    Aquamarine.get().config().markDirty();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void mouseDragged(double mx, double my) {
        for (SettingControl sc : controls) sc.mouseDragged(mx, my);
    }

    public void mouseReleased() {
        for (SettingControl sc : controls) sc.mouseReleased();
    }

    public boolean mouseScrolled(double mx, double my, double vertical) {
        float step = (float) (-vertical * 26.0);
        if (Maths.inBounds(mx, my, rightX, rightY, rightW, rightH)) {
            settingsScrollTarget = Maths.clamp(settingsScrollTarget + step, 0f, lastSettingsMaxScroll);
            return true;
        }
        if (Maths.inBounds(mx, my, leftX, leftY, leftW, leftH)) {
            themeScrollTarget = Maths.clamp(themeScrollTarget + step, 0f, lastThemesMaxScroll);
            return true;
        }
        return false;
    }

    // ---- Lightweight inline controls for ThemeSettings ----

    private static SettingControl section(String title) {
        return new SettingControl() {
            @Override float measure(float fs) { return 18f * fs; }
            @Override void render(float x, float y, float w, double mx, double my, float alpha) {
                ThemeManager tm = Aquamarine.get().themes();
                FontRenderer p = Aquamarine.get().fonts().primary();
                float fs = tm.settings().fontScale;
                p.draw(title, x, y + 4f * fs, 0.84f * fs, Color.mulAlpha(tm.accent(), alpha));
                Renderer.line(x, y + 16.5f * fs, x + w, y + 16.5f * fs, 1f,
                              Color.mulAlpha(tm.current().border, alpha));
            }
        };
    }

    private static SettingControl toggle(String label, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        Anim anim = new Anim(getter.get() ? 1f : 0f);
        return new SettingControl() {
            @Override float measure(float fs) { return 20f * fs; }
            @Override void render(float x, float y, float w, double mx, double my, float alpha) {
                ThemeManager tm = Aquamarine.get().themes();
                Theme t = tm.current();
                ThemeSettings ts = tm.settings();
                FontRenderer p = Aquamarine.get().fonts().primary();
                float fs = ts.fontScale;

                boolean val = getter.get();
                anim.setTarget(val ? 1f : 0f);
                float k = anim.update(ts.animSpeed * 1.4f);

                p.draw(label, x, y + (h - p.height(0.84f * fs)) * 0.5f, 0.84f * fs, Color.mulAlpha(t.text2, alpha));
                float sw = 25f * fs, sh = 12.5f * fs;
                float sx = x + w - sw;
                float sy = y + (h - sh) * 0.5f;
                int bg = Color.lerp(t.surface, tm.accent(), k);
                Renderer.roundRectBorder(sx, sy, sw, sh, sh * 0.5f,
                                         Color.mulAlpha(bg, alpha), 1f, Color.mulAlpha(t.border, alpha));
                Renderer.circle(sx + sh * 0.5f + k * (sw - sh), sy + sh * 0.5f, sh * 0.5f - 2f * fs,
                                Color.mulAlpha(0xFFFFFFFF, alpha));
            }
            @Override boolean mouseClicked(double mx, double my, int btn) {
                if (btn == 0 && Maths.inBounds(mx, my, x, y, w, h)) {
                    setter.accept(!getter.get());
                    return true;
                }
                return false;
            }
        };
    }

    private static SettingControl slider(String label, float min, float max, float step, String suffix,
                                         Supplier<Float> getter, Consumer<Float> setter) {
        Anim fill = new Anim((getter.get() - min) / Math.max(0.0001f, max - min));
        RollingCounter rc = new RollingCounter(5);
        return new SettingControl() {
            boolean drag = false;
            @Override float measure(float fs) { return 27f * fs; }
            @Override void render(float x, float y, float w, double mx, double my, float alpha) {
                ThemeManager tm = Aquamarine.get().themes();
                Theme t = tm.current();
                ThemeSettings ts = tm.settings();
                FontRenderer p = Aquamarine.get().fonts().primary();
                FontRenderer s = Aquamarine.get().fonts().secondary();
                float fs = ts.fontScale;

                if (drag) applyMouse(mx);

                float val = getter.get();
                float frac = Maths.clamp((val - min) / Math.max(0.0001f, max - min), 0f, 1f);
                fill.setTarget(frac);
                float k = fill.update(ts.animSpeed * 1.5f);

                p.draw(label, x, y + 2f * fs, 0.82f * fs, Color.mulAlpha(t.text2, alpha));
                String vStr = step >= 1f
                        ? (Math.round(val) + suffix)
                        : String.format(Locale.ROOT, step >= 0.1f ? "%.1f%s" : "%.2f%s", val, suffix);
                float vw = rc.width(s, vStr, 0.82f * fs);
                rc.draw(s, vStr, x + w - vw, y + 2f * fs, 0.82f * fs, Color.mulAlpha(tm.accent(), alpha), 15f);

                float ty = y + 18.5f * fs;
                float th = 3.8f * fs;
                Renderer.roundRect(x, ty, w, th, th * 0.5f, Color.mulAlpha(t.surface, alpha));
                if (k > 0.005f) {
                    Renderer.roundRect(x, ty, Math.max(th, w * k), th, th * 0.5f, Color.mulAlpha(tm.accent(), alpha));
                }
                Renderer.circleBorder(x + w * k, ty + th * 0.5f, 3.6f * fs,
                                      Color.mulAlpha(0xFFFFFFFF, alpha), 1f, Color.mulAlpha(tm.accent(), alpha));
            }
            private void applyMouse(double mx) {
                float t = Maths.clamp((float) ((mx - x) / Math.max(1f, w)), 0f, 1f);
                float raw = min + t * (max - min);
                if (step > 0f) raw = Math.round(raw / step) * step;
                setter.accept(Maths.clamp(raw, min, max));
                Aquamarine.get().config().markDirty();
            }
            @Override boolean mouseClicked(double mx, double my, int btn) {
                if (btn == 0 && Maths.inBounds(mx, my, x, y, w, h)) {
                    drag = true;
                    applyMouse(mx);
                    return true;
                }
                return false;
            }
            @Override void mouseDragged(double mx, double my) {
                if (drag) applyMouse(mx);
            }
            @Override void mouseReleased() { drag = false; }
        };
    }

    private static SettingControl hueStrip(String label, Supplier<Integer> getter, Consumer<Integer> setter) {
        return new SettingControl() {
            boolean drag = false;
            @Override float measure(float fs) { return 26f * fs; }
            @Override void render(float x, float y, float w, double mx, double my, float alpha) {
                ThemeManager tm = Aquamarine.get().themes();
                Theme t = tm.current();
                FontRenderer p = Aquamarine.get().fonts().primary();
                float fs = tm.settings().fontScale;

                if (drag) applyHue(mx);

                int cur = getter.get();
                p.draw(label, x, y + 2f * fs, 0.82f * fs, Color.mulAlpha(t.text2, alpha));
                Renderer.circleBorder(x + w - 5f * fs, y + 6.5f * fs, 4.2f * fs,
                                      Color.mulAlpha(cur, alpha), 1f, Color.mulAlpha(t.border, alpha));

                float hy = y + 17.5f * fs;
                float hh = 5f * fs;
                int segs = 6;
                float sw = w / segs;
                for (int i = 0; i < segs; i++) {
                    int c0 = Color.mulAlpha(Color.hsb(i / (float) segs, 0.82f, 0.96f), alpha);
                    int c1 = Color.mulAlpha(Color.hsb((i + 1) / (float) segs, 0.82f, 0.96f), alpha);
                    Renderer.quad(x + i * sw, hy, sw + 0.5f, hh, c0, c1, c1, c0);
                }
                Renderer.flush(Shaders.solid());
                float[] hsb = Color.toHSB(cur);
                Renderer.circleBorder(x + hsb[0] * w, hy + hh * 0.5f, 3.6f * fs,
                                      Color.mulAlpha(cur, alpha), 1f, Color.mulAlpha(0xFFFFFFFF, alpha));
            }
            private void applyHue(double mx) {
                float hVal = Maths.clamp((float) ((mx - x) / Math.max(1f, w)), 0f, 1f);
                setter.accept(Color.withAlpha(Color.hsb(hVal, 0.80f, 0.96f), 255));
                Aquamarine.get().config().markDirty();
            }
            @Override boolean mouseClicked(double mx, double my, int btn) {
                if (btn == 0 && Maths.inBounds(mx, my, x, y, w, h)) {
                    drag = true;
                    applyHue(mx);
                    return true;
                }
                return false;
            }
            @Override void mouseDragged(double mx, double my) {
                if (drag) applyHue(mx);
            }
            @Override void mouseReleased() { drag = false; }
        };
    }

    private static SettingControl actionButton(String label, Runnable onClick) {
        return new SettingControl() {
            @Override float measure(float fs) { return 22f * fs; }
            @Override void render(float x, float y, float w, double mx, double my, float alpha) {
                ThemeManager tm = Aquamarine.get().themes();
                Theme t = tm.current();
                FontRenderer p = Aquamarine.get().fonts().primary();
                float fs = tm.settings().fontScale;
                boolean hov = Maths.inBounds(mx, my, x, y + 2f, w, h - 2f);
                int bg = hov ? Color.withAlpha(tm.accent(), 52) : t.surface;
                Renderer.roundRectBorder(x, y + 2f, w, h - 2f, 5f,
                                         Color.mulAlpha(bg, alpha), 1f, Color.mulAlpha(t.border, alpha));
                p.drawCentered(label, x + w * 0.5f, y + 2f + (h - 2f - p.height(0.82f * fs)) * 0.5f,
                               0.82f * fs, Color.mulAlpha(hov ? tm.accent() : t.text, alpha));
            }
            @Override boolean mouseClicked(double mx, double my, int btn) {
                if (btn == 0 && Maths.inBounds(mx, my, x, y + 2f, w, h - 2f)) {
                    onClick.run();
                    return true;
                }
                return false;
            }
        };
    }
}

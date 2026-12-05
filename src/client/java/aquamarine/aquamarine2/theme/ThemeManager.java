package aquamarine.aquamarine2.theme;

import aquamarine.aquamarine2.config.Config;
import aquamarine.aquamarine2.util.ColorUtil;

import java.util.ArrayList;
import java.util.List;

/** Built-in palette presets + custom theme persistence. */
public final class ThemeManager {
    private final Config config;
    private final List<Theme> themes = new ArrayList<>();
    private int index;
    private Theme custom;

    public ThemeManager(Config config) {
        this.config = config;
        buildPresets();
    }

    public List<Theme> themes() { return themes; }

    public Theme current() {
        if (index == themes.size() && custom != null) return custom;
        if (index < 0 || index >= themes.size()) index = 0;
        return themes.get(index);
    }

    public int index() { return index; }

    public void select(int i) {
        if (i >= 0 && i < themes.size()) {
            index = i;
        } else if (i == themes.size() && custom != null) {
            index = i;
        }
        persist();
    }

    public Theme custom() { return custom; }

    /** Begin editing the custom palette from the given base theme. */
    public void editCustomFrom(Theme base) {
        custom = base.copy();
        custom.name = "Custom";
        index = themes.size();
    }

    public void ensureCustom() {
        if (custom == null) {
            custom = themes.get(0).copy();
            custom.name = "Custom";
        }
    }

    public void saveCustom() {
        persist();
    }

    public void load() {
        if (config.themeIndex >= 0) index = Math.min(config.themeIndex, themes.size());
        if (config.customTheme != null) {
            custom = config.customTheme;
            if (config.themeIndex == themes.size()) index = themes.size();
        }
    }

    private void persist() {
        config.themeIndex = index;
        config.customTheme = custom;
        config.save();
    }

    // ------------------------------------------------------------- presets
    private void buildPresets() {
        String[] names = {
                "Aquamarine", "Neon Tide", "Sunset", "Crimson", "Emerald", "Amethyst",
                "Golden", "Arctic", "Cyber", "Vapor", "Magma", "Toxic",
                "Ocean", "Lavender", "Peach", "Mint", "Coral", "Indigo",
                "Ruby", "Jade", "Slate", "Sand", "Sky", "Grape",
                "Flame", "Frost", "Lime", "Berry", "Copper", "Steel",
                "Rose", "Lagoon", "Orchid", "Citrus", "Storm", "Ember",
                "Glacier", "Nova", "Pulse", "Zen", "Candy", "Onyx",
                "Aurora", "Tide", "Mirage", "Cobalt", "Fuchsia", "Olive",
                "Pearl", "Void"
        };
        for (int i = 0; i < names.length; i++) {
            themes.add(preset(i, names[i]));
        }
    }

    private static Theme preset(int i, String name) {
        float hue = (i * 137.508f + 174f) % 360f;  // golden-angle spread, phase → theme0 "Aquamarine" ≈ cyan
        boolean dark = i % 5 != 4;                  // mostly dark themes
        boolean light = i % 7 == 3;
        float sat = 0.62f + (i % 3) * 0.12f;

        int accent, accent2, bg, panel, panelAlt, text, textDim, border;
        if (light) {
            bg = ColorUtil.hsl(hue, 0.20f, 0.94f, 255);
            panel = ColorUtil.hsl(hue, 0.24f, 0.985f, 245);
            panelAlt = ColorUtil.hsl(hue, 0.28f, 0.91f, 255);
            border = ColorUtil.hsl(hue, 0.30f, 0.78f, 160);
            text = ColorUtil.hsl(hue, 0.35f, 0.16f, 255);
            textDim = ColorUtil.hsl(hue, 0.18f, 0.42f, 255);
        } else if (dark) {
            bg = ColorUtil.hsl(hue, 0.34f, 0.07f, 235);
            panel = ColorUtil.hsl(hue, 0.30f, 0.11f, 240);
            panelAlt = ColorUtil.hsl(hue, 0.34f, 0.16f, 250);
            border = ColorUtil.hsl(hue, 0.40f, 0.35f, 120);
            text = ColorUtil.hsl(hue, 0.16f, 0.94f, 255);
            textDim = ColorUtil.hsl(hue, 0.14f, 0.68f, 255);
        } else {
            bg = ColorUtil.hsl(hue, 0.42f, 0.13f, 240);
            panel = ColorUtil.hsl(hue, 0.38f, 0.18f, 245);
            panelAlt = ColorUtil.hsl(hue, 0.42f, 0.25f, 250);
            border = ColorUtil.hsl(hue, 0.50f, 0.45f, 140);
            text = ColorUtil.hsl(hue, 0.20f, 0.96f, 255);
            textDim = ColorUtil.hsl(hue, 0.18f, 0.74f, 255);
        }
        accent = ColorUtil.hsl(hue, Math.min(1f, sat + 0.2f), 0.60f, 255);
        accent2 = ColorUtil.hsl((hue + 42f) % 360f, Math.min(1f, sat + 0.15f), 0.62f, 255);

        Theme t = new Theme(name, accent, accent2, bg, panel, panelAlt, text, textDim, border);
        t.radius = 10f + (i % 4) * 2f;
        t.waveAmp = 0.45f + (i % 5) * 0.1f;
        t.waveSpeed = 1.2f + (i % 4) * 0.4f;
        t.shadow = 14f + (i % 5) * 4f;
        t.blur = i % 6 != 5;
        return t;
    }
}

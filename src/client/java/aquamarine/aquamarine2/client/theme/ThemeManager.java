package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ThemeManager {
    private Theme current = Themes.all().get(0);
    private final ThemeSettings settings = new ThemeSettings();
    private final List<Theme> customThemes = new ArrayList<>();

    public Theme current() { return current; }

    public void setCurrent(Theme t) {
        if (t != null) this.current = t;
    }

    public void setById(String id) {
        for (Theme c : customThemes) {
            if (c.id.equalsIgnoreCase(id)) {
                this.current = c;
                return;
            }
        }
        this.current = Themes.byId(id);
    }

    public ThemeSettings settings() { return settings; }

    public List<Theme> customThemes() {
        return Collections.unmodifiableList(customThemes);
    }

    public List<Theme> allAvailable() {
        if (customThemes.isEmpty()) return Themes.all();
        List<Theme> merged = new ArrayList<>(Themes.all().size() + customThemes.size());
        merged.addAll(customThemes);
        merged.addAll(Themes.all());
        return merged;
    }

    public Theme createCustomFromCurrent(String customName) {
        String cleanName = (customName == null || customName.isBlank())
                ? "Custom " + (customThemes.size() + 1)
                : customName.trim();
        String id = "custom_" + System.currentTimeMillis() + "_" + customThemes.size();
        int acc = accent();
        int wA = waveA();
        int wB = waveB();
        Theme created = new Theme(
                id, cleanName, "Custom",
                current.bg, current.bg2, current.surface, current.border,
                current.text, current.text2, acc, current.accent2, wA, wB,
                current.dark, true
        );
        customThemes.add(0, created);
        current = created;
        return created;
    }

    public void addLoadedCustomTheme(Theme t) {
        if (t != null) customThemes.add(t);
    }

    public void removeCustomTheme(Theme t) {
        if (t != null && t.custom) {
            customThemes.remove(t);
            if (current == t) {
                current = Themes.all().get(0);
            }
        }
    }

    public int accent() {
        return settings.customAccent != null ? settings.customAccent : current.accent;
    }

    public int accent2() {
        return current.accent2;
    }

    public int waveA() {
        return settings.customWaveA != null ? settings.customWaveA : current.waveA;
    }

    public int waveB() {
        return settings.customWaveB != null ? settings.customWaveB : current.waveB;
    }

    public int panelBg() {
        return Color.mulAlpha(current.bg, settings.panelOpacity);
    }

    public int headerBg() {
        // Slightly darker / deeper toned header than panel body
        int darkened = current.dark
                ? Color.lerp(current.bg, 0xFF030508, settings.headerContrast)
                : Color.lerp(current.bg2, 0xFFD2D8E2, settings.headerContrast);
        int tinted = Color.lerp(darkened, accent(), 0.06f);
        return Color.mulAlpha(tinted, Math.min(1f, settings.panelOpacity + 0.06f));
    }

    public int surfaceBg() {
        return Color.mulAlpha(current.surface, Math.min(1f, settings.panelOpacity + 0.05f));
    }
}

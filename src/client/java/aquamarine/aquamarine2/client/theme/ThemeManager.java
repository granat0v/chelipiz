package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.config.Config;

import java.util.ArrayList;
import java.util.List;

/** Holds the active theme + user customs (persisted via Config). */
public final class ThemeManager {
    private ThemeManager() {
    }

    private static Theme current = Theme.presets().get(0);
    private static final List<Theme> customs = new ArrayList<>();

    public static Theme current() {
        return current;
    }

    public static List<Theme> customs() {
        return customs;
    }

    public static List<Theme> all() {
        List<Theme> all = new ArrayList<>(Theme.presets());
        all.addAll(customs);
        return all;
    }

    public static void apply(String name) {
        for (Theme t : all()) {
            if (t.name.equals(name)) {
                current = t;
                Config.markDirty();
                return;
            }
        }
    }

    public static void apply(Theme theme) {
        current = theme;
        Config.markDirty();
    }

    public static void loadCustoms(List<Theme> saved) {
        customs.clear();
        if (saved != null) {
            for (Theme t : saved) {
                if (t != null && t.name != null) {
                    t.custom = true;
                    customs.add(t);
                }
            }
        }
    }

    public static void saveCustom(Theme theme) {
        theme.custom = true;
        customs.removeIf(t -> t.name.equals(theme.name));
        customs.add(theme);
        apply(theme);
        Config.markDirty();
    }

    public static void deleteCustom(String name) {
        customs.removeIf(t -> t.name.equals(name));
        if (current.name.equals(name)) apply("Aqua");
        Config.markDirty();
    }
}

package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;

import java.util.ArrayList;
import java.util.List;

/** Module lookup by name for the commands (spaces do not matter, nor does the case). */
final class Modules {
    private Modules() {
    }

    static String key(String name) {
        return name.replace(" ", "").toLowerCase(java.util.Locale.ROOT);
    }

    static Module find(String name) {
        String k = key(name);
        for (Module m : ModuleManager.all()) {
            if (key(m.name()).equals(k)) {
                return m;
            }
        }
        return null;
    }

    /** Modules that can be switched or bound (not the settings-only ones). */
    static List<String> names() {
        List<String> out = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (!m.isSettingsOnly()) {
                out.add(m.name().replace(" ", ""));
            }
        }
        out.sort(String.CASE_INSENSITIVE_ORDER);
        return out;
    }
}

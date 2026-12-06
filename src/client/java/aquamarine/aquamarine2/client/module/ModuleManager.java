package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.Modules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    private ModuleManager() {
    }

    public static void init() {
        if (MODULES.isEmpty()) {
            MODULES.addAll(Modules.create());
        }
    }

    public static List<Module> all() {
        return Collections.unmodifiableList(MODULES);
    }

    public static List<Module> byCategory(Category category) {
        List<Module> list = new ArrayList<>();
        for (Module module : MODULES) {
            if (module.category() == category) {
                list.add(module);
            }
        }
        return list;
    }

    public static <T extends Module> T get(Class<T> type) {
        for (Module module : MODULES) {
            if (type.isInstance(module)) {
                return type.cast(module);
            }
        }
        throw new IllegalArgumentException("Unknown module " + type.getSimpleName());
    }

    public static void tick() {
        for (Module module : MODULES) {
            if (module.isEnabled()) {
                module.onTick();
            }
        }
    }

    /** Called for key presses while no screen is open. */
    public static void onKey(int key) {
        for (Module module : MODULES) {
            if (module.bind().key() != key) {
                continue;
            }
            if (module instanceof ClickGuiModule gui) {
                gui.open();
            } else {
                module.toggle();
            }
        }
    }
}

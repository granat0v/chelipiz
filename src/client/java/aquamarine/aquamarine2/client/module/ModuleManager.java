package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.module.modules.Modules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Holds every module instance and simple lookups by id/category. */
public final class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    static {
        register(new Modules.KillAura());
        register(new Modules.Velocity());
        register(new Modules.AutoClicker());
        register(new Modules.Criticals());
        register(new Modules.Reach());

        register(new Modules.Sprint());
        register(new Modules.Speed());
        register(new Modules.Flight());
        register(new Modules.NoSlow());
        register(new Modules.Step());

        register(new Modules.Fullbright());
        register(new Modules.NoRender());
        register(new Modules.ESP());
        register(new Modules.Tracers());
        register(new Modules.Chams());

        register(new Modules.AutoTool());
        register(new Modules.FastPlace());
        register(new Modules.NoFall());
        register(new Modules.AutoEat());

        register(new Modules.XRay());
        register(new Modules.Nuker());
        register(new Modules.Scaffold());

        register(new Modules.Timer());
        register(new Modules.MiddleClick());
        register(new Modules.AutoRespawn());
        register(new Modules.ChatSuffix());

        register(new Modules.HUDModule());
        register(new Modules.ClickGuiModule());
    }

    private ModuleManager() {
    }

    private static void register(Module module) {
        MODULES.add(module);
    }

    public static List<Module> all() {
        return Collections.unmodifiableList(MODULES);
    }

    public static List<Module> byCategory(Module.Category category) {
        List<Module> result = new ArrayList<>();
        for (Module module : MODULES) {
            if (module.getCategory() == category) result.add(module);
        }
        return result;
    }

    public static Module byId(String id) {
        for (Module module : MODULES) {
            if (module.getId().equals(id)) return module;
        }
        return null;
    }

    public static Modules.HUDModule hud() {
        return (Modules.HUDModule) byId("hud");
    }

    public static Modules.ClickGuiModule clickGui() {
        return (Modules.ClickGuiModule) byId("clickgui");
    }
}

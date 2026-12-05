package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.module.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Registry of every module, grouped by category and fast-indexed by class and name.
 */
public final class ModuleManager {

    private final List<Module> modules = new ArrayList<>();
    private final Map<Class<? extends Module>, Module> byClass = new HashMap<>();

    public ModuleManager() {
        // Movement
        register(new SprintModule());
        register(new AutoWalkModule());

        // Render
        register(new ClickGuiModule());
        register(new HudModule());
        register(new BlurModule());
        register(new FullbrightModule());
        register(new TimeChangerModule());

        // HUD
        register(new IslandModule());
        register(new CornerInfoModule());
        register(new ScoreboardModule());
        register(new NotificationsModule());
        register(new ActiveModulesModule());
        register(new FpsModule());
        register(new KeystrokesModule());
        register(new CoordsModule());
        register(new SpeedModule());
        register(new PingModule());
        register(new TpsModule());
        register(new ClockModule());
        register(new DirectionModule());
        register(new MemoryModule());

        // Misc
        register(new ScreenshotModule());

        modules.sort(Comparator.comparing(m -> m.name));
    }

    private void register(Module m) {
        modules.add(m);
        byClass.put(m.getClass(), m);
    }

    public List<Module> all() {
        return modules;
    }

    @SuppressWarnings("unchecked")
    public <T extends Module> T get(Class<T> type) {
        return (T) byClass.get(type);
    }

    public Module get(String name) {
        for (Module m : modules) {
            if (m.name.equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public List<Module> byCategory(Category cat) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) {
            if (m.category == cat) out.add(m);
        }
        return out;
    }

    /** Categories that contain at least one module, in clean dock order. */
    public List<Category> activeCategories() {
        List<Category> out = new ArrayList<>();
        for (Category c : Category.values()) {
            if (c == Category.THEME) continue;
            if (!byCategory(c).isEmpty()) out.add(c);
        }
        return out;
    }
}

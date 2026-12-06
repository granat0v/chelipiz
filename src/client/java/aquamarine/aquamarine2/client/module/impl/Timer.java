package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

import java.util.Locale;

/** Runs the client game loop faster or slower than 20 ticks per second. */
public final class Timer extends Module {
    private final NumberSetting multiplier = add(new NumberSetting("Множитель", 1.5, 0.1, 5.0, 0.05, "x"));

    public Timer() {
        super("Timer", "Ускоряет или замедляет игру на клиенте", Category.WORLD);
    }

    @Override
    public String suffix() {
        return String.format(Locale.ROOT, "%.2fx", multiplier.get());
    }

    /** Factor applied to the tick rate; 1 when the module is off. */
    public static float factor() {
        Timer timer = ModuleManager.get(Timer.class);
        return timer.isEnabled() ? timer.multiplier.get().floatValue() : 1f;
    }
}

package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/** Overrides weather and time of day for this client only; the server keeps its own. */
public final class Weather extends Module {
    private final ModeSetting weather = add(new ModeSetting("Погода", "Ясно", "Как на сервере", "Ясно", "Дождь", "Гроза"));
    private final BoolSetting fixTime = add(new BoolSetting("Своё время суток", true));
    private final NumberSetting time = add(new NumberSetting("Время", 6000, 0, 23900, 100).visibleWhen(fixTime::enabled));

    public Weather() {
        super("Weather", "Своя погода и время суток, видно только вам", Category.WORLD);
    }

    @Override
    public String suffix() {
        return weather.get();
    }

    private static Weather active() {
        Weather module = ModuleManager.get(Weather.class);
        return module.isEnabled() ? module : null;
    }

    /** Rain level override in [0, 1], or NaN to keep the server value. */
    public static float rain() {
        Weather w = active();
        if (w == null || w.weather.is("Как на сервере")) {
            return Float.NaN;
        }
        return w.weather.is("Ясно") ? 0f : 1f;
    }

    public static float thunder() {
        Weather w = active();
        if (w == null || w.weather.is("Как на сервере")) {
            return Float.NaN;
        }
        return w.weather.is("Гроза") ? 1f : 0f;
    }

    /** Time of day override in ticks, or -1. */
    public static long timeOfDay() {
        Weather w = active();
        return w != null && w.fixTime.enabled() ? w.time.get().longValue() : -1L;
    }
}

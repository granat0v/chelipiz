package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.ModeSetting;
import aquamarine.aquamarine2.client.api.settings.NumberSetting;

/** Client-side sky time override with instant restoration when disabled. */
public final class TimeChangerModule extends Module {
    public final ModeSetting preset = new ModeSetting("Preset", "Sunset", "Dawn", "Day", "Noon", "Sunset", "Night", "Midnight", "Custom");
    public final NumberSetting customTicks = new NumberSetting("Custom Hour", 18f, 0f, 24f, 0.25f, "h");

    public TimeChangerModule() {
        super("TimeChanger", Category.RENDER, "Overrides client-side sky lighting and time of day");
        addSetting(preset);
        addSetting(customTicks);
        enabled = false;
    }

    public long targetTime() {
        return switch (preset.get()) {
            case "Dawn" -> 23200L;
            case "Day" -> 1000L;
            case "Noon" -> 6000L;
            case "Sunset" -> 12600L;
            case "Night" -> 14500L;
            case "Midnight" -> 18000L;
            default -> ((long) (customTicks.getFloat() * 1000f) + 18000L) % 24000L;
        };
    }
}

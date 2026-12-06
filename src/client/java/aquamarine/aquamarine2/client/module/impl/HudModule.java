package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

import java.util.List;

/** In-game HUD drawn by the Aquamarine renderer. Element positions are edited in the HUD editor. */
public final class HudModule extends Module {
    public final BoolSetting blur = add(new BoolSetting("Размытие под блоками", true));
    public final NumberSetting opacity = add(new NumberSetting("Плотность фона", 62, 20, 100, 1, "%"));
    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final MultiSetting island = add(new MultiSetting("Остров в покое", List.of("FPS", "Часы", "Время мира"), "FPS", "Часы"));
    public final MultiSetting info = add(new MultiSetting("Блок информации",
            List.of("FPS", "Пинг", "Скорость", "Координаты", "Координаты Ада", "Направление"),
            "FPS", "Пинг", "Скорость", "Координаты", "Координаты Ада"));
    public final BoolSetting moduleSuffix = add(new BoolSetting("Режим рядом с модулем", true));

    public HudModule() {
        super("Hud", "Остров, уведомления, scoreboard и другие блоки поверх игры", Category.CLIENT);
        setEnabled(true);
    }
}

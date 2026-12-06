package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;

import java.util.List;

/** In-game HUD drawn by the Aquamarine renderer. Element positions are edited in the HUD editor. */
public final class HudModule extends Module {
    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final MultiSetting island = add(new MultiSetting("Остров в покое", List.of("FPS", "Часы", "Время мира"), "FPS", "Часы"));
    public final MultiSetting info = add(new MultiSetting("Блок информации",
            List.of("FPS", "Пинг", "Скорость", "Координаты", "Координаты Ада", "Направление"),
            "FPS", "Пинг", "Скорость", "Координаты"));
    public final ModeSetting infoLayout = add(new ModeSetting("Блок информации идёт", "Строкой", "Строкой", "Столбцом"));
    public final BoolSetting moduleSuffix = add(new BoolSetting("Режим рядом с модулем", true));

    public HudModule() {
        super("Hud", "Блоки поверх игры", Category.CLIENT);
        setEnabled(true);
    }
}

package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.hud.Readouts;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;


/** In-game HUD drawn by the Aquamarine renderer. Element positions are edited in the HUD editor. */
public final class HudModule extends Module {
    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final MultiSetting island = add(new MultiSetting("Строка под островом", Readouts.OPTIONS, "FPS", "Часы"));
    public final MultiSetting info = add(new MultiSetting("Блок информации", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    public final ModeSetting infoLayout = add(new ModeSetting("Блок информации идёт", "Строкой", "Строкой", "В две строки", "Столбцом"));
    public final BoolSetting moduleSuffix = add(new BoolSetting("Режим рядом с модулем", true));

    public HudModule() {
        super("Hud", "Блоки поверх игры", Category.CLIENT);
        setEnabled(true);
    }
}

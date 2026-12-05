package aquamarine.aquamarine2.client.modules.misc;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.Setting;

/**
 * General client interface settings.
 */
public class InterfaceModule extends Module {
    private static InterfaceModule instance;

    public final Setting.Bool hideHudInGui = add(new Setting.Bool("Скрывать HUD в меню", true));
    public final Setting.Bool pauseWorld = add(new Setting.Bool("Пауза в меню", false));
    public final Setting.Int blurStrength = add(new Setting.Int("Сила блюра", 3, 0, 5));

    public InterfaceModule() {
        super(Category.MISC, "Interface", "Общие настройки интерфейса клиента");
        instance = this;
    }

    public static InterfaceModule get() {
        return instance;
    }
}

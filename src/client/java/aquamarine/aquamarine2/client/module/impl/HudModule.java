package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;

/**
 * In-game HUD drawn by the Aquamarine renderer. Only the HUD-wide behaviour lives here; every block
 * keeps its own settings, edited in the HUD editor or on the HUD page.
 */
public final class HudModule extends Module {
    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final BoolSetting chatEditing = add(new BoolSetting("Редактор в чате", true));
    public final BoolSetting avoidChat = add(new BoolSetting("Уступать место чату", true));
    public final aquamarine.aquamarine2.client.module.setting.MultiSetting events = add(
            new aquamarine.aquamarine2.client.module.setting.MultiSetting("События",
                    java.util.List.of("Друзья", "Тотемы цели", "Жемчуг врага"), "Друзья", "Тотемы цели", "Жемчуг врага")
                    .describe("Короткие анимации на острове: друг зашёл или вышел, цель сломала тотем, в вас летит жемчуг"));

    public final ModeSetting sweep = add(new ModeSetting("Блик", "Мягкий", "Выкл", "Мягкий", "Яркий")
            .describe("Медленная полоса света проходит по блокам из угла в угол"));
    public final aquamarine.aquamarine2.client.module.setting.NumberSetting sweepEvery = add(
            new aquamarine.aquamarine2.client.module.setting.NumberSetting("Блик раз в", 10, 4, 30, 1).suffix(" с")
                    .visibleWhen(() -> !sweep.is("Выкл")));

    private static HudModule instance;

    public static HudModule get() {
        if (instance == null) {
            instance = aquamarine.aquamarine2.client.module.ModuleManager.get(HudModule.class);
        }
        return instance;
    }

    public HudModule() {
        super("Hud", "Блоки поверх игры", Category.CLIENT);
        setEnabled(true);
        instance = this;
        aquamarine.aquamarine2.client.combat.TotemPops.listen(aquamarine.aquamarine2.client.hud.HudEvents::onPop);
    }
}

package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;

import java.util.List;

/**
 * In-game HUD matching the client's Liquid Glass language with optional Stealth Matte smoke,
 * macOS-style dynamic wave notches hugging only active top regions, airy elevation shadows, and
 * full customization.
 */
public final class HudModule extends Module {
    public static final String ACCENT_NONE = "Нет";
    public static final String ACCENT_THIN = "Тонкая";
    public static final String ACCENT_GLOW = "Свечение";

    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final BoolSetting chatEditing = add(new BoolSetting("Редактор в чате", true));
    public final BoolSetting avoidChat = add(new BoolSetting("Уступать место чату", true));
    public final MultiSetting events = add(
            new MultiSetting("События",
                    List.of("Друзья", "Тотемы цели", "Жемчуг врага"), "Друзья", "Тотемы цели", "Жемчуг врага")
                    .describe("Короткие анимации на острове: друг зашёл или вышел, цель сломала тотем, в вас летит жемчуг"));

    // ------------------------------------------------------------------ global HUD silhouette & effects

    public final BoolSetting hugTop = add(new BoolSetting("Вплотную к верху", true));

    public final NumberSetting cornerRadius = add(new NumberSetting("Скругление", 10.0, 0, 14, 0.5, " px"));

    public final BoolSetting shadows = add(new BoolSetting("Тени", true));
    public final NumberSetting shadowStrength = add(new NumberSetting("Сила теней", 20, 4, 65, 2, "%"));
    public final NumberSetting shadowBlur = add(new NumberSetting("Мягкость теней", 16, 6, 36, 1, " px"));

    public final ModeSetting accentEdge = add(new ModeSetting("Акцентная грань", ACCENT_NONE,
            ACCENT_NONE, ACCENT_THIN, ACCENT_GLOW));
    private static HudModule instance;

    public static HudModule get() {
        if (instance == null) {
            instance = zombie.client.module.ModuleManager.get(HudModule.class);
        }
        return instance;
    }

    public HudModule() {
        super("Hud", "Блоки поверх игры", Category.CLIENT);
        shadowStrength.visibleWhen(shadows::enabled);
        shadowBlur.visibleWhen(shadows::enabled);
        setEnabled(true);
        instance = this;
        zombie.client.combat.TotemPops.listen(zombie.client.hud.HudEvents::onPop);
    }
}

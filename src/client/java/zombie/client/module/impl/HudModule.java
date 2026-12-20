package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;

import java.util.List;

/**
 * In-game HUD driven by the Stealth Wave visual language (minimalist smoked matte glass, soft
 * layered shadows, and macOS-style dynamic wave notches hugging only the top regions with content).
 */
public final class HudModule extends Module {
    public static final String TOP_WAVE = "Волна macOS";
    public static final String TOP_ISLANDS = "Островки";
    public static final String TOP_STRIP = "Полоса";

    public static final String SHAPE_SOFT = "Мягкие";
    public static final String SHAPE_PILL = "Капсулы";
    public static final String SHAPE_SHARP = "Строгие";
    public static final String SHAPE_FLAT = "Плоские";

    public static final String ACCENT_THIN = "Тонкая";
    public static final String ACCENT_GLOW = "Свечение";
    public static final String ACCENT_NONE = "Нет";

    public final ModeSetting toggles = add(new ModeSetting("Переключение модулей", "Остров", "Остров", "Уведомления", "Везде"));
    public final BoolSetting chatEditing = add(new BoolSetting("Редактор в чате", true));
    public final BoolSetting avoidChat = add(new BoolSetting("Уступать место чату", true));
    public final MultiSetting events = add(
            new MultiSetting("События",
                    List.of("Друзья", "Тотемы цели", "Жемчуг врага"), "Друзья", "Тотемы цели", "Жемчуг врага")
                    .describe("Короткие анимации на острове: друг зашёл или вышел, цель сломала тотем, в вас летит жемчуг"));

    // ------------------------------------------------------------------ global Stealth Wave look

    public final ModeSetting topStyle = add(new ModeSetting("Стиль верха", TOP_WAVE, TOP_WAVE, TOP_ISLANDS, TOP_STRIP)
            .describe("Волна macOS плавно вытекает из верхнего края экрана только там, где есть элементы"));
    public final NumberSetting waveRadius = add(new NumberSetting("Размах волны", 9, 4, 16, 1, " px"));
    public final BoolSetting hugTop = add(new BoolSetting("Вплотную к верху", true));

    public final ModeSetting shapeStyle = add(new ModeSetting("Форма блоков", SHAPE_SOFT,
            SHAPE_SOFT, SHAPE_PILL, SHAPE_SHARP, SHAPE_FLAT));
    public final NumberSetting cornerRadius = add(new NumberSetting("Скругление", 6.5, 0, 14, 0.5, " px"));
    public final NumberSetting bgOpacity = add(new NumberSetting("Плотность фона", 56, 0, 92, 2, "%"));
    public final BoolSetting glassBlur = add(new BoolSetting("Размытие стекла", true));
    public final NumberSetting borderAlpha = add(new NumberSetting("Рамка", 9, 0, 32, 1, "%"));

    public final BoolSetting shadows = add(new BoolSetting("Тени", true));
    public final NumberSetting shadowStrength = add(new NumberSetting("Сила теней", 52, 10, 100, 2, "%"));
    public final NumberSetting shadowBlur = add(new NumberSetting("Мягкость теней", 22, 8, 40, 1, " px"));

    public final ModeSetting accentEdge = add(new ModeSetting("Акцентная грань", ACCENT_THIN,
            ACCENT_THIN, ACCENT_GLOW, ACCENT_NONE));
    public final BoolSetting tintGlow = add(new BoolSetting("Живая дымка", false));

    public final ModeSetting sweep = add(new ModeSetting("Блик", "Мягкий", "Выкл", "Мягкий", "Яркий")
            .describe("Медленная полоса света проходит по блокам из угла в угол"));
    public final NumberSetting sweepEvery = add(
            new NumberSetting("Блик раз в", 12, 4, 30, 1).suffix(" с"));

    private static HudModule instance;

    public static HudModule get() {
        if (instance == null) {
            instance = zombie.client.module.ModuleManager.get(HudModule.class);
        }
        return instance;
    }

    public HudModule() {
        super("Hud", "Блоки поверх игры", Category.CLIENT);
        waveRadius.visibleWhen(() -> topStyle.is(TOP_WAVE));
        hugTop.visibleWhen(() -> !topStyle.is(TOP_ISLANDS));
        shadowStrength.visibleWhen(shadows::enabled);
        shadowBlur.visibleWhen(shadows::enabled);
        sweepEvery.visibleWhen(() -> !sweep.is("Выкл"));
        setEnabled(true);
        instance = this;
        zombie.client.combat.TotemPops.listen(zombie.client.hud.HudEvents::onPop);
    }

    public boolean isTopWave() {
        return topStyle.is(TOP_WAVE);
    }

    public boolean isTopStrip() {
        return topStyle.is(TOP_STRIP);
    }
}

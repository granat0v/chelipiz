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
    public static final String PRESET_GLASS = "Жидкое стекло";
    public static final String PRESET_STEALTH = "Стелс дым";
    public static final String PRESET_CRYSTAL = "Кристалл";

    public static final String TOP_WAVE = "Волна macOS";
    public static final String TOP_ISLANDS = "Островки";
    public static final String TOP_STRIP = "Полоса";

    public static final String SHAPE_SOFT = "Мягкие";
    public static final String SHAPE_PILL = "Капсулы";
    public static final String SHAPE_SHARP = "Строгие";
    public static final String SHAPE_FLAT = "Плоские";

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

    // ------------------------------------------------------------------ global material & silhouette

    public final ModeSetting stylePreset = add(new ModeSetting("Пресет материала", PRESET_GLASS,
            PRESET_GLASS, PRESET_STEALTH, PRESET_CRYSTAL)
            .describe("Жидкое стекло — в тон ClickGui; Стелс дым — плотный матовый; Кристалл — почти прозрачный"));

    public final ModeSetting topStyle = add(new ModeSetting("Стиль верха", TOP_WAVE, TOP_WAVE, TOP_ISLANDS, TOP_STRIP)
            .describe("Волна macOS плавно вытекает из верхнего края только там, где есть элементы"));
    public final NumberSetting waveRadius = add(new NumberSetting("Размах волны", 9, 4, 16, 1, " px"));
    public final BoolSetting hugTop = add(new BoolSetting("Вплотную к верху", true));

    public final ModeSetting shapeStyle = add(new ModeSetting("Форма блоков", SHAPE_SOFT,
            SHAPE_SOFT, SHAPE_PILL, SHAPE_SHARP, SHAPE_FLAT));
    public final NumberSetting cornerRadius = add(new NumberSetting("Скругление", 8.0, 0, 14, 0.5, " px"));
    public final NumberSetting bgOpacity = add(new NumberSetting("Плотность дымки", 22, 0, 88, 2, "%")
            .describe("Дополнительный дым поверх жидкого стекла; 22% — в тон ClickGui"));
    public final BoolSetting glassBlur = add(new BoolSetting("Размытие стекла", true));
    public final NumberSetting borderAlpha = add(new NumberSetting("Светлая кромка", 12, 0, 32, 1, "%"));

    public final BoolSetting shadows = add(new BoolSetting("Тени", true));
    public final NumberSetting shadowStrength = add(new NumberSetting("Сила теней", 20, 4, 65, 2, "%"));
    public final NumberSetting shadowBlur = add(new NumberSetting("Мягкость теней", 16, 6, 36, 1, " px"));

    public final ModeSetting accentEdge = add(new ModeSetting("Акцентная грань", ACCENT_NONE,
            ACCENT_NONE, ACCENT_THIN, ACCENT_GLOW));
    public final BoolSetting tintGlow = add(new BoolSetting("Живая дымка", false));

    public final ModeSetting sweep = add(new ModeSetting("Блик", "Выкл", "Выкл", "Мягкий", "Яркий")
            .describe("Медленная полоса света проходит по блокам из угла в угол"));
    public final NumberSetting sweepEvery = add(
            new NumberSetting("Блик раз в", 12, 4, 30, 1).suffix(" с"));

    // ------------------------------------------------------------------ dynamic bottom underglow

    public final BoolSetting bottomGlow = add(new BoolSetting("Подсветка снизу", true)
            .describe("Плавные дышащие просветы света вдоль нижней кромки каждой панели"));
    public final NumberSetting glowIntensity = add(new NumberSetting("Яркость подсветки", 42, 10, 100, 2, "%"));
    public final NumberSetting glowWidth = add(new NumberSetting("Ширина луча", 58, 25, 95, 5, "%"));
    public final NumberSetting glowSpeed = add(new NumberSetting("Скорость движения", 0.55, 0.0, 2.0, 0.05, "x")
            .describe("0x — спокойное дыхание на месте без хода вперёд-назад"));
    public final ModeSetting glowColor = add(new ModeSetting("Цвет подсветки", "Тема", "Тема", "Перелив", "Белый"));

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
        bgOpacity.visibleWhen(() -> stylePreset.is(PRESET_GLASS));
        shadowStrength.visibleWhen(shadows::enabled);
        shadowBlur.visibleWhen(shadows::enabled);
        sweepEvery.visibleWhen(() -> !sweep.is("Выкл"));
        glowIntensity.visibleWhen(bottomGlow::enabled);
        glowWidth.visibleWhen(bottomGlow::enabled);
        glowSpeed.visibleWhen(bottomGlow::enabled);
        glowColor.visibleWhen(bottomGlow::enabled);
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

package zombie.client.aqua;

import zombie.client.aqua.config.ThemePreset;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.Setting;
import zombie.client.module.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/**
 * Holds all ClickGUI & Interface design settings split cleanly into structured Studio cards.
 * Window dimensions are resized directly by dragging any of the 4 edges or 4 corners.
 */
public final class GuiSettings {
    public static final GuiSettings INSTANCE = new GuiSettings();

    public static final float DEFAULT_WIN_W = 620.0f;
    public static final float DEFAULT_WIN_H = 410.0f;
    public static final float MIN_WIN_W = 520.0f;
    public static final float MIN_WIN_H = 390.0f;

    // Card 1: Geometry & Frosted Glass Blur
    public final Module geometryAndBlurCard;
    public final NumberSetting cornerRadius;
    public final BoolSetting blurEnabled;
    public final NumberSetting blurStrength;
    public final NumberSetting windowOpacity;
    public final BoolSetting backdropDim;
    public final NumberSetting backdropDimStrength;
    public final BoolSetting surfaceOutline;
    public final NumberSetting outlineOpacity;
    public final BoolSetting ambientShadow;

    // Card 2: Accent & Surface Colors (all with full Alpha slider support!)
    public final Module surfaceColorsCard;
    public final ColorSetting accentColor;
    public final ColorSetting windowColor;
    public final ColorSetting sidebarColor;
    public final ColorSetting cardColor;
    public final ColorSetting controlColor;

    // Card 3: Typography & Border Colors (all with full Alpha slider support!)
    public final Module textColorsCard;
    public final ColorSetting primaryTextColor;
    public final ColorSetting secondaryTextColor;
    public final ColorSetting borderColor;

    // Card 4: Keybind, Motion, Scroll & Reset
    public final Module behaviorCard;
    public final BindSetting clickGuiBind;
    public final BoolSetting smoothAnimations;
    public final NumberSetting animationSpeed;
    public final BoolSetting smoothScroll;
    public final NumberSetting scrollSpeed;
    public final BoolSetting showDescriptions;
    public final BoolSetting rememberPosition;
    public final ActionSetting resetThemeAction;

    // Persisted responsive window dimensions & position
    private String activePreset = ThemePreset.AQUAMARINE.title;
    private float windowWidth = DEFAULT_WIN_W;
    private float windowHeight = DEFAULT_WIN_H;
    private float windowX = -1.0f;
    private float windowY = -1.0f;

    private GuiSettings() {
        ThemePreset def = ThemePreset.AQUAMARINE;

        // 1. Geometry & Glass Shader Card
        geometryAndBlurCard = new Module("Форма и шейдер блюра", "Геометрия панелей и размытие стекла", Category.CLIENT) {
            @Override
            public boolean isSettingsOnly() {
                return true;
            }
        };
        cornerRadius = new NumberSetting("Сила закругления", 16.0f, 0.0f, 26.0f, 1.0f, " px");
        blurEnabled = new BoolSetting("Размытие стекла", true);
        blurStrength = (NumberSetting) new NumberSetting("Сила блюра", 14.0f, 1.0f, 24.0f, 0.5f, "")
                .visibleWhen(() -> this.blurEnabled.getValue());
        windowOpacity = new NumberSetting("Плотность стекла", def.windowOpacity, 20.0f, 100.0f, 1.0f, "%");
        backdropDim = new BoolSetting("Затемнение фона", true);
        backdropDimStrength = (NumberSetting) new NumberSetting("Сила затемнения", 28.0f, 5.0f, 70.0f, 1.0f, "%")
                .visibleWhen(() -> this.backdropDim.getValue());
        surfaceOutline = new BoolSetting("Тонкие границы", true);
        outlineOpacity = (NumberSetting) new NumberSetting("Контраст границ", def.borderOpacity, 3.0f, 32.0f, 1.0f, "%")
                .visibleWhen(() -> this.surfaceOutline.getValue());
        ambientShadow = new BoolSetting("Мягкая тень окна", true);

        addAll(geometryAndBlurCard,
                cornerRadius,
                blurEnabled,
                blurStrength,
                windowOpacity,
                backdropDim,
                backdropDimStrength,
                surfaceOutline,
                outlineOpacity,
                ambientShadow
        );

        // 2. Surface & Accent Palette Card (allowAlpha = true on every color!)
        surfaceColorsCard = new Module("Цвета поверхностей", "Палитра акцента, окна, карточек и прозрачности", Category.CLIENT) {
            @Override
            public boolean isSettingsOnly() {
                return true;
            }
        };
        accentColor = new ColorSetting("Акцентный цвет", def.accent, true);
        windowColor = new ColorSetting("Фон окна", def.windowBg, true);
        sidebarColor = new ColorSetting("Боковая панель", def.sidebarBg, true);
        cardColor = new ColorSetting("Фон модулей", def.cardBg, true);
        controlColor = new ColorSetting("Фон контролов", def.controlBg, true);

        addAll(surfaceColorsCard,
                accentColor,
                windowColor,
                sidebarColor,
                cardColor,
                controlColor
        );

        // 3. Text & Hairline Palette Card (allowAlpha = true on every color!)
        textColorsCard = new Module("Типографика и контур", "Оттенки текста, иконок, контура и их альфа", Category.CLIENT) {
            @Override
            public boolean isSettingsOnly() {
                return true;
            }
        };
        primaryTextColor = new ColorSetting("Основной текст", def.primaryText, true);
        secondaryTextColor = new ColorSetting("Вторичный текст", def.secondaryText, true);
        borderColor = new ColorSetting("Оттенок границ", def.borderBase, true);

        addAll(textColorsCard,
                primaryTextColor,
                secondaryTextColor,
                borderColor
        );

        // 4. Keybind, Motion, Ergonomics & Reset Card
        behaviorCard = new Module("Управление и отклик", "Бинд меню, плавность переходов и сброс", Category.CLIENT) {
            @Override
            public boolean isSettingsOnly() {
                return true;
            }
        };
        clickGuiBind = new BindSetting("Бинд ClickGUI", GLFW.GLFW_KEY_RIGHT_SHIFT);
        smoothAnimations = new BoolSetting("Плавные анимации", true);
        animationSpeed = (NumberSetting) new NumberSetting("Скорость отклика", 1.0f, 0.5f, 2.0f, 0.1f, "x")
                .visibleWhen(() -> this.smoothAnimations.getValue());
        smoothScroll = new BoolSetting("Инерция скролла", true);
        scrollSpeed = new NumberSetting("Шаг прокрутки", 24.0f, 10.0f, 48.0f, 2.0f, " px");
        showDescriptions = new BoolSetting("Описания модулей", true);
        rememberPosition = new BoolSetting("Запоминать окно", true);
        resetThemeAction = new ActionSetting("Сбросить по умолчанию", 0, "rotate_ccw", this::resetAllToDefaults);

        addAll(behaviorCard,
                clickGuiBind,
                smoothAnimations,
                animationSpeed,
                smoothScroll,
                scrollSpeed,
                showDescriptions,
                rememberPosition,
                resetThemeAction
        );
    }

    private static void addAll(Module target, Setting... list) {
        for (Setting s : list) {
            target.add(s);
        }
    }

    public List<Module> getCards() {
        return List.of(geometryAndBlurCard, surfaceColorsCard, textColorsCard, behaviorCard);
    }

    public void applyPreset(ThemePreset preset) {
        this.activePreset = preset.title;
        accentColor.setArgb(preset.accent);
        windowColor.setArgb(preset.windowBg);
        sidebarColor.setArgb(preset.sidebarBg);
        cardColor.setArgb(preset.cardBg);
        controlColor.setArgb(preset.controlBg);
        primaryTextColor.setArgb(preset.primaryText);
        secondaryTextColor.setArgb(preset.secondaryText);
        borderColor.setArgb(preset.borderBase);
        windowOpacity.setValue(preset.windowOpacity);
        outlineOpacity.setValue(preset.borderOpacity);
    }

    public boolean matchesPreset(ThemePreset preset) {
        return activePreset != null
                && activePreset.equalsIgnoreCase(preset.title)
                && (accentColor.getArgb() & 0x00FFFFFF) == (preset.accent & 0x00FFFFFF)
                && (windowColor.getArgb() & 0x00FFFFFF) == (preset.windowBg & 0x00FFFFFF);
    }

    public void resetAllToDefaults() {
        cornerRadius.reset();
        blurEnabled.reset();
        blurStrength.reset();
        backdropDim.reset();
        backdropDimStrength.reset();
        surfaceOutline.reset();
        ambientShadow.reset();
        clickGuiBind.reset();
        smoothAnimations.reset();
        animationSpeed.reset();
        smoothScroll.reset();
        scrollSpeed.reset();
        showDescriptions.reset();
        rememberPosition.reset();
        applyPreset(ThemePreset.AQUAMARINE);
        windowWidth = DEFAULT_WIN_W;
        windowHeight = DEFAULT_WIN_H;
        windowX = -1.0f;
        windowY = -1.0f;
    }

    public String getActivePreset() {
        return activePreset;
    }

    public void setActivePreset(String activePreset) {
        this.activePreset = activePreset;
    }

    public float getWindowWidth() {
        return windowWidth;
    }

    public void setWindowWidth(float windowWidth) {
        this.windowWidth = Math.max(MIN_WIN_W, Math.min(1600.0f, windowWidth));
    }

    public float getWindowHeight() {
        return windowHeight;
    }

    public void setWindowHeight(float windowHeight) {
        this.windowHeight = Math.max(MIN_WIN_H, Math.min(1100.0f, windowHeight));
    }

    public float getWindowX() {
        return windowX;
    }

    public void setWindowX(float windowX) {
        this.windowX = windowX;
    }

    public float getWindowY() {
        return windowY;
    }

    public void setWindowY(float windowY) {
        this.windowY = windowY;
    }

    /** Every holder setting flattened (for persistence). */
    public java.util.List<zombie.client.module.setting.Setting<?>> allSettings() {
        java.util.List<zombie.client.module.setting.Setting<?>> all = new java.util.ArrayList<>();
        for (Module card : getCards()) {
            all.addAll(card.settings());
        }
        return all;
    }
}

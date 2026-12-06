package aquamarine.aquamarine2.client.ui.theme;

/** Every color a theme defines. The interface reads colors only through these roles. */
public enum ThemeColor {
    BACKGROUND("background", "Фон панелей"),
    ACCENT("accent", "Акцент"),
    ACCENT_2("accent2", "Второй цвет логотипа"),
    ON_ACCENT("onAccent", "Текст на акценте"),
    TEXT("text", "Текст"),
    TEXT_DIM("textDim", "Вторичный текст"),
    TEXT_FAINT("textFaint", "Подписи"),
    SURFACE("surface", "Карточки"),
    SURFACE_HOVER("surfaceHover", "Карточки под курсором"),
    SURFACE_ACTIVE("surfaceActive", "Нажатые элементы"),
    CONTROL("control", "Выключенные переключатели"),
    KNOB("knob", "Ползунки"),
    WELL("well", "Углубления"),
    HAIRLINE("hairline", "Контуры"),
    SHADOW("shadow", "Тень"),
    HIGHLIGHT("highlight", "Блик стекла"),
    WARN("warn", "Предупреждения");

    public final String key;
    public final String label;

    ThemeColor(String key, String label) {
        this.key = key;
        this.label = label;
    }

    public static ThemeColor byKey(String key) {
        for (ThemeColor color : values()) {
            if (color.key.equals(key)) {
                return color;
            }
        }
        return null;
    }
}

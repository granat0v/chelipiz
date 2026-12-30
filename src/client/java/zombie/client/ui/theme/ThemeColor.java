package zombie.client.ui.theme;

/** Every color a theme defines. The interface reads colors only through these roles. */
public enum ThemeColor {
    BACKGROUND("background", "Panel background"),
    ACCENT("accent", "Accent"),
    ACCENT_2("accent2", "Second logo colour"),
    ON_ACCENT("onAccent", "Text on accent"),
    TEXT("text", "Text"),
    TEXT_DIM("textDim", "Secondary text"),
    TEXT_FAINT("textFaint", "Captions"),
    SURFACE("surface", "Cards"),
    SURFACE_HOVER("surfaceHover", "Cards under the cursor"),
    SURFACE_ACTIVE("surfaceActive", "Pressed controls"),
    CONTROL("control", "Switches off"),
    KNOB("knob", "Knobs"),
    WELL("well", "Wells"),
    HAIRLINE("hairline", "Outlines"),
    SHADOW("shadow", "Shadow"),
    HIGHLIGHT("highlight", "Glass highlight"),
    WARN("warn", "Warnings");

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

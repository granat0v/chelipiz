package aquamarine.aquamarine2.client.ui.theme;

/** Numeric theme parameters: how dense, blurred and glassy the surfaces are and how round. */
public enum ThemeParam {
    OPACITY("opacity", "Плотность фона", 0.2f, 1f, 0.01f, true),
    BLUR("blur", "Размытие", 0f, 1f, 0.01f, true),
    GLASS("glass", "Преломление стекла", 0f, 1f, 0.01f, true),
    RADIUS("radius", "Скругление панели", 6f, 26f, 1f, false),
    CARD_RADIUS("cardRadius", "Скругление карточек", 2f, 18f, 1f, false);

    public final String key;
    public final String label;
    public final float min;
    public final float max;
    public final float step;
    /** Shown as percent in the editor. */
    public final boolean percent;

    ThemeParam(String key, String label, float min, float max, float step, boolean percent) {
        this.key = key;
        this.label = label;
        this.min = min;
        this.max = max;
        this.step = step;
        this.percent = percent;
    }

    public float clamp(float v) {
        return Float.isNaN(v) ? min : Math.max(min, Math.min(max, v));
    }

    public static ThemeParam byKey(String key) {
        for (ThemeParam param : values()) {
            if (param.key.equals(key)) {
                return param;
            }
        }
        return null;
    }
}

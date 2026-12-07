package aquamarine.aquamarine2.client.module.setting;

public final class ColorSetting extends Setting<Integer> {
    private final boolean alpha;

    public ColorSetting(String name, int defaultArgb, boolean alpha) {
        super(name, alpha ? defaultArgb : defaultArgb | 0xFF000000);
        this.alpha = alpha;
    }

    public ColorSetting(String name, int defaultArgb) {
        this(name, defaultArgb, true);
    }

    @Override
    protected Integer sanitize(Integer newValue) {
        if (newValue == null) {
            return defaultValue();
        }
        return alpha ? newValue : newValue | 0xFF000000;
    }

    public boolean hasAlpha() {
        return alpha;
    }

    public int argb() {
        return value;
    }

    public int getArgb() {
        return value;
    }
}

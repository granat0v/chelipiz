package aquamarine.aquamarine2.client.module.setting;

public final class ColorSetting extends Setting<Integer> {
    private final boolean alpha;

    public ColorSetting(String name, int defaultArgb, boolean alpha) {
        super(name, defaultArgb);
        this.alpha = alpha;
    }

    public boolean hasAlpha() {
        return alpha;
    }

    public int argb() {
        return value;
    }
}

package aquamarine.aquamarine2.client.module.setting;

public final class SliderSetting extends Setting {
    public double value;
    public final double min;
    public final double max;
    public final double step;
    public final String suffix;

    public SliderSetting(String name, String desc, double def, double min, double max, double step) {
        this(name, desc, def, min, max, step, "");
    }

    public SliderSetting(String name, String desc, double def, double min, double max, double step, String suffix) {
        super(name, desc);
        value = def;
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix;
    }

    public void set(double v) {
        double snapped = Math.round(v / step) * step;
        value = Math.max(min, Math.min(max, snapped));
    }

    public float fraction() {
        return (float) ((value - min) / (max - min));
    }

    public String display() {
        if (step >= 1) return String.format("%d%s", Math.round(value), suffix);
        if (step >= 0.1) return String.format("%.1f%s", value, suffix);
        return String.format("%.2f%s", value, suffix);
    }

    @Override
    public String serialize() {
        return Double.toString(value);
    }

    @Override
    public void deserialize(String v) {
        try {
            value = Double.parseDouble(v);
        } catch (NumberFormatException ignored) {
        }
    }

    @Override
    public float height() {
        return 30f;
    }
}

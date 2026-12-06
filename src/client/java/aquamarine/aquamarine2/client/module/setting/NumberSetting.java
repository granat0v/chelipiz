package aquamarine.aquamarine2.client.module.setting;

import java.util.Locale;

public final class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;
    private final String suffix;

    public NumberSetting(String name, double defaultValue, double min, double max, double step) {
        this(name, defaultValue, min, max, step, "");
    }

    public NumberSetting(String name, double defaultValue, double min, double max, double step, String suffix) {
        super(name, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix;
    }

    @Override
    public void set(Double v) {
        double snapped = Math.round((v - min) / step) * step + min;
        super.set(Math.max(min, Math.min(max, snapped)));
    }

    public double min() {
        return min;
    }

    public double max() {
        return max;
    }

    public double step() {
        return step;
    }

    public String suffix() {
        return suffix;
    }

    public float progress() {
        return (float) ((value - min) / (max - min));
    }

    public int decimals() {
        if (step >= 1.0) {
            return 0;
        }
        String s = String.valueOf(step);
        int dot = s.indexOf('.');
        return dot < 0 ? 0 : Math.min(3, s.length() - dot - 1);
    }

    public String format() {
        return String.format(Locale.ROOT, "%." + decimals() + "f", value);
    }
}

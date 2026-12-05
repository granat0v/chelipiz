package aquamarine.aquamarine2.client.setting;

import java.util.Locale;

public final class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;
    private final String suffix;
    private final int decimals;
    public float fillAnim = 0.0f;

    public NumberSetting(String id, String nameRu, String nameEn, double defaultValue, double min, double max, double step, String suffix) {
        super(id, nameRu, nameEn, clampAndSnap(defaultValue, min, max, step));
        this.min = min;
        this.max = max;
        this.step = Math.max(0.0001, step);
        this.suffix = suffix != null ? suffix : "";
        this.decimals = computeDecimals(this.step);
        this.fillAnim = normalized();
    }

    private static int computeDecimals(double step) {
        if (Math.abs(step - Math.rint(step)) < 1e-6) return 0;
        if (Math.abs(step * 10.0 - Math.rint(step * 10.0)) < 1e-5) return 1;
        return 2;
    }

    private static double clampAndSnap(double val, double min, double max, double step) {
        double clamped = Math.max(min, Math.min(max, val));
        if (step > 0.0) {
            clamped = min + Math.round((clamped - min) / step) * step;
            clamped = Math.max(min, Math.min(max, clamped));
        }
        return clamped;
    }

    @Override
    public void set(Double newValue) {
        if (newValue != null) {
            this.value = clampAndSnap(newValue, min, max, step);
        }
    }

    public float floatValue() {
        return value.floatValue();
    }

    public int intValue() {
        return (int) Math.round(value);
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

    public float normalized() {
        if (max <= min) return 0.0f;
        return (float) ((value - min) / (max - min));
    }

    public void setNormalized(float norm) {
        float t = Math.max(0.0f, Math.min(1.0f, norm));
        set(min + t * (max - min));
    }

    public String formatValue() {
        String num = String.format(Locale.US, "%." + decimals + "f", value);
        return suffix.isEmpty() ? num : (num + suffix);
    }

    public String formatRawNumber() {
        return String.format(Locale.US, "%." + decimals + "f", value);
    }
}

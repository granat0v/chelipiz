package zombie.client.module.setting;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;
    private final int decimals;
    private String suffix;

    public NumberSetting(String name, double defaultValue, double min, double max, double step) {
        this(name, defaultValue, min, max, step, "");
    }

    public NumberSetting(String name, double defaultValue, double min, double max, double step, String suffix) {
        super(name, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix;
        this.decimals = Math.max(0, BigDecimal.valueOf(step).stripTrailingZeros().scale());
    }

    @Override
    protected Double sanitize(Double v) {
        if (v == null || v.isNaN()) {
            return defaultValue();
        }
        double clamped = Math.max(min, Math.min(max, v));
        double snapped = min + Math.round((clamped - min) / step) * step;
        snapped = Math.max(min, Math.min(max, snapped));
        return BigDecimal.valueOf(snapped).setScale(Math.min(6, decimals), RoundingMode.HALF_UP).doubleValue();
    }

    /** Sets the unit drawn after the value. */
    public NumberSetting suffix(String suffix) {
        this.suffix = suffix;
        return this;
    }

    public double min() {
        return min;
    }

    public double max() {
        return max;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public double step() {
        return step;
    }

    /** The unit after the value, in the interface language (" bl" reads " бл" in Russian). */
    public String suffix() {
        return zombie.client.i18n.Lang.t(suffix);
    }

    public float getFloat() {
        return value.floatValue();
    }

    public int getInt() {
        return (int) Math.round(value);
    }

    public float progress() {
        return max == min ? 0f : (float) ((value - min) / (max - min));
    }

    public int decimals() {
        return Math.min(3, decimals);
    }

    private float visualFraction = -1.0f;

    /** Float accessors used by the windowed ClickGUI widgets. */
    public float getValue() {
        return getFloat();
    }

    public void setValue(float newValue) {
        set((double) newValue);
    }

    public float getFraction() {
        return progress();
    }

    public float getVisualFraction() {
        if (visualFraction < 0.0f) {
            visualFraction = progress();
        }
        return visualFraction;
    }

    public void setVisualFraction(float visualFraction) {
        this.visualFraction = visualFraction;
    }

    public void setFromFraction(float fraction) {
        float f = Math.max(0.0f, Math.min(1.0f, fraction));
        set(min + (max - min) * f);
    }

    public double getStep() {
        return step;
    }

    /** The value as drawn on a slider readout: number plus its unit. */
    public String formatValue() {
        return format() + suffix();
    }

    public String format() {
        return decimals() == 0
                ? Long.toString(Math.round(value))
                : BigDecimal.valueOf(value).setScale(decimals(), RoundingMode.HALF_UP).toPlainString();
    }
}

package zombie.client.module.setting;

/**
 * Числовая настройка (double) с ограничениями min/max и шагом.
 */
public class NumberSetting extends Setting {

    private final double min;
    private final double max;
    private final double step;
    private double value;

    public NumberSetting(String name, double value, double min, double max, double step) {
        super(name);
        this.min = min;
        this.max = max;
        this.step = step;
        setValue(value);
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        double clamped = Math.max(min, Math.min(max, value));
        if (step > 0) {
            clamped = min + Math.round((clamped - min) / step) * step;
            clamped = Math.max(min, Math.min(max, clamped));
        }
        this.value = clamped;
    }

    public void set(double value) {
        setValue(value);
    }

    public float getFloat() {
        return (float) value;
    }

    public int getInt() {
        return (int) Math.round(value);
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public double getStep() {
        return step;
    }
}

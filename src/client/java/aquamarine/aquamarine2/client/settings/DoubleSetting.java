package aquamarine.aquamarine2.client.settings;

public final class DoubleSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public DoubleSetting(String name, String description, double value, double min, double max, double step) {
        super(name, description, value);
        this.min = min;
        this.max = max;
        this.step = step;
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

    public double getNormalized() {
        if (max <= min) return 0;
        return (get() - min) / (max - min);
    }

    public void setNormalized(double t) {
        double v = min + Math.max(0, Math.min(1, t)) * (max - min);
        if (step > 0) v = Math.round(v / step) * step;
        set(clamp(v));
    }

    private double clamp(double v) {
        return Math.max(min, Math.min(max, v));
    }

    public String format() {
        double v = get();
        if (step >= 1) return Integer.toString((int) Math.round(v));
        String s = String.format(java.util.Locale.ROOT, "%.2f", v);
        if (s.endsWith("0")) s = String.format(java.util.Locale.ROOT, "%.1f", v);
        if (s.endsWith(".0")) s = s.substring(0, s.length() - 2);
        return s;
    }

    @Override
    public Object toJson() {
        return get();
    }

    @Override
    public void fromJson(Object json) {
        if (json instanceof Number n) set(clamp(n.doubleValue()));
    }
}

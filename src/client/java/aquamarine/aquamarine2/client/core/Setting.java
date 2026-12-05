package aquamarine.aquamarine2.client.core;

import aquamarine.aquamarine2.client.util.Color;

import java.util.function.Consumer;

/**
 * A single module setting. The GUI renders widgets for each setting type.
 */
public abstract class Setting<T> {
    public final String name;
    public final T defaultValue;
    public T value;

    public Setting(String name, T defaultValue) {
        this.name = name;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public void set(T value) {
        this.value = value;
        onChanged(value);
    }

    protected void onChanged(T value) {}

    public void reset() {
        set(defaultValue);
    }

    // ------------------------------------------------------------------

    public static class Bool extends Setting<Boolean> {
        public Bool(String name, boolean def) {
            super(name, def);
        }
    }

    public static class Int extends Setting<Integer> {
        public final int min, max;
        public Int(String name, int def, int min, int max) {
            super(name, def);
            this.min = min;
            this.max = max;
        }
    }

    public static class DoubleS extends Setting<Double> {
        public final double min, max;
        public DoubleS(String name, double def, double min, double max) {
            super(name, def);
            this.min = min;
            this.max = max;
        }
    }

    public static class EnumS<T extends Enum<T>> extends Setting<T> {
        public final Class<T> enumClass;
        public EnumS(String name, T def) {
            super(name, def);
            this.enumClass = def.getDeclaringClass();
        }
        public T[] values() {
            return enumClass.getEnumConstants();
        }
        public void setByOrdinal(int ordinal) {
            T[] vals = values();
            if (vals.length == 0) return;
            set(vals[Math.floorMod(ordinal, vals.length)]);
        }
    }

    public static class ColorS extends Setting<Color> {
        public ColorS(String name, Color def) {
            super(name, def);
        }
    }

    public static class Key extends Setting<Integer> {
        public Key(String name, int def) {
            super(name, def);
        }
    }

    public static class StringS extends Setting<String> {
        public StringS(String name, String def) {
            super(name, def);
        }
    }
}

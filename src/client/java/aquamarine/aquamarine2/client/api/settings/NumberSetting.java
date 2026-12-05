package aquamarine.aquamarine2.client.api.settings;

import aquamarine.aquamarine2.client.api.Setting;
import aquamarine.aquamarine2.client.util.Maths;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import java.util.Locale;

public final class NumberSetting extends Setting {
    public float value;
    public final float min, max, step;
    public final String suffix;

    public NumberSetting(String name, float def, float min, float max, float step) {
        this(name, def, min, max, step, "");
    }

    public NumberSetting(String name, float def, float min, float max, float step, String suffix) {
        super(name);
        this.value = def;
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix == null ? "" : suffix;
    }

    public float get() { return value; }
    public float getFloat() { return value; }
    public int getInt() { return Math.round(value); }

    public void setValue(float v) {
        if (step > 0f) {
            v = Math.round(v / step) * step;
        }
        this.value = Maths.clamp(v, min, max);
    }

    public String formatted() {
        if (step >= 1f) {
            return Math.round(value) + suffix;
        } else if (step >= 0.1f) {
            return String.format(Locale.ROOT, "%.1f%s", value, suffix);
        }
        return String.format(Locale.ROOT, "%.2f%s", value, suffix);
    }

    @Override
    public JsonElement write() {
        return new JsonPrimitive(value);
    }

    @Override
    public void read(JsonElement e) {
        if (e != null && e.isJsonPrimitive()) setValue(e.getAsFloat());
    }
}

package aquamarine.aquamarine2.client.api.settings;

import aquamarine.aquamarine2.client.api.Setting;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class ColorSetting extends Setting {
    /** Packed ARGB (0xAARRGGBB). */
    public int value;
    public final boolean allowAlpha;

    public ColorSetting(String name, int def) {
        this(name, def, false);
    }

    public ColorSetting(String name, int def, boolean allowAlpha) {
        super(name);
        this.value = def;
        this.allowAlpha = allowAlpha;
    }

    public int get() { return value; }
    public void set(int argb) { this.value = argb; }

    @Override
    public JsonElement write() {
        return new JsonPrimitive(value);
    }

    @Override
    public void read(JsonElement e) {
        if (e != null && e.isJsonPrimitive()) value = e.getAsInt();
    }
}

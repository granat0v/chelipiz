package aquamarine.aquamarine2.client.api.settings;

import aquamarine.aquamarine2.client.api.Setting;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class BooleanSetting extends Setting {
    public boolean value;

    public BooleanSetting(String name, boolean def) {
        super(name);
        this.value = def;
    }

    public boolean get() { return value; }
    public void set(boolean v) { this.value = v; }
    public void toggle() { this.value = !this.value; }

    @Override
    public JsonElement write() {
        return new JsonPrimitive(value);
    }

    @Override
    public void read(JsonElement e) {
        if (e != null && e.isJsonPrimitive()) value = e.getAsBoolean();
    }
}

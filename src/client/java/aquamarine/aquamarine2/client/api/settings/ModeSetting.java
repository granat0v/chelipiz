package aquamarine.aquamarine2.client.api.settings;

import aquamarine.aquamarine2.client.api.Setting;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class ModeSetting extends Setting {
    public final String[] modes;
    public int index;

    public ModeSetting(String name, String[] modes, int def) {
        super(name);
        this.modes = modes;
        this.index = Math.max(0, Math.min(modes.length - 1, def));
    }

    public ModeSetting(String name, String defaultMode, String... modes) {
        super(name);
        this.modes = modes;
        int found = 0;
        for (int i = 0; i < modes.length; i++) {
            if (modes[i].equalsIgnoreCase(defaultMode)) {
                found = i;
                break;
            }
        }
        this.index = found;
    }

    public String get() {
        return modes[Math.max(0, Math.min(modes.length - 1, index))];
    }

    public boolean is(String mode) {
        return get().equalsIgnoreCase(mode);
    }

    public void set(String mode) {
        for (int i = 0; i < modes.length; i++) {
            if (modes[i].equalsIgnoreCase(mode)) {
                index = i;
                return;
            }
        }
    }

    public void cycle(int delta) {
        index = (index + delta % modes.length + modes.length) % modes.length;
    }

    @Override
    public JsonElement write() {
        return new JsonPrimitive(get());
    }

    @Override
    public void read(JsonElement e) {
        if (e == null || !e.isJsonPrimitive()) return;
        JsonPrimitive p = e.getAsJsonPrimitive();
        if (p.isNumber()) {
            index = Math.max(0, Math.min(modes.length - 1, p.getAsInt()));
        } else if (p.isString()) {
            set(p.getAsString());
        }
    }
}

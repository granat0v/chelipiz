package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.module.setting.Setting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** A toggleable client feature with settings. */
public final class Module {
    public final String id;
    public final String name;
    public final String desc;
    public final Category category;
    public final String icon;
    public boolean enabled;
    public final List<Setting> settings = new ArrayList<>();

    public Module(String id, String name, String desc, Category category, String icon, boolean defEnabled, Setting... settings) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.category = category;
        this.icon = icon;
        this.enabled = defEnabled;
        for (Setting s : settings) this.settings.add(s);
    }

    @SuppressWarnings("unchecked")
    public <T extends Setting> T get(String name) {
        for (Setting s : settings) {
            if (s.name.equals(name)) return (T) s;
        }
        return null;
    }

    public void setEnabled(boolean on) {
        enabled = on;
        Config.moduleEnabled.put(id, on);
        Config.markDirty();
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void saveSetting(Setting s) {
        Config.moduleSettings.computeIfAbsent(id, k -> new HashMap<>()).put(s.name, s.serialize());
        Config.markDirty();
    }

    public void load() {
        Boolean e = Config.moduleEnabled.get(id);
        if (e != null) enabled = e;
        Map<String, String> m = Config.moduleSettings.get(id);
        if (m != null) {
            for (Setting s : settings) {
                String v = m.get(s.name);
                if (v != null) s.deserialize(v);
            }
        }
    }
}

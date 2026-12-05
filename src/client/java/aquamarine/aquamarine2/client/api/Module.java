package aquamarine.aquamarine2.client.api;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import aquamarine.aquamarine2.client.manager.NotificationManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for every client feature. Owns typed settings and reacts to toggles and client ticks.
 */
public abstract class Module {

    public final String name;
    public final Category category;
    public final String description;
    public boolean enabled;
    public final List<Setting> settings = new ArrayList<>();
    public KeybindSetting keybind;

    public Module(String name, Category category) {
        this(name, category, "");
    }

    public Module(String name, Category category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
    }

    public void toggle() {
        boolean next = !enabled;
        setEnabled(next);
        Aquamarine aq = Aquamarine.peek();
        if (aq != null && aq.isInitialized() && aq.themes().settings().toggleNotifications) {
            aq.notifications().push(
                    name,
                    next ? "Enabled" : "Disabled",
                    next ? NotificationManager.Kind.SUCCESS : NotificationManager.Kind.INFO
            );
            aq.hud().notifyIslandEvent(name, next);
        }
    }

    public void setEnabled(boolean e) {
        if (enabled != e) {
            enabled = e;
            onToggle(e);
        }
    }

    protected void onToggle(boolean enabled) {
    }

    public void onClientTick() {
    }

    public void addSetting(Setting s) {
        settings.add(s);
        if (s instanceof KeybindSetting k) keybind = k;
    }

    public List<Setting> getSettings() {
        return settings;
    }

    @Override
    public String toString() {
        return name;
    }
}

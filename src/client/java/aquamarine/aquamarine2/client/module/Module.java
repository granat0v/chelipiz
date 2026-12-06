package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.hud.HudEvents;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();
    private final BindSetting bind;
    private boolean enabled;

    protected Module(String name, String description, Category category) {
        this(name, description, category, -1);
    }

    protected Module(String name, String description, Category category, int defaultKey) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.bind = new BindSetting(category == Category.CLIENT ? "Открывать клавишей" : "Клавиша", defaultKey);
    }

    protected <S extends Setting<?>> S add(S setting) {
        settings.add(setting);
        return setting;
    }

    public List<Setting<?>> settings() {
        return Collections.unmodifiableList(settings);
    }

    public BindSetting bind() {
        return bind;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public Category category() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean value) {
        if (enabled == value) {
            return;
        }
        enabled = value;
        if (value) {
            onEnable();
        } else {
            onDisable();
        }
        HudEvents.onToggle(this, value);
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    public void onTick() {
    }

    /** Short state shown next to the name in the module list, usually the mode. */
    public String suffix() {
        for (Setting<?> setting : settings) {
            if (setting instanceof aquamarine.aquamarine2.client.module.setting.ModeSetting mode) {
                return mode.get();
            }
        }
        return "";
    }

    /** Modules that only hold settings for a client page and are never toggled from a card. */
    public boolean isSettingsOnly() {
        return false;
    }
}

package zombie.client.module;

import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.Setting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    protected static final net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();
    private final BindSetting bind;
    private boolean enabled;
    /** Factory on/off state, restored by a config reset. */
    private boolean enabledByDefaultValue;
    /** Listed in the HUD module list (FreeLook and Zoom are not: their keys are momentary). */
    private boolean drawn = true;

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

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    /** The description as drawn (translated when the table has it). */
    public String displayDescription() {
        return zombie.client.i18n.Lang.t(description);
    }

    public BindSetting getBind() {
        return bind;
    }

    public List<Setting<?>> getSettings() {
        return settings();
    }

    public boolean isDrawn() {
        return drawn;
    }

    public void setDrawn(boolean value) {
        drawn = value;
    }

    /** Initial state before the config is loaded; does not fire callbacks. */
    protected void enabledByDefault() {
        enabled = true;
        enabledByDefaultValue = true;
    }

    /** The factory on/off state a config reset restores. */
    public boolean isEnabledByDefault() {
        return enabledByDefaultValue;
    }

    /** Any key pressed in game (no screen open) while the module is enabled; for modules with extra binds. */
    public void onKeyPressed(int key) {
    }

    /** Any key released in game while the module is enabled. */
    public void onKeyReleased(int key) {
    }

    /** Momentary modules are on only while used: no notification and no saved on/off state. */
    public boolean isMomentary() {
        return false;
    }

    /** False for modules whose keys live in their settings (Zoom, FreeLook): the KeyBinds HUD skips them. */
    public boolean listedInKeyBinds() {
        return !isMomentary();
    }

    /** Text next to the name in the module list, or null for the default (the first mode). */
    public String getSuffix() {
        return null;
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
        for (java.util.function.BiConsumer<Module, Boolean> watcher : TOGGLE_WATCHERS) {
            watcher.accept(this, value);
        }
    }

    private static final List<java.util.function.BiConsumer<Module, Boolean>> TOGGLE_WATCHERS =
            new java.util.concurrent.CopyOnWriteArrayList<>();

    /** Hears every module switching on or off (the undo history and the interface sounds). */
    public static void watchToggles(java.util.function.BiConsumer<Module, Boolean> watcher) {
        TOGGLE_WATCHERS.add(watcher);
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    public void onTick() {
    }

    /** Head-of-tick phase (before the movement packet) — combat actions belong here. */
    public void onTickStart() {
    }

    /** Short state shown next to the name in the module list, usually the mode. */
    public String suffix() {
        String own = getSuffix();
        if (own != null) {
            return own;
        }
        for (Setting<?> setting : settings) {
            if (setting instanceof zombie.client.module.setting.ModeSetting mode) {
                return mode.get();
            }
        }
        return "";
    }

    /** Modules that only hold settings for a client page and are never toggled from a card. */
    public boolean isSettingsOnly() {
        return false;
    }

    /**
     * True for modules whose settings live on a page of their own (Ambience): the card keeps its
     * on/off switch and its bind, but does not fold the settings out under the row.
     */
    public boolean settingsOnPage() {
        return false;
    }
}

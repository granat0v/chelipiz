package aquamarine.aquamarine2.client.core;

import aquamarine.aquamarine2.client.util.Anim;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all modules.
 */
public abstract class Module {
    public final Category category;
    public final String name;
    public String description = "";

    private boolean enabled;

    /** Keybind (GLFW keycode), -1 = none. */
    public int key = GLFW.GLFW_KEY_UNKNOWN;

    /** Internal: previous polled key state for edge detection. */
    public boolean keyWasDown;

    /** Animation used by the HUD array list (0 = hidden, 1 = shown). */
    public final Anim arrayListAnim = new Anim(0, 9);

    public final List<Setting<?>> settings = new ArrayList<>();

    public Module(Category category, String name) {
        this.category = category;
        this.name = name;
    }

    public Module(Category category, String name, String description) {
        this.category = category;
        this.name = name;
        this.description = description;
    }

    protected <T extends Setting<?>> T add(T setting) {
        settings.add(setting);
        return setting;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        setEnabled(!enabled, true);
    }

    public void setEnabled(boolean enabled, boolean animate) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;

        if (animate) {
            arrayListAnim.setTarget(enabled ? 1 : 0);
        } else {
            arrayListAnim.setValue(enabled ? 1 : 0);
        }

        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void setKey(int key) {
        this.key = key;
        onKeybind();
    }

    protected void onKeybind() {}

    protected void onEnable() {}

    protected void onDisable() {}

    /** Called every client tick while enabled. */
    public void onTick() {}
}

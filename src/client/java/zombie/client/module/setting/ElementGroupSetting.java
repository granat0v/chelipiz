package zombie.client.module.setting;

import java.util.Collections;
import java.util.List;

/**
 * Compact expandable per-element setting group (used by the HUD module): a single tidy row with its
 * own toggle switch and an expandable drawer of sub-settings. The group value itself is unused —
 * the toggle child carries the on/off state. Saves nothing under its own name.
 */
public final class ElementGroupSetting extends Setting<Boolean> {
    private final String iconName;
    private final BoolSetting toggleSetting;
    private final List<Setting<?>> subSettings;

    private boolean expanded;
    private float expandProgress;
    private float hoverProgress;

    /** Archive-style overload: (id, display name, icon, toggle, children...). The id is not persisted. */
    public ElementGroupSetting(String id, String name, String iconName, BoolSetting toggleSetting, Setting<?>... children) {
        this(name, iconName, toggleSetting, children);
    }

    public ElementGroupSetting(String name, String iconName, BoolSetting toggleSetting, Setting<?>... children) {
        super(name, toggleSetting != null && toggleSetting.enabled());
        this.iconName = iconName;
        this.toggleSetting = toggleSetting;
        this.subSettings = children == null ? List.of() : List.of(children);
    }

    public String getIconName() {
        return iconName;
    }

    public BoolSetting getToggleSetting() {
        return toggleSetting;
    }

    public List<Setting<?>> getSubSettings() {
        return Collections.unmodifiableList(subSettings);
    }

    public boolean hasVisibleSubSettings() {
        for (Setting<?> sub : subSettings) {
            if (sub.isVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public void toggleExpanded() {
        this.expanded = !this.expanded;
    }

    public float getExpandProgress() {
        return expandProgress;
    }

    public void setExpandProgress(float expandProgress) {
        this.expandProgress = expandProgress;
    }

    public float getHoverProgress() {
        return hoverProgress;
    }

    public void setHoverProgress(float hoverProgress) {
        this.hoverProgress = hoverProgress;
    }

    @Override
    public void reset() {
        if (toggleSetting != null) {
            toggleSetting.reset();
        }
        for (Setting<?> sub : subSettings) {
            sub.reset();
        }
    }
}

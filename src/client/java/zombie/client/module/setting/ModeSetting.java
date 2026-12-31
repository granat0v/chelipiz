package zombie.client.module.setting;

import zombie.client.i18n.Lang;

import java.util.List;

public final class ModeSetting extends Setting<String> {
    private final List<String> modes;

    public ModeSetting(String name, String defaultValue, String... modes) {
        super(name, defaultValue);
        this.modes = List.of(modes);
    }

    public List<String> modes() {
        return modes;
    }

    public List<String> getModes() {
        return modes;
    }

    /** A mode as drawn (translated when the table has it). */
    public static String label(String mode) {
        return Lang.t(mode);
    }

    public boolean is(String mode) {
        return value.equalsIgnoreCase(mode);
    }

    public int index() {
        return Math.max(0, modes.indexOf(value));
    }

    /** Accessor pair used by the windowed ClickGUI widgets. */
    public String getValue() {
        return get();
    }

    public void setValue(String newValue) {
        set(newValue);
    }

    public int getIndex() {
        return index();
    }

    public void setIndex(int idx) {
        if (idx >= 0 && idx < modes.size()) {
            set(modes.get(idx));
        }
    }

    public void cycleNext() {
        cycle(1);
    }

    public void cycle(int direction) {
        int size = modes.size();
        set(modes.get(((index() + direction) % size + size) % size));
    }

    @Override
    protected String sanitize(String newValue) {
        if (newValue != null) {
            for (String mode : modes) {
                if (mode.equalsIgnoreCase(newValue)) {
                    return mode;
                }
            }
        }
        return value == null ? defaultValue() : value;
    }
}

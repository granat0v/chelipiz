package aquamarine.aquamarine2.client.module.setting;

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

    public boolean is(String mode) {
        return value.equals(mode);
    }
}

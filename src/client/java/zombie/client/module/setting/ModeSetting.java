package zombie.client.module.setting;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Настройка-переключатель между режимами.
 */
public class ModeSetting extends Setting {

    private final List<String> modes;
    private String value;

    public ModeSetting(String name, String defaultValue, String... modes) {
        super(name);
        this.modes = Collections.unmodifiableList(Arrays.asList(modes));
        this.value = defaultValue;
    }

    public boolean is(String mode) {
        return value != null && value.equalsIgnoreCase(mode);
    }

    public String get() {
        return value;
    }

    public void set(String mode) {
        for (String candidate : modes) {
            if (candidate.equalsIgnoreCase(mode)) {
                this.value = candidate;
                return;
            }
        }
    }

    public List<String> getModes() {
        return modes;
    }
}

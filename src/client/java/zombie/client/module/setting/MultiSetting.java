package zombie.client.module.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Множественный выбор опций (чекбоксы).
 */
public class MultiSetting extends Setting {

    private final List<String> options;
    private final Set<String> selected = new LinkedHashSet<>();

    public MultiSetting(String name, String... options) {
        super(name);
        this.options = Collections.unmodifiableList(Arrays.asList(options));
    }

    public boolean has(String option) {
        return selected.stream().anyMatch(entry -> entry.equalsIgnoreCase(option));
    }

    public boolean isEnabled(String option) {
        return has(option);
    }

    public void toggle(String option) {
        if (has(option)) {
            selected.removeIf(entry -> entry.equalsIgnoreCase(option));
        } else {
            selected.add(option);
        }
    }

    public void setEnabled(String option, boolean enabled) {
        if (enabled) {
            if (!has(option)) {
                selected.add(option);
            }
        } else {
            selected.removeIf(entry -> entry.equalsIgnoreCase(option));
        }
    }

    public List<String> getSelected() {
        return Collections.unmodifiableList(new ArrayList<>(selected));
    }

    public List<String> getOptions() {
        return options;
    }
}

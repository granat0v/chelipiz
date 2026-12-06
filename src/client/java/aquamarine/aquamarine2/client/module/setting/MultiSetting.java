package aquamarine.aquamarine2.client.module.setting;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Several options that can be enabled independently, e.g. target types. */
public final class MultiSetting extends Setting<Set<String>> {
    private final List<String> options;

    public MultiSetting(String name, List<String> options, String... enabled) {
        super(name, new LinkedHashSet<>(List.of(enabled)));
        this.options = List.copyOf(options);
    }

    public List<String> options() {
        return options;
    }

    public boolean has(String option) {
        return value.contains(option);
    }

    public void toggle(String option) {
        Set<String> next = new LinkedHashSet<>(value);
        if (!next.remove(option)) {
            next.add(option);
        }
        set(next);
    }
}

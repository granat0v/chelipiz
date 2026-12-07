package aquamarine.aquamarine2.client.module.setting;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Several options that can be enabled independently, e.g. target types. */
public final class MultiSetting extends Setting<Set<String>> {
    private final List<String> options;

    public MultiSetting(String name, List<String> options, String... enabled) {
        super(name, Collections.unmodifiableSet(new LinkedHashSet<>(List.of(enabled))));
        this.options = List.copyOf(options);
    }

    public List<String> options() {
        return options;
    }

    public List<String> getOptions() {
        return options;
    }

    public boolean has(String option) {
        return value.contains(option);
    }

    public boolean isEnabled(String option) {
        return value.contains(option);
    }

    public void toggle(String option) {
        Set<String> next = new LinkedHashSet<>(value);
        if (!next.remove(option)) {
            next.add(option);
        }
        set(next);
    }

    public void enableOnly(String... keep) {
        Set<String> next = new LinkedHashSet<>();
        for (String option : keep) {
            if (options.contains(option)) {
                next.add(option);
            }
        }
        set(next);
    }

    @Override
    protected Set<String> sanitize(Set<String> newValue) {
        if (newValue == null) {
            return defaultValue();
        }
        Set<String> ordered = new LinkedHashSet<>();
        for (String option : options) {
            if (newValue.contains(option)) {
                ordered.add(option);
            }
        }
        return Collections.unmodifiableSet(ordered);
    }
}

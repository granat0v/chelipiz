package zombie.client.module.setting;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Several options that can be enabled independently, e.g. target types. */
public final class MultiSetting extends Setting<Set<String>> {
    private final List<String> options;
    private boolean preserveOrder;
    private boolean expanded;
    private float expandProgress;

    public MultiSetting(String name, List<String> options, String... enabled) {
        super(name, Collections.unmodifiableSet(new LinkedHashSet<>(List.of(enabled))));
        this.options = List.copyOf(options);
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

    /** Preserves custom user insertion order (e.g. drag-reordered Island cards) instead of re-sorting by {@code options}. */
    public MultiSetting keepOrder() {
        this.preserveOrder = true;
        return this;
    }

    @Override
    protected boolean same(Set<String> a, Set<String> b) {
        if (!preserveOrder) {
            return super.same(a, b);
        }
        if (a == b) {
            return true;
        }
        if (a == null || b == null || a.size() != b.size()) {
            return false;
        }
        java.util.Iterator<String> ia = a.iterator();
        java.util.Iterator<String> ib = b.iterator();
        while (ia.hasNext()) {
            if (!java.util.Objects.equals(ia.next(), ib.next())) {
                return false;
            }
        }
        return true;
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
        if (preserveOrder) {
            for (String option : newValue) {
                if (options.contains(option)) {
                    ordered.add(option);
                }
            }
        } else {
            for (String option : options) {
                if (newValue.contains(option)) {
                    ordered.add(option);
                }
            }
        }
        return Collections.unmodifiableSet(ordered);
    }
}

package aquamarine.aquamarine2.client.settings;

import java.util.List;

public final class ModeSetting extends Setting<String> {
    private final List<String> options;

    public ModeSetting(String name, String description, String value, List<String> options) {
        super(name, description, value);
        this.options = List.copyOf(options);
        if (!this.options.contains(value)) {
            throw new IllegalArgumentException("Default not in options: " + value);
        }
    }

    public List<String> getOptions() {
        return options;
    }

    public void cycle(int direction) {
        int i = options.indexOf(get());
        if (i < 0) i = 0;
        int next = (i + direction + options.size()) % options.size();
        set(options.get(next));
    }

    public int indexOf() {
        return options.indexOf(get());
    }

    @Override
    public Object toJson() {
        return get();
    }

    @Override
    public void fromJson(Object json) {
        if (json instanceof String s && options.contains(s)) set(s);
    }
}

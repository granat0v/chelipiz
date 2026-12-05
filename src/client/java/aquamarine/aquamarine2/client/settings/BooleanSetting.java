package aquamarine.aquamarine2.client.settings;

import java.util.List;

public final class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, String description, boolean value) {
        super(name, description, value);
    }

    public boolean isEnabled() {
        return get();
    }

    public void toggle() {
        set(!get());
    }

    @Override
    public Object toJson() {
        return get();
    }

    @Override
    public void fromJson(Object json) {
        if (json instanceof Boolean b) set(b);
    }
}

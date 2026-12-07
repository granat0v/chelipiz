package aquamarine.aquamarine2.client.module.setting;

public final class BoolSetting extends Setting<Boolean> {
    public BoolSetting(String name, boolean defaultValue) {
        super(name, defaultValue);
    }

    public boolean enabled() {
        return value;
    }

    public boolean isEnabled() {
        return value;
    }

    public void toggle() {
        set(!value);
    }
}

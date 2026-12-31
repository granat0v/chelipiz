package zombie.client.module.setting;

public final class BoolSetting extends Setting<Boolean> {
    private float animProgress;
    private float pressProgress;

    public BoolSetting(String name, boolean defaultValue) {
        super(name, defaultValue);
        this.animProgress = defaultValue ? 1.0f : 0.0f;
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

    /** Accessor pair used by the windowed ClickGUI widgets. */
    public boolean getValue() {
        return enabled();
    }

    public void setValue(boolean newValue) {
        set(newValue);
    }

    public float getAnimProgress() {
        return animProgress;
    }

    public void setAnimProgress(float animProgress) {
        this.animProgress = animProgress;
    }

    public float getPressProgress() {
        return pressProgress;
    }

    public void setPressProgress(float pressProgress) {
        this.pressProgress = pressProgress;
    }
}

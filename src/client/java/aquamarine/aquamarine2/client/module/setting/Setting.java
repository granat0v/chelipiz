package aquamarine.aquamarine2.client.module.setting;

import java.util.function.BooleanSupplier;

public abstract class Setting<T> {
    private final String name;
    protected T value;
    private final T defaultValue;
    private BooleanSupplier visible = () -> true;

    protected Setting(String name, T defaultValue) {
        this.name = name;
        this.value = defaultValue;
        this.defaultValue = defaultValue;
    }

    public String name() {
        return name;
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        this.value = value;
    }

    public void reset() {
        set(defaultValue);
    }

    public T defaultValue() {
        return defaultValue;
    }

    /** The setting is shown only while the condition holds. */
    @SuppressWarnings("unchecked")
    public <S extends Setting<T>> S visibleWhen(BooleanSupplier condition) {
        this.visible = condition;
        return (S) this;
    }

    public boolean isVisible() {
        return visible.getAsBoolean();
    }
}

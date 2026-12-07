package aquamarine.aquamarine2.client.module.setting;

import aquamarine.aquamarine2.client.i18n.Lang;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public abstract class Setting<T> {
    private final String name;
    protected T value;
    private final T defaultValue;
    private BooleanSupplier visible = () -> true;
    private BooleanSupplier gate = () -> true;
    private String description = "";
    private final List<Consumer<T>> listeners = new ArrayList<>(1);

    protected Setting(String name, T defaultValue) {
        this.name = name;
        this.value = defaultValue;
        this.defaultValue = defaultValue;
    }

    public String name() {
        return name;
    }

    /** The name as drawn: translated when the table has it (the name itself stays the config key). */
    public String label() {
        return Lang.t(name);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        T sanitized = sanitize(value);
        if (Objects.equals(sanitized, this.value)) {
            return;
        }
        this.value = sanitized;
        for (Consumer<T> listener : listeners) {
            listener.accept(this.value);
        }
    }

    protected T sanitize(T newValue) {
        return newValue == null ? defaultValue : newValue;
    }

    public void reset() {
        set(defaultValue);
    }

    public T defaultValue() {
        return defaultValue;
    }

    public T getDefault() {
        return defaultValue;
    }

    /** The setting is shown only while the condition holds. */
    @SuppressWarnings("unchecked")
    public <S extends Setting<T>> S visibleWhen(BooleanSupplier condition) {
        this.visible = condition;
        return (S) this;
    }

    /** A second condition set by the owner (a hosted section is hidden while its switch is off). */
    public void gate(BooleanSupplier condition) {
        this.gate = condition;
    }

    @SuppressWarnings("unchecked")
    public <S extends Setting<T>> S describe(String text) {
        this.description = text;
        return (S) this;
    }

    @SuppressWarnings("unchecked")
    public <S extends Setting<T>> S onChange(Consumer<T> listener) {
        listeners.add(listener);
        return (S) this;
    }

    public boolean isVisible() {
        return gate.getAsBoolean() && visible.getAsBoolean();
    }
}

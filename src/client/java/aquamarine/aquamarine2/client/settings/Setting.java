package aquamarine.aquamarine2.client.settings;

import java.util.List;
import java.util.function.Predicate;

/**
 * Base class for every configurable value shown in the GUI.
 * Visibility predicates let settings appear only when they make sense.
 */
public abstract class Setting<T> {
    private final String name;
    private final String description;
    private T value;
    private final T defaultValue;
    private Predicate<Setting<?>> visibility = s -> true;

    protected Setting(String name, String description, T value) {
        this.name = name;
        this.description = description;
        this.value = value;
        this.defaultValue = value;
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

    public T getDefault() {
        return defaultValue;
    }

    public void set(T value) {
        if (value != null) this.value = value;
    }

    public void reset() {
        this.value = defaultValue;
    }

    public boolean isVisible() {
        return visibility.test(this);
    }

    public Setting<T> visibleWhen(Predicate<Setting<?>> predicate) {
        this.visibility = predicate;
        return this;
    }

    /** Serialized representation for the config file. */
    public abstract Object toJson();

    public abstract void fromJson(Object json);
}

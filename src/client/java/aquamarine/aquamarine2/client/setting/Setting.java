package aquamarine.aquamarine2.client.setting;

import aquamarine.aquamarine2.client.util.I18nClient;

import java.util.function.BooleanSupplier;

public abstract class Setting<T> {
    private final String id;
    private final String nameRu;
    private final String nameEn;
    private final T defaultValue;
    protected T value;
    private BooleanSupplier visibility = () -> true;

    protected Setting(String id, String nameRu, String nameEn, T defaultValue) {
        this.id = id;
        this.nameRu = nameRu;
        this.nameEn = nameEn;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public String id() {
        return id;
    }

    public String name() {
        return I18nClient.tr(nameRu, nameEn);
    }

    public T get() {
        return value;
    }

    public void set(T newValue) {
        this.value = newValue;
    }

    public T defaultValue() {
        return defaultValue;
    }

    public void reset() {
        set(defaultValue);
    }

    @SuppressWarnings("unchecked")
    public <S extends Setting<T>> S visibleWhen(BooleanSupplier condition) {
        this.visibility = condition != null ? condition : () -> true;
        return (S) this;
    }

    public boolean isVisible() {
        return visibility.getAsBoolean();
    }
}

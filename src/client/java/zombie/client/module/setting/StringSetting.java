package zombie.client.module.setting;

/**
 * Строковая настройка.
 */
public class StringSetting extends Setting {

    private String value;

    public StringSetting(String name, String value) {
        super(name);
        this.value = value;
    }

    public String get() {
        return value;
    }

    public void set(String value) {
        this.value = value != null ? value : "";
    }
}

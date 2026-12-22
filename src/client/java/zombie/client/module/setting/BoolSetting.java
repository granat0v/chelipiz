package zombie.client.module.setting;

/**
 * Булева настройка.
 */
public class BoolSetting extends Setting {

    private boolean value;

    public BoolSetting(String name, boolean value) {
        super(name);
        this.value = value;
    }

    public boolean isEnabled() {
        return value;
    }

    public void setEnabled(boolean value) {
        this.value = value;
    }

    public boolean get() {
        return value;
    }

    public void set(boolean value) {
        this.value = value;
    }
}

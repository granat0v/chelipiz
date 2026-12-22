package zombie.client.module.setting;

/**
 * Цветовая настройка (ARGB).
 */
public class ColorSetting extends Setting {

    private int argb;

    public ColorSetting(String name, int argb) {
        super(name);
        this.argb = argb;
    }

    public int argb() {
        return argb;
    }

    public int getArgb() {
        return argb;
    }

    public void setArgb(int argb) {
        this.argb = argb;
    }
}

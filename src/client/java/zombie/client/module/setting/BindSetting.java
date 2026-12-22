package zombie.client.module.setting;

/**
 * Настройка клавиши-бинда (код GLFW, 0 = не назначена).
 */
public class BindSetting extends Setting {

    private int keyCode;

    public BindSetting(String name, int keyCode) {
        super(name);
        this.keyCode = keyCode;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(int keyCode) {
        this.keyCode = keyCode;
    }

    public boolean isBound() {
        return keyCode != 0;
    }
}

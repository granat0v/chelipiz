package zombie.client.module.setting;

/**
 * Кнопка-действие: выполняет Runnable (например, сброс настроек).
 */
public class ActionSetting extends Setting {

    private final int keyCode;
    private final Runnable action;

    public ActionSetting(String name, int keyCode, Runnable action) {
        super(name);
        this.keyCode = keyCode;
        this.action = action;
    }

    public void execute() {
        if (action != null) {
            action.run();
        }
    }

    public int getKeyCode() {
        return keyCode;
    }
}

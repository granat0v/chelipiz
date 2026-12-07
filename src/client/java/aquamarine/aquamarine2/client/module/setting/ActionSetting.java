package aquamarine.aquamarine2.client.module.setting;

import java.util.function.BooleanSupplier;

/** A button in the settings: runs an action (open an editor, a panel). Saves nothing. */
public final class ActionSetting extends Setting<String> {
    private final int icon;
    private final Runnable action;
    private BooleanSupplier busy = () -> false;
    private String busyText = "Working...";

    public ActionSetting(String name, int icon, Runnable action) {
        super(name, "");
        this.icon = icon;
        this.action = action;
    }

    public ActionSetting busyWhen(BooleanSupplier busy, String text) {
        this.busy = busy;
        this.busyText = text;
        return this;
    }

    public int icon() {
        return icon;
    }

    public boolean isBusy() {
        return busy.getAsBoolean();
    }

    public String busyText() {
        return busyText;
    }

    public void run() {
        if (!isBusy()) {
            action.run();
        }
    }
}

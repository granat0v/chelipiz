package zombie.client.module.setting;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

/** A button in the settings: runs an action (open an editor, a panel). Saves nothing. */
public final class ActionSetting extends Setting<String> {
    private final int icon;
    private final String iconName;
    private final Runnable action;
    private BooleanSupplier busy = () -> false;
    private String busyText = "Working...";
    private DoubleSupplier progress = () -> -1.0;

    public ActionSetting(String name, int icon, Runnable action) {
        this(name, icon, null, action);
    }

    /** Archive-style overload carrying a PNG icon name (drawn by the aqua ClickGUI widgets). */
    public ActionSetting(String name, int icon, String iconName, Runnable action) {
        super(name, "");
        this.icon = icon;
        this.iconName = iconName;
        this.action = action;
    }

    public String getIconName() {
        return iconName;
    }

    public ActionSetting busyWhen(BooleanSupplier busy, String text) {
        this.busy = busy;
        this.busyText = text;
        return this;
    }

    /** Progress fraction in [0, 1] while busy; negative means indeterminate. */
    public ActionSetting busyProgress(DoubleSupplier progress) {
        this.progress = progress;
        return this;
    }

    public double progress() {
        return progress.getAsDouble();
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

    private float hoverAnim;

    public float getHoverAnim() {
        return hoverAnim;
    }

    public void setHoverAnim(float hoverAnim) {
        this.hoverAnim = hoverAnim;
    }

    /** Alias used by the windowed ClickGUI widgets. */
    public void trigger() {
        run();
    }

    public void run() {
        if (!isBusy()) {
            action.run();
        }
    }
}

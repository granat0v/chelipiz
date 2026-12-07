package aquamarine.aquamarine2.client.module.setting;

/** GLFW key code, -1 when unbound. */
public final class BindSetting extends Setting<Integer> {
    public static final int NONE = -1;

    public BindSetting(String name, int defaultKey) {
        super(name, defaultKey);
    }

    public int key() {
        return value;
    }

    public int getKey() {
        return value;
    }

    public boolean isBound() {
        return value >= 0;
    }
}

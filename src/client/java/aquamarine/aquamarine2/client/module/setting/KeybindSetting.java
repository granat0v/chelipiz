package aquamarine.aquamarine2.client.module.setting;

import org.lwjgl.glfw.GLFW;

public final class KeybindSetting extends Setting {
    public int code;

    public KeybindSetting(String name, String desc, int def) {
        super(name, desc);
        code = def;
    }

    public String display() {
        if (code == GLFW.GLFW_KEY_UNKNOWN || code == 0) return "None";
        String n = GLFW.glfwGetKeyName(code, 0);
        if (n != null) return n.toUpperCase();
        return "KEY " + code;
    }

    @Override
    public String serialize() {
        return Integer.toString(code);
    }

    @Override
    public void deserialize(String v) {
        try {
            code = Integer.parseInt(v);
        } catch (NumberFormatException ignored) {
        }
    }

    @Override
    public float height() {
        return 22f;
    }
}

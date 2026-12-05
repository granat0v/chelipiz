package aquamarine.aquamarine2.client.api.settings;

import aquamarine.aquamarine2.client.api.Setting;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.lwjgl.glfw.GLFW;

public final class KeybindSetting extends Setting {
    public int key;
    public transient boolean listening = false;

    public KeybindSetting(String name, int def) {
        super(name);
        this.key = def;
    }

    public int get() { return key; }
    public void set(int k) { this.key = k; }

    public String keyName() {
        if (listening) return "...";
        if (key == GLFW.GLFW_KEY_UNKNOWN || key < 0) return "None";
        return switch (key) {
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "RSHIFT";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "LSHIFT";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "RCTRL";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCTRL";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "RALT";
            case GLFW.GLFW_KEY_LEFT_ALT -> "LALT";
            case GLFW.GLFW_KEY_SPACE -> "SPACE";
            case GLFW.GLFW_KEY_TAB -> "TAB";
            case GLFW.GLFW_KEY_CAPS_LOCK -> "CAPS";
            case GLFW.GLFW_KEY_INSERT -> "INS";
            case GLFW.GLFW_KEY_DELETE -> "DEL";
            case GLFW.GLFW_KEY_HOME -> "HOME";
            case GLFW.GLFW_KEY_END -> "END";
            case GLFW.GLFW_KEY_PAGE_UP -> "PGUP";
            case GLFW.GLFW_KEY_PAGE_DOWN -> "PGDN";
            default -> {
                if (key >= GLFW.GLFW_KEY_F1 && key <= GLFW.GLFW_KEY_F25) {
                    yield "F" + (key - GLFW.GLFW_KEY_F1 + 1);
                }
                String n = GLFW.glfwGetKeyName(key, 0);
                yield n != null ? n.toUpperCase() : ("K" + key);
            }
        };
    }

    @Override
    public JsonElement write() {
        return new JsonPrimitive(key);
    }

    @Override
    public void read(JsonElement e) {
        if (e != null && e.isJsonPrimitive()) key = e.getAsInt();
    }
}

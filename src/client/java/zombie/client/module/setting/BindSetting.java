package zombie.client.module.setting;

import org.lwjgl.glfw.GLFW;

/**
 * GLFW key code ({@code >= 0}), encoded mouse button ({@code -100 - button}), or {@link #NONE} ({@code -1}).
 */
public final class BindSetting extends Setting<Integer> {
    public static final int NONE = -1;
    private static final int MOUSE_OFFSET = -100;

    public BindSetting(String name, int defaultKey) {
        super(name, defaultKey);
    }

    public static int mouseCode(int button) {
        return MOUSE_OFFSET - button;
    }

    public static boolean isMouse(int code) {
        return code <= MOUSE_OFFSET && code >= MOUSE_OFFSET - GLFW.GLFW_MOUSE_BUTTON_LAST;
    }

    public static int mouseButton(int code) {
        return MOUSE_OFFSET - code;
    }

    public static boolean isValidCode(int code) {
        return code == NONE || code >= 0 || isMouse(code);
    }

    public int key() {
        return value;
    }

    public int getKey() {
        return value;
    }

    private float hoverAnim;

    @Override
    protected Integer sanitize(Integer newValue) {
        if (newValue == null) {
            return defaultValue();
        }
        return isValidCode(newValue) ? newValue : NONE;
    }

    public void setKey(int code) {
        set(code);
    }

    public String formatKey() {
        return KeybindUtil.formatKey(key());
    }

    public float getHoverAnim() {
        return hoverAnim;
    }

    public void setHoverAnim(float hoverAnim) {
        this.hoverAnim = hoverAnim;
    }

    public boolean isBound() {
        return value != NONE && (value >= 0 || isMouse(value));
    }

    public boolean isDown(long windowHandle) {
        int code = value;
        if (isMouse(code)) {
            return GLFW.glfwGetMouseButton(windowHandle, mouseButton(code)) == GLFW.GLFW_PRESS;
        }
        if (code >= 0 && code <= GLFW.GLFW_KEY_LAST) {
            return GLFW.glfwGetKey(windowHandle, code) == GLFW.GLFW_PRESS;
        }
        return false;
    }
}

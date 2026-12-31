package zombie.client.module.setting;

import org.lwjgl.glfw.GLFW;

import java.util.Locale;

/** Formats our bind codes (GLFW keyboard codes, {@code -100 - button} for mouse) for pills and badges. */
public final class KeybindUtil {
    private KeybindUtil() {
    }

    public static String formatKey(int code) {
        if (code == BindSetting.NONE || code < 0 && !BindSetting.isMouse(code)) {
            return "Нет";
        }
        if (BindSetting.isMouse(code)) {
            return "M" + (BindSetting.mouseButton(code) + 1);
        }
        return switch (code) {
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "RSHIFT";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "LSHIFT";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "RCTRL";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCTRL";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "RALT";
            case GLFW.GLFW_KEY_LEFT_ALT -> "LALT";
            case GLFW.GLFW_KEY_CAPS_LOCK -> "CAPS";
            case GLFW.GLFW_KEY_TAB -> "TAB";
            case GLFW.GLFW_KEY_SPACE -> "SPACE";
            case GLFW.GLFW_KEY_INSERT -> "INS";
            case GLFW.GLFW_KEY_DELETE -> "DEL";
            case GLFW.GLFW_KEY_HOME -> "HOME";
            case GLFW.GLFW_KEY_END -> "END";
            case GLFW.GLFW_KEY_PAGE_UP -> "PGUP";
            case GLFW.GLFW_KEY_PAGE_DOWN -> "PGDN";
            case GLFW.GLFW_KEY_GRAVE_ACCENT -> "GRAVE";
            case GLFW.GLFW_KEY_UP -> "UP";
            case GLFW.GLFW_KEY_DOWN -> "DOWN";
            case GLFW.GLFW_KEY_LEFT -> "LEFT";
            case GLFW.GLFW_KEY_RIGHT -> "RIGHT";
            case GLFW.GLFW_KEY_F1 -> "F1";
            case GLFW.GLFW_KEY_F2 -> "F2";
            case GLFW.GLFW_KEY_F3 -> "F3";
            case GLFW.GLFW_KEY_F4 -> "F4";
            case GLFW.GLFW_KEY_F5 -> "F5";
            case GLFW.GLFW_KEY_F6 -> "F6";
            case GLFW.GLFW_KEY_F7 -> "F7";
            case GLFW.GLFW_KEY_F8 -> "F8";
            case GLFW.GLFW_KEY_F9 -> "F9";
            case GLFW.GLFW_KEY_F10 -> "F10";
            case GLFW.GLFW_KEY_F11 -> "F11";
            case GLFW.GLFW_KEY_F12 -> "F12";
            default -> {
                if (code >= GLFW.GLFW_KEY_A && code <= GLFW.GLFW_KEY_Z) {
                    yield String.valueOf((char) ('A' + (code - GLFW.GLFW_KEY_A)));
                }
                if (code >= GLFW.GLFW_KEY_0 && code <= GLFW.GLFW_KEY_9) {
                    yield String.valueOf((char) ('0' + (code - GLFW.GLFW_KEY_0)));
                }
                if (code >= GLFW.GLFW_KEY_KP_0 && code <= GLFW.GLFW_KEY_KP_9) {
                    yield "NP" + (code - GLFW.GLFW_KEY_KP_0);
                }
                String glfwName = GLFW.glfwGetKeyName(code, 0);
                if (glfwName != null && !glfwName.isBlank()) {
                    yield glfwName.toUpperCase(Locale.ROOT);
                }
                yield "KEY " + code;
            }
        };
    }
}

package zombie.client.ui.clickgui;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.function.IntPredicate;

/** Selection and clipboard state for the ClickGui text fields (indices are code points). */
final class TextSel {
    int anchor;
    int caret;

    void reset(int caret) {
        this.caret = caret;
        this.anchor = caret;
    }

    boolean has() {
        return anchor != caret;
    }

    int start() {
        return Math.min(anchor, caret);
    }

    int end() {
        return Math.max(anchor, caret);
    }

    void selectAll(StringBuilder buf) {
        anchor = 0;
        caret = count(buf);
    }

    static int count(StringBuilder buf) {
        return buf.codePointCount(0, buf.length());
    }

    static int offset(StringBuilder buf, int cpIndex) {
        return buf.offsetByCodePoints(0, Math.max(0, Math.min(cpIndex, count(buf))));
    }

    String selected(StringBuilder buf) {
        if (!has()) {
            return "";
        }
        return buf.substring(offset(buf, start()), offset(buf, end()));
    }

    void deleteSelection(StringBuilder buf) {
        if (!has()) {
            return;
        }
        buf.delete(offset(buf, start()), offset(buf, end()));
        caret = start();
        anchor = caret;
    }

    void copy(StringBuilder buf) {
        String s = selected(buf);
        if (!s.isEmpty()) {
            setClipboard(s);
        }
    }

    void cut(StringBuilder buf) {
        copy(buf);
        deleteSelection(buf);
    }

    void paste(StringBuilder buf, IntPredicate accept) {
        String clip = getClipboard();
        if (clip == null || clip.isEmpty()) {
            return;
        }
        deleteSelection(buf);
        StringBuilder ins = new StringBuilder();
        clip.codePoints().forEach(cp -> {
            if (accept == null || accept.test(cp)) {
                ins.appendCodePoint(cp);
            }
        });
        int off = offset(buf, caret);
        buf.insert(off, ins.toString());
        caret += ins.codePointCount(0, ins.length());
        anchor = caret;
    }

    void insert(StringBuilder buf, int cp) {
        deleteSelection(buf);
        buf.insert(offset(buf, caret), Character.toChars(cp));
        caret++;
        anchor = caret;
    }

    void backspace(StringBuilder buf) {
        if (has()) {
            deleteSelection(buf);
            return;
        }
        if (caret > 0) {
            buf.delete(offset(buf, caret - 1), offset(buf, caret));
            caret--;
            anchor = caret;
        }
    }

    void deleteForward(StringBuilder buf) {
        if (has()) {
            deleteSelection(buf);
            return;
        }
        if (caret < count(buf)) {
            buf.delete(offset(buf, caret), offset(buf, caret + 1));
        }
        anchor = caret;
    }

    static boolean ctrlDown() {
        long win = MinecraftClient.getInstance().getWindow().getHandle();
        return GLFW.glfwGetKey(win, GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(win, GLFW.GLFW_KEY_RIGHT_CONTROL) == GLFW.GLFW_PRESS;
    }

    static String getClipboard() {
        try {
            return GLFW.glfwGetClipboardString(MinecraftClient.getInstance().getWindow().getHandle());
        } catch (Throwable t) {
            return null;
        }
    }

    static void setClipboard(String s) {
        try {
            GLFW.glfwSetClipboardString(MinecraftClient.getInstance().getWindow().getHandle(), s);
        } catch (Throwable ignored) {
        }
    }

    /** Handles Ctrl+A/C/X/V for the buffer; returns true when consumed. */
    boolean editKeys(StringBuilder buf, int key, IntPredicate accept) {
        if (!ctrlDown()) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_A -> selectAll(buf);
            case GLFW.GLFW_KEY_C -> copy(buf);
            case GLFW.GLFW_KEY_X -> cut(buf);
            case GLFW.GLFW_KEY_V -> paste(buf, accept);
            default -> {
                return false;
            }
        }
        return true;
    }
}

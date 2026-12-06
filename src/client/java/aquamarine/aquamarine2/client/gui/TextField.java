package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.render.Font;
import aquamarine.aquamarine2.client.render.Render2D;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.util.Util;
import org.lwjgl.glfw.GLFW;

/** Small single-line text input. */
public final class TextField {
    public String text = "";
    public String placeholder = "";
    public boolean focused;
    public int maxLength = 32;

    public void render(float x, float y, float w, float h, Theme theme, Font font) {
        Render2D.roundedRect(x, y, w, h, 6f, Util.alpha(theme.panelAlt, 0.95f));
        Render2D.roundedOutline(x, y, w, h, 6f, 1f, focused ? Util.alpha(theme.accent, 0.7f) : Util.alpha(0xFFFFFFFF, 0.08f));
        float textSize = 10f;
        float ty = y + h / 2f - font.height(textSize) / 2f;
        if (text.isEmpty() && !focused) {
            font.draw(placeholder, x + 8f, ty, textSize, theme.textDim);
        } else {
            // clip long text from the left
            float avail = w - 16f;
            String shown = text;
            while (font.measure(shown, textSize) > avail && !shown.isEmpty()) shown = shown.substring(1);
            font.draw(shown, x + 8f, ty, textSize, theme.text);
            if (focused && (System.currentTimeMillis() / 530) % 2 == 0) {
                float cx = x + 8f + font.measure(shown, textSize) + 1f;
                Render2D.rect(cx, ty + 1f, 1f, font.height(textSize) - 2f, theme.accent);
            }
        }
    }

    public boolean mouseClicked(float x, float y, float w, float h, double mx, double my) {
        focused = Util.inRect(mx, my, x, y, w, h);
        return focused;
    }

    public boolean keyPressed(int key) {
        if (!focused) return false;
        if (key == GLFW.GLFW_KEY_BACKSPACE) {
            if (!text.isEmpty()) text = text.substring(0, text.length() - 1);
            return true;
        }
        return false;
    }

    public boolean charTyped(int codepoint) {
        if (!focused) return false;
        if (codepoint < 32 || codepoint == 127) return false;
        if (text.length() >= maxLength) return false;
        text += new String(Character.toChars(codepoint));
        return true;
    }

    public void setText(String t) {
        text = t != null ? t : "";
    }
}

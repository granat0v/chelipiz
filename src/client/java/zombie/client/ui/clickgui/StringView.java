package zombie.client.ui.clickgui;

import zombie.client.module.setting.StringSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import org.lwjgl.glfw.GLFW;

/** A short text field (a name and the like): click to edit, Enter or a click elsewhere to finish. */
final class StringView extends SettingView {
    private static final float H = 20f;
    private static final float FIELD_W = 110f;
    private final StringSetting string;
    private final Anim hover = new Anim(0f, 16f);
    private final Anim focus = new Anim(0f, 16f);
    private boolean editing;
    private final StringBuilder buffer = new StringBuilder();
    private float caret;
    private final TextSel sel = new TextSel();
    private boolean selecting;
    private float fieldTextX;

    StringView(StringSetting setting) {
        super(setting);
        this.string = setting;
    }

    @Override
    boolean capturesKeys() {
        return editing;
    }

    @Override
    float height(float width, float dt) {
        return H;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        float hv = hover.update(dt, hovered(mx, my, H) ? 1f : 0f);
        float fv = focus.update(dt, editing ? 1f : 0f);
        caret += dt;
        c.text(Fonts.TEXT, string.label(), x, y + H * 0.5f, Widgets.LABEL, Theme.TEXT_DIM);
        float fw = Math.min(FIELD_W, w * 0.55f);
        float fx = x + w - fw;
        c.rect(fx, y + 2f, fw, H - 4f, 5f, Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, Math.max(hv, fv)));
        if (fv > 0.01f) {
            c.stroke(zombie.client.render.Shape.rect(fx, y + 2f, fw, H - 4f, 5f), 1f,
                    Colors.withAlpha(Theme.accent, (int) (fv * 255f)));
        }
        fieldTextX = fx + 6f;
        String text = editing ? buffer.toString() : string.get();
        float size = Widgets.LABEL;
        String shown = Fonts.TEXT.trim(text, size, fw - 12f);
        if (editing && sel.has()) {
            float x1 = fx + 6f + Fonts.TEXT.width(prefix(buffer, sel.start()), size);
            float x2 = fx + 6f + Fonts.TEXT.width(prefix(buffer, sel.end()), size);
            float rx = Math.min(x1, fx + fw - 7f);
            c.rect(rx, y + 4f, Math.max(1f, Math.min(x2, fx + fw - 6f) - rx), H - 8f, 0f,
                    Colors.alpha(Theme.accent, 0.35f));
        }
        c.text(Fonts.TEXT, shown, fx + 6f, y + H * 0.5f, size, Theme.TEXT);
        if (editing && (caret % 1f) < 0.55f) {
            float caretX = Math.min(fx + 6f + Fonts.TEXT.width(prefix(buffer, sel.caret), size), fx + fw - 7f);
            c.rect(caretX, y + 5f, 1f, H - 10f, 0f, Theme.TEXT);
        }
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        boolean inside = hovered(mx, my, H);
        if (!string.isEditable()) {
            return false;
        }
        if (inside && button == 0) {
            if (!editing) {
                editing = true;
                buffer.setLength(0);
                buffer.append(string.get());
            }
            sel.reset(indexAt(mx));
            selecting = true;
            caret = 0f;
            return true;
        }
        if (editing) {
            finish();
        }
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (selecting && editing) {
            sel.caret = indexAt(mx);
            caret = 0f;
        }
    }

    @Override
    void mouseReleased() {
        selecting = false;
    }

    private static String prefix(StringBuilder buf, int cpIndex) {
        return buf.substring(0, TextSel.offset(buf, cpIndex));
    }

    private int indexAt(float mx) {
        int n = TextSel.count(buffer);
        int bestIdx = n;
        float best = Float.MAX_VALUE;
        for (int i = 0; i <= n; i++) {
            float px = fieldTextX + Fonts.TEXT.width(prefix(buffer, i), Widgets.LABEL);
            float d = Math.abs(mx - px);
            if (d < best) {
                best = d;
                bestIdx = i;
            }
        }
        return bestIdx;
    }

    private void finish() {
        editing = false;
        string.set(buffer.toString());
    }

    @Override
    boolean keyPressed(int key) {
        if (!editing) {
            return false;
        }
        java.util.function.IntPredicate accept = cp -> string.getFilter() == null || string.getFilter().test(cp);
        if (sel.editKeys(buffer, key, accept)) {
            live();
            caret = 0f;
            return true;
        }
        int n = TextSel.count(buffer);
        if (key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT || key == GLFW.GLFW_KEY_HOME || key == GLFW.GLFW_KEY_END) {
            if (key == GLFW.GLFW_KEY_LEFT) sel.caret = Math.max(0, sel.caret - 1);
            else if (key == GLFW.GLFW_KEY_RIGHT) sel.caret = Math.min(n, sel.caret + 1);
            else if (key == GLFW.GLFW_KEY_HOME) sel.caret = 0;
            else sel.caret = n;
            sel.anchor = sel.caret;
        } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_ESCAPE) {
            finish();
        } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
            sel.backspace(buffer);
            live();
        } else if (key == GLFW.GLFW_KEY_DELETE) {
            sel.deleteForward(buffer);
            live();
        }
        caret = 0f;
        return true;
    }

    /** Applies the text while typing; an empty value waits for the end of editing (it may fall back). */
    private void live() {
        if (buffer.length() > 0) {
            string.set(buffer.toString());
        }
    }

    @Override
    boolean charTyped(String text) {
        if (!editing) {
            return false;
        }
        text.codePoints().forEach(cp -> {
            int len = TextSel.count(buffer) - (sel.has() ? sel.end() - sel.start() : 0);
            if (len < string.getMaxLength() && (string.getFilter() == null || string.getFilter().test(cp))) {
                sel.insert(buffer, cp);
            }
        });
        live();
        caret = 0f;
        return true;
    }
}

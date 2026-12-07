package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.StringSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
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
            c.stroke(aquamarine.aquamarine2.client.render.Shape.rect(fx, y + 2f, fw, H - 4f, 5f), 1f,
                    Colors.withAlpha(Theme.accent, (int) (fv * 255f)));
        }
        String text = editing ? buffer.toString() : string.get();
        float size = Widgets.LABEL;
        String shown = Fonts.TEXT.trim(text, size, fw - 12f);
        float tw = c.text(Fonts.TEXT, shown, fx + 6f, y + H * 0.5f, size, Theme.TEXT);
        if (editing && (caret % 1f) < 0.55f) {
            c.rect(fx + 6f + tw + 1f, y + 5f, 1f, H - 10f, 0f, Theme.TEXT);
        }
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        boolean inside = hovered(mx, my, H);
        if (!string.isEditable()) {
            return false;
        }
        if (inside && button == 0) {
            editing = true;
            buffer.setLength(0);
            buffer.append(string.get());
            caret = 0f;
            return true;
        }
        if (editing) {
            finish();
        }
        return false;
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
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_ESCAPE) {
            finish();
        } else if (key == GLFW.GLFW_KEY_BACKSPACE && buffer.length() > 0) {
            buffer.setLength(buffer.offsetByCodePoints(buffer.length(), -1));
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
            if (buffer.length() < string.getMaxLength() && (string.getFilter() == null || string.getFilter().test(cp))) {
                buffer.appendCodePoint(cp);
            }
        });
        live();
        caret = 0f;
        return true;
    }
}

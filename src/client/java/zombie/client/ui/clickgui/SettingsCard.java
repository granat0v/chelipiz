package zombie.client.ui.clickgui;

import zombie.client.module.setting.Setting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;

/** Titled group of settings that is always open, used on the client pages. */
public final class SettingsCard {
    private static final float PAD = 14f;
    private static final float SPACING = 9f;
    private static final float TITLE_H = 30f;

    private final String title;
    private final List<SettingView> views = new ArrayList<>();
    private float x;
    private float y;
    private float w;
    private float height;

    public SettingsCard(String title, List<? extends Setting<?>> settings) {
        this.title = title;
        for (Setting<?> setting : settings) {
            views.add(SettingView.of(setting));
        }
    }

    public float layout(float width, float dt) {
        float inner = width - PAD * 2f;
        float total = TITLE_H;
        for (SettingView view : views) {
            float vis = view.visibility.update(dt, view.setting.isVisible() ? 1f : 0f);
            if (vis > 0.001f) {
                total += (view.height(inner, dt) + SPACING) * Easing.inOutCubic(vis);
            }
        }
        height = total + PAD - SPACING;
        return height;
    }

    public void render(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        this.x = x;
        this.y = y;
        this.w = w;
        c.rect(x, y, w, height, Theme.CARD_RADIUS, Theme.SURFACE);
        c.text(Fonts.TEXT_BOLD, title, x + PAD, y + 16f, Widgets.NAME, Theme.TEXT);
        c.rect(x + PAD, y + TITLE_H - 3f, w - PAD * 2f, 1f, 0f, Theme.HAIRLINE);
        float vy = y + TITLE_H;
        float inner = w - PAD * 2f;
        for (SettingView view : views) {
            float vis = view.visibility.get();
            if (vis <= 0.001f) {
                continue;
            }
            float vh = view.height(inner, 0f);
            float slot = (vh + SPACING) * Easing.inOutCubic(vis);
            view.x = x + PAD;
            view.y = vy;
            view.w = inner;
            c.pushClip(x, vy, w, slot);
            c.pushAlpha(vis);
            view.render(c, mx, my, dt);
            c.popAlpha();
            c.popClip();
            vy += slot;
        }
    }

    public boolean contains(float mx, float my) {
        return Widgets.inside(mx, my, x, y, w, height);
    }

    public boolean mouseClicked(float mx, float my, int button) {
        if (button >= 2) {
            for (SettingView view : views) {
                if (view instanceof BindView bind && bind.listening()) {
                    return bind.mouseClicked(mx, my, button);
                }
            }
        }
        boolean handled = false;
        for (SettingView view : views) {
            if (view.visibility.get() > 0.5f && !handled) {
                handled = view.mouseClicked(mx, my, button);
            } else {
                view.mouseClicked(-1.0e4f, -1.0e4f, button);
            }
        }
        return handled;
    }

    public void mouseDragged(float mx, float my) {
        for (SettingView view : views) {
            view.mouseDragged(mx, my);
        }
    }

    public void mouseReleased() {
        for (SettingView view : views) {
            view.mouseReleased();
        }
    }

    public boolean keyPressed(int key) {
        for (SettingView view : views) {
            if (view.keyPressed(key)) {
                return true;
            }
        }
        return false;
    }

    public boolean capturesKeys() {
        for (SettingView view : views) {
            if (view instanceof BindView bind && bind.listening()) {
                return true;
            }
        }
        return false;
    }
}

package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;

/** Module tile: header with name, description and switch; settings unfold below it. */
final class ModuleCard {
    static final float HEADER = 40f;
    private static final float PAD = 12f;
    private static final float SPACING = 7f;

    final Module module;
    private final List<SettingView> views = new ArrayList<>();
    private final Anim hover = new Anim(0f, 16f);
    private final Anim state;
    private final Anim expand = new Anim(0f, 11f);
    private final Anim chevronHover = new Anim(0f, 16f);
    private boolean expanded;

    private float x;
    private float y;
    private float w;
    private float height = HEADER;
    private float settingsHeight;

    ModuleCard(Module module) {
        this.module = module;
        this.state = new Anim(module.isEnabled() ? 1f : 0f, 14f);
        for (Setting<?> setting : module.settings()) {
            views.add(SettingView.of(setting));
        }
        views.add(SettingView.of(module.bind()));
    }

    /** Updates animations and returns the current height for the given width. */
    float layout(float width, float dt) {
        float inner = width - PAD * 2f;
        float total = 10f;
        for (SettingView view : views) {
            float vis = view.visibility.update(dt, view.setting.isVisible() ? 1f : 0f);
            if (vis <= 0.001f) {
                continue;
            }
            total += (view.height(inner, dt) + SPACING) * Easing.inOutCubic(vis);
        }
        settingsHeight = total + PAD - SPACING;
        float e = Easing.inOutCubic(expand.update(dt, expanded ? 1f : 0f));
        height = HEADER + settingsHeight * e;
        return height;
    }

    void render(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        this.x = x;
        this.y = y;
        this.w = w;
        boolean over = Widgets.inside(mx, my, x, y, w, height);
        float hv = hover.update(dt, over ? 1f : 0f);
        float on = state.update(dt, module.isEnabled() ? 1f : 0f);

        Shape card = Shape.rect(x, y, w, height, 12f);
        c.fill(card, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv));

        float cy = y + HEADER * 0.5f;
        float switchX = x + w - PAD - Widgets.SWITCH_W;
        float chevronX = switchX - 14f;
        float textWidth = chevronX - 10f - (x + PAD);
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(module.name(), Widgets.NAME, textWidth), x + PAD, cy - 6f,
                Widgets.NAME, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(on, 0.55f + hv * 0.45f)));
        c.text(Fonts.TEXT, Fonts.TEXT.trim(module.description(), Widgets.DESC, textWidth), x + PAD, cy + 7f,
                Widgets.DESC, Theme.TEXT_FAINT);

        float e = expand.get();
        float ch = chevronHover.update(dt, Widgets.inside(mx, my, chevronX - 9f, y, 18f, HEADER) ? 1f : 0f);
        c.icon(Icons.CHEVRON_DOWN, chevronX, cy, 11f, (float) Math.PI * Easing.inOutCubic(e),
                Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, Math.max(ch, e * 0.6f)));
        Widgets.drawSwitch(c, switchX, cy - Widgets.SWITCH_H * 0.5f, on, over && my < y + HEADER ? hv : 0f);

        if (height <= HEADER + 0.5f) {
            return;
        }
        c.pushClip(x, y + HEADER, w, height - HEADER);
        c.pushAlpha(Easing.clamp01(e * 1.6f - 0.3f));
        c.rect(x + PAD, y + HEADER, w - PAD * 2f, 1f, 0f, Theme.HAIRLINE);
        float vy = y + HEADER + 10f;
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
        c.popAlpha();
        c.popClip();
    }

    boolean contains(float mx, float my) {
        return Widgets.inside(mx, my, x, y, w, height);
    }

    boolean mouseClicked(float mx, float my, int button) {
        if (!contains(mx, my)) {
            for (SettingView view : views) {
                if (view instanceof BindView bind && bind.listening()) {
                    bind.mouseClicked(mx, my, button);
                }
            }
            return false;
        }
        if (my < y + HEADER) {
            float switchX = x + w - PAD - Widgets.SWITCH_W;
            float chevronX = switchX - 14f;
            boolean onChevron = mx >= chevronX - 9f && mx < chevronX + 9f;
            if (button == 1 || (button == 0 && onChevron)) {
                expanded = !expanded;
            } else if (button == 0) {
                module.toggle();
            }
            return true;
        }
        if (expand.get() < 0.95f) {
            return true;
        }
        for (SettingView view : views) {
            if (view.visibility.get() > 0.5f && view.mouseClicked(mx, my, button)) {
                return true;
            }
        }
        return true;
    }

    void mouseDragged(float mx, float my) {
        for (SettingView view : views) {
            view.mouseDragged(mx, my);
        }
    }

    void mouseReleased() {
        for (SettingView view : views) {
            view.mouseReleased();
        }
    }

    boolean keyPressed(int key) {
        for (SettingView view : views) {
            if (view.keyPressed(key)) {
                return true;
            }
        }
        return false;
    }

    boolean capturesKeys() {
        for (SettingView view : views) {
            if (view instanceof BindView bind && bind.listening()) {
                return true;
            }
        }
        return false;
    }
}

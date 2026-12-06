package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Glass;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Side panel that slides in from a screen edge with groups of settings, used by the HUD editor:
 * the settings of one block, or the HUD-wide settings. Showing different content while it is open
 * slides the old panel out first and the new one in after it.
 */
public final class SettingsPanel {
    public static final float W = 236f;
    private static final float EDGE = 12f;
    private static final float HEAD = 40f;
    private static final float GAP = 8f;
    private static final float BUTTON_H = 24f;

    /** A titled group of settings. */
    public record Section(String title, List<? extends Setting<?>> settings) {
    }

    /** Button under the groups. */
    public record Action(String label, Runnable run) {
    }

    private record Content(Object key, String title, int icon, List<Section> sections, List<Action> actions, boolean right) {
    }

    private final Anim open = new Anim(0f, 11f);
    private final Anim scroll = new Anim(0f, 16f);
    private final Anim closeHover = new Anim(0f, 16f);
    private final List<Anim> actionHover = new ArrayList<>();
    private final List<SettingsCard> cards = new ArrayList<>();
    private Content content;
    private Content pending;
    private boolean wanted;
    private float scrollTarget;
    private float contentH;
    private float x;
    private float y;
    private float h;
    private float actionsY;

    /** Shows the content; if other content is open it leaves first. */
    public void show(Object key, String title, int icon, List<Section> sections, List<Action> actions, boolean right) {
        Content next = new Content(key, title, icon, sections, actions, right);
        if (content == null || open.get() < 0.02f) {
            apply(next);
        } else if (!Objects.equals(content.key, key)) {
            pending = next;
        }
        wanted = true;
    }

    private void apply(Content next) {
        content = next;
        pending = null;
        cards.clear();
        actionHover.clear();
        for (Section section : next.sections) {
            cards.add(new SettingsCard(section.title(), section.settings()));
        }
        for (int i = 0; i < next.actions.size(); i++) {
            actionHover.add(new Anim(0f, 16f));
        }
        scroll.snap(0f);
        scrollTarget = 0f;
    }

    public void hide() {
        wanted = false;
        pending = null;
    }

    /** Key of the content that is (or is about to be) shown, null when closed. */
    public Object key() {
        if (!wanted) {
            return null;
        }
        return pending != null ? pending.key : content == null ? null : content.key;
    }

    public boolean isOpen() {
        return wanted;
    }

    public boolean visible() {
        return open.get() > 0.01f;
    }

    public boolean contains(float mx, float my) {
        return visible() && content != null && Widgets.inside(mx, my, x, y, W, h);
    }

    public void render(Canvas c, float screenW, float screenH, float mx, float my, float dt) {
        float target = wanted && pending == null ? 1f : 0f;
        float o = open.update(dt, target);
        if (pending != null && o < 0.02f) {
            apply(pending);
        }
        if (content == null || o <= 0.01f) {
            return;
        }
        float e = Easing.outCubic(o);
        h = screenH - EDGE * 2f;
        y = EDGE;
        x = content.right ? screenW - EDGE - W + (1f - e) * (W + EDGE * 2f) : EDGE - (1f - e) * (W + EDGE * 2f);

        c.pushAlpha(Easing.clamp01(o * 1.6f));
        Shape shape = Shape.rect(x, y, W, h, Theme.RADIUS);
        Glass.pane(c, shape, 24f);

        // header: tile, title, close
        float cy = y + HEAD * 0.5f + 2f;
        c.rect(x + 14f, cy - 9f, 18f, 18f, 6f, Colors.alpha(Theme.accent, 0.18f));
        c.icon(content.icon, x + 23f, cy, 11f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, content.title, x + 40f, cy, 11f, Theme.TEXT);
        float closeX = x + W - 14f - 18f;
        boolean overClose = Widgets.inside(mx, my, closeX, cy - 9f, 18f, 18f);
        float ch = closeHover.update(dt, overClose ? 1f : 0f);
        c.rect(closeX, cy - 9f, 18f, 18f, 9f, Colors.alpha(Theme.SURFACE_HOVER, ch));
        c.icon(Icons.CLOSE, closeX + 9f, cy, 9f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, ch));

        // groups, scrolled
        float top = y + HEAD + 6f;
        float viewH = h - HEAD - 6f - 10f;
        float inner = W - 20f;
        float total = 0f;
        for (SettingsCard card : cards) {
            total += card.layout(inner, dt) + GAP;
        }
        total += content.actions.size() * (BUTTON_H + 6f);
        contentH = total;
        scrollTarget = Math.max(0f, Math.min(scrollTarget, contentH - viewH));
        float sc = scroll.update(dt, scrollTarget);
        c.pushClip(x, top, W, viewH);
        float py = top - sc;
        for (SettingsCard card : cards) {
            float ch2 = card.layout(inner, 0f);
            card.render(c, x + 10f, py, inner, mx, my, dt);
            py += ch2 + GAP;
        }
        actionsY = py;
        for (int i = 0; i < content.actions.size(); i++) {
            Action action = content.actions.get(i);
            float by = py + i * (BUTTON_H + 6f);
            boolean over = Widgets.inside(mx, my, x + 10f, by, inner, BUTTON_H) && my >= top && my < top + viewH;
            float hv = actionHover.get(i).update(dt, over ? 1f : 0f);
            Widgets.button(c, action.label(), x + 10f, by, inner, BUTTON_H, false, hv);
        }
        c.popClip();
        if (contentH > viewH + 1f) {
            float barH = Math.max(24f, viewH * viewH / contentH);
            float barY = top + (viewH - barH) * (sc / Math.max(1f, contentH - viewH));
            c.rect(x + W - 5f, barY, 2.5f, barH, 1.25f, Theme.TEXT_FAINT);
        }
        c.popAlpha();
    }

    public boolean mouseClicked(float mx, float my, int button) {
        if (!contains(mx, my)) {
            return false;
        }
        float cy = y + HEAD * 0.5f + 2f;
        if (button == 0 && Widgets.inside(mx, my, x + W - 32f, cy - 9f, 18f, 18f)) {
            hide();
            return true;
        }
        float top = y + HEAD + 6f;
        float viewH = h - HEAD - 6f - 10f;
        if (my < top || my > top + viewH) {
            return true;
        }
        for (SettingsCard card : cards) {
            if (card.mouseClicked(mx, my, button)) {
                return true;
            }
        }
        if (button == 0 && content != null) {
            for (int i = 0; i < content.actions.size(); i++) {
                float by = actionsY + i * (BUTTON_H + 6f);
                if (Widgets.inside(mx, my, x + 10f, by, W - 20f, BUTTON_H)) {
                    content.actions.get(i).run().run();
                    return true;
                }
            }
        }
        return true;
    }

    public void mouseDragged(float mx, float my) {
        for (SettingsCard card : cards) {
            card.mouseDragged(mx, my);
        }
    }

    public void mouseReleased() {
        for (SettingsCard card : cards) {
            card.mouseReleased();
        }
    }

    public boolean scroll(float mx, float my, double amount) {
        if (!contains(mx, my)) {
            return false;
        }
        scrollTarget = Math.max(0f, scrollTarget - (float) amount * 28f);
        return true;
    }

    public boolean keyPressed(int key) {
        for (SettingsCard card : cards) {
            if (card.keyPressed(key)) {
                return true;
            }
        }
        return false;
    }
}

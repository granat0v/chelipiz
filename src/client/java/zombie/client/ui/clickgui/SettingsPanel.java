package zombie.client.ui.clickgui;

import zombie.client.hud.HudChrome;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Switch;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Compact anchored popover for the HUD editor, styled directly with {@link HudChrome} so it matches
 * the active HUD preset (Liquid Glass, Stealth, Crystal, corner radius, borders). Appears right next
 * to the selected element (or cursor for HUD-wide settings), auto-flips between right/left/below/above,
 * clamps strictly inside the visible screen above the chat input bar, and scrolls smoothly when tall.
 */
public final class SettingsPanel {
    private static final float BLOCK_W = 178f;
    private static final float GENERAL_W = 198f;
    private static final float EDGE = 6f;
    private static final float GAP = 7f;
    private static final float CHAT_RESERVE = 22f;
    private static final float MAX_H = 292f;
    private static final float HEAD = 26f;
    private static final float FOOTER_H = 26f;
    private static final float PAD = 9f;
    private static final float ROW_GAP = 4f;
    private static final float SECTION_GAP = 6f;
    private static final float SECTION_TITLE_H = 12f;

    private static final float F_TITLE = 8.4f;
    private static final float F_SECTION = 6.2f;
    private static final float F_LABEL = 7.5f;
    private static final float F_VALUE = 7.3f;
    private static final float F_CHIP = 6.7f;

    /** A titled group of settings. */
    public record Section(String title, List<? extends Setting<?>> settings) {
    }

    /** Button action (compact icon button in header when {@code headerIcon} is used, or footer pill). */
    public record Action(String label, Runnable run) {
    }

    private record Content(
            Object key,
            String title,
            int icon,
            List<Section> sections,
            Action headerAction,
            Action footerAction,
            float width,
            boolean hideSingleTitle
    ) {
    }

    private final class Group {
        final String title;
        final List<Row> rows = new ArrayList<>();

        Group(String title) {
            this.title = title;
        }
    }

    private abstract static class Row {
        final Setting<?> setting;
        final Anim vis;
        float x;
        float y;
        float w;

        Row(Setting<?> setting) {
            this.setting = setting;
            this.vis = new Anim(setting.isVisible() ? 1f : 0f, 15f);
        }

        abstract float height(float width, float dt);

        abstract void render(Canvas c, float mx, float my, float dt);

        boolean mouseClicked(float mx, float my, int button) {
            return false;
        }

        void mouseDragged(float mx, float my) {
        }

        void mouseReleased() {
        }

        boolean keyPressed(int key) {
            return false;
        }

        boolean inside(float mx, float my, float h) {
            return Widgets.inside(mx, my, x, y, w, h);
        }
    }

    private static final class BoolRow extends Row {
        private static final float H = 17f;
        private static final float SW = 22f;
        private static final float SH = 9.5f;
        private final BoolSetting bool;
        private final Anim state;
        private final Anim hover = new Anim(0f, 16f);

        BoolRow(BoolSetting setting) {
            super(setting);
            this.bool = setting;
            this.state = new Anim(setting.enabled() ? 1f : 0f, 16f);
        }

        @Override
        float height(float width, float dt) {
            return H;
        }

        @Override
        void render(Canvas c, float mx, float my, float dt) {
            float t = state.update(dt, bool.enabled() ? 1f : 0f);
            float hv = hover.update(dt, inside(mx, my, H) ? 1f : 0f);
            int labelCol = Colors.lerp(Colors.alpha(Theme.TEXT, 0.72f), Theme.TEXT, Math.max(hv, t * 0.45f));
            String label = clip(bool.label(), F_LABEL, w - SW - 6f);
            c.text(Fonts.TEXT, label, x, y + H * 0.5f + 0.05f, F_LABEL, labelCol);
            Switch.draw(c, x + w - SW, y + (H - SH) * 0.5f, SW, SH, t, hv);
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            if (button == 0 && inside(mx, my, H)) {
                bool.toggle();
                return true;
            }
            return false;
        }
    }

    private static final class NumberRow extends Row {
        private static final float H = 22f;
        private static final float TRACK_Y = 16.5f;
        private static final float TRACK_H = 2.5f;
        private final NumberSetting number;
        private final Anim fill;
        private final Anim hover = new Anim(0f, 18f);
        private boolean dragging;

        NumberRow(NumberSetting setting) {
            super(setting);
            this.number = setting;
            this.fill = new Anim(setting.progress(), 22f);
        }

        @Override
        float height(float width, float dt) {
            return H;
        }

        @Override
        void render(Canvas c, float mx, float my, float dt) {
            boolean over = Widgets.inside(mx, my, x - 3f, y + TRACK_Y - 7f, w + 6f, 14f);
            float hv = hover.update(dt, over || dragging ? 1f : 0f);
            float p = fill.update(dt, number.progress());

            float ly = y + 5.8f;
            String suf = number.suffix();
            float right = x + w;
            float valUsed = 0f;
            if (!suf.isEmpty()) {
                float sw = Fonts.TEXT.width(suf, F_VALUE - 0.5f);
                c.textRight(Fonts.TEXT, suf, right, ly, F_VALUE - 0.5f, Theme.TEXT_FAINT);
                right -= sw;
                valUsed += sw;
            }
            String fmt = number.format();
            float fw = Fonts.TEXT_BOLD.width(fmt, F_VALUE);
            c.textRight(Fonts.TEXT_BOLD, fmt, right, ly, F_VALUE,
                    Colors.lerp(Colors.alpha(Theme.TEXT, 0.90f), Theme.TEXT, hv));
            valUsed += fw + 6f;

            String label = clip(number.label(), F_LABEL, Math.max(16f, w - valUsed));
            c.text(Fonts.TEXT, label, x, ly, F_LABEL,
                    Colors.lerp(Colors.alpha(Theme.TEXT, 0.68f), Theme.TEXT, hv));

            float ty = y + TRACK_Y;
            float r = TRACK_H * 0.5f;
            c.rect(x, ty - r, w, TRACK_H, r, Theme.DARK ? 0x24FFFFFF : 0x1A000000);
            float fwTrack = Math.max(TRACK_H, w * Math.max(0f, Math.min(1f, p)));
            c.rect(x, ty - r, fwTrack, TRACK_H, r, Theme.accent);

            float kx = x + Math.max(3f, Math.min(w - 3f, w * p));
            float kr = 2.9f + hv * 0.9f;
            if (hv > 0.02f) {
                c.circle(kx, ty, kr + 2.4f, Colors.alpha(Theme.accent, 0.22f * hv));
            }
            c.circle(kx, ty, kr, Colors.lerp(0xFFF3F6FA, 0xFFFFFFFF, hv));
            c.stroke(Shape.circle(kx, ty, kr), 0.7f, Colors.alpha(Theme.accent, 0.65f + 0.35f * hv));
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            if (button == 0 && Widgets.inside(mx, my, x - 3f, y + TRACK_Y - 7f, w + 6f, 14f)) {
                dragging = true;
                apply(mx);
                return true;
            }
            return false;
        }

        @Override
        void mouseDragged(float mx, float my) {
            if (dragging) {
                apply(mx);
            }
        }

        @Override
        void mouseReleased() {
            dragging = false;
        }

        private void apply(float mx) {
            double t = Math.max(0.0, Math.min(1.0, (mx - x) / Math.max(1f, w)));
            number.set(number.min() + (number.max() - number.min()) * t);
        }
    }

    private static final class ChoiceRow extends Row {
        private static final float LABEL_H = 11.5f;
        private static final float CHIP_H = 14.5f;
        private static final float GAP_X = 3f;
        private static final float GAP_Y = 3f;
        private static final float CHIP_PAD = 5.5f;

        private final ModeSetting mode;
        private final MultiSetting multi;
        private final List<String> options;
        private final Anim[] selected;
        private final Anim[] hover;
        private final float[] cx;
        private final float[] cy;
        private final float[] cw;
        private boolean segmented;
        private float layoutW = -1f;
        private float chipsH;

        ChoiceRow(ModeSetting setting) {
            this(setting, setting, null, setting.modes());
        }

        ChoiceRow(MultiSetting setting) {
            this(setting, null, setting, setting.options());
        }

        private ChoiceRow(Setting<?> setting, ModeSetting mode, MultiSetting multi, List<String> options) {
            super(setting);
            this.mode = mode;
            this.multi = multi;
            this.options = options;
            int n = options.size();
            this.selected = new Anim[n];
            this.hover = new Anim[n];
            this.cx = new float[n];
            this.cy = new float[n];
            this.cw = new float[n];
            for (int i = 0; i < n; i++) {
                selected[i] = new Anim(isSelected(i) ? 1f : 0f, 16f);
                hover[i] = new Anim(0f, 18f);
            }
        }

        private boolean isSelected(int i) {
            return mode != null ? mode.is(options.get(i)) : multi.has(options.get(i));
        }

        private void layout(float width) {
            if (Math.abs(width - layoutW) < 0.1f) {
                return;
            }
            layoutW = width;
            int n = options.size();
            if (mode != null && n >= 2 && n <= 4) {
                float total = 0f;
                for (int i = 0; i < n; i++) {
                    total += Fonts.TEXT.width(ModeSetting.label(options.get(i)), F_CHIP) + 8f;
                }
                if (total + 4f <= width) {
                    segmented = true;
                    float segW = (width - 2f) / n;
                    for (int i = 0; i < n; i++) {
                        cx[i] = 1f + i * segW;
                        cy[i] = 0f;
                        cw[i] = segW;
                    }
                    chipsH = CHIP_H + 1f;
                    return;
                }
            }
            segmented = false;
            float px = 0f;
            float py = 0f;
            for (int i = 0; i < n; i++) {
                float w0 = Math.min(width, Fonts.TEXT.width(ModeSetting.label(options.get(i)), F_CHIP) + CHIP_PAD * 2f);
                if (px > 0f && px + w0 > width) {
                    px = 0f;
                    py += CHIP_H + GAP_Y;
                }
                cx[i] = px;
                cy[i] = py;
                cw[i] = w0;
                px += w0 + GAP_X;
            }
            chipsH = py + CHIP_H;
        }

        @Override
        float height(float width, float dt) {
            layout(width);
            return LABEL_H + chipsH;
        }

        @Override
        void render(Canvas c, float mx, float my, float dt) {
            layout(w);
            c.text(Fonts.TEXT, clip(setting.label(), F_LABEL, w), x, y + 4.8f, F_LABEL, Colors.alpha(Theme.TEXT, 0.68f));
            float top = y + LABEL_H;
            if (segmented) {
                float trackH = CHIP_H + 1f;
                float r = Math.min(5f, trackH * 0.45f);
                c.rect(x, top, w, trackH, r, Theme.DARK ? 0x18FFFFFF : 0x10000000);
                for (int i = 0; i < options.size(); i++) {
                    float bx = x + cx[i];
                    float by = top + 1f;
                    float bh = trackH - 2f;
                    float s = selected[i].update(dt, isSelected(i) ? 1f : 0f);
                    float hv = hover[i].update(dt, Widgets.inside(mx, my, bx, top, cw[i], trackH) ? 1f : 0f);
                    if (s > 0.01f || hv > 0.01f) {
                        int bg = Colors.lerp(Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.08f * hv),
                                Theme.accent, s);
                        c.rect(bx + 0.5f, by, cw[i] - 1f, bh, Math.max(2f, r - 1f), bg);
                    }
                    int fg = Colors.lerp(Colors.lerp(Colors.alpha(Theme.TEXT, 0.62f), Theme.TEXT, hv),
                            Theme.ON_ACCENT, s);
                    String lbl = clip(ModeSetting.label(options.get(i)), F_CHIP, cw[i] - 4f);
                    c.textCentered(s > 0.5f ? Fonts.TEXT_BOLD : Fonts.TEXT, lbl,
                            bx + cw[i] * 0.5f, by + bh * 0.5f + 0.05f, F_CHIP, fg);
                }
                return;
            }
            for (int i = 0; i < options.size(); i++) {
                float bx = x + cx[i];
                float by = top + cy[i];
                float s = selected[i].update(dt, isSelected(i) ? 1f : 0f);
                float hv = hover[i].update(dt, Widgets.inside(mx, my, bx, by, cw[i], CHIP_H) ? 1f : 0f);
                float r = Math.min(4.8f, CHIP_H * 0.45f);
                Shape chip = Shape.rect(bx, by, cw[i], CHIP_H, r);
                int idle = Colors.lerp(Theme.DARK ? 0x16FFFFFF : 0x0F000000,
                        Theme.DARK ? 0x26FFFFFF : 0x1B000000, hv);
                if (mode != null) {
                    int bg = Colors.lerp(idle, Theme.accent, s);
                    int fg = Colors.lerp(Colors.lerp(Colors.alpha(Theme.TEXT, 0.68f), Theme.TEXT, hv),
                            Theme.ON_ACCENT, s);
                    c.fill(chip, bg);
                    c.textCentered(s > 0.5f ? Fonts.TEXT_BOLD : Fonts.TEXT,
                            clip(ModeSetting.label(options.get(i)), F_CHIP, cw[i] - 5f),
                            bx + cw[i] * 0.5f, by + CHIP_H * 0.5f + 0.05f, F_CHIP, fg);
                } else {
                    int bg = Colors.lerp(idle, Colors.alpha(Theme.accent, 0.24f), s);
                    int fg = Colors.lerp(Colors.lerp(Colors.alpha(Theme.TEXT, 0.66f), Theme.TEXT, hv),
                            Theme.TEXT, s);
                    c.fill(chip, bg);
                    if (s > 0.04f) {
                        c.stroke(chip, 0.55f, Colors.alpha(Theme.accent, 0.62f * s));
                    }
                    c.textCentered(s > 0.5f ? Fonts.TEXT_BOLD : Fonts.TEXT,
                            clip(ModeSetting.label(options.get(i)), F_CHIP, cw[i] - 5f),
                            bx + cw[i] * 0.5f, by + CHIP_H * 0.5f + 0.05f, F_CHIP, fg);
                }
            }
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            if (button != 0) {
                return false;
            }
            float top = y + LABEL_H;
            for (int i = 0; i < options.size(); i++) {
                float hitH = segmented ? CHIP_H + 1f : CHIP_H;
                if (Widgets.inside(mx, my, x + cx[i], top + cy[i], cw[i], hitH)) {
                    if (mode != null) {
                        mode.set(options.get(i));
                    } else {
                        multi.toggle(options.get(i));
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /** Fallback adapter so less common setting types (color, bind, string, action) stay fully usable. */
    private static final class FallbackRow extends Row {
        private final SettingView view;

        FallbackRow(Setting<?> setting) {
            super(setting);
            this.view = SettingView.of(setting);
        }

        @Override
        float height(float width, float dt) {
            return view.height(width, dt);
        }

        @Override
        void render(Canvas c, float mx, float my, float dt) {
            view.x = x;
            view.y = y;
            view.w = w;
            view.render(c, mx, my, dt);
        }

        @Override
        boolean mouseClicked(float mx, float my, int button) {
            return view.mouseClicked(mx, my, button);
        }

        @Override
        void mouseDragged(float mx, float my) {
            view.mouseDragged(mx, my);
        }

        @Override
        void mouseReleased() {
            view.mouseReleased();
        }

        @Override
        boolean keyPressed(int key) {
            return view.keyPressed(key);
        }
    }

    private final Anim open = new Anim(0f, 18f);
    private final Anim scroll = new Anim(0f, 18f);
    private final Anim closeHover = new Anim(0f, 18f);
    private final Anim resetHover = new Anim(0f, 18f);
    private final Anim footerHover = new Anim(0f, 18f);
    private final List<Group> groups = new ArrayList<>();

    private Content content;
    private Content pending;
    private boolean wanted;
    private boolean chat;
    private float anchorX;
    private float anchorY;
    private float anchorW;
    private float anchorH;
    private float pendingAx;
    private float pendingAy;
    private float pendingAw;
    private float pendingAh;
    private boolean posSnapped;
    private float posX;
    private float posY;
    private float slideSide; // +1 right, -1 left, +2 below, -2 above
    private float w = BLOCK_W;
    private float h = 100f;
    private float scrollTarget;
    private float contentH;
    private float resetFlash;

    /** Shows an anchored popover next to the element rectangle (or cursor when {@code aw == 0 && ah == 0}). */
    public void show(Object key, String title, int icon, List<Section> sections,
                     Action headerAction, Action footerAction,
                     float ax, float ay, float aw, float ah, boolean general) {
        boolean singleOnly = !general && sections.size() <= 2;
        Content next = new Content(key, title, icon, sections, headerAction, footerAction,
                general ? GENERAL_W : BLOCK_W, singleOnly);
        if (content == null || open.get() < 0.03f) {
            apply(next, ax, ay, aw, ah);
        } else if (!Objects.equals(content.key, key)) {
            pending = next;
            pendingAx = ax;
            pendingAy = ay;
            pendingAw = aw;
            pendingAh = ah;
        } else {
            anchor(ax, ay, aw, ah);
        }
        wanted = true;
    }

    /** Updates the anchor box while the popover is open (follows resizes and drags). */
    public void anchor(float ax, float ay, float aw, float ah) {
        if (pending != null) {
            pendingAx = ax;
            pendingAy = ay;
            pendingAw = aw;
            pendingAh = ah;
        } else {
            anchorX = ax;
            anchorY = ay;
            anchorW = aw;
            anchorH = ah;
        }
    }

    private void apply(Content next, float ax, float ay, float aw, float ah) {
        content = next;
        pending = null;
        anchorX = ax;
        anchorY = ay;
        anchorW = aw;
        anchorH = ah;
        w = next.width;
        groups.clear();
        for (Section s : next.sections) {
            if (s.settings().isEmpty()) {
                continue;
            }
            Group g = new Group(s.title());
            for (Setting<?> st : s.settings()) {
                g.rows.add(wrap(st));
            }
            groups.add(g);
        }
        scroll.snap(0f);
        scrollTarget = 0f;
        resetFlash = 0f;
        posSnapped = false;
    }

    private static Row wrap(Setting<?> s) {
        if (s instanceof BoolSetting b) {
            return new BoolRow(b);
        }
        if (s instanceof NumberSetting n) {
            return new NumberRow(n);
        }
        if (s instanceof ModeSetting m) {
            return new ChoiceRow(m);
        }
        if (s instanceof MultiSetting mu) {
            return new ChoiceRow(mu);
        }
        return new FallbackRow(s);
    }

    public void hide() {
        wanted = false;
        pending = null;
    }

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
        return visible() && content != null && Widgets.inside(mx, my, posX, posY, w, h);
    }

    public void setChatMode(boolean chat) {
        this.chat = chat;
    }

    public void render(Canvas c, float screenW, float screenH, float mx, float my, float dt) {
        if (resetFlash > 0f) {
            resetFlash = Math.max(0f, resetFlash - dt);
        }
        float target = wanted && pending == null ? 1f : 0f;
        float o = open.update(dt, target);
        if (pending != null && o < 0.04f) {
            apply(pending, pendingAx, pendingAy, pendingAw, pendingAh);
        }
        if (content == null || o <= 0.01f) {
            return;
        }

        float inner = w - PAD * 2f;
        float total = 0f;
        boolean firstGroup = true;
        for (Group g : groups) {
            float groupRows = 0f;
            int visCount = 0;
            for (Row row : g.rows) {
                float rv = row.vis.update(dt, row.setting.isVisible() ? 1f : 0f);
                if (rv > 0.001f) {
                    if (visCount > 0) {
                        groupRows += ROW_GAP * Easing.inOutCubic(rv);
                    }
                    groupRows += row.height(inner, dt) * Easing.inOutCubic(rv);
                    visCount++;
                }
            }
            if (visCount == 0) {
                continue;
            }
            if (!firstGroup) {
                total += SECTION_GAP;
            }
            if (showGroupTitle(g)) {
                total += SECTION_TITLE_H;
            }
            total += groupRows;
            firstGroup = false;
        }
        contentH = total + 10f; // top + bottom breathing padding inside scroll viewport

        float safeBottom = screenH - (chat ? CHAT_RESERVE : EDGE);
        float availH = Math.max(76f, Math.min(MAX_H, safeBottom - EDGE));
        float footerSpace = content.footerAction != null ? FOOTER_H : 0f;
        float naturalH = HEAD + contentH + footerSpace;
        h = Math.min(availH, naturalH);
        float viewH = Math.max(24f, h - HEAD - footerSpace);

        float[] placed = place(w, h, screenW, screenH, safeBottom);
        if (!posSnapped) {
            posX = placed[0];
            posY = placed[1];
            posSnapped = true;
        } else {
            float follow = Math.min(1f, dt * 20f);
            posX += (placed[0] - posX) * follow;
            posY += (placed[1] - posY) * follow;
        }
        // Final strict clamp guarantees the popover never leaves the screen even during transitions
        posX = clamp(posX, EDGE, Math.max(EDGE, screenW - EDGE - w));
        posY = clamp(posY, EDGE, Math.max(EDGE, safeBottom - h));
        slideSide = placed[2];

        float e = Easing.outCubic(o);
        float popScale = 0.94f + 0.06f * e;
        float ox = (slideSide == 1f ? -4f : slideSide == -1f ? 4f : 0f) * (1f - e);
        float oy = (slideSide == 2f ? -4f : slideSide == -2f ? 4f : 0f) * (1f - e);

        c.pushAlpha(Easing.clamp01(o * 1.45f));
        c.pushTranslate(ox, oy);
        c.pushScale(posX + w * 0.5f, posY + h * 0.5f, popScale);

        float radius = Math.max(4f, Math.min(11f, HudChrome.radius() + 1f));
        Shape shell = Shape.rect(posX, posY, w, h, radius);
        HudChrome.plate(c, shell, true);
        // Subtle extra coat keeps dense setting labels crisp over bright skies, birch, or particles
        c.fill(shell, Theme.DARK ? Colors.alpha(0xFF0A0D13, 0.30f) : Colors.alpha(0xFFF7F9FC, 0.24f));

        // ---- Header ----
        float hcy = posY + HEAD * 0.5f;
        c.rect(posX + PAD, hcy - 7.5f, 15f, 15f, 4.5f, Colors.alpha(Theme.accent, 0.16f));
        c.icon(content.icon, posX + PAD + 7.5f, hcy, 8.8f, Theme.accent);

        float rightBtnX = posX + w - PAD - 14f;
        boolean overClose = Widgets.inside(mx, my, rightBtnX - 1f, hcy - 8f, 16f, 16f);
        float ch = closeHover.update(dt, overClose ? 1f : 0f);
        c.rect(rightBtnX, hcy - 7f, 14f, 14f, 7f,
                Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.12f * ch));
        c.icon(Icons.CLOSE, rightBtnX + 7f, hcy, 7.2f,
                Colors.lerp(Colors.alpha(Theme.TEXT, 0.55f), Theme.TEXT, ch));

        float titleRight = rightBtnX - 4f;
        if (content.headerAction != null) {
            float rx = rightBtnX - 17f;
            boolean overReset = Widgets.inside(mx, my, rx - 1f, hcy - 8f, 16f, 16f);
            float rh = resetHover.update(dt, overReset ? 1f : 0f);
            boolean flashed = resetFlash > 0f;
            c.rect(rx, hcy - 7f, 14f, 14f, 7f,
                    flashed ? Colors.alpha(Theme.accent, 0.22f)
                            : Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.12f * rh));
            c.icon(flashed ? Icons.CHECK : Icons.REFRESH, rx + 7f, hcy, 7.4f,
                    flashed ? Theme.accent : Colors.lerp(Colors.alpha(Theme.TEXT, 0.55f), Theme.TEXT, rh));
            titleRight = rx - 4f;
        }
        float titleX = posX + PAD + 20f;
        c.text(Fonts.TEXT_BOLD, clip(content.title, F_TITLE, Math.max(20f, titleRight - titleX)),
                titleX, hcy + 0.1f, F_TITLE, Theme.TEXT);

        HudChrome.softLine(c, posX + PAD, posY + HEAD, w - PAD * 2f, 0.85f);

        // ---- Scrollable body ----
        float bodyTop = posY + HEAD;
        float maxScroll = Math.max(0f, contentH - viewH);
        scrollTarget = clamp(scrollTarget, 0f, maxScroll);
        float sc = scroll.update(dt, scrollTarget);

        c.pushClip(posX, bodyTop, w, viewH);
        float py = bodyTop + 5f - sc;
        firstGroup = true;
        for (Group g : groups) {
            boolean anyVis = false;
            for (Row row : g.rows) {
                if (row.vis.get() > 0.001f) {
                    anyVis = true;
                    break;
                }
            }
            if (!anyVis) {
                continue;
            }
            if (!firstGroup) {
                py += SECTION_GAP * 0.5f;
                HudChrome.softLine(c, posX + PAD, py - 0.5f, inner, 0.55f);
                py += SECTION_GAP * 0.5f;
            }
            if (showGroupTitle(g)) {
                c.text(Fonts.TEXT_BOLD, HudChrome.upper(g.title), posX + PAD, py + 4.8f, F_SECTION,
                        Colors.alpha(Theme.TEXT_DIM, 0.72f));
                py += SECTION_TITLE_H;
            }
            boolean firstRow = true;
            for (Row row : g.rows) {
                float rv = row.vis.get();
                if (rv <= 0.001f) {
                    continue;
                }
                float ev = Easing.inOutCubic(rv);
                if (!firstRow) {
                    py += ROW_GAP * ev;
                }
                float rh = row.height(inner, 0f);
                float slot = rh * ev;
                row.x = posX + PAD;
                row.y = py;
                row.w = inner;
                c.pushClip(posX, py, w, Math.max(0f, slot + 1f));
                c.pushAlpha(rv);
                row.render(c, mx, my, dt);
                c.popAlpha();
                c.popClip();
                py += slot;
                firstRow = false;
            }
            firstGroup = false;
        }
        c.popClip();

        // Thin 2px scrollbar only when content overflows
        if (maxScroll > 1f) {
            float barH = Math.max(18f, viewH * viewH / contentH);
            float barY = bodyTop + 2f + (viewH - 4f - barH) * (sc / maxScroll);
            c.rect(posX + w - 3.5f, barY, 1.8f, barH, 0.9f,
                    Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, 0.24f));
        }

        // ---- Optional footer action ----
        if (content.footerAction != null) {
            float fy = posY + h - FOOTER_H;
            HudChrome.softLine(c, posX + PAD, fy, inner, 0.70f);
            float bx = posX + PAD;
            float by = fy + 4.5f;
            float bw = inner;
            float bh = 17f;
            boolean over = Widgets.inside(mx, my, bx, by, bw, bh);
            float fh = footerHover.update(dt, over ? 1f : 0f);
            Shape btn = Shape.rect(bx, by, bw, bh, Math.min(5.5f, bh * 0.45f));
            c.fill(btn, Colors.lerp(Theme.DARK ? 0x16FFFFFF : 0x0E000000,
                    Theme.DARK ? 0x26FFFFFF : 0x1A000000, fh));
            if (fh > 0.03f) {
                c.stroke(btn, 0.55f, Colors.alpha(Theme.accent, 0.40f * fh));
            }
            c.textCentered(Fonts.TEXT_BOLD, content.footerAction.label(), bx + bw * 0.5f, by + bh * 0.5f + 0.05f,
                    7.0f, Colors.lerp(Colors.alpha(Theme.TEXT, 0.80f), Theme.TEXT, fh));
        }

        c.popTransform();
        c.popTransform();
        c.popAlpha();
    }

    private boolean showGroupTitle(Group g) {
        if (g.title == null || g.title.isEmpty()) {
            return false;
        }
        if (content.hideSingleTitle && (groups.size() <= 1 || g.rows.size() == 1 || "Настройки".equals(g.title))) {
            return false;
        }
        return true;
    }

    /** Picks the cleanest side around the element so the popover stays adjacent and strictly on-screen. */
    private float[] place(float pw, float ph, float screenW, float screenH, float safeBottom) {
        float minX = EDGE;
        float maxX = Math.max(EDGE, screenW - EDGE - pw);
        float minY = EDGE;
        float maxY = Math.max(EDGE, safeBottom - ph);

        // Point anchor (e.g. right-click on empty space for HUD-wide settings)
        if (anchorW <= 0.5f && anchorH <= 0.5f) {
            float tx = anchorX + 6f;
            float side = 1f;
            if (tx > maxX) {
                tx = anchorX - pw - 6f;
                side = -1f;
            }
            float ty = anchorY + 6f;
            if (ty > maxY) {
                ty = anchorY - ph - 6f;
            }
            return new float[]{clamp(tx, minX, maxX), clamp(ty, minY, maxY), side};
        }

        float spaceR = (screenW - EDGE) - (anchorX + anchorW + GAP);
        float spaceL = (anchorX - GAP) - EDGE;
        float spaceB = safeBottom - (anchorY + anchorH + GAP);
        float spaceT = (anchorY - GAP) - EDGE;
        float centerX = anchorX + (anchorW - pw) * 0.5f;

        if (spaceR >= pw) {
            return new float[]{anchorX + anchorW + GAP, clamp(anchorY, minY, maxY), 1f};
        }
        if (spaceL >= pw) {
            return new float[]{anchorX - GAP - pw, clamp(anchorY, minY, maxY), -1f};
        }
        if (spaceB >= ph) {
            return new float[]{clamp(centerX, minX, maxX), anchorY + anchorH + GAP, 2f};
        }
        if (spaceT >= ph) {
            return new float[]{clamp(centerX, minX, maxX), anchorY - GAP - ph, -2f};
        }
        // Very tight viewport fallback: choose the roomiest side and clamp hard inside screen bounds
        float best = Math.max(Math.max(spaceR, spaceL), Math.max(spaceB, spaceT));
        if (best == spaceR) {
            return new float[]{clamp(anchorX + anchorW + GAP, minX, maxX), clamp(anchorY, minY, maxY), 1f};
        }
        if (best == spaceL) {
            return new float[]{clamp(anchorX - GAP - pw, minX, maxX), clamp(anchorY, minY, maxY), -1f};
        }
        if (best == spaceB) {
            return new float[]{clamp(centerX, minX, maxX), clamp(anchorY + anchorH + GAP, minY, maxY), 2f};
        }
        return new float[]{clamp(centerX, minX, maxX), clamp(anchorY - GAP - ph, minY, maxY), -2f};
    }

    public boolean mouseClicked(float mx, float my, int button) {
        if (!contains(mx, my)) {
            return false;
        }
        float hcy = posY + HEAD * 0.5f;
        float closeX = posX + w - PAD - 14f;
        if (button == 0 && Widgets.inside(mx, my, closeX - 1f, hcy - 8f, 16f, 16f)) {
            hide();
            return true;
        }
        if (content != null && content.headerAction != null && button == 0) {
            float rx = closeX - 17f;
            if (Widgets.inside(mx, my, rx - 1f, hcy - 8f, 16f, 16f)) {
                content.headerAction.run().run();
                resetFlash = 0.75f;
                return true;
            }
        }
        float footerSpace = content != null && content.footerAction != null ? FOOTER_H : 0f;
        if (content != null && content.footerAction != null && button == 0) {
            float fy = posY + h - FOOTER_H;
            if (Widgets.inside(mx, my, posX + PAD, fy + 4f, w - PAD * 2f, 18f)) {
                content.footerAction.run().run();
                return true;
            }
        }
        float bodyTop = posY + HEAD;
        float viewH = h - HEAD - footerSpace;
        if (my < bodyTop || my > bodyTop + viewH) {
            return true;
        }
        for (Group g : groups) {
            for (Row row : g.rows) {
                if (row.vis.get() > 0.5f && row.mouseClicked(mx, my, button)) {
                    return true;
                }
            }
        }
        return true;
    }

    public void mouseDragged(float mx, float my) {
        for (Group g : groups) {
            for (Row row : g.rows) {
                row.mouseDragged(mx, my);
            }
        }
    }

    public void mouseReleased() {
        for (Group g : groups) {
            for (Row row : g.rows) {
                row.mouseReleased();
            }
        }
    }

    public boolean scroll(float mx, float my, double amount) {
        if (!contains(mx, my)) {
            return false;
        }
        scrollTarget = Math.max(0f, scrollTarget - (float) amount * 22f);
        return true;
    }

    public boolean keyPressed(int key) {
        for (Group g : groups) {
            for (Row row : g.rows) {
                if (row.keyPressed(key)) {
                    return true;
                }
            }
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && wanted) {
            hide();
            return true;
        }
        return false;
    }

    private static float clamp(float v, float lo, float hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    private static String clip(String text, float size, float maxW) {
        if (text == null || text.isEmpty() || maxW <= 6f || Fonts.TEXT.width(text, size) <= maxW) {
            return text == null ? "" : text;
        }
        String dots = "…";
        float dw = Fonts.TEXT.width(dots, size);
        int end = text.length();
        while (end > 0 && Fonts.TEXT.width(text.substring(0, end), size) + dw > maxW) {
            end--;
        }
        return end == 0 ? dots : text.substring(0, end) + dots;
    }
}

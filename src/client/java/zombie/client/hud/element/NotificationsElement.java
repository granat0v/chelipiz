package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Switch;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.List;

/**
 * Clean floating toast notifications: soft smoked glass, glowing icon halo, bold title,
 * compact status line, optional switch on toggles and a smooth gradient timer bar.
 */
public final class NotificationsElement extends HudElement {
    private static final float CARD_H = 32f;
    private static final float GAP = 6f;
    private static final float MIN_W = 148f;
    private static final int MAX = 4;

    private final List<Note> notes = new ArrayList<>();
    private final Anim stackWidth = new Anim(MIN_W, 14f);
    private final NumberSetting duration = add(new NumberSetting("Длительность", 3.8, 1.5, 10, 0.1, " с"));
    private final NumberSetting limit = add(new NumberSetting("Сколько на экране", MAX, 1, 8, 1));
    private final BoolSetting timeLine = add(new BoolSetting("Полоска времени", true));

    public NotificationsElement() {
        super("notifications", "Notifications", Icons.BELL, 1f, 0.82f);
    }

    public void pushToggle(int icon, String title, boolean on) {
        push(icon, title, on ? "Включён" : "Выключен", on ? Theme.accent : Theme.TEXT_DIM);
        for (Note note : notes) {
            if (!note.leaving && note.title.equals(title)) {
                if (note.toggle == null) {
                    note.knob.snap(on ? 0f : 1f);
                }
                note.toggle = on;
            }
        }
    }

    public void push(int icon, String title, String text, int color) {
        for (Note note : notes) {
            if (!note.leaving && note.title.equals(title)) {
                note.text = text;
                note.color = color;
                note.icon = icon;
                note.age = 0f;
                note.toggle = null;
                return;
            }
        }
        notes.add(new Note(icon, title, text, color));
        int alive = 0;
        for (int i = notes.size() - 1; i >= 0; i--) {
            Note note = notes.get(i);
            if (!note.leaving && ++alive > limit.get()) {
                note.leaving = true;
            }
        }
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !notes.isEmpty();
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        float maxW = MIN_W;
        float stack = 0f;
        for (int i = notes.size() - 1; i >= 0; i--) {
            Note note = notes.get(i);
            note.age += dt;
            if (note.age > duration.get()) {
                note.leaving = true;
            }
            float slide = note.slide.update(dt, note.leaving ? 0f : 1f);
            note.knob.update(dt, Boolean.TRUE.equals(note.toggle) ? 1f : 0f);
            if (note.leaving && slide < 0.01f) {
                notes.remove(i);
            }
        }
        for (int i = notes.size() - 1; i >= 0; i--) {
            Note note = notes.get(i);
            float presence = note.leaving ? note.slide.get() : 1f;
            note.offset.target(stack);
            if (note.fresh) {
                note.offset.snap(stack);
                note.fresh = false;
            }
            note.offset.update(dt);
            stack += (CARD_H + GAP) * presence;
            maxW = Math.max(maxW, cardWidth(note));
        }
        width = stackWidth.update(dt, maxW);
        height = notes.isEmpty() ? CARD_H : Math.max(CARD_H, stack - GAP);
    }

    private float cardWidth(Note note) {
        float textW = Math.max(Fonts.TEXT_BOLD.width(note.title, 9.2f), Fonts.TEXT.width(note.text, 7.8f));
        return 10f + 20f + 9f + textW + (note.toggle != null ? 10f + 24f : 0f) + 12f;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (notes.isEmpty()) {
            if (frame.editing) {
                Note sample = new Note(Icons.BELL, "Уведомления", "Системные события", Theme.accent);
                sample.age = duration.get().floatValue() * 0.35f;
                drawCard(c, sample, x + width - cardWidth(sample), y, 1f, side(frame) == 1);
            }
            return;
        }
        int side = side(frame);
        boolean bottom = alignBottom();
        for (Note note : notes) {
            float e = note.slide.get();
            float cw = cardWidth(note);
            float slideOut = (1f - Easing.outCubic(e)) * (cw * 0.55f);
            float cx = switch (side) {
                case 1 -> x + width - cw + slideOut;
                case -1 -> x - slideOut;
                default -> x + (width - cw) * 0.5f;
            };
            float cy = bottom ? y + height - CARD_H - note.offset.get() : y + note.offset.get();
            if (side == 0) {
                cy += (bottom ? 1f : -1f) * (1f - Easing.outCubic(e)) * 10f;
            }
            drawCard(c, note, cx, cy, e, side == 1);
        }
    }

    private int side(HudFrame frame) {
        float[] b = bounds();
        float cx = b[0] + b[2] * 0.5f;
        return cx < frame.screenW * 0.4f ? -1 : cx > frame.screenW * 0.6f ? 1 : 0;
    }

    private void drawCard(Canvas c, Note note, float x, float y, float alpha, boolean mirror) {
        float cw = cardWidth(note);
        c.pushAlpha(Easing.clamp01(alpha * 1.4f));
        boolean toggle = note.toggle != null;
        float k = note.knob.get();
        int accentCol = toggle ? Colors.lerp(Theme.TEXT_DIM, Theme.accent, k) : note.color;

        HudChrome.frame(c, x, y, cw, CARD_H, accentCol, mirror);
        HudChrome.spine(c, mirror ? x + cw - 1.5f : x + 1.5f, y + CARD_H * 0.5f, CARD_H - 12f, 2.2f,
                accentCol, Colors.lerp(accentCol, Theme.ACCENT_2, 0.7f));

        float cy = y + CARD_H * 0.5f - (timeLine.enabled() ? 1f : 0f);
        float icx = mirror ? x + cw - 19f : x + 19f;
        Shape medal = Shape.circle(icx, cy, 10f);
        c.shadow(medal, 9f, Colors.alpha(accentCol, 0.45f), false);
        c.fill(medal, Colors.alpha(accentCol, 0.25f));
        c.stroke(medal, 0.85f, Colors.alpha(accentCol, 0.70f));
        c.icon(note.icon, icx, cy, 9.6f, Colors.lerp(accentCol, 0xFFFFFFFF, 0.4f));

        float sw = 24f;
        float sh = 12f;
        if (mirror) {
            float tr = icx - 16f;
            c.textRight(Fonts.TEXT_BOLD, note.title, tr, cy - 4.8f, 9f, Theme.TEXT);
            c.textRight(Fonts.TEXT, note.text, tr, cy + 5.2f, 7.6f, Theme.TEXT_DIM);
            if (toggle) {
                Switch.draw(c, x + 10f, cy - sh * 0.5f, sw, sh, k, 0f);
            }
        } else {
            float tx = icx + 16f;
            c.text(Fonts.TEXT_BOLD, note.title, tx, cy - 4.8f, 9f, Theme.TEXT);
            c.text(Fonts.TEXT, note.text, tx, cy + 5.2f, 7.6f, Theme.TEXT_DIM);
            if (toggle) {
                Switch.draw(c, x + cw - 10f - sw, cy - sh * 0.5f, sw, sh, k, 0f);
            }
        }

        if (timeLine.enabled()) {
            float left = Easing.clamp01(1f - note.age / duration.get().floatValue());
            HudChrome.bar(c, x + 9f, y + CARD_H - 3.6f, cw - 18f, 1.8f, left, 0f, accentCol, mirror);
        }
        c.popAlpha();
    }

    private static final class Note {
        int icon;
        final String title;
        String text;
        int color;
        float age;
        boolean leaving;
        boolean fresh = true;
        Boolean toggle;
        final Anim knob = new Anim(0f, 12f);
        final Anim slide = new Anim(0f, 11f);
        final Spring offset = new Spring(0f, 260f, 24f);

        Note(int icon, String title, String text, int color) {
            this.icon = icon;
            this.title = title;
            this.text = text;
            this.color = color;
        }
    }
}

package zombie.client.hud.element;

import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudStyle;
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
 * Stack of short messages in the island's look: pills with a round icon, a title and a line of text;
 * module toggles get the island's switch. Cards slide in from the nearest screen edge and lean to it
 * (mirrored on the right, centered in the middle), the stack reflows on springs when a card leaves,
 * and a thin line along the bottom shows the time a card has left.
 */
public final class NotificationsElement extends HudElement {
    private static final float CARD_H = 34f;
    private static final float R = 12f;
    private static final float GAP = 6f;
    private static final float MIN_W = 150f;
    private static final int MAX = 4;

    private final List<Note> notes = new ArrayList<>();
    private final Anim stackWidth = new Anim(MIN_W, 14f);
    private final NumberSetting duration = add(new NumberSetting("Длительность", 3.8, 1.5, 10, 0.1, " с"));
    private final NumberSetting limit = add(new NumberSetting("Сколько на экране", MAX, 1, 8, 1));
    private final BoolSetting timeLine = add(new BoolSetting("Полоска времени", true));

    public NotificationsElement() {
        super("notifications", "Notifications", Icons.BELL, 1f, 0.82f);
    }

    /** A module toggle: the card carries a switch that flips as it arrives. */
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
        // the same title replaces its previous card instead of stacking duplicates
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
        // newest card sits next to the anchor edge; older ones move away from it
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
        float text = Math.max(Fonts.TEXT_BOLD.width(note.title, 9.5f), Fonts.TEXT.width(note.text, 8.5f));
        return 6f + 22f + 9f + text + (note.toggle != null ? 12f + 26f : 0f) + 15f;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (notes.isEmpty()) {
            if (frame.editing) {
                Note sample = new Note(Icons.BELL, "Уведомления", "Здесь появятся события", Theme.accent);
                sample.age = duration.get().floatValue() * 0.35f;
                drawCard(c, frame, sample, x + width - cardWidth(sample), y, 1f, side(frame) == 1);
            }
            return;
        }
        int side = side(frame);
        boolean bottom = alignBottom();
        for (Note note : notes) {
            float e = note.slide.get();
            float cw = cardWidth(note);
            float slideOut = (1f - Easing.outCubic(e)) * (cw * 0.6f);
            float cx = switch (side) {
                case 1 -> x + width - cw + slideOut;
                case -1 -> x - slideOut;
                default -> x + (width - cw) * 0.5f;
            };
            float cy = bottom ? y + height - CARD_H - note.offset.get() : y + note.offset.get();
            if (side == 0) {
                cy += (bottom ? 1f : -1f) * (1f - Easing.outCubic(e)) * 10f;
            }
            drawCard(c, frame, note, cx, cy, e, side == 1);
        }
    }

    /** -1 left, 0 centered, 1 right. */
    private int side(HudFrame frame) {
        float[] b = bounds();
        float cx = b[0] + b[2] * 0.5f;
        return cx < frame.screenW * 0.4f ? -1 : cx > frame.screenW * 0.6f ? 1 : 0;
    }

    private void drawCard(Canvas c, HudFrame frame, Note note, float x, float y, float alpha, boolean mirror) {
        float cw = cardWidth(note);
        c.pushAlpha(Easing.clamp01(alpha * 1.4f));
        Shape pill = Shape.rect(x, y, cw, CARD_H, R);
        frame.panel(c, pill);
        float cy = y + CARD_H * 0.5f;
        float icx = mirror ? x + cw - 6f - 11f : x + 6f + 11f;
        boolean toggle = note.toggle != null;
        float k = note.knob.get();
        int accentCol = toggle ? Colors.lerp(Theme.TEXT_DIM, Theme.accent, k) : note.color;
        // signature glowing accent notch on the outer edge + clean icon without heavy box
        HudStyle.notch(c, mirror ? x + cw - 4.5f : x + 4.5f, cy, 14f, accentCol, toggle ? 0.55f + 0.45f * k : 0.95f);
        c.icon(note.icon, mirror ? icx - 4f : icx + 4f, cy, 10.5f, accentCol);
        float sw = 26f;
        float sh = 13f;
        if (mirror) {
            float tr = x + cw - 6f - 22f - 8f;
            c.textRight(Fonts.TEXT_BOLD, note.title, tr, cy - 5.2f, 9.2f, Theme.TEXT);
            c.textRight(Fonts.TEXT, note.text, tr, cy + 5.8f, 8.2f, toggle ? note.color : Theme.TEXT_DIM);
            if (toggle) {
                Switch.draw(c, x + 12f, cy - sh * 0.5f, sw, sh, k, 0f);
            }
        } else {
            float tx = x + 6f + 22f + 8f;
            c.text(Fonts.TEXT_BOLD, note.title, tx, cy - 5.2f, 9.2f, Theme.TEXT);
            c.text(Fonts.TEXT, note.text, tx, cy + 5.8f, 8.2f, toggle ? note.color : Theme.TEXT_DIM);
            if (toggle) {
                Switch.draw(c, x + cw - 12f - sw, cy - sh * 0.5f, sw, sh, k, 0f);
            }
        }
        if (timeLine.enabled()) {
            float left = Easing.clamp01(1f - note.age / duration.get().floatValue());
            float lineW = (cw - R * 2f) * left;
            float lx = mirror ? x + cw - R - lineW : x + R;
            Shape timer = Shape.rect(lx, y + CARD_H - 2.6f, lineW, 1.4f, 0.7f);
            c.shadow(timer, 4f, Colors.alpha(accentCol, 0.42f), false);
            if (accentCol == Theme.accent) {
                c.gradientH(timer, Theme.accent, Theme.ACCENT_2);
            } else {
                c.fill(timer, Colors.alpha(accentCol, 0.85f));
            }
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
        /** Module state for toggle cards, null for plain messages. */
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

package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.List;

/**
 * Stack of short messages. Cards slide in from the nearest screen edge, the stack reflows on springs
 * when a card leaves, and a hairline at the bottom of each card shows the time it has left.
 */
public final class NotificationsElement extends HudElement {
    private static final float CARD_H = 34f;
    private static final float GAP = 6f;
    private static final float MIN_W = 150f;
    private static final int MAX = 4;

    private final List<Note> notes = new ArrayList<>();
    private final Anim stackWidth = new Anim(MIN_W, 14f);
    private final NumberSetting duration = add(new NumberSetting("Длительность", 3.8, 1.5, 10, 0.1, " с"));
    private final NumberSetting limit = add(new NumberSetting("Сколько на экране", MAX, 1, 8, 1));
    private final BoolSetting timeLine = add(new BoolSetting("Полоска времени", true));

    public NotificationsElement() {
        super("notifications", "Уведомления", Icons.BELL, 1f, 0.82f);
    }

    public void push(int icon, String title, String text, int color) {
        // the same title replaces its previous card instead of stacking duplicates
        for (Note note : notes) {
            if (!note.leaving && note.title.equals(title)) {
                note.text = text;
                note.color = color;
                note.icon = icon;
                note.age = 0f;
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
        return 10f + 22f + 10f + Math.max(Fonts.TEXT_BOLD.width(note.title, 9.5f), Fonts.TEXT.width(note.text, 8.5f)) + 14f;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (notes.isEmpty()) {
            if (frame.editing) {
                Note sample = new Note(Icons.BELL, "Уведомления", "Здесь появятся события", Theme.accent);
                sample.age = duration.get().floatValue() * 0.35f;
                drawCard(c, frame, sample, x + width - cardWidth(sample), y, 1f);
            }
            return;
        }
        boolean right = alignRight();
        boolean bottom = alignBottom();
        for (Note note : notes) {
            float e = note.slide.get();
            float cw = cardWidth(note);
            float slideOut = (1f - Easing.outCubic(e)) * (cw * 0.6f);
            float cx = right ? x + width - cw + slideOut : x - slideOut;
            float cy = bottom ? y + height - CARD_H - note.offset.get() : y + note.offset.get();
            drawCard(c, frame, note, cx, cy, e);
        }
    }

    private void drawCard(Canvas c, HudFrame frame, Note note, float x, float y, float alpha) {
        float cw = cardWidth(note);
        c.pushAlpha(Easing.clamp01(alpha * 1.4f));
        frame.panel(c, Shape.rect(x, y, cw, CARD_H, 11f));
        float icx = x + 10f + 11f;
        float cy = y + CARD_H * 0.5f;
        c.circle(icx, cy, 11f, Colors.alpha(note.color, 0.16f));
        c.icon(note.icon, icx, cy, 11f, note.color);
        float tx = x + 10f + 22f + 10f;
        c.text(Fonts.TEXT_BOLD, note.title, tx, cy - 5.5f, 9.5f, Theme.TEXT);
        c.text(Fonts.TEXT, note.text, tx, cy + 6f, 8.5f, Theme.TEXT_DIM);
        if (timeLine.enabled()) {
            float left = Easing.clamp01(1f - note.age / duration.get().floatValue());
            float lineW = cw - 22f;
            c.rect(x + 11f, y + CARD_H - 2.5f, lineW * left, 1.2f, 0.6f, Colors.alpha(note.color, 0.55f));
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

package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;

/**
 * Header row of a HUD block: the icon in a small accent tile, the title and an optional counter.
 * Each time the block appears the tile springs in and the title letters rise into place one after
 * another; when the counter changes it rolls and the tile gives a short nudge.
 */
public final class HudHeader {
    public static final float HEIGHT = 20f;
    public static final float TILE = 15f;
    public static final float TITLE = 9.5f;
    private static final float COUNT = 9f;
    private static final float LETTER_DELAY = 0.03f;
    private static final float LETTER_TIME = 0.32f;

    private final Odometer counter = new Odometer();
    private final Spring pop = new Spring(1f, 340f, 17f);
    private float time = 10f;
    private boolean active;
    private String lastCount;

    /** Advances the animation; while inactive the intro is rewound so it plays on the next show. */
    public void update(float dt, boolean active) {
        if (active && !this.active) {
            time = 0f;
            pop.snap(0.55f);
            pop.target(1f);
            lastCount = null;
        }
        this.active = active;
        if (active) {
            time += dt;
            pop.update(dt);
        }
    }

    /** Width taken by the tile, the gap and the title. */
    public static float width(String title) {
        return TILE + 7f + Fonts.TEXT_BOLD.width(title, TITLE);
    }

    /** Full header: tile at x, title after it, counter right-aligned at {@code right} (may be null). */
    public void draw(Canvas c, int icon, String title, String count, float x, float cy, float right, float dt) {
        tile(c, icon, x + TILE * 0.5f, cy);
        title(c, title, x + TILE + 7f, cy);
        count(c, count, right, cy, dt);
    }

    /** The accent tile with the icon, centered at (cx, cy). */
    public void tile(Canvas c, int icon, float cx, float cy) {
        float k = Math.max(0f, pop.get());
        float s = TILE * k;
        c.pushAlpha(Easing.clamp01(time / 0.12f));
        c.rect(cx - s * 0.5f, cy - s * 0.5f, s, s, 5f * k, Colors.alpha(Theme.accent, 0.18f));
        c.icon(icon, cx, cy, 9f * k, Theme.accent);
        c.popAlpha();
    }

    /** The title with the staggered letter intro. */
    public void title(Canvas c, String title, float x, float cy) {
        float settled = 0.1f + LETTER_DELAY * title.length() + LETTER_TIME;
        if (time >= settled) {
            c.text(Fonts.TEXT_BOLD, title, x, cy, TITLE, Theme.TEXT);
            return;
        }
        float px = x;
        for (int i = 0; i < title.length(); i++) {
            String ch = String.valueOf(title.charAt(i));
            float t = Easing.clamp01((time - 0.1f - i * LETTER_DELAY) / LETTER_TIME);
            float e = Easing.outCubic(t);
            if (e > 0.01f) {
                c.text(Fonts.TEXT_BOLD, ch, px, cy + (1f - e) * 4f, TITLE, Colors.alpha(Theme.TEXT, e));
            }
            px += Fonts.TEXT_BOLD.width(ch, TITLE);
        }
    }

    /** Rolling counter, right-aligned; a change nudges the tile. */
    public void count(Canvas c, String count, float right, float cy, float dt) {
        if (count == null || count.isEmpty()) {
            return;
        }
        if (lastCount != null && !lastCount.equals(count)) {
            pop.snap(1.16f);
            pop.target(1f);
        }
        lastCount = count;
        c.pushAlpha(Easing.clamp01((time - 0.2f) / 0.3f));
        counter.draw(c, Fonts.TEXT_BOLD, count, right, cy, COUNT, Theme.TEXT_DIM, dt);
        c.popAlpha();
    }

    /** Hairline under the header that draws itself from the left as the header appears. */
    public void rule(Canvas c, float x, float y, float w) {
        float e = Easing.outCubic(Easing.clamp01((time - 0.05f) / 0.45f));
        if (e > 0.01f) {
            c.rect(x, y, w * e, 1f, 0f, Theme.HAIRLINE);
        }
    }
}

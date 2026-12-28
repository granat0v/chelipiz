package zombie.client.ui.clickgui;

import zombie.client.render.Canvas;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

/**
 * Small, product-specific motion primitives for the redesigned ClickGui.
 *
 * <p>The zombie is the only looping element: a tiny walk cycle used as the brand mark. Icon and
 * crystal effects are one-shot transitions, so they explain a state change instead of turning the
 * menu into a screensaver.</p>
 */
final class ClickGuiEffects {
    private static final float TAU = (float) (Math.PI * 2.0);
    private static final float ICON_EFFECT_TIME = 0.42f;

    private ClickGuiEffects() {
    }

    /** A small blocky zombie brand mark, drawn part by part in the active theme colour. */
    static void zombie(Canvas c, float cx, float cy, float size, float time, int color) {
        float u = size / 32f;
        float phase = (time * 2.1f) % TAU;
        float step = (float) Math.sin(phase);
        float bob = Math.abs((float) Math.cos(phase)) * 0.5f * u;
        float x = cx;
        float y = cy + bob;
        int limb = Colors.alpha(color, 0.78f);
        int cloth = Colors.alpha(color, 0.9f);
        int well = Colors.alpha(Theme.WELL, 0.85f);

        c.rect(cx - 7f * u, cy + 14f * u, 14f * u, 1.2f * u, 0.6f * u,
                Colors.alpha(Theme.SHADOW, 0.55f));

        // Legs and arms swing in opposite phase; each body part is drawn separately.
        c.line(x - 3f * u, y + 7f * u, x - 4f * u + step * 2.2f * u, y + 13f * u,
                2.2f * u, limb);
        c.line(x + 3f * u, y + 7f * u, x + 4f * u - step * 2.2f * u, y + 13f * u,
                2.2f * u, limb);
        c.line(x - 4f * u, y + 1f * u, x - 8f * u - step * 1.6f * u, y + 5f * u,
                1.8f * u, color);
        c.line(x + 4f * u, y + 1f * u, x + 8f * u + step * 1.6f * u, y + 5f * u,
                1.8f * u, color);

        // Torso with a belt.
        c.rect(x - 4.5f * u, y, 9f * u, 8f * u, 2f * u, cloth);
        c.rect(x - 4f * u, y + 5.5f * u, 8f * u, 1f * u, 0f, well);

        // A smaller square head with eyes and mouth; it sways gently with the walk.
        float headX = x + (float) Math.sin(phase * 0.5f) * 0.5f * u;
        float headY = y - 7f * u;
        c.rect(headX - 3.5f * u, headY, 7f * u, 6f * u, 1.6f * u, color);
        c.rect(headX - 2.2f * u, headY + 1.4f * u, 1.3f * u, 1.3f * u, 0.3f * u, well);
        c.rect(headX + 0.9f * u, headY + 1.4f * u, 1.3f * u, 1.3f * u, 0.3f * u, well);
        c.rect(headX - 1.4f * u, headY + 4f * u, 2.8f * u, 0.8f * u, 0f, well);
    }

    /** A short icon response for opening or closing a page. */
    static void iconEffect(Canvas c, int icon, float cx, float cy, float size, float age,
                           int direction, int color) {
        if (age < 0f || age > ICON_EFFECT_TIME) {
            return;
        }
        float t = Easing.clamp01(age / ICON_EFFECT_TIME);
        float envelope = (float) Math.sin(Math.PI * t);
        float u = size / 14f;
        float dir = direction < 0 ? -1f : 1f;

        if (icon == Icons.RAIN) {
            for (int i = 0; i < 3; i++) {
                float p = Easing.clamp01(t * 1.25f - i * 0.12f);
                float dx = (i - 1) * 2.5f * u;
                float dy = dir * (3f + 10f * p) * u;
                c.line(cx + dx, cy + dy, cx + dx + dir * 0.8f * u, cy + dy + dir * 2.5f * u,
                        1.1f * u, Colors.alpha(color, envelope * (1f - p)));
            }
            return;
        }
        if (icon == Icons.SUN) {
            for (int i = 0; i < 8; i++) {
                float angle = i * TAU / 8f + dir * t * 0.22f;
                float inner = size * 0.62f;
                float outer = inner + (2f + 4f * envelope) * u;
                c.line(cx + (float) Math.cos(angle) * inner,
                        cy + (float) Math.sin(angle) * inner,
                        cx + (float) Math.cos(angle) * outer,
                        cy + (float) Math.sin(angle) * outer,
                        1.1f * u, Colors.alpha(color, envelope * 0.8f));
            }
            return;
        }

        // Crystal shards are used for every other page, including the reverse close response.
        for (int i = 0; i < 6; i++) {
            float angle = i * TAU / 6f + 0.35f;
            float distance = (size * 0.55f + dir * 5f * t) * u;
            float x = cx + (float) Math.cos(angle) * distance;
            float y = cy + (float) Math.sin(angle) * distance;
            float length = (2.5f + 2.5f * (1f - t)) * u;
            c.line(x, y, x + (float) Math.cos(angle) * length * dir,
                    y + (float) Math.sin(angle) * length * dir,
                    1.1f * u, Colors.alpha(color, envelope * (1f - t * 0.45f)));
        }
    }

    /** One-shot crystal burst used while module cards enter the three-column grid. */
    static void crystalBurst(Canvas c, float cx, float cy, float radius, float progress, int color) {
        float t = Easing.clamp01(progress);
        if (t >= 1f) {
            return;
        }
        float alpha = (1f - t) * 0.72f;
        for (int i = 0; i < 8; i++) {
            float angle = i * TAU / 8f + 0.2f;
            float distance = radius * (0.12f + 0.88f * t);
            float x = cx + (float) Math.cos(angle) * distance;
            float y = cy + (float) Math.sin(angle) * distance * 0.55f;
            float length = 2.5f + 3f * (1f - t);
            c.line(x, y, x + (float) Math.cos(angle) * length,
                    y + (float) Math.sin(angle) * length, 1.1f, Colors.alpha(color, alpha));
            c.circle(x, y, 0.8f, Colors.alpha(color, alpha));
        }
    }
}

package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.media.MediaArtwork;
import aquamarine.aquamarine2.client.media.lyrics.Lyrics;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.List;

/** Drawing shared by the player card and the island: the sung lyric row, the level bars, the cover tint. */
final class MediaDraw {
    private MediaDraw() {
    }

    /** Fraction of a word that has been sung at {@code t}. */
    static float wordProgress(Lyrics.Word w, long t) {
        if (w.end() <= w.start()) {
            return t >= w.start() ? 1f : 0f;
        }
        return Easing.clamp01((t - w.start()) / (float) (w.end() - w.start()));
    }

    /** Width of a line drawn as one row. */
    static float rowWidth(Lyrics.Line line, float size) {
        return Fonts.TEXT_BOLD.width(line.text(), size);
    }

    /**
     * One lyric line as a single row. Sung words are bright, coming ones faint, the word being sung
     * fills from left to right. A row wider than {@code maxW} glides left so the sung part stays in view.
     */
    static void row(Canvas c, Lyrics.Line line, float x, float cy, float size, float maxW, long t, boolean byWord,
                    int bright, int faint) {
        SdfFont font = Fonts.TEXT_BOLD;
        List<Lyrics.Word> words = line.words();
        float full = font.width(line.text(), size);
        float shift = 0f;
        if (full > maxW && byWord && !words.isEmpty()) {
            float px = 0f;
            float sung = 0f;
            for (Lyrics.Word w : words) {
                float ww = font.width(w.text(), size);
                float p = wordProgress(w, t);
                if (p > 0f) {
                    sung = px + font.width(w.text().stripTrailing(), size) * p;
                }
                px += ww;
            }
            full = Math.max(full, px);
            shift = Math.max(0f, Math.min(full - maxW, sung - maxW * 0.55f));
        } else if (full > maxW) {
            // without word times the row drifts through the line over its duration
            float p = line.end() > line.start() ? Easing.clamp01((t - line.start()) / (float) (line.end() - line.start())) : 0f;
            shift = (full - maxW) * Easing.inOutCubic(p);
        }
        boolean clip = full > maxW;
        if (clip) {
            c.pushClip(x, cy - size, maxW, size * 2f);
        }
        // a row that does not fit fades out at the edge where text is cut, instead of a hard cut
        float fade = clip ? Math.min(size * 1.6f, maxW * 0.18f) : 0f;
        float fadeL = shift > 0.5f ? fade : 0f;
        float fadeR = full - shift > maxW + 0.5f ? fade : 0f;
        float ox = x - shift;
        if (!byWord || words.isEmpty()) {
            int color = t >= line.start() ? bright : faint;
            if (!clip) {
                c.text(font, line.text(), ox, cy, size, color);
            } else {
                String text = line.text();
                float px = ox;
                int i = 0;
                while (i < text.length()) {
                    int j = text.indexOf(' ', i);
                    j = j < 0 ? text.length() : j + 1;
                    String seg = text.substring(i, j);
                    float advance = font.width(seg, size);
                    String ink = seg.stripTrailing();
                    if (!ink.isEmpty() && px + advance > x - 4f && px < x + maxW + 4f) {
                        edgeText(c, font, ink, px, cy, size, color, x, maxW, fadeL, fadeR);
                    }
                    px += advance;
                    i = j;
                }
            }
        } else {
            float px = ox;
            for (Lyrics.Word w : words) {
                String text = w.text();
                String ink = text.stripTrailing();
                float advance = font.width(text, size);
                if (!ink.isEmpty() && px + advance > x - 4f && px < x + maxW + 4f) {
                    float p = wordProgress(w, t);
                    float lift = -0.8f * Easing.outCubic(Easing.clamp01((t - w.start()) / 240f));
                    if (p >= 1f) {
                        edgeText(c, font, ink, px, cy + lift, size, bright, x, maxW, fadeL, fadeR);
                    } else if (p <= 0f) {
                        edgeText(c, font, ink, px, cy, size, faint, x, maxW, fadeL, fadeR);
                    } else {
                        float iw = font.width(ink, size);
                        float feather = Math.max(3f, size * 0.6f);
                        float sweep = px - feather + (iw + feather * 2f) * p;
                        c.beginGradient(sweep - feather, cy, sweep + feather, cy, faint);
                        c.text(font, ink, px, cy + lift, size, bright);
                        c.endGradient();
                    }
                }
                px += advance;
            }
        }
        if (clip) {
            c.popClip();
        }
    }

    /** A word that fades to nothing where it crosses a soft edge of the row (only one edge at a time). */
    private static void edgeText(Canvas c, SdfFont font, String ink, float px, float cy, float size, int color,
                                 float x, float maxW, float fadeL, float fadeR) {
        float right = x + maxW;
        if (fadeL > 0f && px < x + fadeL) {
            c.beginGradient(x + fadeL, cy, x, cy, Colors.alpha(color, 0f));
            c.text(font, ink, px, cy, size, color);
            c.endGradient();
        } else if (fadeR > 0f && px + font.width(ink, size) > right - fadeR) {
            c.beginGradient(right - fadeR, cy, right, cy, Colors.alpha(color, 0f));
            c.text(font, ink, px, cy, size, color);
            c.endGradient();
        } else {
            c.text(font, ink, px, cy, size, color);
        }
    }

    /** Three dots for a break; they light up one after another as it passes, then fold away. */
    static void dots(Canvas c, float x, float cy, float s, float p, float alpha) {
        float r = Math.max(1.2f, s * 0.2f);
        float spacing = r * 3.4f;
        float out = p > 0.9f ? Easing.clamp01((1f - p) / 0.1f) : 1f;
        float grow = 0.85f + 0.15f * Easing.clamp01(p / 0.9f);
        int faint = Colors.alpha(Theme.TEXT_FAINT, alpha);
        int lit = Colors.alpha(Theme.TEXT, alpha);
        for (int k = 0; k < 3; k++) {
            float f = Easing.clamp01(p * 3.3f - k);
            float rr = r * grow * out;
            if (rr > 0.2f) {
                c.circle(x + r + k * spacing, cy, rr, Colors.lerp(faint, lit, f));
            }
        }
    }

    /**
     * Accent taken from the cover: its mean color, lifted until it reads on the panel, or the theme
     * accent while there is no cover.
     */
    static int coverAccent(boolean hasCover) {
        if (!hasCover) {
            return Theme.accent;
        }
        int c = MediaArtwork.average();
        int r = (c >> 16) & 0xFF;
        int g = (c >> 8) & 0xFF;
        int b = c & 0xFF;
        float max = Math.max(r, Math.max(g, b)) / 255f;
        float min = Math.min(r, Math.min(g, b)) / 255f;
        if (max - min < 0.12f) {
            return Theme.accent; // grey covers would give a grey accent: keep the theme's
        }
        // scale up to a bright, not neon, version of the hue
        float k = max <= 0.01f ? 1f : Math.min(3f, 0.86f / max);
        int rr = Math.min(255, Math.round(r * k));
        int gg = Math.min(255, Math.round(g * k));
        int bb = Math.min(255, Math.round(b * k));
        int lifted = 0xFF000000 | rr << 16 | gg << 8 | bb;
        return Colors.lerp(lifted, 0xFFFFFFFF, 0.18f);
    }

    /** Level bars that move while the track plays and settle into dots on pause. */
    static final class Levels {
        private final float[] level = new float[4];
        private float time;

        void update(float dt, boolean playing) {
            time += dt;
            for (int i = 0; i < level.length; i++) {
                float target;
                if (playing) {
                    // three incommensurate waves per bar: lively without looking like a loop
                    double v = Math.sin(time * (5.1 + i * 1.7) + i * 1.3) * 0.45
                            + Math.sin(time * (8.3 - i * 0.9) + i * 2.1) * 0.35
                            + Math.sin(time * 2.3 + i) * 0.2;
                    target = 0.3f + 0.7f * (float) Math.abs(v);
                } else {
                    target = 0f;
                }
                float k = 1f - (float) Math.exp(-dt * (playing ? 18f : 8f));
                level[i] += (target - level[i]) * k;
            }
        }

        static float width() {
            return 4 * 2f + 3 * 2f;
        }

        void draw(Canvas c, float x, float cy, float h, int color) {
            float bw = 2f;
            for (int i = 0; i < level.length; i++) {
                float bh = Math.max(bw, h * level[i]);
                c.rect(x + i * (bw + 2f), cy - bh * 0.5f, bw, bh, bw * 0.5f, color);
            }
        }
    }
}

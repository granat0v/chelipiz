package zombie.client.hud.element;

import zombie.client.media.MediaArtwork;
import zombie.client.media.lyrics.Lyrics;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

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

    /**
     * Continuous horizontal lyric tape ("в строчку"): joins all lines of a song end-to-end with subtle
     * separators and glides smoothly forward with the song rather than jumping line by line.
     */
    static final class Stream {
        private static final String SEP = "   ·   ";

        private Lyrics cached;
        private float cachedSize = -1f;
        private float totalWidth;
        private float sepWidth;
        private float[] lineStartX = new float[0];
        private float[] lineEndX = new float[0];
        private float[][] wordX = new float[0][];
        private float[][] wordInkW = new float[0][];
        private boolean[] hasLine = new boolean[0];
        private float scrollX;
        private boolean initialized;

        void reset() {
            cached = null;
            cachedSize = -1f;
            scrollX = 0f;
            initialized = false;
        }

        private void ensureLayout(Lyrics lyrics, float size) {
            if (lyrics == cached && Math.abs(size - cachedSize) < 0.01f) {
                return;
            }
            cached = lyrics;
            cachedSize = size;
            SdfFont font = Fonts.TEXT_BOLD;
            List<Lyrics.Line> lines = lyrics.lines();
            int n = lines.size();
            lineStartX = new float[n];
            lineEndX = new float[n];
            wordX = new float[n][];
            wordInkW = new float[n][];
            hasLine = new boolean[n];
            sepWidth = font.width(SEP, size);

            float cursor = 0f;
            boolean any = false;
            for (int i = 0; i < n; i++) {
                Lyrics.Line line = lines.get(i);
                if (line.gap()) {
                    lineStartX[i] = cursor;
                    lineEndX[i] = cursor;
                    wordX[i] = new float[0];
                    wordInkW[i] = new float[0];
                    continue;
                }
                if (any) {
                    cursor += sepWidth;
                }
                any = true;
                hasLine[i] = true;
                lineStartX[i] = cursor;
                List<Lyrics.Word> words = line.words();
                int wc = words.size();
                wordX[i] = new float[wc];
                wordInkW[i] = new float[wc];
                if (wc == 0) {
                    cursor += font.width(line.text(), size);
                } else {
                    for (int k = 0; k < wc; k++) {
                        String raw = words.get(k).text();
                        wordX[i][k] = cursor;
                        wordInkW[i][k] = font.width(raw.stripTrailing(), size);
                        cursor += font.width(raw, size);
                    }
                }
                lineEndX[i] = cursor;
            }
            totalWidth = cursor;
            initialized = false;
        }

        private float targetScroll(Lyrics lyrics, long lyricTime, long posMs, long durMs) {
            if (totalWidth <= 0.1f) {
                return 0f;
            }
            if (!lyrics.synced()) {
                return durMs > 0L ? totalWidth * Easing.clamp01(posMs / (float) durMs) : 0f;
            }
            List<Lyrics.Line> lines = lyrics.lines();
            int n = lines.size();
            int first = -1;
            int last = -1;
            for (int i = 0; i < n; i++) {
                if (hasLine[i]) {
                    if (first < 0) {
                        first = i;
                    }
                    last = i;
                }
            }
            if (first < 0) {
                return 0f;
            }
            if (lyricTime <= lines.get(first).start()) {
                return lineStartX[first];
            }
            if (lyricTime >= lines.get(last).end()) {
                return lineEndX[last];
            }
            int prev = first;
            for (int i = first; i <= last; i++) {
                if (!hasLine[i]) {
                    continue;
                }
                Lyrics.Line line = lines.get(i);
                if (lyricTime < line.start()) {
                    // Smooth glide across the separator between the previous line and this one
                    long gapStart = lines.get(prev).end();
                    long gapEnd = line.start();
                    float p = gapEnd > gapStart ? Easing.clamp01((lyricTime - gapStart) / (float) (gapEnd - gapStart)) : 1f;
                    return lineEndX[prev] + (lineStartX[i] - lineEndX[prev]) * Easing.inOutCubic(p);
                }
                if (lyricTime <= line.end()) {
                    List<Lyrics.Word> words = line.words();
                    if (!words.isEmpty()) {
                        float pos = lineStartX[i];
                        for (int k = 0; k < words.size(); k++) {
                            Lyrics.Word w = words.get(k);
                            if (lyricTime < w.start()) {
                                if (k > 0) {
                                    long g0 = words.get(k - 1).end();
                                    long g1 = w.start();
                                    float gp = g1 > g0 ? Easing.clamp01((lyricTime - g0) / (float) (g1 - g0)) : 1f;
                                    float prevEnd = wordX[i][k - 1] + wordInkW[i][k - 1];
                                    return prevEnd + (wordX[i][k] - prevEnd) * gp;
                                }
                                return lineStartX[i];
                            }
                            if (lyricTime <= w.end()) {
                                return wordX[i][k] + wordInkW[i][k] * wordProgress(w, lyricTime);
                            }
                            pos = wordX[i][k] + wordInkW[i][k];
                        }
                        return pos;
                    }
                    float lp = line.end() > line.start()
                            ? Easing.clamp01((lyricTime - line.start()) / (float) (line.end() - line.start()))
                            : 1f;
                    return lineStartX[i] + (lineEndX[i] - lineStartX[i]) * lp;
                }
                prev = i;
            }
            return lineEndX[last];
        }

        void draw(Canvas c, Lyrics lyrics, float x, float cy, float viewW, float size, float dt,
                  long lyricTime, long posMs, long durMs, boolean byWord,
                  int bright, int faint, int accent, boolean showMarker) {
            if (lyrics == null || lyrics.empty() || viewW <= 8f) {
                return;
            }
            ensureLayout(lyrics, size);
            if (totalWidth <= 0.1f) {
                return;
            }
            float target = targetScroll(lyrics, lyricTime, posMs, durMs);
            if (!initialized || Math.abs(target - scrollX) > Math.max(viewW * 1.4f, 180f)) {
                scrollX = target;
                initialized = true;
            } else {
                float k = 1f - (float) Math.exp(-Math.max(0f, dt) * 14f);
                scrollX += (target - scrollX) * k;
            }

            SdfFont font = Fonts.TEXT_BOLD;
            float anchor = x + viewW * 0.36f;
            float ox = anchor - scrollX;
            float fadeL = Math.min(28f, viewW * 0.18f);
            float fadeR = Math.min(28f, viewW * 0.20f);
            int sepCol = Colors.alpha(faint, 0.52f);
            int activeCol = Colors.lerp(bright, accent, 0.28f);

            c.pushClip(x, cy - size, viewW, size * 2.1f);
            List<Lyrics.Line> lines = lyrics.lines();
            boolean firstDrawn = false;
            float prevEnd = 0f;
            for (int i = 0; i < lines.size(); i++) {
                if (!hasLine[i]) {
                    continue;
                }
                float ls = ox + lineStartX[i];
                float le = ox + lineEndX[i];
                if (firstDrawn) {
                    float sx = ox + prevEnd;
                    if (sx + sepWidth > x - 4f && sx < x + viewW + 4f) {
                        int sc = (ox + prevEnd + sepWidth * 0.5f) <= anchor ? Colors.alpha(bright, 0.42f) : sepCol;
                        edgeText(c, font, SEP.trim(), sx + (sepWidth - font.width(SEP.trim(), size)) * 0.5f,
                                cy, size, sc, x, viewW, fadeL, fadeR);
                    }
                }
                firstDrawn = true;
                prevEnd = lineEndX[i];
                if (le < x - 6f || ls > x + viewW + 6f) {
                    continue;
                }

                Lyrics.Line line = lines.get(i);
                List<Lyrics.Word> words = line.words();
                boolean wordSweep = byWord && lyrics.synced() && !words.isEmpty();
                if (!wordSweep) {
                    boolean active = lyrics.synced() ? (lyricTime >= line.start() && lyricTime <= line.end()) : false;
                    boolean passed = lyrics.synced() ? (lyricTime > line.end()) : (le <= anchor);
                    int col = active ? activeCol : (passed ? bright : faint);
                    if (words.isEmpty()) {
                        edgeText(c, font, line.text(), ls, cy, size, col, x, viewW, fadeL, fadeR);
                    } else {
                        for (int k = 0; k < words.size(); k++) {
                            String ink = words.get(k).text().stripTrailing();
                            float wx = ox + wordX[i][k];
                            float iw = wordInkW[i][k];
                            if (ink.isEmpty() || wx + iw < x - 4f || wx > x + viewW + 4f) {
                                continue;
                            }
                            int wc = !lyrics.synced() ? ((wx + iw * 0.5f <= anchor) ? bright : faint) : col;
                            edgeText(c, font, ink, wx, cy, size, wc, x, viewW, fadeL, fadeR);
                        }
                    }
                    continue;
                }
                for (int k = 0; k < words.size(); k++) {
                    Lyrics.Word w = words.get(k);
                    String ink = w.text().stripTrailing();
                    float wx = ox + wordX[i][k];
                    float iw = wordInkW[i][k];
                    if (ink.isEmpty() || wx + iw < x - 4f || wx > x + viewW + 4f) {
                        continue;
                    }
                    float p = wordProgress(w, lyricTime);
                    float lift = -0.65f * Easing.outCubic(Easing.clamp01((lyricTime - w.start()) / 240f));
                    boolean insideFade = wx < x + fadeL || wx + iw > x + viewW - fadeR;
                    if (p >= 1f) {
                        edgeText(c, font, ink, wx, cy + lift, size, bright, x, viewW, fadeL, fadeR);
                    } else if (p <= 0f) {
                        edgeText(c, font, ink, wx, cy, size, faint, x, viewW, fadeL, fadeR);
                    } else if (insideFade) {
                        edgeText(c, font, ink, wx, cy + lift, size, activeCol, x, viewW, fadeL, fadeR);
                    } else {
                        float feather = Math.max(3f, size * 0.6f);
                        float sw = wx - feather + (iw + feather * 2f) * p;
                        c.beginGradient(sw - feather, cy, sw + feather, cy, faint);
                        c.text(font, ink, wx, cy + lift, size, activeCol);
                        c.endGradient();
                    }
                }
            }
            c.popClip();

            if (showMarker) {
                float my = cy + size * 0.68f;
                c.rect(anchor - 4f, my - 0.65f, 8f, 1.3f, 0.65f, Colors.alpha(accent, 0.72f));
            }
        }
    }
}

package aquamarine.aquamarine2.render;

/** Minimal SDF icon set drawn from primitives (no glyph dependency). */
public final class Icons {
    private Icons() {}

    /** Monitor glyph — HUD page. */
    public static void hud(ShapeBatch b, float cx, float cy, float s, int color) {
        float w = s, h = s * 0.72f;
        float x = cx - w / 2, y = cy - h / 2 - s * 0.06f;
        b.stroke(x, y, w, h, s * 0.14f, Math.max(1.2f, s * 0.08f), color, 0, 0);
        b.rect(cx - s * 0.07f, y + h, s * 0.14f, s * 0.14f, s * 0.03f, color);
        b.rect(cx - s * 0.24f, y + h + s * 0.14f, s * 0.48f, s * 0.09f, s * 0.045f, color);
    }

    /** Sliders glyph — interface page. */
    public static void ui(ShapeBatch b, float cx, float cy, float s, int color) {
        float trackW = Math.max(1.4f, s * 0.07f);
        float x1 = cx - s * 0.28f, x2 = cx + s * 0.10f;
        float y0 = cy - s * 0.42f, y1 = cy + s * 0.42f;
        b.rect(x1, y0, trackW, y1 - y0, trackW / 2, color);
        b.rect(x2, y0, trackW, y1 - y0, trackW / 2, color);
        // knobs
        b.rect(x1 - s * 0.14f, cy - s * 0.06f, s * 0.36f, s * 0.14f, s * 0.07f, color);
        b.rect(x2 - s * 0.06f, cy - s * 0.30f, s * 0.36f, s * 0.14f, s * 0.07f, color);
    }

    /** Palette ring — themes page. */
    public static void themes(ShapeBatch b, float cx, float cy, float s, int color) {
        float r = s * 0.42f;
        b.stroke(cx - r, cy - r, r * 2, r * 2, r, Math.max(1.4f, s * 0.09f), color, 0, 0);
        b.rect(cx - s * 0.12f, cy - s * 0.12f, s * 0.24f, s * 0.24f, s * 0.12f, color);
    }

    /** Gear-ish glyph — client page. */
    public static void client(ShapeBatch b, float cx, float cy, float s, int color) {
        float r = s * 0.30f;
        b.stroke(cx - r, cy - r, r * 2, r * 2, r, Math.max(1.4f, s * 0.09f), color, 0, 0);
        float t = Math.max(1.4f, s * 0.10f);
        float e = r + s * 0.14f;
        b.rect(cx - t / 2, cy - e, t, s * 0.16f, t / 2, color);
        b.rect(cx - t / 2, cy + e - s * 0.16f, t, s * 0.16f, t / 2, color);
        b.rect(cx - e, cy - t / 2, s * 0.16f, t, t / 2, color);
        b.rect(cx + e - s * 0.16f, cy - t / 2, s * 0.16f, t, t / 2, color);
    }

    /** Check mark from two rotated bars. */
    public static void check(ShapeBatch b, float cx, float cy, float s, int color) {
        float t = Math.max(1.6f, s * 0.16f);
        float len = s * 0.46f;
        // short bar (down-left), long bar (up-right)
        b.rectRot(cx - s * 0.20f - len / 2, cy + s * 0.10f - t / 2, len, t,
                (float) Math.PI * 0.25f, t / 2, color);
        b.rectRot(cx + s * 0.04f - len / 2, cy - s * 0.06f - t / 2, len * 1.5f, t,
                (float) -Math.PI * 0.25f, t / 2, color);
    }

    /** Close X from two rotated bars. */
    public static void close(ShapeBatch b, float cx, float cy, float s, int color) {
        float t = Math.max(1.6f, s * 0.15f);
        float len = s * 0.9f;
        b.rectRot(cx - len / 2, cy - t / 2, len, t, (float) (Math.PI * 0.25), t / 2, color);
        b.rectRot(cx - len / 2, cy - t / 2, len, t, (float) (-Math.PI * 0.25), t / 2, color);
    }

    /** Chevron resize handle pointing up-left (top-left corner of panels). */
    public static void chevron(ShapeBatch b, float cx, float cy, float s, int color) {
        float t = Math.max(1.4f, s * 0.14f);
        float len = s * 0.55f;
        b.rectRot(cx - len * 0.6f, cy - len * 0.15f, len, t, (float) (Math.PI * 0.25), t / 2, color);
        b.rect(cx - len * 0.75f, cy + len * 0.10f, len * 0.7f, t, t / 2, color);
        b.rect(cx - len * 0.42f, cy - len * 0.48f, t, len * 0.62f, t / 2, color);
    }

    /** Small filled dot. */
    public static void dot(ShapeBatch b, float cx, float cy, float r, int color) {
        b.rect(cx - r, cy - r, r * 2, r * 2, r, color);
    }

    /** Play triangle approximated by rotated bars — used for accents. */
    public static void play(ShapeBatch b, float cx, float cy, float s, int color) {
        float t = Math.max(1.6f, s * 0.18f);
        float len = s * 0.7f;
        b.rectRot(cx - len / 2, cy - len * 0.30f - t / 2, len, t, (float) (Math.PI / 6), t / 2, color);
        b.rectRot(cx - len / 2, cy + len * 0.30f - t / 2, len, t, (float) (-Math.PI / 6), t / 2, color);
        b.rect(cx - len * 0.52f, cy - len * 0.34f, t, len * 0.68f, t / 2, color);
    }
}

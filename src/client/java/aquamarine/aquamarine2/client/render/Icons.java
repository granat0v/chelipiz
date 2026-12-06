package aquamarine.aquamarine2.client.render;

/** Vector icons drawn with raw geometry (no textures, always crisp). */
public final class Icons {
    private Icons() {
    }

    private static void circleOutline(float cx, float cy, float r, float w, int color) {
        int n = 36;
        float[] pts = new float[(n + 1) * 2];
        for (int i = 0; i <= n; i++) {
            double a = (i / (double) n) * Math.PI * 2.0;
            pts[i * 2] = cx + (float) (Math.cos(a) * r);
            pts[i * 2 + 1] = cy + (float) (Math.sin(a) * r);
        }
        Render2D.polyline(pts, w, color);
    }

    private static void arc(float cx, float cy, float r, double from, double to, float w, int color) {
        int n = Math.max(4, (int) ((to - from) / (Math.PI * 2) * 36));
        float[] pts = new float[(n + 1) * 2];
        for (int i = 0; i <= n; i++) {
            double a = from + (to - from) * (i / (double) n);
            pts[i * 2] = cx + (float) (Math.cos(a) * r);
            pts[i * 2 + 1] = cy + (float) (Math.sin(a) * r);
        }
        Render2D.polyline(pts, w, color);
    }

    private static void poly(float[] pts, float w, int color) {
        Render2D.polyline(pts, w, color);
    }

    public static void crosshair(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.32f, w, color);
        float r = s * 0.5f, g = s * 0.18f;
        Render2D.line(cx, cy - r, cx, cy - g, w, color);
        Render2D.line(cx, cy + g, cx, cy + r, w, color);
        Render2D.line(cx - r, cy, cx - g, cy, w, color);
        Render2D.line(cx + g, cy, cx + r, cy, w, color);
        Render2D.circle(cx, cy, s * 0.06f, color);
    }

    public static void wind(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        poly(new float[]{cx - s * 0.45f, cy - s * 0.25f, cx - s * 0.1f, cy - s * 0.25f, cx + s * 0.1f, cy - s * 0.25f, cx + s * 0.25f, cy - s * 0.15f, cx + s * 0.2f, cy - s * 0.05f, cx - s * 0.05f, cy - s * 0.05f}, w, color);
        poly(new float[]{cx - s * 0.45f, cy + s * 0.05f, cx + s * 0.2f, cy + s * 0.05f, cx + s * 0.35f, cy + s * 0.15f, cx + s * 0.3f, cy + s * 0.25f, cx + s * 0.05f, cy + s * 0.25f}, w, color);
        poly(new float[]{cx - s * 0.45f, cy + s * 0.35f, cx - s * 0.05f, cy + s * 0.35f, cx + s * 0.1f, cy + s * 0.45f, cx + s * 0.05f, cy + s * 0.55f, cx - s * 0.2f, cy + s * 0.55f}, w, color);
    }

    public static void eye(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        int n = 36;
        float[] pts = new float[(n + 1) * 2];
        for (int i = 0; i <= n; i++) {
            double a = (i / (double) n) * Math.PI * 2.0;
            pts[i * 2] = cx + (float) (Math.cos(a) * s * 0.48f);
            pts[i * 2 + 1] = cy + (float) (Math.sin(a) * s * 0.3f);
        }
        poly(pts, w, color);
        Render2D.circle(cx, cy, s * 0.14f, color);
    }

    public static void user(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        Render2D.circle(cx, cy - s * 0.18f, s * 0.2f, color);
        arc(cx, cy + s * 0.52f, s * 0.42f, Math.PI * 1.15, Math.PI * 1.85, w, color);
    }

    public static void gear(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.22f, w, color);
        for (int i = 0; i < 6; i++) {
            double a = i * Math.PI / 3.0;
            float x1 = cx + (float) (Math.cos(a) * s * 0.3f);
            float y1 = cy + (float) (Math.sin(a) * s * 0.3f);
            float x2 = cx + (float) (Math.cos(a) * s * 0.46f);
            float y2 = cy + (float) (Math.sin(a) * s * 0.46f);
            Render2D.line(x1, y1, x2, y2, w, color);
        }
    }

    public static void palette(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.42f, w, color);
        Render2D.circle(cx - s * 0.18f, cy - s * 0.12f, s * 0.08f, color);
        Render2D.circle(cx + s * 0.05f, cy - s * 0.22f, s * 0.08f, color);
        Render2D.circle(cx + s * 0.2f, cy + s * 0.05f, s * 0.08f, color);
        Render2D.circle(cx - s * 0.05f, cy + s * 0.18f, s * 0.08f, color);
    }

    public static void sliders(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        float[] ys = {cy - s * 0.3f, cy, cy + s * 0.3f};
        float[] knobs = {-0.15f, 0.2f, -0.05f};
        for (int i = 0; i < 3; i++) {
            Render2D.line(cx - s * 0.45f, ys[i], cx + s * 0.45f, ys[i], w, color);
            Render2D.circle(cx + knobs[i] * s, ys[i], s * 0.11f, color);
        }
    }

    public static void search(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx - s * 0.08f, cy - s * 0.08f, s * 0.3f, w, color);
        Render2D.line(cx + s * 0.14f, cy + s * 0.14f, cx + s * 0.42f, cy + s * 0.42f, w, color);
    }

    public static void check(float cx, float cy, float s, int color) {
        poly(new float[]{cx - s * 0.4f, cy + s * 0.02f, cx - s * 0.12f, cy + s * 0.3f, cx + s * 0.42f, cy - s * 0.3f}, s * 0.11f, color);
    }

    public static void close(float cx, float cy, float s, int color) {
        float w = s * 0.11f;
        float d = s * 0.3f;
        Render2D.line(cx - d, cy - d, cx + d, cy + d, w, color);
        Render2D.line(cx + d, cy - d, cx - d, cy + d, w, color);
    }

    public static void plus(float cx, float cy, float s, int color) {
        float w = s * 0.11f;
        float d = s * 0.32f;
        Render2D.line(cx - d, cy, cx + d, cy, w, color);
        Render2D.line(cx, cy - d, cx, cy + d, w, color);
    }

    public static void chevronDown(float cx, float cy, float s, int color) {
        poly(new float[]{cx - s * 0.32f, cy - s * 0.12f, cx, cy + s * 0.22f, cx + s * 0.32f, cy - s * 0.12f}, s * 0.11f, color);
    }

    public static void chevronRight(float cx, float cy, float s, int color) {
        poly(new float[]{cx - s * 0.12f, cy - s * 0.32f, cx + s * 0.22f, cy, cx - s * 0.12f, cy + s * 0.32f}, s * 0.11f, color);
    }

    public static void bolt(float cx, float cy, float s, int color) {
        Render2D.triangle(cx + s * 0.12f, cy - s * 0.48f, cx - s * 0.22f, cy + s * 0.08f, cx + s * 0.02f, cy + s * 0.08f, color);
        Render2D.triangle(cx + s * 0.02f, cy + s * 0.08f, cx - s * 0.12f, cy + s * 0.48f, cx + s * 0.22f, cy - s * 0.08f, color);
        Render2D.triangle(cx + s * 0.02f, cy + s * 0.08f, cx + s * 0.22f, cy - s * 0.08f, cx + s * 0.12f, cy - s * 0.48f, color);
    }

    public static void shield(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        poly(new float[]{
                cx, cy - s * 0.45f, cx + s * 0.38f, cy - s * 0.28f, cx + s * 0.38f, cy + s * 0.05f,
                cx + s * 0.2f, cy + s * 0.32f, cx, cy + s * 0.48f, cx - s * 0.2f, cy + s * 0.32f,
                cx - s * 0.38f, cy + s * 0.05f, cx - s * 0.38f, cy - s * 0.28f, cx, cy - s * 0.45f
        }, w, color);
    }

    public static void star(float cx, float cy, float s, int color) {
        float[] pts = new float[11 * 2];
        for (int i = 0; i < 10; i++) {
            double a = -Math.PI / 2 + i * Math.PI / 5.0;
            float r = (i % 2 == 0) ? s * 0.45f : s * 0.19f;
            pts[i * 2] = cx + (float) (Math.cos(a) * r);
            pts[i * 2 + 1] = cy + (float) (Math.sin(a) * r);
        }
        pts[20] = pts[0];
        pts[21] = pts[1];
        poly(pts, s * 0.08f, color);
    }

    public static void clock(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.42f, w, color);
        Render2D.line(cx, cy, cx, cy - s * 0.26f, w, color);
        Render2D.line(cx, cy, cx + s * 0.18f, cy + s * 0.08f, w, color);
    }

    public static void gauge(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        arc(cx, cy + s * 0.1f, s * 0.42f, Math.PI, Math.PI * 2, w, color);
        Render2D.line(cx, cy + s * 0.1f, cx + s * 0.22f, cy - s * 0.12f, w, color);
        Render2D.circle(cx, cy + s * 0.1f, s * 0.07f, color);
    }

    public static void pin(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy - s * 0.12f, s * 0.26f, w, color);
        poly(new float[]{cx - s * 0.18f, cy + s * 0.02f, cx, cy + s * 0.42f, cx + s * 0.18f, cy + s * 0.02f}, w, color);
    }

    public static void layers(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        for (int i = 0; i < 3; i++) {
            float y = cy - s * 0.3f + i * s * 0.24f;
            poly(new float[]{cx, y - s * 0.14f, cx + s * 0.4f, y, cx, y + s * 0.14f, cx - s * 0.4f, y, cx, y - s * 0.14f}, w, color);
        }
    }

    public static void box(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        float d = s * 0.36f;
        poly(new float[]{
                cx - d, cy - d * 0.5f, cx, cy - d, cx + d, cy - d * 0.5f, cx + d, cy + d * 0.5f,
                cx, cy + d, cx - d, cy + d * 0.5f, cx - d, cy - d * 0.5f
        }, w, color);
        poly(new float[]{cx - d, cy - d * 0.5f, cx, cy, cx + d, cy - d * 0.5f}, w, color);
        poly(new float[]{cx, cy, cx, cy + d}, w, color);
    }

    public static void sparkles(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        poly(new float[]{cx - s * 0.1f, cy - s * 0.42f, cx, cy - s * 0.12f, cx + s * 0.1f, cy - s * 0.42f}, w, color);
        poly(new float[]{cx - s * 0.42f, cy - s * 0.1f, cx - s * 0.12f, cy, cx - s * 0.42f, cy + s * 0.1f}, w, color);
        Render2D.circle(cx + s * 0.28f, cy + s * 0.28f, s * 0.07f, color);
        Render2D.circle(cx - s * 0.3f, cy + s * 0.32f, s * 0.06f, color);
    }

    public static void bell(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        arc(cx, cy - s * 0.05f, s * 0.32f, Math.PI * 1.05, Math.PI * 1.95, w, color);
        Render2D.line(cx - s * 0.32f, cy - s * 0.05f, cx - s * 0.32f, cy + s * 0.18f, w, color);
        Render2D.line(cx + s * 0.32f, cy - s * 0.05f, cx + s * 0.32f, cy + s * 0.18f, w, color);
        Render2D.line(cx - s * 0.4f, cy + s * 0.18f, cx + s * 0.4f, cy + s * 0.18f, w, color);
        Render2D.circle(cx, cy + s * 0.32f, s * 0.07f, color);
    }

    public static void target(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.42f, w, color);
        circleOutline(cx, cy, s * 0.24f, w, color);
        Render2D.circle(cx, cy, s * 0.07f, color);
    }

    public static void key(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx - s * 0.2f, cy - s * 0.2f, s * 0.2f, w, color);
        Render2D.line(cx - s * 0.06f, cy - s * 0.06f, cx + s * 0.38f, cy + s * 0.38f, w, color);
        Render2D.line(cx + s * 0.18f, cy + s * 0.14f, cx + s * 0.3f, cy + s * 0.26f, w, color);
        Render2D.line(cx + s * 0.3f, cy + s * 0.26f, cx + s * 0.42f, cy + s * 0.38f, w, color);
    }

    public static void info(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        circleOutline(cx, cy, s * 0.42f, w, color);
        Render2D.circle(cx, cy - s * 0.2f, s * 0.07f, color);
        Render2D.line(cx, cy - s * 0.05f, cx, cy + s * 0.22f, w, color);
    }

    public static void trash(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        Render2D.line(cx - s * 0.32f, cy - s * 0.28f, cx + s * 0.32f, cy - s * 0.28f, w, color);
        poly(new float[]{cx - s * 0.24f, cy - s * 0.28f, cx - s * 0.18f, cy + s * 0.38f, cx + s * 0.18f, cy + s * 0.38f, cx + s * 0.24f, cy - s * 0.28f}, w, color);
        Render2D.line(cx - s * 0.1f, cy - s * 0.28f, cx - s * 0.1f, cy - s * 0.42f, w, color);
        Render2D.line(cx + s * 0.1f, cy - s * 0.28f, cx + s * 0.1f, cy - s * 0.42f, w, color);
    }

    public static void keyboard(float cx, float cy, float s, int color) {
        float w = s * 0.09f;
        float x = cx - s * 0.45f, y = cy - s * 0.28f, ww = s * 0.9f, hh = s * 0.56f;
        poly(new float[]{x, y, x + ww, y, x + ww, y + hh, x, y + hh, x, y}, w, color);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                Render2D.circle(x + s * 0.16f + j * s * 0.2f, y + s * 0.14f + i * s * 0.15f, s * 0.035f, color);
            }
        }
    }

    public static void dot(float cx, float cy, float s, int color) {
        Render2D.circle(cx, cy, s * 0.16f, color);
    }

    /** Dispatches by string key (used by modules / GUI). */
    public static void draw(String key, float cx, float cy, float s, int color) {
        if (key == null) return;
        switch (key) {
            case "crosshair" -> crosshair(cx, cy, s, color);
            case "wind" -> wind(cx, cy, s, color);
            case "eye" -> eye(cx, cy, s, color);
            case "user" -> user(cx, cy, s, color);
            case "gear" -> gear(cx, cy, s, color);
            case "palette" -> palette(cx, cy, s, color);
            case "sliders" -> sliders(cx, cy, s, color);
            case "search" -> search(cx, cy, s, color);
            case "check" -> check(cx, cy, s, color);
            case "close" -> close(cx, cy, s, color);
            case "plus" -> plus(cx, cy, s, color);
            case "chevronDown" -> chevronDown(cx, cy, s, color);
            case "chevronRight" -> chevronRight(cx, cy, s, color);
            case "bolt" -> bolt(cx, cy, s, color);
            case "shield" -> shield(cx, cy, s, color);
            case "star" -> star(cx, cy, s, color);
            case "clock" -> clock(cx, cy, s, color);
            case "gauge" -> gauge(cx, cy, s, color);
            case "pin" -> pin(cx, cy, s, color);
            case "layers" -> layers(cx, cy, s, color);
            case "box" -> box(cx, cy, s, color);
            case "sparkles" -> sparkles(cx, cy, s, color);
            case "bell" -> bell(cx, cy, s, color);
            case "target" -> target(cx, cy, s, color);
            case "key" -> key(cx, cy, s, color);
            case "info" -> info(cx, cy, s, color);
            case "trash" -> trash(cx, cy, s, color);
            case "keyboard" -> keyboard(cx, cy, s, color);
            default -> dot(cx, cy, s, color);
        }
    }
}

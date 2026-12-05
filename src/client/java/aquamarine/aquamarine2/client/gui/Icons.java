package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.Draw;

/**
 * Hand-drawn vector icons — no icon font, no emoji, everything is
 * circles, capsules and rounded rectangles from the SDF pipeline.
 */
public final class Icons {
    private Icons() {
    }

    public static void draw(Module.Category category, double cx, double cy, double s, int color) {
        switch (category) {
            case COMBAT -> crosshair(cx, cy, s, color);
            case MOVEMENT -> arrow(cx, cy, s, color);
            case RENDER -> eye(cx, cy, s, color);
            case PLAYER -> person(cx, cy, s, color);
            case WORLD -> globe(cx, cy, s, color);
            case MISC -> gear(cx, cy, s, color);
            case CLIENT -> window(cx, cy, s, color);
        }
    }

    public static void themes(double cx, double cy, double s, int color) {
        Draw.circleStroke(cx, cy, s * 0.38, 1.4, color);
        Draw.circle(cx - s * 0.14, cy - s * 0.1, 1.7, color);
        Draw.circle(cx + s * 0.14, cy - s * 0.1, 1.7, color);
        Draw.circle(cx, cy + s * 0.16, 1.7, color);
    }

    public static void search(double cx, double cy, double s, int color) {
        Draw.circleStroke(cx - s * 0.08, cy - s * 0.08, s * 0.26, 1.5, color);
        Draw.line(cx + s * 0.1, cy + s * 0.1, cx + s * 0.32, cy + s * 0.32, 1.7, color);
    }

    public static void close(double cx, double cy, double s, int color) {
        Draw.line(cx - s * 0.25, cy - s * 0.25, cx + s * 0.25, cy + s * 0.25, 1.8, color);
        Draw.line(cx + s * 0.25, cy - s * 0.25, cx - s * 0.25, cy + s * 0.25, 1.8, color);
    }

    public static void chevronRight(double cx, double cy, double s, int color) {
        Draw.line(cx - s * 0.1, cy - s * 0.22, cx + s * 0.12, cy, 1.7, color);
        Draw.line(cx + s * 0.12, cy, cx - s * 0.1, cy + s * 0.22, 1.7, color);
    }

    public static void chevronDown(double cx, double cy, double s, int color) {
        Draw.line(cx - s * 0.2, cy - s * 0.08, cx, cy + s * 0.12, 1.7, color);
        Draw.line(cx, cy + s * 0.12, cx + s * 0.2, cy - s * 0.08, 1.7, color);
    }

    private static void crosshair(double cx, double cy, double s, int color) {
        double r = s * 0.3;
        Draw.circleStroke(cx, cy, r, 1.5, color);
        Draw.line(cx, cy - r - s * 0.16, cx, cy - r + s * 0.04, 1.6, color);
        Draw.line(cx, cy + r - s * 0.04, cx, cy + r + s * 0.16, 1.6, color);
        Draw.line(cx - r - s * 0.16, cy, cx - r + s * 0.04, cy, 1.6, color);
        Draw.line(cx + r - s * 0.04, cy, cx + r + s * 0.16, cy, 1.6, color);
        Draw.circle(cx, cy, 1.6, color);
    }

    private static void arrow(double cx, double cy, double s, int color) {
        Draw.line(cx, cy + s * 0.34, cx, cy - s * 0.3, 1.8, color);
        Draw.line(cx - s * 0.24, cy - s * 0.04, cx, cy - s * 0.3, 1.8, color);
        Draw.line(cx, cy - s * 0.3, cx + s * 0.24, cy - s * 0.04, 1.8, color);
    }

    private static void eye(double cx, double cy, double s, int color) {
        Draw.stroke(cx - s * 0.42, cy - s * 0.18, s * 0.84, s * 0.36, s * 0.18, 1.5, color);
        Draw.circle(cx, cy, s * 0.12, color);
    }

    private static void person(double cx, double cy, double s, int color) {
        Draw.circle(cx, cy - s * 0.24, s * 0.15, color);
        Draw.line(cx, cy + s * 0.34, cx, cy - s * 0.01, s * 0.3, color);
    }

    private static void globe(double cx, double cy, double s, int color) {
        double r = s * 0.36;
        Draw.circleStroke(cx, cy, r, 1.5, color);
        Draw.line(cx, cy - r, cx, cy + r, 1.3, color);
        Draw.line(cx - r, cy, cx + r, cy, 1.3, color);
    }

    private static void gear(double cx, double cy, double s, int color) {
        double r = s * 0.2;
        Draw.circleStroke(cx, cy, r, 1.6, color);
        for (int i = 0; i < 6; i++) {
            double a = Math.PI / 3 * i;
            double c = Math.cos(a), sn = Math.sin(a);
            Draw.line(cx + c * (r + 1.5), cy + sn * (r + 1.5),
                cx + c * (r + s * 0.18), cy + sn * (r + s * 0.18), 1.8, color);
        }
    }

    private static void window(double cx, double cy, double s, int color) {
        Draw.stroke(cx - s * 0.38, cy - s * 0.3, s * 0.76, s * 0.56, 3, 1.5, color);
        Draw.line(cx - s * 0.1, cy + s * 0.36, cx + s * 0.1, cy + s * 0.36, 1.6, color);
        Draw.circle(cx - s * 0.24, cy - s * 0.16, 1.5, color);
    }
}

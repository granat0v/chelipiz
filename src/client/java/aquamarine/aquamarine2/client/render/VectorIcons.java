package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.api.Category;

/**
 * Crisp GPU-rendered geometric vector icons for the bottom-center circular dock and UI controls.
 */
public final class VectorIcons {

    public static void drawCategory(Category cat, float cx, float cy, float r, int color) {
        switch (cat) {
            case COMBAT -> drawCrosshair(cx, cy, r, color);
            case MOVEMENT -> drawMovement(cx, cy, r, color);
            case PLAYER -> drawPlayer(cx, cy, r, color);
            case RENDER -> drawEye(cx, cy, r, color);
            case HUD -> drawHudGrid(cx, cy, r, color);
            case MISC -> drawSliders(cx, cy, r, color);
        }
    }

    public static void drawCrosshair(float cx, float cy, float r, int color) {
        Renderer.arc(cx, cy, r * 0.68f, 1.35f, 0f, 360f, 24, color);
        Renderer.circle(cx, cy, 1.3f, color);
        Renderer.line(cx - r, cy, cx - r * 0.42f, cy, 1.35f, color);
        Renderer.line(cx + r * 0.42f, cy, cx + r, cy, 1.35f, color);
        Renderer.line(cx, cy - r, cx, cy - r * 0.42f, 1.35f, color);
        Renderer.line(cx, cy + r * 0.42f, cx, cy + r, 1.35f, color);
    }

    public static void drawMovement(float cx, float cy, float r, int color) {
        // Double forward velocity chevrons
        float s = r * 0.72f;
        Renderer.line(cx - s * 0.75f, cy - s * 0.75f, cx - s * 0.05f, cy, 1.5f, color);
        Renderer.line(cx - s * 0.05f, cy, cx - s * 0.75f, cy + s * 0.75f, 1.5f, color);

        Renderer.line(cx + s * 0.05f, cy - s * 0.75f, cx + s * 0.78f, cy, 1.5f, color);
        Renderer.line(cx + s * 0.78f, cy, cx + s * 0.05f, cy + s * 0.75f, 1.5f, color);
    }

    public static void drawPlayer(float cx, float cy, float r, int color) {
        // Clean head ring + shoulder arc
        Renderer.arc(cx, cy - r * 0.34f, r * 0.34f, 1.4f, 0f, 360f, 20, color);
        Renderer.arc(cx, cy + r * 0.86f, r * 0.78f, 1.45f, 205f, 130f, 18, color);
    }

    public static void drawEye(float cx, float cy, float r, int color) {
        // Lens eye contour + iris dot
        Renderer.arc(cx, cy + r * 0.55f, r * 1.05f, 1.35f, 222f, 96f, 16, color);
        Renderer.arc(cx, cy - r * 0.55f, r * 1.05f, 1.35f, 42f, 96f, 16, color);
        Renderer.circle(cx, cy, r * 0.26f, color);
    }

    public static void drawHudGrid(float cx, float cy, float r, int color) {
        // Dynamic Island top bar + two clean bento cards below
        float w = r * 1.65f;
        float x0 = cx - w * 0.5f;
        float y0 = cy - r * 0.78f;
        Renderer.roundRectBorder(x0, y0, w, r * 0.52f, 2f, 0, 1.25f, color);
        float cw = (w - 2.4f) * 0.5f;
        Renderer.roundRectBorder(x0, y0 + r * 0.76f, cw, r * 0.80f, 2f, 0, 1.25f, color);
        Renderer.roundRectBorder(x0 + cw + 2.4f, y0 + r * 0.76f, cw, r * 0.80f, 2f, 0, 1.25f, color);
    }

    public static void drawSliders(float cx, float cy, float r, int color) {
        float w = r * 1.6f;
        float x0 = cx - w * 0.5f;
        float[] ys = new float[]{cy - r * 0.58f, cy, cy + r * 0.58f};
        float[] knobs = new float[]{0.32f, 0.72f, 0.45f};
        for (int i = 0; i < 3; i++) {
            Renderer.line(x0, ys[i], x0 + w, ys[i], 1.25f, color);
            Renderer.circle(x0 + w * knobs[i], ys[i], 2.1f, color);
        }
    }

    public static void drawThemesPalette(float cx, float cy, float r, int color) {
        // Palette ring with 3 crisp pigment dots
        Renderer.arc(cx, cy, r * 0.82f, 1.4f, 30f, 305f, 24, color);
        Renderer.circle(cx - r * 0.30f, cy - r * 0.25f, 1.45f, color);
        Renderer.circle(cx + r * 0.12f, cy - r * 0.38f, 1.45f, color);
        Renderer.circle(cx - r * 0.34f, cy + r * 0.24f, 1.45f, color);
        Renderer.circle(cx + r * 0.32f, cy + r * 0.22f, 1.85f, color);
    }

    public static void drawSearch(float cx, float cy, float r, int color) {
        Renderer.arc(cx - r * 0.14f, cy - r * 0.14f, r * 0.58f, 1.35f, 0f, 360f, 18, color);
        Renderer.line(cx + r * 0.28f, cy + r * 0.28f, cx + r * 0.78f, cy + r * 0.78f, 1.5f, color);
    }

    public static void drawCenterTarget(float cx, float cy, float r, int color) {
        // Auto-center alignment icon
        Renderer.roundRectBorder(cx - r * 0.65f, cy - r * 0.65f, r * 1.3f, r * 1.3f, 2.5f, 0, 1.2f, color);
        Renderer.circle(cx, cy, 1.5f, color);
        Renderer.line(cx - r, cy, cx - r * 0.65f, cy, 1.2f, color);
        Renderer.line(cx + r * 0.65f, cy, cx + r, cy, 1.2f, color);
        Renderer.line(cx, cy - r, cx, cy - r * 0.65f, 1.2f, color);
        Renderer.line(cx, cy + r * 0.65f, cx, cy + r, 1.2f, color);
    }

    /**
     * Draws the bottom-right corner triangle dot grip (3x3 lower-right triangular matrix of glowing dots)
     * used for smooth window resizing + auto-center alignment.
     */
    public static void drawCornerGripTriangle(float rightX, float bottomY, float spacing, int dotColor, int accentGlow) {
        // 3 rows forming a clean right-angle triangle in the bottom-right corner:
        //      •
        //    • •
        //  • • •
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (row + col < 2) continue;
                float dx = rightX - (2 - col) * spacing;
                float dy = bottomY - (2 - row) * spacing;
                if ((accentGlow >>> 24) > 2) {
                    Renderer.glow(dx - 1.5f, dy - 1.5f, 3f, 3f, 1.5f, 4.5f, accentGlow);
                }
                Renderer.circle(dx, dy, 1.45f, dotColor);
            }
        }
    }
}

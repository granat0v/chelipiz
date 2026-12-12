package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/** Procedural title-screen artwork. The backdrop is shader-drawn and all featured objects are 3D meshes. */
final class MenuArt {
    private MenuArt() {
    }

    /** A generated aurora field; it deliberately does not sample any of the menu image assets. */
    static void drawGarden(Canvas c, float w, float h, float time, float opacity) {
        c.pushAlpha(opacity);
        c.wallpaper(0f, 0f, w, h, 1, time, 0xFF36B8B0, 0xFF8D85FF);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0x71040A19, 0x4D030812);
        c.gradientH(Shape.rect(0f, 0f, w, h, 0f), 0x27060B24, 0x27020A18);
        c.vignette(0f, 0f, w, h, 0x72010816);

        // A soft, luminous horizon and a few glints give the low-poly models depth without a photo plate.
        float horizon = h * 0.73f;
        c.shadow(Shape.rect(w * 0.13f, horizon, w * 0.74f, h * 0.12f, h * 0.06f),
                h * 0.15f, 0x3155BDB9, false);
        c.gradientV(Shape.rect(w * 0.1f, horizon, w * 0.8f, h * 0.27f, h * 0.14f),
                0x1A7EDED1, 0x00070F1C);
        for (int i = 0; i < 34; i++) {
            float x = fract(i * 0.6180339f + 0.17f) * w;
            float y = h * (0.045f + fract(i * 0.371f + 0.13f) * 0.84f);
            float blink = 0.35f + 0.65f * (0.5f + 0.5f * (float) Math.sin(time * 0.8f + i * 1.91f));
            float r = (i % 9 == 0 ? 1.5f : 0.62f) * Math.min(w / 960f, h / 540f);
            int color = i % 5 == 0 ? 0xFFB7A7FF : 0xFFB7F8EE;
            c.circle(x, y, r, Colors.alpha(color, 0.14f + blink * 0.26f));
        }
        c.popAlpha();
    }

    /** Dim 3D flora used behind in-world menu screens. */
    static void drawQuietFlowers(Canvas c, float w, float h, float time, float opacity) {
        float[][] flowers = {
                {0.07f, 0.78f, 0.52f}, {0.18f, 0.91f, 0.72f}, {0.27f, 0.69f, 0.46f},
                {0.37f, 0.87f, 0.56f}, {0.64f, 0.9f, 0.55f}, {0.74f, 0.69f, 0.48f},
                {0.85f, 0.88f, 0.65f}, {0.95f, 0.77f, 0.51f}
        };
        float unit = Math.min(w / 960f, h / 540f);
        Menu3D.Scene scene = Menu3D.begin(w, h, time);
        for (int i = 0; i < flowers.length; i++) {
            float[] f = flowers[i];
            float size = (15f + f[2] * 9f) * unit;
            scene.addFlower(w * f[0], h * f[1], -18f + i * 2.1f, size,
                    i * 0.73f + time * 0.12f, 0f, opacity * (0.62f + f[2] * 0.24f), true);
        }
        scene.draw(c);
    }

    /** First-entry transition: a dark generated field with a 3D crystal moving into place. */
    static float drawIntro(Canvas c, float w, float h, float time) {
        drawGarden(c, w, h, time, 1f);
        float fade = Easing.inOutCubic(Easing.clamp01((time - 3.85f) / 1.2f));
        if (fade < 1f) {
            c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF030712, 0.65f * (1f - fade)));
        }
        return fade;
    }

    /** Centered, high-contrast title treatment above the 3D navigation. */
    static void drawTitle(Canvas c, float w, float h, float time, float reveal) {
        if (reveal <= 0.001f) {
            return;
        }
        float cx = w * 0.5f;
        float unit = Math.min(w / 960f, h / 540f);
        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 1.35f + 0.4f);
        float welcomeSize = Math.min(16f, 16f * unit);
        float titleSize = Math.min(23f, 23f * unit);
        c.pushAlpha(reveal);
        c.textSoft(Fonts.DISPLAY, "Добро пожаловать в", cx - Fonts.DISPLAY.width("Добро пожаловать в", welcomeSize) * 0.5f,
                h * 0.09f, welcomeSize, Colors.alpha(0xFFB5FFF3, 0.28f + pulse * 0.12f), 3.2f * unit);
        c.textCentered(Fonts.DISPLAY, "Добро пожаловать в", cx, h * 0.09f, welcomeSize,
                Colors.lerp(0xFFB9CDE4, 0xFFE8FFF9, 0.42f + pulse * 0.42f));
        extrudedText(c, Fonts.BRAND, "AQUAMARINE", cx, h * 0.185f, titleSize,
                0xFFF3FFFF, 0xFF174B64, 3, 0.55f * unit);
        c.textCentered(Fonts.TEXT, "КРИСТАЛЛИЧЕСКИЙ САД", cx, h * 0.238f, 8.5f * unit,
                Colors.alpha(0xFFB7D5E8, 0.76f + pulse * 0.14f));
        float lineW = Math.min(132f * unit, w * 0.18f);
        float lineY = h * 0.263f;
        c.fadeLine(Shape.rect(cx - lineW * 0.5f, lineY, lineW, 1f, 0.5f), 0x4C94F2E4);
        c.popAlpha();
    }

    /** Full loading composition, also used for world/server transitions. */
    static void drawLoading(Canvas c, float w, float h, float time, float progress, String caption, String detail, float alpha) {
        drawGarden(c, w, h, time, 1f);
        c.pushAlpha(alpha);
        float cx = w * 0.5f;
        float cy = h * 0.39f + (float) Math.sin(time * 0.8f) * 3f;
        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 1.1f);
        Menu3D.Scene scene = Menu3D.begin(w, h, time);
        scene.addOrbit(cx, cy, 2f, Math.min(w, h) * 0.105f, 1.25f, time * 0.28f,
                0.36f, 0.12f, Colors.alpha(0xFF78E4D5, 0.72f));
        scene.addFlower(cx, cy, 15f, Math.min(w, h) * 0.075f, time * 0.4f, 0f,
                0.9f, false);
        scene.draw(c);

        c.arc(cx, cy, Math.min(w, h) * 0.12f, -1.4f, 4.65f,
                1.6f, Colors.alpha(0xFFB7FFF1, 0.26f + pulse * 0.22f));
        if (progress >= 0f) {
            float end = (float) (-Math.PI * 0.5 + Math.PI * 2.0 * Easing.clamp01(progress));
            if (end > -Math.PI * 0.5f + 0.02f) {
                c.arc(cx, cy, Math.min(w, h) * 0.12f, (float) -Math.PI * 0.5f, end,
                        2.2f, 0xFFE2FFF8);
            }
        }

        extrudedText(c, Fonts.SCRIPT, "Aquamarine", cx, h * 0.68f, Math.min(43f, h * 0.083f),
                0xFFF1FFFF, 0xFF184963, 3, 0.45f);
        if (caption != null && !caption.isBlank()) {
            c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(caption, 11f, w * 0.68f), cx, h * 0.785f,
                    11f, 0xDDEAF3FF);
        }
        if (detail != null && !detail.isBlank()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9f, w * 0.72f), cx, h * 0.82f,
                    9f, 0x9BBFD0E5);
        }

        float lineW = Math.min(180f, w * 0.28f);
        float lineX = cx - lineW * 0.5f;
        float lineY = h * 0.91f;
        c.fadeLine(Shape.rect(lineX, lineY, lineW, 2f, 1f), 0x38D8E5FA);
        if (progress >= 0f) {
            float shown = Easing.outCubic(Easing.clamp01(progress));
            float fill = Math.max(2f, lineW * shown);
            c.gradientH(Shape.rect(lineX, lineY, fill, 2f, 1f), 0x668CAEE8, 0xFFDDEAFF);
            c.shadow(Shape.circle(lineX + fill, lineY + 1f, 1.8f), 8f,
                    Colors.alpha(0xFFDDEAFF, 0.7f), false);
        } else {
            float t = 0.5f + 0.5f * (float) Math.sin(time * 1.7f);
            float headW = lineW * 0.23f;
            float x = lineX + (lineW - headW) * Easing.inOutCubic(t);
            c.fadeLine(Shape.rect(x, lineY, headW, 2f, 1f), 0xFFCADCF8);
        }
        c.popAlpha();
    }

    private static void extrudedText(Canvas c, aquamarine.aquamarine2.client.render.font.SdfFont font,
                                     String text, float cx, float cy, float size,
                                     int front, int side, int layers, float offset) {
        for (int i = layers; i >= 1; i--) {
            c.textCentered(font, text, cx + i * offset, cy + i * offset * 0.72f, size,
                    Colors.lerp(side, front, (layers - i) * 0.12f));
        }
        c.textSoft(font, text, cx - font.width(text, size) * 0.5f, cy, size,
                Colors.alpha(0xFF8DF5E4, 0.26f), 2.5f);
        c.textCentered(font, text, cx, cy, size, front);
    }

    private static float fract(float x) {
        return x - (float) Math.floor(x);
    }
}

package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Artwork and small, reusable drawing routines for the night-garden menus. */
final class MenuArt {
    private static final Logger LOG = LoggerFactory.getLogger("Aquamarine/MenuArt");
    private static final String ROOT = "assets/aquamarine2/menu/";
    private static final Map<String, NativeImageBackedTexture> TEXTURES = new HashMap<>();
    private static final Set<String> FAILED = new HashSet<>();

    private MenuArt() {
    }

    private static GpuTextureView texture(String name) {
        NativeImageBackedTexture texture = TEXTURES.get(name);
        if (texture != null) {
            return texture.getGlTextureView();
        }
        if (FAILED.contains(name)) {
            return null;
        }
        try {
            NativeImage image = NativeImage.read(Resources.readBytes(ROOT + name));
            texture = new NativeImageBackedTexture(() -> "Aquamarine menu " + name, image);
            texture.upload();
            TEXTURES.put(name, texture);
            return texture.getGlTextureView();
        } catch (Exception | LinkageError e) {
            FAILED.add(name);
            LOG.warn("Could not load menu artwork {}", name, e);
            return null;
        }
    }

    private static void coverImage(Canvas c, float w, float h, GpuTextureView view, int tint) {
        if (view == null) {
            return;
        }
        float iw = Math.max(1, view.texture().getWidth(0));
        float ih = Math.max(1, view.texture().getHeight(0));
        float imageAspect = iw / ih;
        float screenAspect = w / Math.max(1f, h);
        float u0 = 0f, v0 = 0f, u1 = 1f, v1 = 1f;
        if (imageAspect > screenAspect) {
            float crop = screenAspect / imageAspect;
            u0 = (1f - crop) * 0.5f;
            u1 = u0 + crop;
        } else {
            float crop = imageAspect / screenAspect;
            v0 = (1f - crop) * 0.5f;
            v1 = v0 + crop;
        }
        c.image(Shape.rect(0f, 0f, w, h, 0f), view, u0, v0, u1, v1, tint, false);
    }

    /** The shared night field and the narrowing, downhill path. */
    static void drawGarden(Canvas c, float w, float h, float time, float opacity) {
        c.pushAlpha(opacity);
        GpuTextureView garden = texture("night-garden.png");
        if (garden != null) {
            coverImage(c, w, h, garden, 0xFFFFFFFF);
        } else {
            c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0xFF071530, 0xFF07101A);
        }

        // Keep the edge of the meadow quiet enough for white lettering, without flattening the photograph.
        c.gradientV(Shape.rect(0f, 0f, w, h * 0.47f, 0f), 0x5B030917, 0x00030917);
        c.gradientV(Shape.rect(0f, h * 0.48f, w, h * 0.52f, 0f), 0x00020810, 0x6A020711);
        c.vignette(0f, 0f, w, h, 0x57020713);

        // A narrow trail starts at the distant ridge and widens beneath the viewer, so the field reads as a slope.
        float cx = w * 0.515f;
        for (int i = 0; i < 20; i++) {
            float q = (i + 1f) / 20f;
            float y = h * (0.51f + q * 0.53f);
            float half = w * (0.014f + 0.31f * (float) Math.pow(q, 1.35));
            float stripH = Math.max(4f, h * 0.038f);
            float shade = 0.32f + 0.42f * q;
            Shape road = Shape.rect(cx - half, y, half * 2f, stripH, stripH * 0.45f);
            c.shadow(road, 11f + q * 9f, Colors.withAlpha(0x02050D, Math.round(36f + q * 28f)), false);
            c.gradientV(road, Colors.withAlpha(0x0A1423, Math.round(76f * shade)),
                    Colors.withAlpha(0x03070E, Math.round(166f * shade)));
        }

        // A sparse, fixed scattering of cold glints in the sky. Their slow breathing is almost still.
        for (int i = 0; i < 22; i++) {
            float x = fract(i * 0.6180339f + 0.13f) * w;
            float y = h * (0.035f + fract(i * 0.371f + 0.21f) * 0.39f);
            float blink = 0.45f + 0.55f * (float) Math.sin(time * 0.65f + i * 2.17f);
            float r = i % 7 == 0 ? 1.05f : 0.55f;
            c.circle(x, y, r, Colors.withAlpha(0xC8D9F4, Math.round(18f + 24f * blink)));
        }
        c.popAlpha();
    }

    static void drawQuietFlowers(Canvas c, float w, float h, float time, float opacity) {
        float[][] flowers = {
                {0.07f, 0.79f, 0.64f}, {0.17f, 0.91f, 0.9f}, {0.27f, 0.69f, 0.58f},
                {0.36f, 0.88f, 0.68f}, {0.67f, 0.86f, 0.65f}, {0.77f, 0.68f, 0.55f},
                {0.88f, 0.9f, 0.82f}, {0.96f, 0.76f, 0.62f}
        };
        float unit = Math.min(w / 960f, h / 540f);
        for (int i = 0; i < flowers.length; i++) {
            float[] f = flowers[i];
            drawFlower(c, w * f[0], h * f[1], (15f + f[2] * 10f) * unit, time + i * 0.7f,
                    0f, 0f, opacity * (0.72f + 0.28f * f[2]));
        }
    }

    /** A small luminous wildflower. Petals are tear-shaped rather than generic circles. */
    static void drawFlower(Canvas c, float cx, float cy, float size, float time, float hover, float pulse, float opacity) {
        float sway = (float) Math.sin(time * 1.15f + cx * 0.021f) * size * 0.055f;
        float bloom = size * (1f + hover * 0.09f + 0.025f * (float) Math.sin(time * 2f + cy));
        int stem = Colors.alpha(0xA9D7E9D2, opacity * 0.82f);
        c.line(cx, cy + bloom * 0.27f, cx + sway, cy + bloom * 2.35f, Math.max(0.8f, bloom * 0.055f), stem);
        c.line(cx + sway * 0.4f, cy + bloom * 1.25f, cx - bloom * 0.36f + sway, cy + bloom * 0.94f,
                Math.max(0.7f, bloom * 0.045f), Colors.alpha(0x99C4D8C8, opacity * 0.75f));
        c.line(cx + sway * 0.5f, cy + bloom * 1.72f, cx + bloom * 0.39f + sway, cy + bloom * 1.39f,
                Math.max(0.7f, bloom * 0.045f), Colors.alpha(0x99C4D8C8, opacity * 0.72f));

        float halo = 0.32f + hover * 0.35f;
        c.shadow(Shape.circle(cx, cy, bloom * 0.56f), bloom * (0.78f + hover * 0.25f),
                Colors.alpha(0xB9D8FF, opacity * halo), false);
        int petal = Colors.alpha(Colors.lerp(0xFFDCEBFF, 0xFFFFFFFF, 0.42f + hover * 0.58f), opacity);
        for (int i = 0; i < 6; i++) {
            float angle = (float) (i * Math.PI / 3.0 - Math.PI * 0.5);
            float px = cx + (float) Math.cos(angle) * bloom * 0.36f;
            float py = cy + (float) Math.sin(angle) * bloom * 0.36f;
            // MingCute's drop is rotated toward the heart of the flower, leaving six distinct, soft petals.
            c.icon(Icons.DROP, px, py, bloom * 0.68f, angle + (float) Math.PI * 0.5f, petal);
        }
        c.circle(cx, cy, bloom * 0.13f, Colors.alpha(0xFFFFF5DA, opacity * (0.92f + hover * 0.08f)));
        c.circle(cx - bloom * 0.035f, cy - bloom * 0.045f, bloom * 0.035f, Colors.alpha(0xFFFFFFFF, opacity * 0.82f));
        if (pulse > 0.001f) {
            float phase = 1f - pulse;
            float radius = bloom * (0.68f + phase * 1.45f);
            c.ring(cx, cy, radius, Math.max(0.8f, bloom * 0.06f),
                    Colors.alpha(0xFFDDEEFF, opacity * pulse * (1f - phase) * 0.52f));
        }
    }

    /**
     * The first-entry sequence: ASCII flower on white, black pigment, then the pixel flower on black.
     * Returns how far the night garden has faded in (0..1).
     */
    static float drawIntro(Canvas c, float w, float h, float time) {
        c.rect(0f, 0f, w, h, 0f, 0xFFFFFFFF);
        float ink = Easing.inOutCubic(Easing.clamp01((time - 1.35f) / 1.55f));
        float dark = Easing.inOutCubic(Easing.clamp01((time - 1.75f) / 1.65f));

        // The flower is made only of punctuation and a small, coloured centre; individual marks peel away behind it.
        if (time < 2.35f) {
            float travel = Easing.clamp01(time / 1.6f);
            float x = w * (1.12f - 1.24f * travel);
            float y = h * (0.43f + 0.035f * (float) Math.sin(time * 5.2f));
            float unit = Math.min(w / 960f, h / 540f);
            String[] rows = {"  .-.", "-(*)-", "  \\/", "  |  "};
            int[] colors = {0xFF5F83D7, 0xFFB96AC9, 0xFFE87A8C, 0xFF55AEB4};
            float size = 24f * unit;
            for (int i = 0; i < rows.length; i++) {
                int color = i == 1 ? 0xFF26314B : colors[i % colors.length];
                c.textCentered(Fonts.DISPLAY, rows[i], x, y + (i - 1.5f) * size * 0.86f, size,
                        Colors.lerp(color, 0xFF121723, ink * 0.82f));
            }
            for (int i = 0; i < 8; i++) {
                float start = 0.12f + i * 0.115f;
                if (time < start) {
                    continue;
                }
                float age = time - start;
                float px = x + (fract(i * 0.37f) - 0.5f) * 26f * unit - age * (26f + i * 1.5f) * unit;
                float py = y + (fract(i * 0.71f) - 0.5f) * 20f * unit + age * age * (17f + i) * unit;
                int color = Colors.alpha(colors[i % colors.length], 1f - Easing.clamp01(age / 0.85f));
                c.textCentered(Fonts.DISPLAY, i % 2 == 0 ? "." : "*", px, py, (8f + i % 3 * 2f) * unit, color);
            }
        }

        // Red pigment from the supplied reference becomes black ink, blooming outward over the white field.
        if (ink > 0.001f) {
            c.pushAlpha(ink);
            GpuTextureView wash = texture("ink-wash.png");
            if (wash != null) {
                coverImage(c, w, h, wash, 0xFFFFFFFF);
            }
            for (int i = 0; i < 12; i++) {
                float t = fract(i * 0.6180339f + 0.2f);
                float px = w * (0.05f + t * 0.9f);
                float py = h * (0.2f + fract(i * 0.371f + 0.1f) * 0.68f);
                float spread = Easing.outCubic(Easing.clamp01((time - 1.4f - i * 0.035f) / 0.8f));
                float r = (5f + (i % 4) * 3.4f) * spread * Math.min(w / 960f, h / 540f);
                if (r > 0.2f) {
                    c.circle(px, py, r, Colors.alpha(0xFF05070B, ink * 0.78f));
                    c.line(px, py + r * 0.48f, px + r * 0.12f, py + r * 1.65f,
                            Math.max(1f, r * 0.24f), Colors.alpha(0xFF05070B, ink * 0.72f));
                }
            }
            c.popAlpha();
        }
        c.rect(0f, 0f, w, h, 0f, Colors.alpha(0xFF05070B, dark));

        // A blocky, glowing silhouette crosses the black field in a high arc from lower right to upper left.
        float flowerT = Easing.clamp01((time - 2.55f) / 1.72f);
        if (flowerT > 0f && flowerT < 1f) {
            float x = w * (1.06f - 1.15f * flowerT);
            float y = h * (0.83f - 0.59f * flowerT) - (float) Math.sin(Math.PI * flowerT) * h * 0.25f;
            float imageW = Math.min(w * 0.26f, 224f * Math.min(w / 960f, h / 540f));
            GpuTextureView pixelFlower = texture("pixel-flower.png");
            if (pixelFlower != null) {
                float imageH = imageW * pixelFlower.texture().getHeight(0) / Math.max(1f, pixelFlower.texture().getWidth(0));
                float a = Easing.clamp01((time - 2.48f) / 0.14f) * (1f - Easing.clamp01((time - 4.02f) / 0.22f));
                Shape glow = Shape.rect(x - imageW * 0.5f, y - imageH * 0.5f, imageW, imageH, 4f);
                c.shadow(glow, 18f, Colors.alpha(0xFFBFD9FF, a * 0.34f), false);
                c.image(glow, pixelFlower, 0f, 0f, 1f, 1f, Colors.alpha(0xFFFFFFFF, a), true);
            }
        }

        float garden = Easing.outCubic(Easing.clamp01((time - 4.18f) / 1.05f));
        if (garden > 0.001f) {
            drawGarden(c, w, h, time, garden);
        }
        return garden;
    }

    static void drawTitle(Canvas c, float w, float h, float time, float reveal) {
        if (reveal <= 0.001f) {
            return;
        }
        float cx = w * 0.515f;
        float pulse = 0.5f + 0.5f * (float) Math.sin(time * 1.45f + 0.4f);
        float unit = Math.min(w / 960f, h / 540f);
        String welcome = "Добро пожаловать в Aquamarine! :3";
        float welcomeY = h * 0.19f;
        float welcomeSize = Math.min(17.5f, 17.5f * unit);
        int welcomeColor = Colors.lerp(0xFFAABAD2, 0xFFF5F8FF, 0.55f + pulse * 0.45f);
        c.pushAlpha(reveal);
        c.textSoft(Fonts.DISPLAY, welcome, cx - Fonts.DISPLAY.width(welcome, welcomeSize) * 0.5f, welcomeY,
                welcomeSize, Colors.alpha(0xA6CDEEFF, 0.22f + pulse * 0.11f), 3.8f * unit);
        c.textCentered(Fonts.DISPLAY, welcome, cx, welcomeY, welcomeSize, welcomeColor);

        float bob = (float) Math.sin(time * 1.12f) * 4.3f * unit;
        float logoW = Math.min(168f * unit, w * 0.205f);
        GpuTextureView logo = texture("logo-mark.png");
        float logoH = logo == null ? logoW : logoW * logo.texture().getHeight(0) / Math.max(1f, logo.texture().getWidth(0));
        float logoY = h * 0.435f + bob;
        float logoX = cx - logoW * 0.5f;
        Shape mark = Shape.rect(logoX, logoY - logoH * 0.5f, logoW, logoH, 0f);
        c.shadow(Shape.rect(logoX + logoW * 0.12f, logoY - logoH * 0.38f, logoW * 0.76f, logoH * 0.76f, logoW * 0.28f),
                24f * unit, Colors.alpha(0xFF9EBBFF, 0.10f + pulse * 0.08f), false);
        if (logo != null) {
            c.image(mark, logo, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            c.icon(Icons.LOGO, cx, logoY, Math.min(104f * unit, logoW * 0.72f), Theme.accent);
        }

        float baseline = logoY + logoH * 0.57f + 14f * unit;
        c.textCentered(Fonts.BRAND, "AQUAMARINE", cx, baseline, 13f * unit,
                Colors.alpha(0xFFDCE7FA, 0.74f + pulse * 0.18f));
        float glint = 0.4f + 0.6f * (0.5f + 0.5f * (float) Math.sin(time * 1.7f));
        for (int i = 0; i < 4; i++) {
            float sx = cx + (i % 2 == 0 ? -1f : 1f) * (logoW * 0.66f + (i / 2) * 18f * unit);
            float sy = logoY + (i < 2 ? -1f : 1f) * (logoH * 0.31f + 7f * unit);
            float r = (i % 2 == 0 ? 1.3f : 0.8f) * unit;
            c.circle(sx, sy, r, Colors.alpha(0xFFDDEBFF, reveal * glint * 0.7f));
        }
        c.popAlpha();
    }

    /** Full loading composition used both by resource reloads and by world/server loading. */
    static void drawLoading(Canvas c, float w, float h, float time, float progress, String caption, String detail, float alpha) {
        drawGarden(c, w, h, time, 1f);
        c.pushAlpha(alpha);
        c.gradientV(Shape.rect(0f, 0f, w, h, 0f), 0x33040B1C, 0x65020A12);
        drawQuietFlowers(c, w, h, time, 0.42f);

        float cx = w * 0.5f;
        float flowerX = cx;
        float flowerY = h * 0.445f + (float) Math.sin(time * 0.8f) * 2.5f;
        float bright = Easing.outCubic(Easing.clamp01((time - 0.22f) / 1.9f));
        if (progress >= 0f) {
            bright = Math.max(bright, Easing.outCubic(Easing.clamp01(progress * 0.82f)));
        }
        GpuTextureView flower = texture("pixel-flower.png");
        if (flower != null) {
            float imageW = Math.min(w * 0.22f, 174f * Math.min(w / 960f, h / 540f));
            float imageH = imageW * flower.texture().getHeight(0) / Math.max(1f, flower.texture().getWidth(0));
            Shape silhouette = Shape.rect(flowerX - imageW * 0.5f, flowerY - imageH * 0.5f, imageW, imageH, 0f);
            int tint = Colors.lerp(0x9A7D8798, 0xFFFFFFFF, bright);
            c.shadow(silhouette, 16f, Colors.alpha(0xFFDDE8FF, 0.12f + bright * 0.16f), false);
            c.image(silhouette, flower, 0f, 0f, 1f, 1f, tint, true);
        }

        String word = "Aquamarine";
        float written = Easing.outCubic(Easing.clamp01((time - 0.58f) / 1.18f));
        int chars = Math.max(0, Math.min(word.length(), (int) Math.ceil(word.length() * written)));
        String prefix = word.substring(0, chars);
        float scriptSize = Math.min(47f, h * 0.09f);
        float textY = h * 0.69f + (1f - written) * 10f;
        if (!prefix.isEmpty()) {
            int ink = Colors.lerp(0xB5C0CF, 0xFFFFFFFF, 0.38f + bright * 0.62f);
            c.textSoft(Fonts.SCRIPT, prefix, cx - Fonts.SCRIPT.width(prefix, scriptSize) * 0.5f, textY,
                    scriptSize, Colors.alpha(0xFFC8DEFF, 0.16f + bright * 0.18f), 2.4f);
            c.textCentered(Fonts.SCRIPT, prefix, cx, textY, scriptSize, ink);
            float fullWidth = Fonts.SCRIPT.width(word, scriptSize);
            float line = fullWidth * written;
            if (written > 0.38f) {
                c.line(cx - fullWidth * 0.5f, textY + scriptSize * 0.45f,
                        cx - fullWidth * 0.5f + line, textY + scriptSize * 0.45f,
                        1.1f, Colors.alpha(0xFFDDEAFF, written * 0.46f));
            }
        }

        if (caption != null && !caption.isBlank()) {
            c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(caption, 11f, w * 0.65f), cx, h * 0.805f,
                    11f, 0xDDEAF3FF);
        }
        if (detail != null && !detail.isBlank()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9f, w * 0.72f), cx, h * 0.835f,
                    9f, 0x9BBFD0E5);
        }

        float lineW = Math.min(168f, w * 0.23f);
        float lineX = cx - lineW * 0.5f;
        float lineY = h * 0.905f;
        c.fadeLine(Shape.rect(lineX, lineY, lineW, 1.5f, 0.75f), 0x38D8E5FA);
        if (progress >= 0f) {
            float shown = Easing.outCubic(Easing.clamp01(progress));
            float fill = Math.max(2f, lineW * shown);
            c.gradientH(Shape.rect(lineX, lineY, fill, 1.5f, 0.75f), 0x668CAEE8, 0xFFDDEAFF);
            c.shadow(Shape.circle(lineX + fill, lineY + 0.75f, 1.5f), 7f,
                    Colors.alpha(0xFFDDEAFF, 0.7f), false);
        } else {
            float t = 0.5f + 0.5f * (float) Math.sin(time * 1.7f);
            float headW = lineW * 0.23f;
            float x = lineX + (lineW - headW) * Easing.inOutCubic(t);
            c.fadeLine(Shape.rect(x, lineY, headW, 1.5f, 0.75f), 0xFFCADCF8);
        }
        c.popAlpha();
    }

    private static float fract(float x) {
        return x - (float) Math.floor(x);
    }
}

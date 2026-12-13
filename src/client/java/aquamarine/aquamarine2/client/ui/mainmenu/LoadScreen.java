package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.anim.Easing;

/**
 * The loading screen: over our night meadow a 2D flower lies in the middle, turning from grey
 * half-transparent to white as loading goes, and under it "Aquamarine" is written quickly by hand
 * with a quill, at a slant, letter by letter. Used by the resource splash and by the world and
 * server loaders.
 */
public final class LoadScreen {
    private LoadScreen() {
    }

    /**
     * @param progress 0..1 of the loading, or -1 when unknown (the flower breathes instead)
     * @param alpha    opacity of the whole layer (its fade-out at the end)
     * @param age      seconds since the screen appeared (drives the handwriting)
     */
    public static void paint(Canvas c, float w, float h, float progress, float alpha, float age,
                             String caption, String detail) {
        c.pushAlpha(alpha);

        float cx = w * 0.5f;
        float flowerY = h * 0.415f;
        float load = progress >= 0f ? Easing.clamp01(progress) : 0.55f + 0.2f * (float) Math.sin(age * 1.7f);

        // the flower: grey and thin at first, white and lit as the loading goes
        float breathe = 1f + 0.035f * (float) Math.sin(age * 1.9f);
        float size = Math.min(w, h) * 0.085f * breathe;
        int grey = 0xFF8B93A6;
        int white = 0xFFF5F8FF;
        int petalCol = Colors.lerp(grey, white, load);
        int coreCol = Colors.lerp(0xFF9AA1B2, 0xFFFFF2D8, load);
        float petalA = 0.42f + 0.58f * load;

        float turn = age * 0.06f;
        for (int i = 0; i < 6; i++) {
            float ang = turn + i * (float) (Math.PI * 2 / 6);
            float dx = (float) Math.cos(ang);
            float dy = (float) Math.sin(ang) * 0.92f;
            float len = size * 1.28f;
            c.pushAlpha(petalA);
            c.line(cx, flowerY, cx + dx * len, flowerY + dy * len, size * 0.72f, Colors.withAlpha(petalCol, 210));
            c.line(cx + dx * 0.12f, flowerY + dy * 0.12f, cx + dx * len * 0.82f, flowerY + dy * len * 0.82f,
                    size * 0.40f, Colors.withAlpha(Colors.lerp(petalCol, 0xFFFFFFFF, 0.55f), 190));
            c.line(cx + dx * 0.24f, flowerY + dy * 0.24f, cx + dx * len * 0.62f, flowerY + dy * len * 0.62f,
                    size * 0.17f, Colors.withAlpha(0xFFFFFFFF, 120));
            c.popAlpha();
        }
        c.shadow(Shape.circle(cx, flowerY, size * 0.7f), size * 1.5f,
                Colors.withAlpha(0xBFD4FF, (int) (34 * (0.4f + 0.6f * load))), false);
        c.pushAlpha(0.5f + 0.5f * load);
        c.circle(cx, flowerY, size * 0.36f, Colors.withAlpha(coreCol, 235));
        c.circle(cx - size * 0.1f, flowerY - size * 0.12f, size * 0.14f, Colors.withAlpha(0xFFFFFDEA, 220));
        c.popAlpha();

        // "Aquamarine" written by hand, letter by letter, under the flower
        writeName(c, w, h, age, load);

        // what is going on: one quiet line and a hairline of progress
        float y = h * 0.735f;
        if (caption != null && !caption.isEmpty()) {
            c.textCentered(Fonts.TEXT, caption, cx, y, 11f, Colors.withAlpha(0xC6D2E8, 210));
        }
        if (detail != null && !detail.isEmpty()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9.5f, w * 0.5f), cx, y + 15f, 9.5f,
                    Colors.withAlpha(0x8B97B2, 190));
        }
        float bw = Math.min(180f, w * 0.22f);
        float by = y + (detail != null && !detail.isEmpty() ? 30f : 17f);
        c.fadeLine(Shape.rect(cx - bw * 0.5f - 10f, by, bw + 20f, 1.5f, 0.75f), 0x24FFFFFF);
        if (progress >= 0f) {
            float fw = Math.max(2f, bw * Easing.clamp01(progress));
            c.gradientH(Shape.rect(cx - bw * 0.5f, by, fw, 1.5f, 0.75f), 0x3CAECBFF, 0xFFE8F0FF);
            c.shadow(Shape.circle(cx - bw * 0.5f + fw, by + 0.75f, 1.6f), 7f, 0x96AECBFF, false);
        } else {
            float gl = (float) ((Math.sin(age * 1.8) + 1.0) * 0.5);
            float sw2 = 36f;
            float sx = cx - bw * 0.5f + (bw - sw2) * Easing.inOutCubic(gl);
            c.fadeLine(Shape.rect(sx, by, sw2, 1.5f, 0.75f), 0xFFE8F0FF);
        }
        c.popAlpha();
    }

    /** The quill writes "Aquamarine" at a slant under the flower. */
    private static void writeName(Canvas c, float w, float h, float age, float load) {
        String word = "Aquamarine";
        float size = Math.min(46f, h * 0.088f);
        float x = w * 0.5f - Fonts.SCRIPT.width(word, size) * 0.5f;
        float y = h * 0.585f;
        float slope = -size * 0.055f;   // the line of the hand rises slightly to the right
        // the nib hurries across the word in about a second
        float written = Easing.clamp01(age / 1.05f);
        float head = written * word.length();
        float penX = x;
        float penY = y;
        for (int i = 0; i < word.length(); i++) {
            float letterAt = i * 0.86f + (float) Math.sin(i * 7.13f) * 0.16f;
            float a = Easing.clamp01((head - letterAt) / 0.9f);
            if (a > 0.01f) {
                String s = String.valueOf(word.charAt(i));
                float lx = x + Fonts.SCRIPT.width(word.substring(0, i), size);
                float ly = y + slope * i;
                // freshly written ink is darker and a touch wetter
                int col = Colors.lerp(0xFF2E3550, 0xFFF2F6FF, 0.35f + 0.65f * a);
                c.pushAlpha(0.35f + 0.65f * a);
                c.text(Fonts.SCRIPT, s, lx, ly, size, col);
                c.popAlpha();
                if (a > 0.85f) {
                    penX = lx + Fonts.SCRIPT.width(s, size) * 0.85f;
                    penY = ly;
                }
            }
        }
        // the quill tip: a bright nib at the writing head, with a tiny ink star
        if (written > 0.01f && written < 0.995f) {
            float wob = (float) Math.sin(age * 23f) * 1.2f;
            c.line(penX + 4f, penY - 1f + wob, penX + 13f, penY - 12f + wob, 2.6f, 0xFFF5F8FF);
            c.line(penX + 13f, penY - 12f + wob, penX + 17f, penY - 21f + wob, 1.6f, 0xCCE8EEFF);
            c.circle(penX + 3f, penY + wob, 1.5f, 0xFFEAF0FF);
        }
        // the soft light of the finished word
        float glow = Easing.clamp01((age - 1.0f) / 0.8f);
        if (glow > 0.01f) {
            c.shadow(Shape.rect(x - 14f, y - size * 0.55f, Fonts.SCRIPT.width(word, size) + 28f, size * 1.1f, size * 0.3f),
                    22f, Colors.withAlpha(0x9FB8FF, (int) (36 * glow)), false);
        }
    }
}

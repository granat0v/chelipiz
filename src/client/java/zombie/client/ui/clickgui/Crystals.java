package zombie.client.ui.clickgui;

import zombie.client.render.Canvas;
import zombie.client.ui.Colors;

/**
 * Entrance of a module card: small crystal shards (outlined diamonds) fly in from around the card
 * and turn into it. {@code p} runs from 0 (shards scattered far away) to 1 (gone, card in place).
 */
final class Crystals {
    private static final int SHARDS = 7;

    private Crystals() {
    }

    static void scatter(Canvas c, float x, float y, float w, float h, float p, int argb) {
        float left = 1f - p;
        if (left <= 0.01f) {
            return;
        }
        float cx = x + w * 0.5f;
        float cy = y + h * 0.5f;
        float alpha = Math.min(1f, left * 1.6f) * 0.9f;
        for (int k = 0; k < SHARDS; k++) {
            float r1 = hash(k, 1);
            float r2 = hash(k, 2);
            float r3 = hash(k, 3);
            float angle = r1 * (float) (Math.PI * 2.0);
            float reach = 36f + 90f * r2;
            float sx = cx + (float) Math.cos(angle) * (w * 0.5f + reach * left);
            float sy = cy + (float) Math.sin(angle) * (h * 0.5f + reach * left * 0.7f);
            float size = (2.5f + 3.5f * r3) * (0.5f + 0.5f * left);
            float rot = angle + p * (float) Math.PI * (1.2f + r3);
            int col = Colors.alpha(argb, alpha);
            for (int v = 0; v < 4; v++) {
                float a0 = rot + v * (float) Math.PI * 0.5f;
                float a1 = a0 + (float) Math.PI * 0.5f;
                c.line(sx + (float) Math.cos(a0) * size, sy + (float) Math.sin(a0) * size,
                        sx + (float) Math.cos(a1) * size, sy + (float) Math.sin(a1) * size, 1.1f, col);
            }
        }
    }

    private static float hash(int k, int salt) {
        double v = Math.sin(k * 12.9898 + salt * 78.233) * 43758.5453;
        return (float) (v - Math.floor(v));
    }
}

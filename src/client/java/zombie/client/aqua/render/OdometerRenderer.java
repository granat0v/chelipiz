package zombie.client.aqua.render;

import net.minecraft.client.gui.DrawContext;

import java.util.HashMap;
import java.util.Map;

/**
 * Renders numeric strings with smooth vertical odometer rolling-digit transitions across all HUD counters.
 * Uses tabular digit advance so adjacent text never jitters horizontally while digits roll.
 */
public final class OdometerRenderer {
    private static final int MAX_SLOTS = 28;
    private static final Map<String, CounterState> STATES = new HashMap<>();

    private static final class CounterState {
        final float[] visualPos = new float[MAX_SLOTS];
        final float[] targetPos = new float[MAX_SLOTS];
        final boolean[] initialized = new boolean[MAX_SLOTS];
        long lastUpdateFrame = -1L;
    }

    private static long frameSerial = 0L;

    private OdometerRenderer() {
    }

    public static void beginFrame() {
        frameSerial++;
        if (STATES.size() > 256) {
            STATES.entrySet().removeIf(e -> (frameSerial - e.getValue().lastUpdateFrame) > 240L);
        }
    }

    public static float getWidth(AquaFont font, String text, float size) {
        if (text == null || text.isEmpty()) {
            return 0.0f;
        }
        float digitAdv = Math.max(font.getCharAdvance('0', size), font.getCharAdvance('8', size));
        float w = 0.0f;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            if (cp >= '0' && cp <= '9') {
                w += digitAdv;
            } else {
                w += font.getCharAdvance(cp, size);
            }
        }
        return w;
    }

    public static void drawVCentered(
            DrawContext context,
            String key,
            AquaFont font,
            String text,
            float x,
            float rowY,
            float rowHeight,
            float size,
            int argbColor,
            float dt,
            boolean smooth,
            float speedMul,
            boolean textShadow
    ) {
        if (text == null || text.isEmpty() || ColorUtil.alpha(argbColor) <= 1) {
            return;
        }

        CounterState state = STATES.computeIfAbsent(key, k -> new CounterState());
        boolean shouldStep = (state.lastUpdateFrame != frameSerial);
        state.lastUpdateFrame = frameSerial;

        float digitAdv = Math.max(font.getCharAdvance('0', size), font.getCharAdvance('8', size));
        float rollSpan = Math.max(size * 0.88f, rowHeight * 0.62f);
        float clipH = Math.max(size * 1.18f, Math.min(rowHeight, size * 1.38f));
        float clipY = rowY + (rowHeight - clipH) * 0.5f;

        // Count digits from the right so right-aligned place values (ones, tens, tenths) stay paired even when digit count grows (9 -> 10)
        int totalDigits = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '0' && c <= '9') {
                totalDigits++;
            }
        }

        float penX = x;
        int seenDigits = 0;
        int shadowArgb = textShadow
                ? ColorUtil.withAlphaFloat(0xFF000000, ColorUtil.alphaFloat(argbColor) * 0.45f)
                : 0;

        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);

            if (cp >= '0' && cp <= '9') {
                int placeFromRight = Math.min(MAX_SLOTS - 1, Math.max(0, totalDigits - 1 - seenDigits));
                seenDigits++;
                int digit = cp - '0';

                if (!state.initialized[placeFromRight] || !smooth) {
                    state.initialized[placeFromRight] = true;
                    state.targetPos[placeFromRight] = digit;
                    state.visualPos[placeFromRight] = digit;
                } else if (shouldStep) {
                    int curMod = Math.floorMod(Math.round(state.targetPos[placeFromRight]), 10);
                    if (curMod != digit) {
                        int diff = digit - curMod;
                        if (diff > 5) diff -= 10;
                        if (diff < -5) diff += 10;
                        state.targetPos[placeFromRight] = Math.round(state.targetPos[placeFromRight]) + diff;
                    }
                    state.visualPos[placeFromRight] = MathUtil.approach(
                            state.visualPos[placeFromRight],
                            state.targetPos[placeFromRight],
                            16.5f * speedMul,
                            dt
                    );
                }

                float vPos = state.visualPos[placeFromRight];
                int baseFloor = (int) Math.floor(vPos);
                float frac = vPos - baseFloor;

                if (frac <= 0.008f || frac >= 0.992f) {
                    int settled = Math.floorMod(Math.round(vPos), 10);
                    String ds = Integer.toString(settled);
                    float charW = font.getWidth(ds, size);
                    float dx = penX + (digitAdv - charW) * 0.5f;
                    if (textShadow) {
                        font.drawVCentered(context, ds, dx + 0.65f, rowY + 0.75f, rowHeight, size, shadowArgb);
                    }
                    font.drawVCentered(context, ds, dx, rowY, rowHeight, size, argbColor);
                } else {
                    int d0 = Math.floorMod(baseFloor, 10);
                    int d1 = Math.floorMod(baseFloor + 1, 10);
                    String s0 = Integer.toString(d0);
                    String s1 = Integer.toString(d1);

                    float dx0 = penX + (digitAdv - font.getWidth(s0, size)) * 0.5f;
                    float dx1 = penX + (digitAdv - font.getWidth(s1, size)) * 0.5f;
                    float y0 = rowY - frac * rollSpan;
                    float y1 = rowY + (1.0f - frac) * rollSpan;

                    int c0 = ColorUtil.multiplyAlpha(argbColor, 1.0f - frac * 0.70f);
                    int c1 = ColorUtil.multiplyAlpha(argbColor, 0.30f + frac * 0.70f);

                    Render2DEngine.pushScissor(context, penX - 1.0f, clipY, digitAdv + 2.0f, clipH);
                    if (textShadow) {
                        font.drawVCentered(context, s0, dx0 + 0.65f, y0 + 0.75f, rowHeight, size,
                                ColorUtil.multiplyAlpha(shadowArgb, 1.0f - frac * 0.70f));
                        font.drawVCentered(context, s1, dx1 + 0.65f, y1 + 0.75f, rowHeight, size,
                                ColorUtil.multiplyAlpha(shadowArgb, 0.30f + frac * 0.70f));
                    }
                    font.drawVCentered(context, s0, dx0, y0, rowHeight, size, c0);
                    font.drawVCentered(context, s1, dx1, y1, rowHeight, size, c1);
                    Render2DEngine.popScissor(context);
                }

                penX += digitAdv;
            } else {
                String ch = Character.toString(cp);
                if (textShadow && cp != ' ') {
                    font.drawVCentered(context, ch, penX + 0.65f, rowY + 0.75f, rowHeight, size, shadowArgb);
                }
                font.drawVCentered(context, ch, penX, rowY, rowHeight, size, argbColor);
                penX += font.getCharAdvance(cp, size);
            }
        }
    }
}

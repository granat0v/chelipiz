package aquamarine.aquamarine2.client.util;

import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;

/**
 * Mechanical odometer-style rolling digit counter.
 * Each numeric character slot smoothly scrolls vertically when its digit changes,
 * while reserving a constant tabular width so parent HUD cards NEVER shake or resize.
 */
public class RollingCounter {
    private static final int MAX_SLOTS = 24;
    private final char[] prevChars = new char[MAX_SLOTS];
    private final char[] currChars = new char[MAX_SLOTS];
    private final float[] progress = new float[MAX_SLOTS];
    private final int[] direction = new int[MAX_SLOTS];
    private double lastNumeric = Double.NaN;
    private int reservedSlots = 0;
    private boolean initialized = false;

    public RollingCounter() {
        this(0);
    }

    public RollingCounter(int minReservedChars) {
        this.reservedSlots = minReservedChars;
    }

    /**
     * Measures constant layout width for `text` (honoring `reservedSlots` minimum so 99 -> 100 never shifts card width).
     */
    public float width(FontRenderer font, String text, float scale) {
        if (text == null) return 0f;
        int len = Math.max(text.length(), reservedSlots);
        if (text.length() > reservedSlots) {
            reservedSlots = text.length(); // High-water mark prevents 100 -> 99 -> 100 boundary jitter
        }
        float actualW = font.width(text, scale);
        int extraDigits = Math.max(0, len - text.length());
        return actualW + extraDigits * font.digitAdvance(scale);
    }

    public void resetLatch() {
        reservedSlots = 0;
    }

    /**
     * Draws `text` with smooth per-digit vertical rolling transitions inside scissored glyph bounds.
     */
    public float draw(FontRenderer font, String text, float x, float y, float scale, int color, float speed) {
        if (text == null || text.isEmpty()) return 0f;
        double numericNow = extractNumber(text);
        int dir = (!Double.isNaN(lastNumeric) && !Double.isNaN(numericNow) && numericNow < lastNumeric) ? -1 : 1;
        if (!Double.isNaN(numericNow)) lastNumeric = numericNow;

        int n = Math.min(text.length(), MAX_SLOTS);
        float dt = Time.dt();

        // Align from the right so ones/tens/hundreds places stay matched across length changes
        if (!initialized) {
            for (int i = 0; i < MAX_SLOTS; i++) {
                prevChars[i] = ' ';
                currChars[i] = ' ';
                progress[i] = 1f;
                direction[i] = 1;
            }
            for (int i = 0; i < n; i++) {
                int slot = MAX_SLOTS - n + i;
                currChars[slot] = text.charAt(i);
                prevChars[slot] = text.charAt(i);
            }
            initialized = true;
        } else {
            for (int slot = 0; slot < MAX_SLOTS; slot++) {
                int idx = slot - (MAX_SLOTS - n);
                char target = (idx >= 0 && idx < n) ? text.charAt(idx) : ' ';
                if (currChars[slot] != target) {
                    prevChars[slot] = currChars[slot];
                    currChars[slot] = target;
                    progress[slot] = 0f;
                    direction[slot] = dir;
                } else if (progress[slot] < 1f) {
                    progress[slot] = Math.min(1f, progress[slot] + dt * speed);
                }
            }
        }

        float lineH = font.height(scale);
        float totalW = width(font, text, scale);
        float actualW = font.width(text, scale);
        // Right-align inside reserved width so leading digit expansion grows cleanly inside reserved space
        float cursorX = x + (totalW - actualW);

        Renderer.pushScissor(x - 1f, y - 1f, totalW + 2f, lineH + 3f);
        for (int i = 0; i < n; i++) {
            int slot = MAX_SLOTS - n + i;
            char curr = currChars[slot];
            char prev = prevChars[slot];
            float p = Maths.easeOutCubic(progress[slot]);
            String cs = String.valueOf(curr);
            float cw = (curr >= '0' && curr <= '9') ? font.digitAdvance(scale) : font.width(cs, scale);

            boolean bothDigits = (curr >= '0' && curr <= '9') && (prev >= '0' && prev <= '9' || prev == ' ');
            if (p < 0.995f && bothDigits && prev != curr) {
                float d = direction[slot];
                float oldY = y - d * p * lineH * 0.92f;
                float newY = y + d * (1f - p) * lineH * 0.92f;
                if (prev != ' ') {
                    font.draw(String.valueOf(prev), cursorX, oldY, scale, Color.mulAlpha(color, 1f - p));
                }
                font.draw(cs, cursorX, newY, scale, Color.mulAlpha(color, p));
            } else {
                font.draw(cs, cursorX, y, scale, color);
            }
            cursorX += cw;
        }
        Renderer.popScissor();
        return totalW;
    }

    private static double extractNumber(String s) {
        int start = -1;
        int end = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= '0' && c <= '9') || (c == '-' && start == -1) || (c == '.' && start != -1)) {
                if (start == -1) start = i;
                end = i + 1;
            } else if (start != -1) {
                break;
            }
        }
        if (start != -1 && end > start) {
            try {
                return Double.parseDouble(s.substring(start, end));
            } catch (NumberFormatException ignored) {}
        }
        return Double.NaN;
    }
}

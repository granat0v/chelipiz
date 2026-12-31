package zombie.client.module.impl.visual;
import zombie.client.module.Category;

import zombie.client.render.fx.FxEvents;
import zombie.client.render.fx.Render2D;
import zombie.client.render.font.Icons;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.fxutil.ColorUtil;
import zombie.client.module.setting.StringSetting;
import zombie.client.fxutil.Easing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.GameMode;

/**
 * A clean vector crosshair instead of the pixel one: cross, dot, circle or chevrons, a gap that opens while
 * moving and after a swing, an attack-cooldown arc and a hit marker. Turns red over an entity you can hit.
 */
public final class Crosshair extends VisualModule implements FxEvents.Listener {
    private static Crosshair instance;

    /** Size of the custom pattern grid. */
    public static final int GRID = 15;

    private final ModeSetting style = add(new ModeSetting("Style", "Cross", "Cross", "Dot", "Circle", "Chevrons",
            "Cross + dot", "Custom")
            .describe("Custom: your own pixel crosshair, drawn in the editor"));
    private final ActionSetting editor = add(new ActionSetting("Open editor", Icons.CROSSHAIR,
            () -> mc.execute(() -> mc.setScreen(new zombie.client.ui.menu.CrosshairEditor(mc.currentScreen, this))))
            .describe("Opens the pixel editor for the custom crosshair")
            .visibleWhen(() -> style.is("Custom")));
    private final StringSetting pattern = add(new StringSetting("Pattern", DEFAULT_PATTERN)
            .visibleWhen(() -> false));
    private final NumberSetting pixel = add(new NumberSetting("Pixel size", 1.5, 0.5, 4, 0.25).suffix("px")
            .visibleWhen(() -> style.is("Custom")));
    private final NumberSetting length = add(new NumberSetting("Length", 5, 1, 14, 0.5).suffix("px")
            .visibleWhen(() -> !style.is("Dot")));
    private final NumberSetting gap = add(new NumberSetting("Gap", 3, 0, 10, 0.5).suffix("px")
            .visibleWhen(() -> !style.is("Dot")));
    private final NumberSetting thickness = add(new NumberSetting("Thickness", 1.5, 0.5, 4, 0.25).suffix("px"));
    private final BoolSetting animations = add(new BoolSetting("Animations", true)
            .describe("Off: the crosshair never moves or fades, only the colour changes instantly"));
    private final BoolSetting dynamic = add(new BoolSetting("Dynamic gap", true)
            .describe("The gap opens while you move, jump and swing"));
    private final BoolSetting outline = add(new BoolSetting("Outline", true)
            .describe("A dark edge so it reads on snow and sky"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true)
            .describe("A soft breathing halo under the crosshair; its outer edge dissolves into pale haze"));
    private final NumberSetting glowSize = add(new NumberSetting("Glow size", 13, 6, 26, 0.5).suffix("px")
            .describe("How wide the halo spreads")
            .visibleWhen(() -> glow.isEnabled()));
    private final BoolSetting cooldown = add(new BoolSetting("Cooldown circle", false)
            .describe("A ring around the crosshair that fills as the attack charges"));
    private final BoolSetting circleStyleRing = add(new BoolSetting("Circle", true)
            .describe("The ring of the Circle style; off leaves only its dot")
            .visibleWhen(() -> style.is("Circle")));
    private final BoolSetting hitMarker = add(new BoolSetting("Hit marker", true));
    private final BoolSetting targetColor = add(new BoolSetting("Red on target", true)
            .describe("Tints the crosshair when it is over an entity in reach"));
    private final BoolSetting inThirdPerson = add(new BoolSetting("In third person", false)
            .describe("Keep the crosshair in the F5 views too"));

    private static final String DEFAULT_PATTERN;

    static {
        // a small plus with a gap
        boolean[] p = new boolean[GRID * GRID];
        int c = GRID / 2;
        for (int k = 2; k <= 5; k++) {
            p[c * GRID + c - k] = true;
            p[c * GRID + c + k] = true;
            p[(c - k) * GRID + c] = true;
            p[(c + k) * GRID + c] = true;
        }
        p[c * GRID + c] = true;
        DEFAULT_PATTERN = encode(p);
    }

    private float spread;
    private int shownColour;
    private long hitTime;
    private long lastFrame;

    public Crosshair() {
        super("Crosshair", "A clean customisable crosshair with a cooldown arc and hit marker", Category.VISUALS);
        instance = this;
        FxEvents.register(this);
    }

    private static String encode(boolean[] cells) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cells.length; i += 4) {
            int v = 0;
            for (int k = 0; k < 4 && i + k < cells.length; k++) {
                if (cells[i + k]) {
                    v |= 1 << k;
                }
            }
            sb.append(Character.forDigit(v, 16));
        }
        return sb.toString();
    }

    /** The custom pattern (a copy), row by row. */
    public boolean[] pattern() {
        boolean[] cells = new boolean[GRID * GRID];
        String s = pattern.get();
        for (int i = 0; i < cells.length; i++) {
            int idx = i / 4;
            if (idx < s.length()) {
                int v = Character.digit(s.charAt(idx), 16);
                cells[i] = v > 0 && (v & (1 << (i % 4))) != 0;
            }
        }
        return cells;
    }

    public void setPattern(boolean[] cells) {
        pattern.set(encode(cells));
    }

    /** Draws a pattern centred on (cx, cy): the dark outline of all cells first, then the cells. */
    public void drawPattern(float cx, float cy, boolean[] cells, int colour, boolean outlined) {
        float ps = zombie.client.render.AquaRenderer.scaleNow();
        float px = Math.max(1, Math.round(pixel.getFloat() * ps)) / ps;
        // the grid starts on a device pixel corner
        cx = Math.round((cx - GRID / 2f * px) * ps) / ps + GRID / 2f * px;
        cy = Math.round((cy - GRID / 2f * px) * ps) / ps + GRID / 2f * px;
        float half = GRID / 2f;
        if (outlined) {
            for (int j = 0; j < GRID; j++) {
                for (int i = 0; i < GRID; i++) {
                    if (cells[j * GRID + i]) {
                        Render2D.rect(cx + (i - half) * px - 1f / ps, cy + (j - half) * px - 1f / ps,
                                px + 2f / ps, px + 2f / ps, 0x99000000);
                    }
                }
            }
        }
        for (int j = 0; j < GRID; j++) {
            for (int i = 0; i < GRID; i++) {
                if (cells[j * GRID + i]) {
                    Render2D.rect(cx + (i - half) * px, cy + (j - half) * px, px, px, colour);
                }
            }
        }
    }

    public static Crosshair active() {
        Crosshair self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled() && hitMarker.isEnabled();
    }

    @Override
    public void onAttack(Entity target) {
        hitTime = System.currentTimeMillis();
    }

    @Override
    public boolean fxActive() {
        return false;
    }

    @Override
    public boolean overlayActive() {
        if (!isEnabled() || mc.player == null || mc.options.hudHidden || mc.interactionManager == null) {
            return false;
        }
        if (mc.interactionManager.getCurrentGameMode() == GameMode.SPECTATOR) {
            return false;
        }
        return mc.options.getPerspective().isFirstPerson() || inThirdPerson.isEnabled();
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1.0e9f);
        lastFrame = now;
        // everything is laid out in whole device pixels, so lines are never smeared over two pixel rows
        float ps = zombie.client.render.AquaRenderer.scaleNow();
        int centrePx = (int) Math.floor(width * ps / 2f);
        int centrePy = (int) Math.floor(height * ps / 2f);
        float cool = mc.player.getAttackCooldownProgress(0f);
        // dynamic gap: movement speed + falling + the swing
        float want = 0f;
        boolean anim = animations.isEnabled();
        if (dynamic.isEnabled() && anim) {
            double vx = mc.player.getVelocity().x;
            double vz = mc.player.getVelocity().z;
            want += (float) Math.min(1.0, Math.sqrt(vx * vx + vz * vz) * 4.0) * 3f;
            want += mc.player.isOnGround() ? 0f : 2.5f;
            want += (1f - cool) * 3f;
        }
        spread = anim ? spread + (want - spread) * (1f - (float) Math.exp(-dt * 26f)) : 0f;
        boolean onTarget = targetColor.isEnabled() && mc.targetedEntity instanceof LivingEntity living
                && living.isAlive();
        int goal = onTarget ? 0xFFFF4D5E : colorA();
        shownColour = anim && shownColour != 0
                ? ColorUtil.lerp(shownColour, goal, 1f - (float) Math.exp(-dt * 30f)) : goal;
        int main = shownColour;
        int edge = 0x99000000;
        float th = thickness.getFloat();
        float len = length.getFloat();
        float g = gap.getFloat() + spread;
        boolean out = outline.isEnabled();
        int thPx = Math.max(1, Math.round(th * ps));
        // the centre of the crosshair: a pixel centre for odd widths, a pixel corner for even ones
        float cx = (centrePx + ((thPx & 1) == 1 ? 0.5f : 0f)) / ps;
        float cy = (centrePy + ((thPx & 1) == 1 ? 0.5f : 0f)) / ps;

        if (glow.isEnabled()) {
            drawGlow(cx, cy, main, now, anim);
        }

        switch (style.get()) {
            case "Dot" -> dot(cx, cy, th * 1.4f, main, out);
            case "Custom" -> {
                drawPattern(cx, cy, pattern(), main, out);
            }
            case "Circle" -> {
                float r = g + len * 0.5f;
                if (circleStyleRing.isEnabled()) {
                    if (out) {
                        Render2D.circleStroke(cx, cy, r, th + 1.5f, edge);
                    }
                    Render2D.circleStroke(cx, cy, r, th, main);
                }
                dot(cx, cy, th * 0.8f, main, out);
            }
            case "Chevrons" -> {
                for (int i = 0; i < 4; i++) {
                    double a = Math.PI / 4 + i * Math.PI / 2;
                    float dx = (float) Math.cos(a);
                    float dy = (float) Math.sin(a);
                    float tipX = cx + dx * g;
                    float tipY = cy + dy * g;
                    float bx = cx + dx * (g + len);
                    float by = cy + dy * (g + len);
                    float px = -dy * len * 0.55f;
                    float py = dx * len * 0.55f;
                    if (out) {
                        Render2D.line(bx + px, by + py, tipX, tipY, th + 1.5f, edge);
                        Render2D.line(bx - px, by - py, tipX, tipY, th + 1.5f, edge);
                    }
                    Render2D.line(bx + px, by + py, tipX, tipY, th, main);
                    Render2D.line(bx - px, by - py, tipX, tipY, th, main);
                }
            }
            default -> {
                crispCross(centrePx, centrePy, ps, thPx, Math.max(1, Math.round(len * ps)),
                        Math.max(0, Math.round(g * ps)), main, out, style.is("Cross + dot"));
            }
        }

        if (cooldown.isEnabled() && cool < 1f) {
            float r = g + (style.is("Dot") ? 6f : len) + 4f;
            float from = (float) (-Math.PI / 2);
            Render2D.arc(cx, cy, r, from, from + (float) (Math.PI * 2), 2f, 0x40000000);
            Render2D.arc(cx, cy, r, from, from + (float) (Math.PI * 2 * cool), 2f, colorB());
        }

        if (hitMarker.isEnabled()) {
            float t = (System.currentTimeMillis() - hitTime) / 260f;
            if (t < 1f) {
                float a = anim ? 1f - Easing.outCubic(t) : 1f;
                float r0 = 5f + (anim ? 3f * Easing.outCubic(t) : 0f);
                float r1 = r0 + 5f;
                int c = alpha(0xFFFFFFFF, a);
                for (int i = 0; i < 4; i++) {
                    double ang = Math.PI / 4 + i * Math.PI / 2;
                    float dx = (float) Math.cos(ang);
                    float dy = (float) Math.sin(ang);
                    if (out) {
                        Render2D.line(cx + dx * r0, cy + dy * r0, cx + dx * r1, cy + dy * r1, 3.2f, alpha(edge, a));
                    }
                    Render2D.line(cx + dx * r0, cy + dy * r0, cx + dx * r1, cy + dy * r1, 1.8f, c);
                }
            }
        }
    }

    /**
     * The cross out of pixel-exact rectangles: {@code t} wide, {@code l} long, {@code g} from the centre block, all
     * in device pixels. The outline is a one-pixel frame drawn under all arms first, so arms never cover it.
     */
    private static void crispCross(int cxp, int cyp, float ps, int t, int l, int g, int color, boolean outline,
                                   boolean dot) {
        int lo = -((t - 1) / 2);
        int hi = lo + t; // exclusive
        int[][] arms = {
                {cxp + lo, cyp + lo - g - l, t, l},      // up
                {cxp + lo, cyp + hi + g, t, l},          // down
                {cxp + lo - g - l, cyp + lo, l, t},      // left
                {cxp + hi + g, cyp + lo, l, t},          // right
        };
        int[] centre = {cxp + lo, cyp + lo, t, t};
        if (outline) {
            for (int[] a : arms) {
                pxRect(a[0] - 1, a[1] - 1, a[2] + 2, a[3] + 2, ps, 0x99000000);
            }
            if (dot) {
                pxRect(centre[0] - 1, centre[1] - 1, centre[2] + 2, centre[3] + 2, ps, 0x99000000);
            }
        }
        for (int[] a : arms) {
            pxRect(a[0], a[1], a[2], a[3], ps, color);
        }
        if (dot) {
            pxRect(centre[0], centre[1], centre[2], centre[3], ps, color);
        }
    }

    private static void pxRect(int x, int y, int w, int h, float ps, int color) {
        Render2D.rect(x / ps, y / ps, w / ps, h / ps, color);
    }

    private static void arm(float x1, float y1, float x2, float y2, float th, int color, boolean outline) {
        if (outline) {
            float ex = Math.signum(x2 - x1) * 0.75f;
            float ey = Math.signum(y2 - y1) * 0.75f;
            Render2D.line(x1 - ex, y1 - ey, x2 + ex, y2 + ey, th + 1.5f, 0x99000000);
        }
        Render2D.line(x1, y1, x2, y2, th, color);
    }

    /**
     * The breathing halo: an accent glow sitting under a wider, paler fog layer, so the light
     * dissolves into haze at the boundary instead of ending in a hard neon edge. It swells a
     * little with the dynamic gap and pulses slowly; with animations off it just sits there.
     */
    private void drawGlow(float cx, float cy, int main, long nowNs, boolean anim) {
        float t = nowNs / 1.0e9f;
        float pulse = anim ? 0.5f + 0.5f * (float) Math.sin(t * 2.1f) : 0.5f;
        float swell = 1.0f + (anim ? 0.09f * (float) Math.sin(t * 2.1f + 1.1f) : 0.0f) + spread * 0.05f;
        float r = Math.max(3.0f, glowSize.getFloat() * 0.66f * swell + 2.5f);
        float k = 0.72f + 0.5f * pulse;
        // Layered soft halo: the colour melts from the crosshair colour in the middle
        // into pale fog colour at the edge, so the glow dissolves instead of ending hard.
        int layers = 14;
        for (int i = layers; i >= 1; i--) {
            float frac = i / (float) layers;
            float rad = r * (0.35f + 0.65f * frac);
            int col = ColorUtil.lerp(main, 0xFFE9F5F0, frac * frac);
            float a = 0.34f * k * (1.0f - frac) * (1.0f - frac);
            if (a > 0.003f) {
                Render2D.circle(cx, cy, rad, alpha(col, a));
            }
        }
    }

    private static void dot(float cx, float cy, float r, int color, boolean outline) {
        if (outline) {
            Render2D.circle(cx, cy, r + 0.75f, 0x99000000);
        }
        Render2D.circle(cx, cy, r, color);
    }
}

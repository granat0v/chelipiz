package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
import net.minecraft.entity.LivingEntity;

import java.time.LocalTime;
import java.util.Locale;

/**
 * Pill at the top of the screen. At rest it carries the logo, the wordmark and a few quiet readouts;
 * module toggles, warnings and the current combat target take it over for a moment. The pill
 * resizes on a spring, the previous content fades out while the next one fades in.
 */
public final class IslandElement extends HudElement {
    private static final String WORDMARK = "Aquamarine";
    private static final float LOGO_SIZE = 16f;
    private static final float WORDMARK_SIZE = 11.5f;
    private static final float LOGO_GAP = 6f;
    private static final float TOGGLE_TIME = 2.2f;
    private static final float WARNING_TIME = 3.4f;
    private static final float TARGET_TIME = 4.5f;

    private enum Kind { IDLE, TOGGLE, WARNING, TARGET }

    private final Spring w = new Spring(Float.NaN, 320f, 25f);
    private final Spring h = new Spring(Float.NaN, 320f, 25f);
    private final Anim switchKnob = new Anim(0f, 12f);
    private final Anim healthBar = new Anim(1f, 12f);
    private final Anim healthTrail = new Anim(1f, 2.6f);
    private final Odometer fps = new Odometer();
    private final Odometer clock = new Odometer();
    private final Odometer worldClock = new Odometer();
    private final Odometer health = new Odometer();

    private float time;
    private Kind kind = Kind.IDLE;
    private Kind previous;
    private float switchTime = 1f;

    private Module toggleModule;
    private boolean toggleOn;
    private float toggleUntil = -1f;

    private int warnIcon = Icons.WARNING;
    private String warnTitle = "";
    private String warnDetail = "";
    private float warnUntil = -1f;

    private LivingEntity target;
    private String targetName = "";
    private float targetUntil = -1f;

    public IslandElement() {
        super("island", "Остров", Icons.SPARKLES, 0.5f, 0f);
    }

    // ------------------------------------------------------------------ events

    public void showToggle(Module module, boolean on) {
        if (toggleModule != module || time > toggleUntil) {
            switchKnob.snap(on ? 0f : 1f);
        }
        toggleModule = module;
        toggleOn = on;
        toggleUntil = time + TOGGLE_TIME;
    }

    public void showWarning(int icon, String title, String detail) {
        warnIcon = icon;
        warnTitle = title;
        warnDetail = detail;
        warnUntil = time + WARNING_TIME;
    }

    public void showTarget(LivingEntity entity) {
        if (entity != target) {
            target = entity;
            targetName = entity.getName().getString();
            float ratio = ratio(entity);
            healthBar.snap(ratio);
            healthTrail.snap(ratio);
        }
        targetUntil = time + TARGET_TIME;
    }

    private static float ratio(LivingEntity entity) {
        return Easing.clamp01(entity.getHealth() / Math.max(1f, entity.getMaxHealth()));
    }

    // ------------------------------------------------------------------ layout

    private Kind resolve() {
        if (time < warnUntil) {
            return Kind.WARNING;
        }
        if (time < toggleUntil && toggleModule != null) {
            return Kind.TOGGLE;
        }
        if (target != null && time < targetUntil && target.isAlive() && !target.isRemoved()) {
            return Kind.TARGET;
        }
        return Kind.IDLE;
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return true;
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        time += dt;
        Kind next = resolve();
        if (next != kind) {
            previous = kind;
            kind = next;
            switchTime = 0f;
        }
        switchTime += dt;
        if (target != null && (!target.isAlive() || target.isRemoved()) && kind != Kind.TARGET) {
            target = null;
        }

        float tw = contentWidth(kind, frame);
        float th = contentHeight(kind);
        if (Float.isNaN(w.get())) {
            w.snap(tw);
            h.snap(th);
        }
        w.target(tw);
        h.target(th);
        width = Math.max(20f, w.update(dt));
        height = Math.max(16f, h.update(dt));

        switchKnob.update(dt, toggleOn ? 1f : 0f);
        if (target != null) {
            float r = ratio(target);
            healthBar.update(dt, r);
            if (r > healthTrail.get()) {
                healthTrail.snap(r);
            }
            healthTrail.update(dt, r);
        }
    }

    private float contentHeight(Kind k) {
        return switch (k) {
            case IDLE -> 36f;
            case TOGGLE, WARNING -> 40f;
            case TARGET -> 44f;
        };
    }

    private float contentWidth(Kind k, HudFrame frame) {
        return switch (k) {
            case IDLE -> idleWidth(frame);
            case TOGGLE -> {
                String name = toggleModule == null ? "" : toggleModule.name();
                float text = Math.max(Fonts.TEXT_BOLD.width(name, 10.5f), Fonts.TEXT.width("Выключен", 8.5f));
                yield 7f + 26f + 10f + text + 18f + 26f + 14f;
            }
            case WARNING -> {
                float text = Math.max(Fonts.TEXT_BOLD.width(warnTitle, 10.5f), Fonts.TEXT.width(warnDetail, 8.5f));
                yield 7f + 26f + 10f + text + 18f;
            }
            case TARGET -> {
                float text = Math.max(Fonts.TEXT_BOLD.width(targetName, 10.5f), 92f);
                yield 7f + 30f + 10f + text + 14f + healthWidth() + 16f;
            }
        };
    }

    private float healthWidth() {
        return Fonts.TEXT_BOLD.digitAdvance() * 10.5f / Fonts.TEXT_BOLD.base() * 3f
                + Fonts.TEXT_BOLD.width(".", 10.5f) + 4f + 9f;
    }

    // ---------------------------------------------------------------- idle readouts

    private float wordmarkWidth() {
        return LOGO_SIZE + LOGO_GAP + Fonts.TEXT_BOLD.width(WORDMARK, WORDMARK_SIZE);
    }

    private float digits(SdfFont font, float size, int count) {
        return font.digitAdvance() * size / font.base() * count;
    }

    private float idleWidth(HudFrame frame) {
        float extras = 0f;
        int n = 0;
        if (frame.settings.island.has("FPS")) {
            extras += fpsWidth();
            n++;
        }
        if (frame.settings.island.has("Часы")) {
            extras += clockWidth();
            n++;
        }
        if (frame.settings.island.has("Время мира")) {
            extras += 13f + clockWidth();
            n++;
        }
        float base = 18f + wordmarkWidth() + 18f;
        return n == 0 ? base : base + 14f + 3f + 14f + extras + (n - 1) * 15f;
    }

    private float fpsWidth() {
        return digits(Fonts.TEXT_BOLD, 10f, 3) + 3f + Fonts.TEXT.width("fps", 8.5f);
    }

    private float clockWidth() {
        return digits(Fonts.TEXT_BOLD, 10f, 4) + Fonts.TEXT_BOLD.width(":", 10f);
    }

    // ------------------------------------------------------------------ render

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float r = height * 0.5f;
        Shape pill = Shape.rect(x, y, width, height, r);
        frame.panel(c, pill);

        float in = Easing.outCubic(Easing.clamp01((switchTime - 0.06f) * 5f));
        float out = 1f - Easing.clamp01(switchTime * 6f);
        c.pushClip(x, y, width, height);
        if (previous != null && out > 0.001f) {
            c.pushAlpha(out);
            drawContent(c, frame, previous, x, y, -4f * (1f - out));
            c.popAlpha();
        }
        c.pushAlpha(previous == null ? 1f : in);
        drawContent(c, frame, kind, x, y, previous == null ? 0f : 5f * (1f - in));
        c.popAlpha();
        c.popClip();
    }

    private void drawContent(Canvas c, HudFrame frame, Kind k, float x, float y, float lift) {
        float cy = y + height * 0.5f + lift;
        float cw = contentWidth(k, frame);
        float left = x + (width - cw) * 0.5f;
        switch (k) {
            case IDLE -> drawIdle(c, frame, left, cy);
            case TOGGLE -> drawToggle(c, left, cy);
            case WARNING -> drawWarning(c, left, cy);
            case TARGET -> drawTarget(c, frame, left, cy);
        }
    }

    private void drawIdle(Canvas c, HudFrame frame, float left, float cy) {
        // the only gradient of the client: logo and wordmark share one soft sweep between the two accents
        float wx = left + 18f;
        float ww = wordmarkWidth();
        c.beginGradient(wx, cy - 6f, wx + ww, cy + 6f, Theme.ACCENT_2);
        c.icon(Icons.LOGO, wx + LOGO_SIZE * 0.5f, cy, LOGO_SIZE, Theme.accent);
        c.text(Fonts.TEXT_BOLD, WORDMARK, wx + LOGO_SIZE + LOGO_GAP, cy, WORDMARK_SIZE, Theme.accent);
        c.endGradient();

        float px = wx + ww;
        boolean any = false;
        if (frame.settings.island.has("FPS")) {
            px = gap(c, px, cy, any);
            any = true;
            float numW = digits(Fonts.TEXT_BOLD, 10f, 3);
            fps.draw(c, Fonts.TEXT_BOLD, String.valueOf(frame.client.getCurrentFps()), px + numW, cy, 10f, Theme.TEXT, frame.dt);
            c.text(Fonts.TEXT, "fps", px + numW + 3f, cy, 8.5f, Theme.TEXT_FAINT);
            px += fpsWidth();
        }
        if (frame.settings.island.has("Часы")) {
            px = gap(c, px, cy, any);
            any = true;
            LocalTime now = LocalTime.now();
            String text = String.format(Locale.ROOT, "%02d:%02d", now.getHour(), now.getMinute());
            clock.draw(c, Fonts.TEXT_BOLD, text, px + clockWidth(), cy, 10f, Theme.TEXT, frame.dt);
            px += clockWidth();
        }
        if (frame.settings.island.has("Время мира") && frame.client.world != null) {
            px = gap(c, px, cy, any);
            long day = Math.floorMod(frame.client.world.getTimeOfDay() + 6000L, 24000L);
            boolean night = day < 6000L || day >= 19000L;
            c.icon(night ? Icons.MOON : Icons.SUN, px + 5f, cy, 10f, Theme.TEXT_DIM);
            String text = String.format(Locale.ROOT, "%02d:%02d", day / 1000L, day % 1000L * 60L / 1000L);
            worldClock.draw(c, Fonts.TEXT_BOLD, text, px + 13f + clockWidth(), cy, 10f, Theme.TEXT, frame.dt);
        }
    }

    /**
     * Space before a readout. The first one gets a wider gap from the wordmark, all of them
     * a faint dot.
     */
    private float gap(Canvas c, float px, float cy, boolean any) {
        if (!any) {
            c.circle(px + 14f + 1.5f, cy, 1.4f, Theme.TEXT_FAINT);
            return px + 14f + 3f + 14f;
        }
        c.circle(px + 7.5f, cy, 1.1f, Theme.TEXT_FAINT);
        return px + 15f;
    }

    private void drawToggle(Canvas c, float left, float cy) {
        if (toggleModule == null) {
            return;
        }
        float k = switchKnob.get();
        float cx = left + 7f + 13f;
        Category category = toggleModule.category();
        c.circle(cx, cy, 13f, Colors.lerp(Theme.CONTROL, Theme.accent, k));
        c.icon(category.icon(), cx, cy, 12f, Colors.lerp(Theme.TEXT_DIM, Theme.ON_ACCENT, k));

        float tx = left + 7f + 26f + 10f;
        c.text(Fonts.TEXT_BOLD, toggleModule.name(), tx, cy - 6f, 10.5f, Theme.TEXT);
        c.text(Fonts.TEXT, toggleOn ? "Включён" : "Выключен", tx, cy + 7f, 8.5f, toggleOn ? Theme.accent : Theme.TEXT_DIM);

        float sw = 26f;
        float sh = 14f;
        float sx = left + contentWidth(Kind.TOGGLE, null) - 14f - sw;
        c.rect(sx, cy - sh * 0.5f, sw, sh, sh * 0.5f, Colors.lerp(Theme.CONTROL, Theme.accent, k));
        float kx = sx + sh * 0.5f + k * (sw - sh);
        // the knob stretches while it travels, like a drop pulled across the track
        float stretch = (float) Math.sin(Math.PI * Easing.clamp01(k)) * 4f;
        c.rect(kx - 5f - stretch * 0.5f, cy - 5f, 10f + stretch, 10f, 5f, Colors.lerp(Theme.TEXT_DIM, Theme.KNOB, k));
    }

    private void drawWarning(Canvas c, float left, float cy) {
        float cx = left + 7f + 13f;
        c.circle(cx, cy, 13f, Colors.alpha(Theme.WARN, 0.18f));
        c.icon(warnIcon, cx, cy, 12f, Theme.WARN);
        float tx = left + 7f + 26f + 10f;
        c.text(Fonts.TEXT_BOLD, warnTitle, tx, cy - 6f, 10.5f, Theme.TEXT);
        c.text(Fonts.TEXT, warnDetail, tx, cy + 7f, 8.5f, Theme.TEXT_DIM);
    }

    private void drawTarget(Canvas c, HudFrame frame, float left, float cy) {
        float cx = left + 7f + 15f;
        c.circle(cx, cy, 15f, Theme.SURFACE_ACTIVE);
        String initial = targetName.isEmpty() ? "?" : targetName.substring(0, targetName.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
        c.textCentered(Fonts.DISPLAY, initial, cx, cy, 12f, Theme.TEXT);

        float tx = left + 7f + 30f + 10f;
        c.text(Fonts.TEXT_BOLD, targetName, tx, cy - 6.5f, 10.5f, Theme.TEXT);
        float barW = Math.max(Fonts.TEXT_BOLD.width(targetName, 10.5f), 92f);
        float barY = cy + 6f;
        float ratio = healthBar.get();
        int color = ratio < 0.3f ? Theme.WARN : Theme.accent;
        c.rect(tx, barY, barW, 4f, 2f, Theme.CONTROL);
        c.rect(tx, barY, Math.max(4f, barW * healthTrail.get()), 4f, 2f, Colors.alpha(Theme.TEXT, 0.35f));
        c.rect(tx, barY, Math.max(4f, barW * ratio), 4f, 2f, color);

        float value = target == null ? 0f : target.getHealth();
        String text = String.format(Locale.ROOT, "%.1f", value);
        float right = tx + barW + 14f + healthWidth() - 13f;
        health.draw(c, Fonts.TEXT_BOLD, text, right, cy, 10.5f, Theme.TEXT, frame.dt);
        c.icon(Icons.HEART, right + 8f, cy, 10f, color);
    }
}

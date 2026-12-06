package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.hud.Readouts;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Switch;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
import net.minecraft.entity.LivingEntity;

import java.util.List;
import java.util.Locale;

/**
 * Pill at the top of the screen. At rest it carries the logo and the wordmark, centered; module
 * toggles, warnings and the current combat target take it over for a moment. Optional readouts
 * hang below in a shorter second row joined to the pill by rounded fillets. The pill
 * resizes on a spring, the previous content fades out while the next one fades in.
 */
public final class IslandElement extends HudElement implements HudManager.Ticking {
    private static final String WORDMARK = "Aquamarine";
    private static final float LOGO_SIZE = 16f;
    private static final float WORDMARK_SIZE = 10f;
    private static final float LOGO_GAP = 7f;
    private static final float ROW_H = 22f;
    private static final float DIVIDER = 7f;
    private static final float FILLET = 8f;
    private static final float TOGGLE_TIME = 2.2f;
    private static final float WARNING_TIME = 3.4f;
    private static final float TARGET_TIME = 4.5f;

    private enum Kind { IDLE, TOGGLE, WARNING, TARGET }

    private final Spring w = new Spring(Float.NaN, 320f, 25f);
    private final Spring h = new Spring(Float.NaN, 320f, 25f);
    private final Anim switchKnob = new Anim(0f, 12f);
    private final Anim healthBar = new Anim(1f, 12f);
    private final Anim healthTrail = new Anim(1f, 2.6f);
    private final Odometer health = new Odometer();
    private final Readouts readouts = new Readouts();
    private final Anim rowW = new Anim(-1f, 12f);
    private final Anim rowPresence = new Anim(0f, 9f);
    private final Anim split = new Anim(0f, 12f);
    private static final float SPLIT_GAP = 5f;

    private final MultiSetting row = add(new MultiSetting("Строка снизу", Readouts.OPTIONS, "FPS", "Часы"));
    private final BoolSetting wordmark = add(new BoolSetting("Надпись Aquamarine", true));
    private final NumberSetting flow = add(new NumberSetting("Скорость перелива", 1, 0, 3, 0.25, "x"));
    private List<Readouts.Item> rowItems = List.of();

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
        views(false, VIEW_FULL);
    }

    /** Readouts shown in the row under the pill. */
    public MultiSetting rowSetting() {
        return row;
    }

    @Override
    public void tick(net.minecraft.client.MinecraftClient client) {
        readouts.tick(client);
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
        phase += dt * 0.11f * flow.get().floatValue();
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

        rowItems = readouts.collect(frame, row);
        readouts.update(rowItems, dt);
        float row = rowItems.isEmpty() ? 0f : readouts.rowWidth(rowItems, DIVIDER) + 22f;
        if (rowW.get() < 0f) {
            rowW.snap(row);
        }
        rowW.update(dt, row > 0f ? row : rowW.get());
        rowPresence.update(dt, rowItems.isEmpty() ? 0f : 1f);
        // the pill stays wider than the row under it, so the row always reads as hanging from it
        float tw = view() == View.SPLIT ? contentWidth(kind, frame)
                : Math.max(contentWidth(kind, frame), rowW.get() + FILLET * 2f + 20f);
        float th = contentHeight(kind);
        if (Float.isNaN(w.get())) {
            w.snap(tw);
            h.snap(th);
        }
        w.target(tw);
        h.target(th);
        width = Math.max(20f, w.update(dt));
        float gap = SPLIT_GAP * split.update(dt, view() == View.SPLIT ? 1f : 0f);
        height = Math.max(16f, h.update(dt)) + (ROW_H + gap) * rowPresence.get();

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
            case IDLE -> idleWidth();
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

    // ---------------------------------------------------------------- idle wordmark

    private float wordmarkWidth() {
        if (!wordmark.enabled()) {
            return LOGO_SIZE;
        }
        return LOGO_SIZE + LOGO_GAP + Fonts.BRAND.width(WORDMARK, WORDMARK_SIZE);
    }

    private float idleWidth() {
        return 20f + wordmarkWidth() + 20f;
    }

    // ------------------------------------------------------------------ render

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float topH = h.get();
        float r = topH * 0.5f;
        float vis = rowPresence.get();
        Shape shape = Shape.rect(x, y, width, topH, r);
        float rowH = ROW_H * vis;
        boolean apart = view() == View.SPLIT;
        float gap = SPLIT_GAP * split.get() * vis;
        float bw = apart ? rowW.get() : Math.min(rowW.get(), width - FILLET * 2f - 6f);
        float bx = x + (width - bw) * 0.5f;
        if (apart && vis > 0.01f && bw > 4f) {
            // split view: the row is its own pill under the island
            Shape rowShape = Shape.rect(bx, y + topH + gap, bw, rowH, rowH * 0.5f);
            int shadow = Colors.alpha(Theme.SHADOW, 0.6f);
            c.shadow(shape, 18f, shadow, true);
            c.shadow(rowShape, 16f, shadow, true);
            frame.surface(c, shape);
            frame.surface(c, rowShape);
            c.stroke(shape, 1f, Theme.HAIRLINE);
            c.stroke(rowShape, 1f, Theme.HAIRLINE);
        } else if (vis > 0.01f && bw > 4f) {
            // the readout row hangs under the pill and grows out of it with plain rounded corners
            float rr = Math.min(ROW_H * 0.5f, rowH * 0.5f + r * 0.5f);
            shape = Shape.rect(bx, y + r, bw, topH - r + rowH).radii(0f, 0f, rr, rr)
                    .fillet(x, y, width, topH, r, FILLET * Math.min(1f, vis * 1.5f));
        }
        if (!apart || vis <= 0.01f || bw <= 4f) {
            frame.panel(c, shape);
        }

        float in = Easing.outCubic(Easing.clamp01((switchTime - 0.06f) * 5f));
        float out = 1f - Easing.clamp01(switchTime * 6f);
        c.pushClip(x, y, width, topH);
        if (previous != null && out > 0.001f) {
            c.pushAlpha(out);
            drawContent(c, frame, previous, x, y, -4f * (1f - out));
            c.popAlpha();
        }
        c.pushAlpha(previous == null ? 1f : in);
        drawContent(c, frame, kind, x, y, previous == null ? 0f : 5f * (1f - in));
        c.popAlpha();
        c.popClip();

        if (vis > 0.01f && !rowItems.isEmpty()) {
            c.pushClip(bx, y + topH + gap, bw, rowH + 1f);
            c.pushAlpha(Easing.clamp01(vis * 1.4f - 0.3f));
            float rw = readouts.rowWidth(rowItems, DIVIDER);
            float rowCy = y + topH + gap + ROW_H * 0.5f - 1.5f * (1f - split.get());
            readouts.drawRow(c, rowItems, x + (width - rw) * 0.5f, rowCy, DIVIDER, frame.dt);
            c.popAlpha();
            c.popClip();
        }
    }

    private void drawContent(Canvas c, HudFrame frame, Kind k, float x, float y, float lift) {
        float cy = y + h.get() * 0.5f + lift;
        float cw = contentWidth(k, frame);
        float left = x + (width - cw) * 0.5f;
        switch (k) {
            case IDLE -> drawIdle(c, frame, x, cy);
            case TOGGLE -> drawToggle(c, left, cy);
            case WARNING -> drawWarning(c, left, cy);
            case TARGET -> drawTarget(c, frame, left, cy);
        }
    }

    /**
     * Logo and wordmark, always centered on the pill. The only gradient of the client: both share
     * one wave between the two logo colors that slowly flows across them.
     */
    private float phase;

    private void drawIdle(Canvas c, HudFrame frame, float x, float cy) {
        float ww = wordmarkWidth();
        float wx = x + (width - ww) * 0.5f;
        c.beginGradientLoop(wx, cy - 8f, wx + Math.max(ww, 60f) * 1.25f, cy + 8f, Theme.ACCENT_2, phase);
        c.icon(Icons.LOGO, wx + LOGO_SIZE * 0.5f, cy, LOGO_SIZE, Theme.accent);
        if (wordmark.enabled()) {
            c.text(Fonts.BRAND, WORDMARK, wx + LOGO_SIZE + LOGO_GAP, cy + 0.5f, WORDMARK_SIZE, Theme.accent);
        }
        c.endGradient();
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

        float sw = 30f;
        float sh = 14f;
        float sx = left + contentWidth(Kind.TOGGLE, null) - 14f - sw;
        Switch.draw(c, sx, cy - sh * 0.5f, sw, sh, k, 0f);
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
        if (target instanceof net.minecraft.entity.player.PlayerEntity) {
            // the face is drawn by the game over this circle, see drawVanilla
        } else {
        String initial = targetName.isEmpty() ? "?" : targetName.substring(0, targetName.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
        c.textCentered(Fonts.DISPLAY, initial, cx, cy, 12f, Theme.TEXT);
        }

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

    @Override
    protected void drawVanilla(net.minecraft.client.gui.DrawContext context, HudFrame frame) {
        if (kind != Kind.TARGET || switchTime < 0.2f || !(target instanceof net.minecraft.entity.player.PlayerEntity player)) {
            return;
        }
        float left = (width - contentWidth(Kind.TARGET, frame)) * 0.5f;
        float cx = left + 7f + 15f;
        float cy = h.get() * 0.5f;
        float size = 18f;
        var skin = frame.client.getNetworkHandler() == null ? null
                : frame.client.getNetworkHandler().getPlayerListEntry(player.getUuid());
        var textures = skin != null ? skin.getSkinTextures()
                : net.minecraft.client.util.DefaultSkinHelper.getSkinTextures(player.getUuid());
        var m = context.getMatrices();
        m.pushMatrix();
        m.translate(cx - size * 0.5f, cy - size * 0.5f);
        m.scale(size / 16f, size / 16f);
        net.minecraft.client.gui.PlayerSkinDrawer.draw(context, textures, 0, 0, 16);
        m.popMatrix();
    }
}

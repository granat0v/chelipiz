package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Enabled modules as a stepped list. Neighbouring rows are smooth-unioned in the shader, so the list
 * reads as one liquid shape: steps between widths get rounded fillets, and a row that appears
 * grows out of its neighbour instead of popping in.
 */
public final class ModuleListElement extends HudElement {
    private static final float ROW = 15f;
    private static final float SIZE = 9f;
    private static final float PAD = 7f;
    private static final String[] SAMPLE = {"AttackAura", "Sprint", "ESP"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(80f, 14f);
    private final Anim neck = new Anim(6f, 11f);
    private final Anim cut = new Anim(0f, 11f);
    private final Anim edgeAlpha = new Anim(0f, 11f);
    private final Anim gap = new Anim(0f, 12f);

    private final BoolSetting suffix = add(new BoolSetting("Режим рядом с модулем", true));
    private final ModeSetting sortMode = add(new ModeSetting("Порядок", "По ширине", "По ширине", "По алфавиту"));
    private final BoolSetting bar = add(new BoolSetting("Акцентная метка", false));
    private final BoolSetting lower = add(new BoolSetting("Строчные буквы", false));
    private final MultiSetting hidden = add(new MultiSetting("Скрыть категории", categories()));

    private static List<String> categories() {
        List<String> names = new ArrayList<>();
        for (Category category : Category.values()) {
            if (category != Category.CLIENT) {
                names.add(category.title());
            }
        }
        return names;
    }

    public ModuleListElement() {
        super("modules", "ArrayList", Icons.LAYERS, 1f, 0f);
        views(true, VIEW_FULL);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !order.isEmpty();
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        boolean showSuffix = suffix.enabled();
        boolean any = false;
        for (Module module : ModuleManager.all()) {
            if (module.category() == Category.CLIENT) {
                continue;
            }
            boolean on = module.isEnabled() && module.isDrawn() && !hidden.has(module.category().title());
            if (on) {
                any = true;
            }
            Entry entry = entries.get(module);
            if (entry == null && !on) {
                continue;
            }
            if (entry == null) {
                entry = new Entry(module.name());
                entries.put(module, entry);
            }
            entry.name = lower.enabled() ? module.name().toLowerCase(java.util.Locale.ROOT) : module.name();
            entry.suffix = showSuffix ? module.suffix() : "";
            entry.wanted = on;
        }
        for (String sample : SAMPLE) {
            Entry entry = entries.computeIfAbsent(sample, k -> new Entry(sample));
            entry.wanted = frame.editing && !any;
        }

        order.clear();
        for (Map.Entry<Object, Entry> e : entries.entrySet()) {
            Entry entry = e.getValue();
            entry.presence.update(dt, entry.wanted ? 1f : 0f);
            if (entry.wanted || entry.presence.get() > 0.003f) {
                order.add(entry);
            }
        }
        if (sortMode.is("По алфавиту")) {
            order.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        } else {
            order.sort((a, b) -> Float.compare(b.fullWidth(), a.fullWidth()));
        }
        neck.update(dt, view() == View.FULL ? 6f : 0f);
        cut.update(dt, view() == View.SEMI ? 1f : 0f);
        edgeAlpha.update(dt, view() == View.SPLIT ? 1f : 0f);
        float g = gap.update(dt, switch (view()) {
            case FULL -> 0f;
            case SEMI -> 2f;
            case SPLIT -> 3f;
        });

        float offset = 0f;
        float maxW = 40f;
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            entry.offset.target(offset);
            if (entry.fresh) {
                entry.offset.snap(offset);
                entry.fresh = false;
            }
            entry.offset.update(dt);
            offset += (ROW + g) * p;
            maxW = Math.max(maxW, entry.fullWidth());
        }
        width = boxW.update(dt, maxW);
        height = Math.max(ROW, offset - g);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        // the visible rows in screen order, top to bottom
        rows.clear();
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.01f) {
                continue;
            }
            float w = entry.fullWidth() * (0.55f + 0.45f * p);
            float h = ROW * p;
            float rx = right ? x + width - w : x;
            float ry = bottom ? y + height - entry.offset.get() - h : y + entry.offset.get();
            rows.add(new float[]{rx, ry, w, h});
        }
        rows.sort((m, n) -> Float.compare(m[1], n[1]));
        float nk = neck.get();
        float sc = cut.get();
        float edge = edgeAlpha.get();
        for (int i = 0; i < rows.size(); i++) {
            float[] r = rows.get(i);
            float[] above = i > 0 ? rows.get(i - 1) : null;
            float[] below = i + 1 < rows.size() ? rows.get(i + 1) : null;
            boolean joinUp = nk > 0.05f && above != null && r[1] - (above[1] + above[3]) < 1f;
            boolean joinDown = nk > 0.05f && below != null && below[1] - (r[1] + r[3]) < 1f;
            float rr = Math.min(4.5f, r[3] * 0.5f);
            if (!joinUp && !joinDown) {
                drawRow(c, frame, r, rr, above == null, below == null, right, sc, edge);
                continue;
            }
            // whole view: the rows are one surface. Each row draws only its own band; where it meets a
            // neighbour the corners turn square (and a round fillet fills the inner step), so neither a
            // seam nor the rim of the glass shows between rows
            float top = joinUp ? (above[1] + above[3] + r[1]) * 0.5f : r[1] - 2f;
            float bot = joinDown ? (r[1] + r[3] + below[1]) * 0.5f : r[1] + r[3] + 2f;
            float mid = r[1] + r[3] * 0.5f;
            float wide = width + 40f;
            // bands meet on whole pixels, so their antialiased clip edges leave no seam
            c.pushClipPixel(x - 20f, top, wide, mid - top);
            frame.surface(c, band(r, joinUp ? above : null, true, joinDown, x, right, rr, nk));
            c.popClip();
            c.pushClipPixel(x - 20f, mid, wide, bot - mid);
            frame.surface(c, band(r, joinDown ? below : null, false, joinUp, x, right, rr, nk));
            c.popClip();
        }
        renderText(c, x, y);
    }

    private final List<float[]> rows = new ArrayList<>();

    /** How far a row reaches under its neighbour: past the bevel of the glass, so the seam is deep inside. */
    private static final float REACH = 16f;

    /**
     * The shape of one half of a row in the whole view, joined to the neighbour {@code n} on that side (null when
     * that side is a real edge). The distance field must not see an edge where the rows meet, or the bevel and
     * the rim of the glass would draw a line there. So the row reaches {@link #REACH} under a neighbour at least
     * as wide (and a fillet against the neighbour fills the inner step), or a narrower neighbour reaches into
     * the row. A round union of two edges on one line would bulge, so the fillet partner is cut back from the
     * screen-edge side, where the rows share one straight edge.
     */
    private Shape band(float[] r, float[] n, boolean up, boolean joinedOther, float x, boolean right, float rr,
                       float nk) {
        boolean wider = n != null && n[2] >= r[2] - 0.5f;
        float top = r[1];
        float bottom = r[1] + r[3];
        float nearFree = rr;
        float nearFlush = rr;
        if (n != null) {
            nearFlush = 0f;
            // the outer corner of a step is only as round as the step is deep, so a short step leaves no bite
            nearFree = wider ? 0f : Math.min(rr, Math.max(0f, r[2] - n[2]));
            if (wider) {
                if (up) {
                    top -= REACH;
                } else {
                    bottom += REACH;
                }
            }
        }
        float farR = joinedOther ? 0f : rr;
        if (joinedOther) {
            if (up) {
                bottom += REACH;
            } else {
                top -= REACH;
            }
        }
        float upFree = up ? nearFree : farR;
        float upFlush = up ? nearFlush : farR;
        float downFree = up ? farR : nearFree;
        float downFlush = up ? farR : nearFlush;
        Shape shape = right ? Shape.rect(r[0], top, r[2], bottom - top).radii(upFree, upFlush, downFlush, downFree)
                : Shape.rect(r[0], top, r[2], bottom - top).radii(upFlush, upFree, downFree, downFlush);
        if (n == null) {
            return shape;
        }
        if (wider) {
            float step = n[2] - r[2];
            if (step < 0.5f) {
                return shape;
            }
            float cut = nk + 1.5f;
            float mx = right ? n[0] : x + cut;
            float mw = right ? x + width - cut - n[0] : n[0] + n[2] - (x + cut);
            float my = up ? n[1] - 20f : n[1];
            // a small inner fillet: the steps read crisp, with just the edge of the corner softened
            shape.fillet(mx, my, Math.max(0.5f, mw), n[3] + 20f, 0f, Math.min(nk * 0.3f, step));
        } else {
            // the narrower neighbour reaches into this row; a plain union, the inner step is in its own band
            float my = up ? n[1] - 20f : n[1] - REACH;
            shape.fillet(n[0], my, n[2], n[3] + 20f + REACH, 0f, 0.01f);
        }
        return shape;
    }

    /** A row on its own: semi-split pieces of one stack cut by thin straight gaps, or split pills. */
    private void drawRow(Canvas c, HudFrame frame, float[] r, float rr, boolean first, boolean last, boolean right,
                         float sc, float edge) {
        Shape shape = Shape.rect(r[0], r[1], r[2], r[3], rr);
        if (sc > 0.01f) {
            // the corners toward the screen edge are tight between rows, the free side stays round
            float tight = rr + (Math.min(2.5f, rr) - rr) * sc;
            float edgeTop = first ? rr : tight;
            float edgeBottom = last ? rr : tight;
            shape = right ? Shape.rect(r[0], r[1], r[2], r[3]).radii(rr, edgeTop, edgeBottom, rr)
                    : Shape.rect(r[0], r[1], r[2], r[3]).radii(edgeTop, rr, rr, edgeBottom);
        }
        frame.surface(c, shape);
        if (edge > 0.01f) {
            c.stroke(shape, 1f, Colors.alpha(Theme.HAIRLINE, edge));
        }
    }

    private void renderText(Canvas c, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.2f) {
                continue;
            }
            float w = entry.fullWidth() * (0.55f + 0.45f * p);
            float h = ROW * p;
            float rx = right ? x + width - w : x;
            float ry = bottom ? y + height - entry.offset.get() - h : y + entry.offset.get();
            float cy = ry + h * 0.5f;
            c.pushAlpha(Easing.clamp01((p - 0.2f) / 0.8f));
            c.pushClip(rx, ry, w, h);
            float barX = right ? rx + w - 5f : rx + 3f;
            if (bar.enabled()) {
                c.rect(barX, cy - 3.5f, 2f, 7f, 1f, Theme.accent);
            }
            float tx = !bar.enabled() ? rx + PAD + 1f : right ? rx + PAD - 1f : rx + PAD + 3f;
            float nameW = c.text(Fonts.TEXT_BOLD, entry.name, tx, cy, SIZE, Theme.TEXT);
            if (!entry.suffix.isEmpty()) {
                c.text(Fonts.TEXT, entry.suffix, tx + nameW + 4f, cy, SIZE, Theme.TEXT_DIM);
            }
            c.popClip();
            c.popAlpha();
        }
    }

    private static final class Entry {
        String name;
        String suffix = "";
        boolean wanted;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 10f);
        final Spring offset = new Spring(0f, 240f, 24f);

        Entry(String name) {
            this.name = name;
        }

        float fullWidth() {
            float w = Fonts.TEXT_BOLD.width(name, SIZE);
            if (!suffix.isEmpty()) {
                w += 4f + Fonts.TEXT.width(suffix, SIZE);
            }
            return w + PAD * 2f + 4f;
        }
    }
}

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

    private Entry lastShown() {
        Entry last = null;
        for (Entry entry : order) {
            if (Easing.outCubic(entry.presence.get()) >= 0.01f) {
                last = entry;
            }
        }
        return last;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        float prevX = 0f;
        float prevY = 0f;
        float prevW = 0f;
        float prevH = 0f;
        boolean hasPrev = false;
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.01f) {
                continue;
            }
            float w = entry.fullWidth() * (0.55f + 0.45f * p);
            float h = ROW * p;
            float rx = right ? x + width - w : x;
            float ry = bottom ? y + height - entry.offset.get() - h : y + entry.offset.get();
            float rr = Math.min(5f, h * 0.5f);
            Shape shape = Shape.rect(rx, ry, w, h, rr);
            float sc = cut.get();
            if (sc > 0.01f) {
                // semi-split: the rows are pieces of one stack cut by thin straight gaps; the corners
                // toward the screen edge are tight between rows, the free side stays round
                float tight = rr + (Math.min(2.5f, rr) - rr) * sc;
                boolean firstRow = !hasPrev;
                boolean lastRow = entry == lastShown();
                float edgeTop = (bottom ? lastRow : firstRow) ? rr : tight;
                float edgeBottom = (bottom ? firstRow : lastRow) ? rr : tight;
                shape = right ? Shape.rect(rx, ry, w, h).radii(rr, edgeTop, edgeBottom, rr)
                        : Shape.rect(rx, ry, w, h).radii(edgeTop, rr, rr, edgeBottom);
            }
            // whole: rows flow into each other; semi-split: thin straight cuts; split: apart. The neck
            // width and the edge are animated, so a view change is one smooth motion
            float nk = neck.get();
            if (hasPrev && nk > 0.05f) {
                shape.fillet(prevX, prevY, prevW, prevH, Math.min(5f, prevH * 0.5f), nk);
            }
            frame.surface(c, shape);
            float edge = edgeAlpha.get();
            if (edge > 0.01f) {
                c.stroke(shape, 1f, Colors.alpha(Theme.HAIRLINE, edge));
            }
            prevX = rx;
            prevY = ry;
            prevW = w;
            prevH = h;
            hasPrev = true;
        }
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

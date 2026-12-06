package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.HudModule;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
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
    private static final String[] SAMPLE = {"KillAura", "Sprint", "ESP"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(80f, 14f);

    public ModuleListElement() {
        super("modules", "Список модулей", Icons.LAYERS, 1f, 0f);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !order.isEmpty();
    }

    private static String suffix(Module module) {
        for (Setting<?> setting : module.settings()) {
            if (setting instanceof ModeSetting mode) {
                return mode.get();
            }
        }
        return "";
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        boolean showSuffix = frame.settings.moduleSuffix.enabled();
        boolean any = false;
        for (Module module : ModuleManager.all()) {
            if (module instanceof ClickGuiModule || module instanceof HudModule) {
                continue;
            }
            if (module.isEnabled()) {
                any = true;
            }
            Entry entry = entries.get(module);
            if (entry == null && !module.isEnabled()) {
                continue;
            }
            if (entry == null) {
                entry = new Entry(module.name());
                entries.put(module, entry);
            }
            entry.name = module.name();
            entry.suffix = showSuffix ? suffix(module) : "";
            entry.wanted = module.isEnabled();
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
        order.sort((a, b) -> Float.compare(b.fullWidth(), a.fullWidth()));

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
            offset += ROW * p;
            maxW = Math.max(maxW, entry.fullWidth());
        }
        width = boxW.update(dt, maxW);
        height = Math.max(ROW, offset);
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
            Shape shape = Shape.rect(rx, ry, w, h, Math.min(5f, h * 0.5f));
            if (hasPrev) {
                shape.merge(prevX, prevY, prevW, prevH, Math.min(5f, prevH * 0.5f), 6f);
            }
            frame.surface(c, shape);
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
            c.rect(barX, cy - 3.5f, 2f, 7f, 1f, Theme.accent);
            float tx = right ? rx + PAD - 1f : rx + PAD + 3f;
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

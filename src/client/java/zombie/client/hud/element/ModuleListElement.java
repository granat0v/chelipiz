package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Refined ArrayList with zero ugly bars, boxes, glow smudges, or heavy dark outlines:
 * - "Дымка" (default): seamless cascading veil of translucent Liquid Glass anchored flush to the
 *   screen edge — razor-sharp typography over any bright sky or clouds with zero border clutter.
 * - "Чистый текст": pure floating Stealth Matte typography with a single silky micro drop shadow.
 * - "Капсулы": individual airy glass pills with delicate specular rims.
 */
public final class ModuleListElement extends HudElement {
    private static final String STYLE_HAZE = "Дымка";
    private static final String STYLE_TEXT = "Чистый текст";
    private static final String STYLE_CAPSULE = "Капсулы";

    private static final String BR_NONE = "Пробел";
    private static final String BR_ROUND = "( )";
    private static final String BR_SQUARE = "[ ]";
    private static final String BR_PIPE = "|";

    private static final float SIZE = 7.9f;
    private static final float SUFFIX_SIZE = 6.6f;
    private static final float PAD_L = 4.5f;
    private static final float PAD_R = 7.5f;
    private static final float SUFFIX_GAP = 3.0f;
    private static final float WAVE_SPAN = 128f;
    private static final String[] SAMPLE = {"FakePlayer", "FullBright", "Crosshair", "Ambience", "PvpStats"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(84f, 14f);
    private float phase;

    private final ModeSetting style = add(new ModeSetting("Стиль", STYLE_TEXT, STYLE_TEXT, STYLE_HAZE, STYLE_CAPSULE));
    private final NumberSetting plateOpacity = add(new NumberSetting("Плотность дымки", 30, 6, 85, 2, "%"));
    private final BoolSetting suffix = add(new BoolSetting("Настройка рядом", true)
            .describe("Показывать режим или настройку функции рядом с её названием"));
    private final ModeSetting suffixStyle = add(new ModeSetting("Скобки режима", BR_NONE, BR_NONE, BR_ROUND, BR_SQUARE, BR_PIPE));
    private final ModeSetting sortMode = add(new ModeSetting("Порядок", "По ширине", "По ширине", "По алфавиту"));
    private final BoolSetting textGradient = add(new BoolSetting("Градиент текста", true));
    private final BoolSetting glow = add(new BoolSetting("Свечение текста", true));
    private final NumberSetting glowStrength = add(new NumberSetting("Сила свечения", 0.85, 0.15, 1.5, 0.05));
    private final NumberSetting waveSpeed = add(new NumberSetting("Скорость градиента", 0.65, 0.1, 3.0, 0.1));
    private final BoolSetting bar = add(new BoolSetting("Акцентная грань", false));
    private final NumberSetting barWidth = add(new NumberSetting("Толщина грани", 1.3, 1.0, 3.0, 0.2, " px"));
    private final BoolSetting lower = add(new BoolSetting("Строчные буквы", false));
    private final NumberSetting rowHeight = add(new NumberSetting("Высота строки", 10.6, 9.0, 17.0, 0.2, " px"));
    private final NumberSetting rowGap = add(new NumberSetting("Отступ строк", 0.0, 0.0, 4.0, 0.5, " px"));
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
        plateOpacity.visibleWhen(() -> !style.is(STYLE_TEXT));
        suffixStyle.visibleWhen(suffix::enabled);
        glowStrength.visibleWhen(glow::enabled);
        barWidth.visibleWhen(bar::enabled);
        rowGap.visibleWhen(() -> !style.is(STYLE_HAZE));
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !order.isEmpty();
    }

    private String formatSuffix(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        return switch (suffixStyle.get()) {
            case BR_ROUND -> "(" + raw + ")";
            case BR_SQUARE -> "[" + raw + "]";
            case BR_PIPE -> "· " + raw;
            default -> raw;
        };
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        phase += dt * 0.32f * waveSpeed.getFloat();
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
            entry.name = lower.enabled() ? module.name().toLowerCase(Locale.ROOT) : module.name();
            entry.suffix = showSuffix ? formatSuffix(module.suffix()) : "";
            entry.wanted = on;
        }
        for (String sample : SAMPLE) {
            Entry entry = entries.computeIfAbsent(sample, k -> new Entry(sample));
            entry.name = lower.enabled() ? sample.toLowerCase(Locale.ROOT) : sample;
            entry.suffix = "";
            entry.wanted = frame.editing && !any;
        }

        order.clear();
        for (Entry entry : entries.values()) {
            entry.presence.update(dt, entry.wanted ? 1f : 0f);
            if (entry.wanted || entry.presence.get() > 0.003f) {
                order.add(entry);
            }
        }
        boolean showBar = bar.enabled();
        float bw = barWidth.getFloat();
        if (sortMode.is("По алфавиту")) {
            order.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        } else {
            order.sort((a, b) -> Float.compare(b.fullWidth(showBar, bw), a.fullWidth(showBar, bw)));
        }

        boolean haze = style.is(STYLE_HAZE);
        float rh = rowHeight.getFloat();
        float gap = haze ? 0f : (style.is(STYLE_CAPSULE) ? Math.max(2.0f, rowGap.getFloat()) : rowGap.getFloat());
        float offset = 0f;
        float maxW = 50f;
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            entry.offset.target(offset);
            if (entry.fresh) {
                entry.offset.snap(offset);
                entry.fresh = false;
            }
            entry.offset.update(dt);
            offset += (rh + gap) * p;
            maxW = Math.max(maxW, entry.fullWidth(showBar, bw));
        }
        width = boxW.update(dt, maxW);
        height = Math.max(rh, offset - gap);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        boolean haze = style.is(STYLE_HAZE);
        boolean capsule = style.is(STYLE_CAPSULE);
        boolean showTextOnly = style.is(STYLE_TEXT);
        boolean showGlow = glow.enabled();
        boolean showBar = bar.enabled();
        boolean useGrad = textGradient.enabled();
        boolean atTop = atTopEdge() && !bottom;
        float topNudge = (atTop && showTextOnly) ? 5f : 0f;
        float rh = rowHeight.getFloat();
        float bw = barWidth.getFloat();
        float gStr = glowStrength.getFloat();
        float pd = plateOpacity.getFloat() / 100f;
        float span = Math.max(WAVE_SPAN, height * 1.4f);
        int cStart = Theme.accent;
        int cEnd = Theme.ACCENT_2;
        int cTextStart = Theme.DARK ? Colors.lerp(0xFFFFFFFF, cStart, showGlow ? 0.22f : 0.08f) : cStart;
        int cTextEnd = Theme.DARK ? Colors.lerp(cStart, cEnd, showGlow ? 0.58f : 0.42f) : cEnd;
        float rad = Math.min(5.5f, Math.max(3.5f, HudChrome.radius() * 0.68f));

        for (int i = 0; i < order.size(); i++) {
            Entry entry = order.get(i);
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.02f) {
                continue;
            }
            float w = entry.fullWidth(showBar, bw);
            float slide = (1f - p) * (right ? 12f : -12f);
            float rx = (right ? x + width - w : x) + slide;
            float ry = (bottom ? y + height - entry.offset.get() - rh : y + entry.offset.get()) + topNudge;
            float cy = ry + rh * 0.5f;

            float tWave = 0.5f - 0.5f * (float) Math.cos(Math.PI * 2.0 * ((cy - y) / span - phase));
            int waveCol = Colors.lerp(cStart, cEnd, tWave);
            int waveCol2 = Colors.lerp(cEnd, cStart, tWave);

            float nameW = Fonts.TEXT_BOLD.width(entry.name, SIZE);
            float sufSpan = entry.suffix.isEmpty() ? 0f : SUFFIX_GAP + Fonts.TEXT.width(entry.suffix, SUFFIX_SIZE);
            float barPad = showBar ? bw + 4f : 0f;
            float tx = right ? rx + PAD_L : rx + PAD_L + barPad;
            float sx = tx + nameW + SUFFIX_GAP;

            c.pushAlpha(Easing.clamp01((p - 0.08f) / 0.92f));

            if (showGlow) {
                // Smooth dual-layer analytic Gaussian bloom directly behind the glowing text (zero glyph boxes)
                float spanW = nameW + sufSpan;
                Shape outerBloom = Shape.rect(tx - 2.5f, cy - 4.0f, spanW + 5f, 8.0f, 4.0f);
                Shape innerCore = Shape.rect(tx - 0.5f, cy - 2.2f, nameW + 1f, 4.4f, 2.2f);
                c.shadow(outerBloom, 14f, Colors.alpha(waveCol, Math.min(0.55f, 0.36f * gStr)), false);
                c.shadow(innerCore, 5.5f, Colors.alpha(Colors.lerp(waveCol, 0xFFFFFFFF, 0.22f),
                        Math.min(0.62f, 0.44f * gStr)), false);
            }

            if (haze) {
                // Seamless translucent Liquid Glass waterfall — only outer bottom/step corners softly rounded
                boolean lastRow = i == order.size() - 1;
                boolean flushTop = i == 0 && atTop;
                float tl = (right && !flushTop) ? rad : 0f;
                float tr = (!right && !flushTop) ? rad : 0f;
                float bl = right ? (lastRow ? rad + 1.5f : rad * 0.72f) : 0f;
                float br = !right ? (lastRow ? rad + 1.5f : rad * 0.72f) : 0f;
                float bleed = 2f;
                Shape strip = Shape.rect(right ? rx : rx - bleed, flushTop ? ry - bleed : ry,
                        w + bleed, flushTop ? rh + bleed : rh).radii(tl, tr, br, bl);
                if (HudChrome.blurEnabled()) {
                    Material.hud(c, strip, Theme.PANEL_TINT);
                }
                int baseFill = Theme.DARK ? Colors.alpha(0xFF0A0E14, pd)
                        : Colors.alpha(0xFFF6F8FB, Math.min(0.88f, pd + 0.24f));
                c.fill(strip, baseFill);
                // Delicate top glass gloss only on the top row
                if (flushTop) {
                    c.gradientV(strip, Theme.DARK ? 0x10FFFFFF : 0x26FFFFFF, 0x00000000);
                }
            } else if (capsule) {
                Shape pill = Shape.rect(rx, ry, w, rh, Math.min(rh * 0.5f, HudChrome.radius()));
                HudChrome.plate(c, pill, true);
            }

            if (showBar) {
                float bx = right ? rx + w - bw - 1.0f : rx + 1.0f;
                Shape spine = Shape.rect(bx, ry + 2.8f, bw, rh - 5.6f, bw * 0.5f);
                c.gradientV(spine, waveCol, waveCol2);
            }

            // Single clean natural shadow — readable even across foliage/sky edges with zero boxes or outlining
            int sh = Colors.alpha(0xFF000000, Theme.DARK ? (showTextOnly ? 0.70f : 0.30f) : 0.18f);
            c.text(Fonts.TEXT_BOLD, entry.name, tx + 0.6f, cy + 0.7f, SIZE, sh);
            if (useGrad) {
                c.beginGradientLoop(tx - 8f, y, tx + 22f, y + span, cTextEnd, phase);
                c.text(Fonts.TEXT_BOLD, entry.name, tx, cy + 0.05f, SIZE, cTextStart);
                c.endGradient();
            } else {
                c.text(Fonts.TEXT_BOLD, entry.name, tx, cy + 0.05f, SIZE, Theme.TEXT);
            }

            if (!entry.suffix.isEmpty()) {
                int sCol = Theme.DARK ? Colors.alpha(0xFFEDF3F8, showTextOnly ? 0.86f : 0.76f)
                        : Colors.alpha(Theme.TEXT, 0.74f);
                c.text(Fonts.TEXT, entry.suffix, sx + 0.55f, cy + 0.7f, SUFFIX_SIZE,
                        Colors.alpha(0xFF000000, Theme.DARK ? (showTextOnly ? 0.58f : 0.24f) : 0.12f));
                c.text(Fonts.TEXT, entry.suffix, sx, cy + 0.15f, SUFFIX_SIZE, sCol);
            }
            c.popAlpha();
        }
    }

    private static final class Entry {
        String name;
        String suffix = "";
        boolean wanted;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 12f);
        final Spring offset = new Spring(0f, 250f, 24f);

        Entry(String name) {
            this.name = name;
        }

        float fullWidth(boolean showBar, float barW) {
            float nameW = Fonts.TEXT_BOLD.width(name, SIZE);
            float sufW = suffix.isEmpty() ? 0f : SUFFIX_GAP + Fonts.TEXT.width(suffix, SUFFIX_SIZE);
            float barPad = showBar ? barW + 4f : 0f;
            return PAD_L + barPad + nameW + sufW + PAD_R;
        }
    }
}

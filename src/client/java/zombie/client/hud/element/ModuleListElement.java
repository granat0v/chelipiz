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
 * Quiet Stealth Wave ArrayList:
 * Clean low-noise typography with optional smoked matte plates, flowing text gradient, smooth
 * dual-layer analytic Gaussian glow directly under the gradient text (zero SDF glyph clipping!),
 * macOS wave top-row docking, and rich per-row customization.
 */
public final class ModuleListElement extends HudElement {
    private static final String BR_NONE = "Пробел";
    private static final String BR_ROUND = "( )";
    private static final String BR_SQUARE = "[ ]";
    private static final String BR_PIPE = "|";

    private static final float SIZE = 8.4f;
    private static final float SUFFIX_SIZE = 7.2f;
    private static final float PAD_L = 5.5f;
    private static final float PAD_R = 8.0f;
    private static final float SUFFIX_GAP = 4f;
    private static final float WAVE_SPAN = 140f;
    private static final String[] SAMPLE = {"AutoTotem", "FullBright", "Crosshair", "Weather", "Sprint"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(88f, 14f);
    private float phase;

    private final BoolSetting plates = add(new BoolSetting("Подложка", false));
    private final NumberSetting plateOpacity = add(new NumberSetting("Плотность подложки", 38, 10, 90, 2, "%"));
    private final BoolSetting suffix = add(new BoolSetting("Режим рядом с модулем", true));
    private final ModeSetting suffixStyle = add(new ModeSetting("Скобки режима", BR_NONE, BR_NONE, BR_ROUND, BR_SQUARE, BR_PIPE));
    private final ModeSetting sortMode = add(new ModeSetting("Порядок", "По ширине", "По ширине", "По алфавиту"));
    private final BoolSetting textGradient = add(new BoolSetting("Градиент текста", true));
    private final BoolSetting glow = add(new BoolSetting("Тонкое свечение текста", false));
    private final NumberSetting glowStrength = add(new NumberSetting("Сила свечения", 0.45, 0.15, 1.2, 0.05));
    private final NumberSetting waveSpeed = add(new NumberSetting("Скорость градиента", 0.65, 0.1, 3.0, 0.1));
    private final BoolSetting bar = add(new BoolSetting("Акцентная грань", false));
    private final NumberSetting barWidth = add(new NumberSetting("Толщина грани", 1.4, 1.0, 3.0, 0.2, " px"));
    private final BoolSetting lower = add(new BoolSetting("Строчные буквы", false));
    private final NumberSetting rowHeight = add(new NumberSetting("Высота строки", 11.8, 10.0, 17.0, 0.2, " px"));
    private final NumberSetting rowGap = add(new NumberSetting("Отступ строк", 0.5, 0.0, 4.0, 0.5, " px"));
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
        plateOpacity.visibleWhen(plates::enabled);
        suffixStyle.visibleWhen(suffix::enabled);
        glowStrength.visibleWhen(glow::enabled);
        barWidth.visibleWhen(bar::enabled);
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
        phase += dt * 0.36f * waveSpeed.getFloat();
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

        float rh = rowHeight.getFloat();
        float gap = rowGap.getFloat();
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
        boolean showPlates = plates.enabled();
        boolean showGlow = glow.enabled();
        boolean showBar = bar.enabled();
        boolean useGrad = textGradient.enabled();
        boolean atTop = atTopEdge() && !bottom;
        float topNudge = (atTop && !showPlates) ? 6f : 0f;
        float reach = topReach();
        float rh = rowHeight.getFloat();
        float bw = barWidth.getFloat();
        float gStr = glowStrength.getFloat();
        float pd = plateOpacity.getFloat() / 100f;
        float span = Math.max(WAVE_SPAN, height * 1.4f);
        int cStart = Theme.accent;
        int cEnd = Theme.ACCENT_2;
        int cTextStart = Theme.DARK ? Colors.lerp(0xFFFFFFFF, cStart, 0.14f) : cStart;
        int cTextEnd = Theme.DARK ? Colors.lerp(cStart, cEnd, 0.55f) : cEnd;
        float rad = Math.min(HudChrome.radius() * 0.78f, rh * 0.46f);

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

            // Live cosine wave color matching beginGradientLoop at this exact row height
            float tWave = 0.5f - 0.5f * (float) Math.cos(Math.PI * 2.0 * ((cy - y) / span - phase));
            int waveCol = Colors.lerp(cStart, cEnd, tWave);
            int waveCol2 = Colors.lerp(cEnd, cStart, tWave);

            float nameW = Fonts.TEXT_BOLD.width(entry.name, SIZE);
            float barPad = showBar ? bw + 4f : 0f;
            float tx = right ? rx + PAD_L : rx + PAD_L + barPad;
            float sx = tx + nameW + SUFFIX_GAP;

            c.pushAlpha(Easing.clamp01((p - 0.08f) / 0.92f));

            // Optional restrained glow (off by default for clean Stealth Matte typography)
            if (showGlow) {
                Shape outerBloom = Shape.rect(tx - 1f, cy - 3.4f, nameW + 2f, 6.8f, 3.4f);
                c.shadow(outerBloom, 10f, Colors.alpha(waveCol, Math.min(0.45f, 0.30f * gStr)), false);
            }

            // 2) Stealth Matte ribbon — sleek cascading outer corners, flat edge hugging screen border!
            if (showPlates) {
                Shape ribbon;
                if (i == 0 && atTop && HudChrome.waveTop()) {
                    ribbon = HudChrome.notchShape(rx, ry, w, rh, reach, Math.max(4f, rad),
                            Math.max(5f, HudChrome.waveEarRadius() * 0.72f));
                } else {
                    ribbon = right ? Shape.rect(rx, ry, w, rh).radii(rad, 0f, rad, 0f)
                            : Shape.rect(rx, ry, w, rh).radii(0f, rad, 0f, rad);
                }
                if (HudChrome.shadowsEnabled()) {
                    c.shadow(ribbon, Math.max(8f, HudChrome.shadowBlur() * 0.55f),
                            Colors.alpha(0xFF000000, HudChrome.shadowAlpha() * 0.52f), true);
                }
                if (HudChrome.blurEnabled()) {
                    Material.hud(c, ribbon, Theme.PANEL_TINT);
                }
                int baseFill = Theme.DARK ? Colors.alpha(0xFF0A0C10, pd)
                        : Colors.alpha(0xFFF3F5F8, Math.min(0.90f, pd + 0.16f));
                c.fill(ribbon, baseFill);
                float ba = HudChrome.borderOpacity();
                if (ba > 0.005f) {
                    c.stroke(ribbon, 0.6f, Colors.alpha(Theme.DARK ? 0xFFFFFFFF : 0xFF000000, ba));
                }
            }

            // Slim quiet edge accent spine (off by default)
            if (showBar) {
                float bx = right ? rx + w - bw - 1.0f : rx + 1.0f;
                Shape spine = Shape.rect(bx, ry + 2.6f, bw, rh - 5.2f, bw * 0.5f);
                c.gradientV(spine, waveCol, waveCol2);
            }

            // Strong crisp micro drop shadow so pure typography stays razor-sharp even on bright sky/clouds
            int shStrong = Colors.alpha(0xFF000000, Theme.DARK ? (showPlates ? 0.58f : 0.78f) : 0.22f);
            int shSoft = Colors.alpha(0xFF000000, Theme.DARK ? (showPlates ? 0.22f : 0.42f) : 0.10f);
            if (!showPlates) {
                c.text(Fonts.TEXT_BOLD, entry.name, tx + 0.0f, cy + 0.9f, SIZE, shSoft);
            }
            c.text(Fonts.TEXT_BOLD, entry.name, tx + 0.75f, cy + 0.75f, SIZE, shStrong);
            if (useGrad) {
                c.beginGradientLoop(tx - 8f, y, tx + 22f, y + span, cTextEnd, phase);
                c.text(Fonts.TEXT_BOLD, entry.name, tx, cy + 0.05f, SIZE, cTextStart);
                c.endGradient();
            } else {
                c.text(Fonts.TEXT_BOLD, entry.name, tx, cy + 0.05f, SIZE, Theme.TEXT);
            }

            // Clean muted suffix right beside the name, crisp against bright skies
            if (!entry.suffix.isEmpty()) {
                c.text(Fonts.TEXT, entry.suffix, sx + 0.7f, cy + 0.75f, SUFFIX_SIZE,
                        Colors.alpha(0xFF000000, Theme.DARK ? (showPlates ? 0.42f : 0.66f) : 0.16f));
                c.text(Fonts.TEXT, entry.suffix, sx, cy + 0.1f, SUFFIX_SIZE,
                        Colors.alpha(Theme.DARK ? 0xFFF1F5F9 : Theme.TEXT_DIM, showPlates ? 0.68f : 0.80f));
            }

            c.popAlpha();
        }
    }

    private static final class Entry {
        String name;
        String suffix = "";
        boolean wanted;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 11f);
        final Spring offset = new Spring(0f, 260f, 25f);

        Entry(String name) {
            this.name = name;
        }

        float fullWidth(boolean showBar, float barW) {
            float w = Fonts.TEXT_BOLD.width(name, SIZE);
            if (!suffix.isEmpty()) {
                w += SUFFIX_GAP + Fonts.TEXT.width(suffix, SUFFIX_SIZE);
            }
            return PAD_L + w + PAD_R + (showBar ? barW + 4f : 0f);
        }
    }
}

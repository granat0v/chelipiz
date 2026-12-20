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
 * Brand-new Neon Petal ArrayList:
 * Each active module sits in an asymmetric obsidian-glass petal ribbon with a vivid flowing
 * gradient edge bar, a dual-layer analytic Gaussian glow STRICTLY matching the live gradient wave
 * underneath the text (zero SDF glyph clipping artifacts!), and crisp pill suffixes.
 */
public final class ModuleListElement extends HudElement {
    private static final float ROW = 15.5f;
    private static final float SIZE = 8.9f;
    private static final float SUFFIX_SIZE = 7.0f;
    private static final float PAD_L = 7f;
    private static final float PAD_R = 6.5f;
    private static final float GAP = 2.2f;
    private static final float BAR_W = 2.4f;
    private static final float SUFFIX_GAP = 4.5f;
    private static final float SUFFIX_PAD = 3.5f;
    private static final float WAVE_SPAN = 140f;
    private static final String[] SAMPLE = {"AttackAura", "Velocity", "Sprint", "NameTags", "ESP"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(96f, 14f);
    private float phase;

    private final BoolSetting plates = add(new BoolSetting("Подложка", true));
    private final BoolSetting suffix = add(new BoolSetting("Режим рядом с модулем", true));
    private final ModeSetting sortMode = add(new ModeSetting("Порядок", "По ширине", "По ширине", "По алфавиту"));
    private final BoolSetting glow = add(new BoolSetting("Глоу под градиент", true));
    private final NumberSetting glowStrength = add(new NumberSetting("Сила глоу", 1.0, 0.3, 1.8, 0.1))
            .visibleWhen(glow::enabled);
    private final NumberSetting waveSpeed = add(new NumberSetting("Скорость градиента", 0.9, 0.2, 3.0, 0.1));
    private final BoolSetting bar = add(new BoolSetting("Неоновая грань", true));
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
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !order.isEmpty();
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        phase += dt * 0.42f * waveSpeed.get().floatValue();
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
            entry.suffix = showSuffix ? module.suffix() : "";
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
        if (sortMode.is("По алфавиту")) {
            order.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        } else {
            order.sort((a, b) -> Float.compare(b.fullWidth(bar.enabled()), a.fullWidth(bar.enabled())));
        }

        float offset = 0f;
        float maxW = 54f;
        boolean showBar = bar.enabled();
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            entry.offset.target(offset);
            if (entry.fresh) {
                entry.offset.snap(offset);
                entry.fresh = false;
            }
            entry.offset.update(dt);
            offset += (ROW + GAP) * p;
            maxW = Math.max(maxW, entry.fullWidth(showBar));
        }
        width = boxW.update(dt, maxW);
        height = Math.max(ROW, offset - GAP);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        boolean showPlates = plates.enabled();
        boolean showGlow = glow.enabled();
        boolean showBar = bar.enabled();
        float gStr = glowStrength.get().floatValue();
        float span = Math.max(WAVE_SPAN, height * 1.4f);
        int cStart = Theme.accent;
        int cEnd = Theme.ACCENT_2;

        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.02f) {
                continue;
            }
            float w = entry.fullWidth(showBar);
            float slide = (1f - p) * (right ? 16f : -16f);
            float rx = (right ? x + width - w : x) + slide;
            float ry = bottom ? y + height - entry.offset.get() - ROW : y + entry.offset.get();
            float cy = ry + ROW * 0.5f;

            // Live cosine wave color matching beginGradientLoop at this exact row height
            float tWave = 0.5f - 0.5f * (float) Math.cos(Math.PI * 2.0 * ((cy - y) / span - phase));
            int waveCol = Colors.lerp(cStart, cEnd, tWave);
            int waveCol2 = Colors.lerp(cEnd, cStart, tWave);

            float nameW = Fonts.TEXT_BOLD.width(entry.name, SIZE);
            float sufW = entry.suffix.isEmpty() ? 0f : Fonts.TEXT_BOLD.width(entry.suffix, SUFFIX_SIZE) + SUFFIX_PAD * 2f;
            float barPad = showBar ? BAR_W + 4.5f : 0f;
            float tx = right ? rx + PAD_L : rx + PAD_L + barPad;
            float sx = tx + nameW + SUFFIX_GAP;

            c.pushAlpha(Easing.clamp01((p - 0.08f) / 0.92f));

            // 1) Analytic dual-layer Gaussian neon bloom UNDER the gradient text (never clips glyph quads!)
            if (showGlow) {
                Shape outerBloom = Shape.rect(tx - 2f, cy - 4.4f, nameW + 4f, 8.8f, 4.4f);
                c.shadow(outerBloom, 15f, Colors.alpha(waveCol, Math.min(0.85f, 0.44f * gStr)), false);
                c.shadow(Shape.rect(tx, cy - 3.0f, nameW, 6.0f, 3.0f), 6.5f,
                        Colors.alpha(waveCol, Math.min(0.75f, 0.34f * gStr)), false);
            }

            // 2) Asymmetric obsidian-glass petal ribbon hugging the module
            if (showPlates) {
                Shape ribbon = right ? HudChrome.petalR(rx, ry, w, ROW, 7f, 2f)
                        : HudChrome.petal(rx, ry, w, ROW, 7f, 2f);
                if (showGlow) {
                    c.shadow(ribbon, 11f, Colors.alpha(waveCol, Math.min(0.50f, 0.24f * gStr)), true);
                } else {
                    c.shadow(ribbon, 10f, Colors.alpha(0xFF000000, Theme.DARK ? 0.38f : 0.16f), true);
                }
                Material.hud(c, ribbon, Theme.PANEL_TINT);
                c.fill(ribbon, Theme.DARK ? 0x8A070A0F : 0xB8F0F4F8);
                // Gradient aura sweeping cleanly inward from the glowing edge
                c.gradientH(ribbon,
                        Colors.alpha(right ? waveCol : waveCol2, right ? 0.02f : 0.22f),
                        Colors.alpha(right ? waveCol2 : waveCol, right ? 0.22f : 0.02f));
                c.stroke(ribbon, 0.7f, Colors.alpha(waveCol, 0.28f));
            }

            // 3) Crisp glowing neon spine bar along the screen edge
            if (showBar) {
                float bx = right ? rx + w - BAR_W - 1.5f : rx + 1.5f;
                Shape spine = Shape.rect(bx, ry + 2.6f, BAR_W, ROW - 5.2f, BAR_W * 0.5f);
                if (showGlow) {
                    c.shadow(spine, 8f, Colors.alpha(waveCol, Math.min(0.95f, 0.65f * gStr)), false);
                }
                c.gradientV(spine, waveCol, waveCol2);
            }

            // 4) Sharp drop shadow + flowing gradient module title (NO textSoft -> ZERO artifacts!)
            c.text(Fonts.TEXT_BOLD, entry.name, tx + 0.5f, cy + 0.7f, SIZE,
                    Colors.alpha(0xFF000000, Theme.DARK ? 0.72f : 0.25f));
            c.beginGradientLoop(tx - 10f, y, tx + 24f, y + span, cEnd, phase);
            c.text(Fonts.TEXT_BOLD, entry.name, tx, cy + 0.1f, SIZE, cStart);
            c.endGradient();

            // 5) Crisp pill badge for module suffix/mode
            if (!entry.suffix.isEmpty()) {
                float pillH = 10.2f;
                Shape pill = Shape.rect(sx, cy - pillH * 0.5f, sufW, pillH, 3.2f);
                c.fill(pill, Theme.DARK ? 0x22FFFFFF : 0x18000000);
                c.stroke(pill, 0.6f, Theme.DARK ? 0x26FFFFFF : 0x1C000000);
                c.textCentered(Fonts.TEXT_BOLD, entry.suffix, sx + sufW * 0.5f, cy + 0.15f, SUFFIX_SIZE,
                        Theme.DARK ? 0xFFEAF0F6 : Theme.TEXT);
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

        float fullWidth(boolean showBar) {
            float w = Fonts.TEXT_BOLD.width(name, SIZE);
            if (!suffix.isEmpty()) {
                w += SUFFIX_GAP + Fonts.TEXT_BOLD.width(suffix, SUFFIX_SIZE) + SUFFIX_PAD * 2f;
            }
            return PAD_L + w + PAD_R + (showBar ? BAR_W + 4.5f : 0f);
        }
    }
}

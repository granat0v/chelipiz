package zombie.client.hud.element;

import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudStyle;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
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
 * Panel-less ArrayList: floating bold module names with a soft SDF glow and a smoothly flowing
 * cosine gradient running down the stack. No backing cards or stepped rectangles.
 */
public final class ModuleListElement extends HudElement {
    private static final float ROW = 13.5f;
    private static final float SIZE = 9.5f;
    private static final float SUFFIX_SIZE = 8.2f;
    private static final float PAD_X = 4f;
    private static final float GAP = 1.5f;
    private static final float WAVE_SPAN = 140f;
    private static final String[] SAMPLE = {"AttackAura", "Velocity", "Sprint", "NameTags", "ESP"};

    private final Map<Object, Entry> entries = new IdentityHashMap<>();
    private final List<Entry> order = new ArrayList<>();
    private final Anim boxW = new Anim(80f, 14f);
    private float phase;

    private final BoolSetting suffix = add(new BoolSetting("Режим рядом с модулем", true));
    private final ModeSetting sortMode = add(new ModeSetting("Порядок", "По ширине", "По ширине", "По алфавиту"));
    private final BoolSetting glow = add(new BoolSetting("Свечение", true));
    private final NumberSetting waveSpeed = add(new NumberSetting("Скорость градиента", 0.9, 0.2, 3.0, 0.1));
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
            order.sort((a, b) -> Float.compare(b.fullWidth(), a.fullWidth()));
        }

        float offset = 0f;
        float maxW = 44f;
        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            entry.offset.target(offset);
            if (entry.fresh) {
                entry.offset.snap(offset);
                entry.fresh = false;
            }
            entry.offset.update(dt);
            offset += (ROW + GAP) * p;
            maxW = Math.max(maxW, entry.fullWidth());
        }
        width = boxW.update(dt, maxW);
        height = Math.max(ROW, offset - GAP);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean bottom = alignBottom();
        boolean showGlow = glow.enabled();
        boolean showBar = bar.enabled();
        float span = Math.max(WAVE_SPAN, height * 1.45f);
        // keep a vivid luminous second stop so the traveling gradient clearly reads across every preset
        int cStart = Theme.accent;
        int cEnd = Colors.lerp(Theme.ACCENT_2, 0xFFFFFFFF, Theme.DARK ? 0.16f : 0.0f);

        for (Entry entry : order) {
            float p = Easing.outCubic(entry.presence.get());
            if (p < 0.02f) {
                continue;
            }
            float w = entry.fullWidth();
            float slide = (1f - p) * (right ? 12f : -12f);
            float rx = (right ? x + width - w : x) + slide;
            float ry = bottom ? y + height - entry.offset.get() - ROW : y + entry.offset.get();
            float cy = ry + ROW * 0.5f;
            float textW = entry.textWidth();
            float tx = right ? rx + w - PAD_X - (showBar ? 5f : 0f) - textW
                    : rx + PAD_X + (showBar ? 5f : 0f);
            float barX = right ? rx + w - 2.5f : rx + 2.5f;

            c.pushAlpha(Easing.clamp01((p - 0.08f) / 0.92f));

            // 1) tiny soft drop shadow keeps text crisp over bright daylight skies
            c.text(Fonts.TEXT_BOLD, entry.name, tx + 0.65f, cy + 0.85f, SIZE, Colors.alpha(0xFF000000, Theme.DARK ? 0.52f : 0.25f));
            if (!entry.suffix.isEmpty()) {
                float nameW = Fonts.TEXT_BOLD.width(entry.name, SIZE);
                c.text(Fonts.TEXT, entry.suffix, tx + nameW + 3.5f + 0.55f, cy + 0.95f, SUFFIX_SIZE,
                        Colors.alpha(0xFF000000, Theme.DARK ? 0.42f : 0.18f));
            }

            // 2) soft neon SDF glow following the exact same flowing cosine gradient
            if (showGlow) {
                c.beginGradientLoop(tx - 16f, y, tx + 32f, y + span, cEnd, phase);
                c.textSoft(Fonts.TEXT_BOLD, entry.name, tx, cy, SIZE, Colors.alpha(cStart, 0.58f), 3.4f);
                c.textSoft(Fonts.TEXT_BOLD, entry.name, tx, cy, SIZE, Colors.alpha(cStart, 0.30f), 6.2f);
                c.endGradient();
            }

            // 3) crisp main glyph body with looping flowing gradient
            c.beginGradientLoop(tx - 16f, y, tx + 32f, y + span, cEnd, phase);
            float nameW = c.text(Fonts.TEXT_BOLD, entry.name, tx, cy, SIZE, cStart);
            c.endGradient();

            if (!entry.suffix.isEmpty()) {
                c.text(Fonts.TEXT, entry.suffix, tx + nameW + 3.5f, cy + 0.3f, SUFFIX_SIZE,
                        Colors.alpha(Theme.TEXT, Theme.DARK ? 0.72f : 0.78f));
            }

            if (showBar) {
                float tWave = 0.5f - 0.5f * (float) Math.cos(Math.PI * 2.0 * ((cy - y) / span - phase));
                int barColor = Colors.lerp(cStart, cEnd, tWave);
                HudStyle.notch(c, barX, cy, 8.5f, barColor, p);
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

        float textWidth() {
            float w = Fonts.TEXT_BOLD.width(name, SIZE);
            if (!suffix.isEmpty()) {
                w += 3.5f + Fonts.TEXT.width(suffix, SUFFIX_SIZE);
            }
            return w;
        }

        float fullWidth() {
            return textWidth() + PAD_X * 2f + 6f;
        }
    }
}

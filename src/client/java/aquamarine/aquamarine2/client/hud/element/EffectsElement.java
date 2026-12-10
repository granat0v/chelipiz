package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudStyle;
import aquamarine.aquamarine2.client.hud.ListBlock;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Active status effects: the game's own effect icon, name, level and time left, as a {@link ListBlock}
 * with a header. The icon fades in and out when the effect is about to run out, faster as the end
 * gets closer; an optional bar shows the share of the time that is left.
 */
public final class EffectsElement extends HudElement {
    private static final float NAME = 9f;
    private static final float TIME = 9f;
    private static final String[] ROMAN = {"", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};

    private final ModeSetting order = add(new ModeSetting("Порядок", "Как в игре", "Как в игре", "По времени", "По имени"));
    private final BoolSetting levels = add(new BoolSetting("Уровень эффекта", true));
    private final BoolSetting blink = add(new BoolSetting("Мигать перед концом", true));
    private final NumberSetting warnAt = add(new NumberSetting("Предупреждать за", 10, 3, 30, 1, " с"));
    private final BoolSetting bar = add(new BoolSetting("Полоска времени", false));
    private final BoolSetting harmful = add(new BoolSetting("Негативные малиновым", true));
    private final BoolSetting hidden = add(new BoolSetting("Скрытые эффекты", true)
            .describe("Эффекты, у которых сервер спрятал значок (так делают многие PvP-серверы). Игра их не "
                    + "показывает, но они действуют"));
    /** Crimson for harmful effects: deep enough to read as a warning, soft enough not to shout. */
    private static final int CRIMSON = 0xFFE5486A;

    private final ListBlock block = new ListBlock();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final Map<String, Float> phases = new HashMap<>();
    private final Map<String, Integer> longest = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private float dt;

    /** One effect line. {@code ticks} is the time left, negative for infinite effects. */
    private record Row(String key, RegistryEntry<StatusEffect> type, String name, String level, String time, int ticks) {
    }

    public EffectsElement() {
        super("effects", "Potions", Icons.FLASK, 0f, 0.08f);
        views(true, VIEW_FULL);
        iconSideSetting();
        headerSetting(true);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || frame.player != null && !frame.player.getStatusEffects().isEmpty();
    }

    private void collect(HudFrame frame) {
        rows.clear();
        if (frame.player != null) {
            for (StatusEffectInstance effect : frame.player.getStatusEffects()) {
                if (!effect.shouldShowIcon() && !hidden.enabled()) {
                    continue;
                }
                RegistryEntry<StatusEffect> type = effect.getEffectType();
                int amp = effect.getAmplifier();
                String level = !levels.enabled() ? "" : amp < ROMAN.length ? ROMAN[amp] : String.valueOf(amp + 1);
                String key = effect.getTranslationKey();
                if (effect.isInfinite()) {
                    rows.add(new Row(key, type, type.value().getName().getString(), level, "\u2014", -1));
                } else {
                    int ticks = Math.max(0, effect.getDuration());
                    longest.merge(key, ticks, Math::max);
                    rows.add(new Row(key, type, type.value().getName().getString(), level, format(ticks / 20), ticks));
                }
            }
        }
        if (rows.isEmpty() && frame.editing) {
            // placeholder rows so the block can be placed in the layout editor
            rows.add(new Row("sample.speed", StatusEffects.SPEED, StatusEffects.SPEED.value().getName().getString(),
                    levels.enabled() ? "II" : "", "1:24", 1680));
            rows.add(new Row("sample.fire", StatusEffects.FIRE_RESISTANCE,
                    StatusEffects.FIRE_RESISTANCE.value().getName().getString(), "", "0:07", 140));
            rows.add(new Row("sample.slow", StatusEffects.SLOWNESS, StatusEffects.SLOWNESS.value().getName().getString(),
                    "", "0:32", 640));
            longest.putIfAbsent("sample.slow", 1200);
            longest.putIfAbsent("sample.speed", 3600);
            longest.putIfAbsent("sample.fire", 3600);
        }
        switch (order.get()) {
            case "По времени" -> rows.sort((a, b) -> Integer.compare(a.ticks < 0 ? Integer.MAX_VALUE : a.ticks,
                    b.ticks < 0 ? Integer.MAX_VALUE : b.ticks));
            case "По имени" -> rows.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
            default -> {
            }
        }
        if (longest.size() > 64) {
            longest.clear();
        }
    }

    private static String format(int seconds) {
        return seconds >= 3600
                ? String.format(Locale.ROOT, "%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60)
                : String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
    }

    /** Width of a time string with every digit at the tabular advance, so the countdown never jitters. */
    private static float timeWidth(String time) {
        float digit = Fonts.TEXT_BOLD.digitAdvance() * TIME / Fonts.TEXT_BOLD.base();
        float w = 0f;
        for (int i = 0; i < time.length(); i++) {
            char ch = time.charAt(i);
            w += ch >= '0' && ch <= '9' ? digit : Fonts.TEXT_BOLD.width(String.valueOf(ch), TIME);
        }
        return w;
    }

    private static float nameWidth(Row row) {
        float w = Fonts.TEXT.width(row.name, NAME);
        if (!row.level.isEmpty()) {
            w += 4f + Fonts.TEXT_BOLD.width(row.level, NAME);
        }
        return w;
    }

    private int warnTicks() {
        return (int) (warnAt.get() * 20.0);
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        collect(frame);
        block.update(view(), headerOn(), iconsRight(alignRight()), frame.dt);
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            nameW = Math.max(nameW, nameWidth(row));
            timeW = Math.max(timeW, timeWidth(row.time));
        }
        float tw = block.width(nameW + 16f + timeW, title());
        float th = block.height(rows.size());
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(60f, panelW.update(frame.dt, tw));
        height = Math.max(20f, panelH.update(frame.dt, th));
    }

    /**
     * Icon opacity. Above the warning time it is solid; below, it eases between full and faint on a
     * sine whose rate rises from about one to three cycles per second as the effect runs out.
     */
    private float iconAlpha(Row row, float dt) {
        int warn = warnTicks();
        if (!blink.enabled() || row.ticks < 0 || row.ticks > warn) {
            phases.remove(row.key);
            return 1f;
        }
        float left = row.ticks / (float) warn;
        float rate = 1f + 2f * (1f - left);
        float phase = phases.getOrDefault(row.key, 0f) + dt * rate * (float) (Math.PI * 2.0);
        phases.put(row.key, phase % (float) (Math.PI * 2.0));
        return 0.62f + 0.38f * (float) Math.cos(phase);
    }

    private final ListBlock.Rows lines = new ListBlock.Rows() {
        @Override
        public int count() {
            return rows.size();
        }

        @Override
        public void icon(Canvas c, int index, float cx, float cy) {
            SpriteAtlasTexture atlas = Canvas.spriteAtlas();
            if (atlas == null) {
                return;
            }
            Row row = rows.get(index);
            Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
            float s = ListBlock.ICON;
            c.sprite(sprite, cx - s * 0.5f, cy - s * 0.5f, s, s, Canvas.multiplyAlpha(0xFFFFFFFF, iconAlpha(row, dt)));
        }

        @Override
        public void content(Canvas c, int index, float x, float right, float rowCy) {
            Row row = rows.get(index);
            float cy = bar.enabled() && row.ticks >= 0 ? rowCy - 1.5f : rowCy;
            boolean bad = harmful.enabled() && row.type.value().getCategory() == StatusEffectCategory.HARMFUL;
            int nameColor = bad ? CRIMSON : Theme.TEXT;
            int levelColor = bad ? Colors.alpha(CRIMSON, 0.7f) : Theme.TEXT_DIM;
            boolean ending = row.ticks >= 0 && row.ticks <= warnTicks();
            int timeColor = ending ? Theme.WARN : bad ? Colors.alpha(CRIMSON, 0.8f) : Theme.TEXT_DIM;
            Odometer timer = timers.computeIfAbsent(row.key, k -> new Odometer());
            if (block.mirrored()) {
                // toward the right screen edge: the name hugs the icon on the right, the time leads
                float nameX = right - nameWidth(row);
                float adv = c.text(Fonts.TEXT, row.name, nameX, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    c.text(Fonts.TEXT_BOLD, row.level, nameX + adv + 4f, cy, NAME, levelColor);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, x + timeWidth(row.time), cy, TIME, timeColor, dt);
            } else {
                float adv = c.text(Fonts.TEXT, row.name, x, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    c.text(Fonts.TEXT_BOLD, row.level, x + adv + 4f, cy, NAME, levelColor);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, right, cy, TIME, timeColor, dt);
            }
            if (bar.enabled() && row.ticks >= 0) {
                float share = Math.min(1f, row.ticks / (float) Math.max(1, longest.getOrDefault(row.key, row.ticks)));
                HudStyle.meter(c, x, rowCy + 4.5f, right - x, 1.5f, share, 0f, ending ? Theme.WARN : bad ? CRIMSON : Theme.accent,
                        block.mirrored());
            }
        }
    };

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        block.render(c, frame, x, y, width, height, headerView, icon(), title(), lines, frame.dt);
        if (timers.size() > 48) {
            timers.clear();
        }
    }

    // ------------------------------------------------------------------ the icon column (semi-split)

    @Override
    protected boolean hold(float lx, float ly) {
        return true && view() == View.SEMI && block.grabSpine(lx, ly, width, height);
    }

    @Override
    protected void clickDrag(float lx, float ly) {
        block.dragSpine(lx);
    }

    @Override
    protected void clickRelease(float lx, float ly) {
        dropIconSide(block.releaseSpine(lx));
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        return block.draggingSpine();
    }
}

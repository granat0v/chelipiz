package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Odometer;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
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
 * Active status effects rendered from scratch as stacked tactical cartridge strips:
 * sharp color-coded vertical timer bar, sprite slot, name + boxed Roman numeral level chip,
 * tabular countdown odometer and an optional sharp segmented duration rail.
 */
public final class EffectsElement extends HudElement {
    private static final float HEAD_H = 16.5f;
    private static final float ROW_H = 21f;
    private static final float PAD_X = 7f;
    private static final float ICON = 12.5f;
    private static final float NAME = 8.8f;
    private static final float TIME = 8.8f;
    private static final String[] ROMAN = {"", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
    private static final int CRIMSON = 0xFFFF6B7A;

    private final ModeSetting order = add(new ModeSetting("Порядок", "Как в игре", "Как в игре", "По времени", "По имени"));
    private final BoolSetting levels = add(new BoolSetting("Уровень эффекта", true));
    private final BoolSetting blink = add(new BoolSetting("Мигать перед концом", true));
    private final NumberSetting warnAt = add(new NumberSetting("Предупреждать за", 10, 3, 30, 1, " с"));
    private final BoolSetting bar = add(new BoolSetting("Полоска времени", true));
    private final BoolSetting harmful = add(new BoolSetting("Негативные малиновым", true));
    private final BoolSetting hidden = add(new BoolSetting("Скрытые эффекты", true)
            .describe("Эффекты, у которых сервер спрятал значок (так делают многие PvP-серверы). Игра их не "
                    + "показывает, но они действуют"));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final Map<String, Float> phases = new HashMap<>();
    private final Map<String, Integer> longest = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private float dt;

    private record Row(String key, RegistryEntry<StatusEffect> type, String name, String level, String time, int ticks) {
    }

    public EffectsElement() {
        super("effects", "Potions", Icons.FLASK, 0f, 0.08f);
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

    private static float timeWidth(String time) {
        float digit = Fonts.TEXT_BOLD.digitAdvance() * TIME / Fonts.TEXT_BOLD.base();
        float w = 0f;
        for (int i = 0; i < time.length(); i++) {
            char ch = time.charAt(i);
            w += ch >= '0' && ch <= '9' ? digit : Fonts.TEXT_BOLD.width(String.valueOf(ch), TIME);
        }
        return w;
    }

    private static float nameChipWidth(Row row) {
        float w = Fonts.TEXT_BOLD.width(row.name, NAME);
        if (!row.level.isEmpty()) {
            w += 4f + Fonts.TEXT_BOLD.width(row.level, 6.8f) + 6f;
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
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            nameW = Math.max(nameW, nameChipWidth(row));
            timeW = Math.max(timeW, timeWidth(row.time));
        }
        float headW = headerOn() ? HudChrome.tagWidth("EFFECTS") + 32f : 0f;
        float rowW = 3f + PAD_X * 2f + ICON + 7f + nameW + 14f + timeW;
        float tw = Math.max(headW, rowW);
        float th = (headerOn() ? HEAD_H : 0f) + rows.size() * ROW_H + 1f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(88f, panelW.update(frame.dt, tw));
        height = Math.max(22f, panelH.update(frame.dt, th));
    }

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
        return 0.55f + 0.45f * (float) Math.cos(phase);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        HudChrome.frame(c, x, y, width, height, 0, true);
        c.pushClip(x, y, width, height);
        float rowY = y;
        if (headerOn()) {
            HudChrome.headerBand(c, x, y, width, HEAD_H, "EFFECTS", String.format("%02d", rows.size()),
                    Theme.accent, Theme.ON_ACCENT, right);
            rowY += HEAD_H;
        }
        SpriteAtlasTexture atlas = Canvas.spriteAtlas();
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (i > 0) {
                HudChrome.gridH(c, x + 3f, rowY, width - 6f, Theme.DARK ? 0x12FFFFFF : 0x12000000);
            }
            boolean bad = harmful.enabled() && row.type.value().getCategory() == StatusEffectCategory.HARMFUL;
            boolean ending = row.ticks >= 0 && row.ticks <= warnTicks();
            int accentCol = ending ? Theme.WARN : bad ? CRIMSON : Theme.accent;
            float alpha = iconAlpha(row, dt);
            HudChrome.railV(c, right ? x + width - 2.5f : x + 0.5f, rowY + 2f, ROW_H - 4f, 2f,
                    Colors.alpha(accentCol, ending ? alpha : 0.9f));

            float cy = rowY + ROW_H * 0.5f - (bar.enabled() && row.ticks >= 0 ? 1f : 0f);
            float ix = right ? x + width - 3f - PAD_X - ICON : x + 3f + PAD_X;
            if (atlas != null) {
                Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
                c.sprite(sprite, ix, cy - ICON * 0.5f, ICON, ICON, Canvas.multiplyAlpha(0xFFFFFFFF, alpha));
            }
            int nameColor = bad ? CRIMSON : Theme.TEXT;
            int timeColor = ending ? Theme.WARN : bad ? Colors.alpha(CRIMSON, 0.96f) : Colors.alpha(Theme.TEXT, 0.85f);
            Odometer timer = timers.computeIfAbsent(row.key, k -> new Odometer());
            if (right) {
                float nr = ix - 7f;
                float nw = nameChipWidth(row);
                float tx = nr - nw;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    float cw = Fonts.TEXT_BOLD.width(row.level, 6.8f) + 6f;
                    c.rect(tx + adv + 4f, cy - 5f, cw, 10f, HudChrome.R_MICRO, Colors.alpha(accentCol, 0.25f));
                    c.textCentered(Fonts.TEXT_BOLD, row.level, tx + adv + 4f + cw * 0.5f, cy, 6.8f, accentCol);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, x + PAD_X + timeWidth(row.time), cy, TIME, timeColor, dt);
            } else {
                float tx = ix + ICON + 7f;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    float cw = Fonts.TEXT_BOLD.width(row.level, 6.8f) + 6f;
                    c.rect(tx + adv + 4f, cy - 5f, cw, 10f, HudChrome.R_MICRO, Colors.alpha(accentCol, 0.25f));
                    c.textCentered(Fonts.TEXT_BOLD, row.level, tx + adv + 4f + cw * 0.5f, cy, 6.8f, accentCol);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, x + width - PAD_X, cy, TIME, timeColor, dt);
            }
            if (bar.enabled() && row.ticks >= 0) {
                float share = Math.min(1f, row.ticks / (float) Math.max(1, longest.getOrDefault(row.key, row.ticks)));
                float bx = x + (right ? PAD_X : 3f + PAD_X);
                float bw = width - PAD_X * 2f - 3f;
                HudChrome.railBar(c, bx, rowY + ROW_H - 3f, bw, 1.5f, share, 0f, accentCol, right);
            }
            rowY += ROW_H;
        }
        c.popClip();
        if (timers.size() > 48) {
            timers.clear();
        }
    }
}

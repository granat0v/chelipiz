package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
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
 * Clean active effects list: soft glowing icon halos, calm title header, rounded level chips,
 * vivid timers and delicate smooth progress lines underneath each entry.
 */
public final class EffectsElement extends HudElement {
    private static final float HEAD_H = 19f;
    private static final float ROW_H = 22f;
    private static final float PAD_X = 9f;
    private static final float ICON = 12f;
    private static final float NAME = 8.6f;
    private static final float TIME = 8.4f;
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
    private final Map<String, Integer> longest = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private float phase;
    private float dt;

    private record Row(String key, RegistryEntry<StatusEffect> type, String name, String level, String time, int ticks) {
    }

    public EffectsElement() {
        super("effects", "Effects", Icons.SPARKLES, 0f, 0.08f);
        headerSetting(true);
    }

    private int warnTicks() {
        return warnAt.get().intValue() * 20;
    }

    private boolean hasLive(HudFrame frame) {
        if (frame.player == null) {
            return false;
        }
        for (StatusEffectInstance instance : frame.player.getStatusEffects()) {
            if (hidden.enabled() || instance.shouldShowIcon()) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return hasLive(frame);
    }

    private void collect(HudFrame frame) {
        rows.clear();
        if (frame.player != null) {
            for (StatusEffectInstance effect : frame.player.getStatusEffects()) {
                if (!hidden.enabled() && !effect.shouldShowIcon()) {
                    continue;
                }
                RegistryEntry<StatusEffect> type = effect.getEffectType();
                String key = type.getIdAsString();
                int ticks = effect.isInfinite() ? -1 : effect.getDuration();
                if (ticks >= 0) {
                    int prev = longest.getOrDefault(key, 0);
                    if (ticks > prev) {
                        longest.put(key, ticks);
                    }
                }
                rows.add(new Row(key, type, type.value().getName().getString(), levelOf(effect.getAmplifier()),
                        format(ticks), ticks));
            }
        }
        if (rows.isEmpty() && frame.editing) {
            rows.add(new Row("speed", StatusEffects.SPEED, "Скорость", levels.enabled() ? "II" : "", "1:24", 1680));
            rows.add(new Row("fire", StatusEffects.FIRE_RESISTANCE, "Огнестойкость", "", "0:07", 140));
            rows.add(new Row("slow", StatusEffects.SLOWNESS, "Замедление", "", "0:32", 640));
            longest.putIfAbsent("speed", 2400);
            longest.putIfAbsent("fire", 1200);
            longest.putIfAbsent("slow", 1200);
        }
        switch (order.get()) {
            case "По времени" -> rows.sort((a, b) -> {
                int ta = a.ticks < 0 ? Integer.MAX_VALUE : a.ticks;
                int tb = b.ticks < 0 ? Integer.MAX_VALUE : b.ticks;
                return Integer.compare(ta, tb);
            });
            case "По имени" -> rows.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
            default -> {
            }
        }
    }

    private String levelOf(int amp) {
        if (!levels.enabled() || amp <= 0) {
            return "";
        }
        return amp < ROMAN.length ? ROMAN[amp] : String.valueOf(amp + 1);
    }

    private static String format(int ticks) {
        if (ticks < 0) {
            return "∞";
        }
        int total = Math.max(0, ticks / 20);
        int m = total / 60;
        int s = total % 60;
        return String.format(Locale.ROOT, "%d:%02d", m, s);
    }

    private static float timeWidth(String s) {
        return Fonts.TEXT_BOLD.width(s, TIME);
    }

    private float nameChipWidth(Row row) {
        float w = Fonts.TEXT_BOLD.width(row.name, NAME);
        if (!row.level.isEmpty()) {
            w += 4f + Fonts.TEXT_BOLD.width(row.level, 6.8f) + 7f;
        }
        return w;
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        phase += dt * 7f;
        collect(frame);
        float maxW = 0f;
        for (Row row : rows) {
            maxW = Math.max(maxW, nameChipWidth(row) + 16f + Math.max(24f, timeWidth(row.time)));
        }
        float headW = headerOn() ? HudChrome.titleMinWidth("Effects", String.valueOf(rows.size())) : 0f;
        float tw = Math.max(headW, PAD_X * 2f + ICON + 9f + maxW);
        float th = (headerOn() ? HEAD_H : 3f) + rows.size() * ROW_H + 5f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(108f, panelW.update(dt, tw));
        height = Math.max(26f, panelH.update(dt, th));
    }

    private float iconAlpha(Row row, float dt) {
        if (!blink.enabled() || row.ticks < 0 || row.ticks > warnTicks()) {
            return 1f;
        }
        return 0.52f + 0.48f * (float) Math.cos(phase);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        float rowY = y;
        if (headerOn()) {
            float tw = Math.min(width, HudChrome.tabWidth("Effects", String.valueOf(rows.size())));
            HudChrome.tab(c, right ? x + width - tw : x, rowY, tw, HEAD_H - 1.5f, Icons.SPARKLES, "Effects",
                    String.valueOf(rows.size()), right);
            rowY += HEAD_H + 2f;
        } else {
            rowY += 2f;
        }
        SpriteAtlasTexture atlas = Canvas.spriteAtlas();
        for (Row row : rows) {
            boolean bad = harmful.enabled() && row.type.value().getCategory() == StatusEffectCategory.HARMFUL;
            boolean ending = row.ticks >= 0 && row.ticks <= warnTicks();
            int accentCol = ending ? Theme.WARN : bad ? CRIMSON : Theme.accent;
            float alpha = iconAlpha(row, dt);
            float rh = ROW_H - 2f;
            Shape chipRow = right ? HudChrome.petalR(x, rowY + 1f, width, rh, 6.5f, 2f)
                    : HudChrome.petal(x, rowY + 1f, width, rh, 6.5f, 2f);
            HudChrome.plate(c, chipRow, true);
            HudChrome.spine(c, right ? x + width - 1.5f : x + 1.5f, rowY + 1f + rh * 0.5f, rh - 6f, 2f, accentCol,
                    Colors.lerp(accentCol, Theme.ACCENT_2, 0.65f));

            float cy = rowY + ROW_H * 0.5f - (bar.enabled() && row.ticks >= 0 ? 1.2f : 0f);
            float ix = right ? x + width - PAD_X - ICON : x + PAD_X;
            c.shadow(Shape.circle(ix + ICON * 0.5f, cy, ICON * 0.55f), 6f, Colors.alpha(accentCol, 0.35f), false);
            c.circle(ix + ICON * 0.5f, cy, ICON * 0.62f, Colors.alpha(accentCol, 0.20f));
            if (atlas != null) {
                Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
                c.sprite(sprite, ix, cy - ICON * 0.5f, ICON, ICON, Canvas.multiplyAlpha(0xFFFFFFFF, alpha));
            }
            int nameColor = bad ? CRIMSON : Theme.TEXT;
            int timeColor = ending ? Theme.WARN : bad ? Colors.alpha(CRIMSON, 0.96f) : Colors.lerp(accentCol, 0xFFFFFFFF, 0.35f);
            Odometer timer = timers.computeIfAbsent(row.key, k -> new Odometer());
            if (right) {
                float nr = ix - 8f;
                float nw = nameChipWidth(row);
                float tx = nr - nw;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    HudChrome.chip(c, row.level, tx + adv + 4f, cy, Colors.alpha(accentCol, 0.26f), accentCol);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, x + PAD_X + timeWidth(row.time), cy, TIME, timeColor, dt);
            } else {
                float tx = ix + ICON + 8f;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    HudChrome.chip(c, row.level, tx + adv + 4f, cy, Colors.alpha(accentCol, 0.26f), accentCol);
                }
                timer.draw(c, Fonts.TEXT_BOLD, row.time, x + width - PAD_X, cy, TIME, timeColor, dt);
            }
            if (bar.enabled() && row.ticks >= 0) {
                float share = Math.min(1f, row.ticks / (float) Math.max(1, longest.getOrDefault(row.key, row.ticks)));
                HudChrome.bar(c, x + PAD_X, rowY + ROW_H - 4.2f, width - PAD_X * 2f, 2f, share, 0f, accentCol, right);
            }
            rowY += ROW_H;
        }
        if (timers.size() > 48) {
            timers.clear();
        }
    }
}

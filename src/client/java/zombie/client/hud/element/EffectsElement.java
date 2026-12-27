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
import zombie.client.ui.FadeText;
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
 * Active status effects breaking away from boxed table templates:
 * - "Медальоны" (default): sleek circular Apple-Watch-style complication rings around each effect
 *   sprite with crisp timer and Roman tier pill right beside it.
 * - "Список": airy glass list with floating micro-label and clean hairline time bars.
 */
public final class EffectsElement extends HudElement {
    private static final String VIEW_MEDALS = "Медальоны";
    private static final String VIEW_LIST = "Список";

    private static final float MEDAL_SZ = 26f;
    private static final float MEDAL_GAP = 5.5f;
    private static final float HEAD_H = 18.0f;
    private static final float HEAD_GAP = 4.0f;
    private static final float MIN_HEAD_W = 104f;
    private static final float ROW_H = 21f;
    private static final float PAD_X = 8.5f;
    private static final float ICON = 12f;
    private static final float NAME = 7.9f;
    private static final float TIME = 7.5f;
    private static final String[] ROMAN = {"", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
    private static final int CRIMSON = 0xFFFF6B7A;

    private final ModeSetting view = add(new ModeSetting("Вид", VIEW_MEDALS, VIEW_MEDALS, VIEW_LIST));
    private final BoolSetting showCount = add(new BoolSetting("Счётчик", false));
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
    private final Map<String, FadeText> timers = new HashMap<>();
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

    private boolean medals() {
        return view.is(VIEW_MEDALS);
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
        return frame.editing || hasLive(frame);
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
            default -> rows.sort((a, b) -> Float.compare(nameChipWidth(b), nameChipWidth(a)));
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
        return String.format(Locale.ROOT, "%d:%02d", total / 60, total % 60);
    }

    private static float timeWidth(String s) {
        return Fonts.TEXT_BOLD.width(s, TIME);
    }

    private float nameChipWidth(Row row) {
        float w = Fonts.TEXT_BOLD.width(row.name, NAME);
        if (!row.level.isEmpty()) {
            w += 4f + Fonts.TEXT_BOLD.width(row.level, 6.2f) + 6f;
        }
        return w;
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        phase += dt * 7f;
        collect(frame);
        float tw;
        float th;
        if (medals()) {
            int n = Math.max(1, rows.size());
            float rowW = n * MEDAL_SZ + (n - 1) * MEDAL_GAP;
            tw = headerOn() ? Math.max(MIN_HEAD_W, rowW + 14f) : rowW;
            th = (headerOn() ? HEAD_H + HEAD_GAP : 0f) + MEDAL_SZ + 12.0f;
        } else {
            float maxW = 0f;
            for (Row row : rows) {
                maxW = Math.max(maxW, nameChipWidth(row) + 14f + Math.max(24f, timeWidth(row.time)));
            }
            float bodyW = PAD_X * 2f + ICON + 9f + maxW;
            tw = headerOn() ? Math.max(MIN_HEAD_W + 12f, bodyW + 12f) : Math.max(98f, bodyW);
            th = (headerOn() ? HEAD_H + HEAD_GAP : 0f) + rows.size() * ROW_H + 5f;
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(26f, panelW.update(dt, tw));
        height = Math.max(26f, panelH.update(dt, th));
    }

    private float iconAlpha(Row row) {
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
        SpriteAtlasTexture atlas = Canvas.spriteAtlas();
        if (medals()) {
            float bodyY = y;
            if (headerOn()) {
                HudChrome.canopyHeader(c, x, y, width, HEAD_H, Icons.SPARKLES, "Effects",
                        showCount.enabled() ? String.valueOf(rows.size()) : "", right);
                bodyY = y + HEAD_H + HEAD_GAP;
            }
            float r = MEDAL_SZ * 0.5f;
            float rowW = rows.size() * MEDAL_SZ + Math.max(0, rows.size() - 1) * MEDAL_GAP;
            float startX = right ? x + width - rowW - 2f : x + 2f;
            for (int i = 0; i < rows.size(); i++) {
                Row row = rows.get(i);
                boolean bad = harmful.enabled() && row.type.value().getCategory() == StatusEffectCategory.HARMFUL;
                boolean ending = row.ticks >= 0 && row.ticks <= warnTicks();
                int accentCol = ending ? Theme.WARN : bad ? CRIMSON : Theme.accent;
                float share = row.ticks < 0 ? 1f
                        : Math.min(1f, row.ticks / (float) Math.max(1, longest.getOrDefault(row.key, row.ticks)));
                float mx = startX + i * (MEDAL_SZ + MEDAL_GAP);
                float cx = mx + r;
                float cy = bodyY + r;
                Shape pill = Shape.circle(cx, cy, r);
                HudChrome.plate(c, pill, true);
                HudChrome.gaugeRing(c, cx, cy, r - 3.0f, 1.8f, share, accentCol);
                if (atlas != null) {
                    Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
                    c.sprite(sprite, cx - 5.5f, cy - 5.5f, 11f, 11f,
                            Canvas.multiplyAlpha(0xFFFFFFFF, iconAlpha(row)));
                }
                if (!row.level.isEmpty()) {
                    float lw = Fonts.TEXT_BOLD.width(row.level, 5.4f) + 4.5f;
                    Shape badge = Shape.rect(mx + MEDAL_SZ - lw + 2f, bodyY - 1f, lw, 8.2f, 4.1f);
                    c.fill(badge, Colors.alpha(Theme.DARK ? 0xFF0E1218 : 0xFFFFFFFF, 0.88f));
                    c.textCentered(Fonts.TEXT_BOLD, row.level, badge.x() + lw * 0.5f, badge.y() + 4.1f, 5.4f, accentCol);
                }
                float py = bodyY + MEDAL_SZ + 5.8f;
                HudChrome.badgeText(c, row.time, cx, py, 6.1f,
                        ending ? Theme.WARN : bad ? CRIMSON : Colors.alpha(Theme.TEXT, 0.92f));
            }
            return;
        }

        float bodyY = y;
        if (headerOn()) {
            HudChrome.canopyHeader(c, x, y, width, HEAD_H, Icons.SPARKLES, "Effects",
                    showCount.enabled() ? String.valueOf(rows.size()) : "", right);
            bodyY = y + HEAD_H + HEAD_GAP;
        }
        HudChrome.frame(c, x, bodyY, width, Math.max(ROW_H, height - (bodyY - y)), 0, right);
        float rowY = bodyY + 2f;
        for (Row row : rows) {
            boolean bad = harmful.enabled() && row.type.value().getCategory() == StatusEffectCategory.HARMFUL;
            boolean ending = row.ticks >= 0 && row.ticks <= warnTicks();
            int accentCol = ending ? Theme.WARN : bad ? CRIMSON : Theme.accent;
            float alpha = iconAlpha(row);

            float cy = rowY + ROW_H * 0.5f - (bar.enabled() && row.ticks >= 0 ? 1.2f : 0f);
            float ix = right ? x + width - PAD_X - ICON : x + PAD_X;
            c.rect(ix - 1.2f, cy - ICON * 0.5f - 1.2f, ICON + 2.4f, ICON + 2.4f, 3.6f,
                    Colors.alpha(accentCol, Theme.DARK ? 0.14f : 0.10f));
            if (atlas != null) {
                Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
                c.sprite(sprite, ix, cy - ICON * 0.5f, ICON, ICON, Canvas.multiplyAlpha(0xFFFFFFFF, alpha));
            }
            int nameColor = bad ? CRIMSON : Theme.TEXT;
            int timeColor = ending ? Theme.WARN : bad ? Colors.alpha(CRIMSON, 0.96f) : Theme.TEXT_DIM;
            FadeText timer = timers.computeIfAbsent(row.key, k -> new FadeText());
            if (right) {
                float nr = ix - 7.5f;
                float nw = nameChipWidth(row);
                float tx = nr - nw;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    HudChrome.chip(c, row.level, tx + adv + 4f, cy, Colors.alpha(accentCol, 0.18f), accentCol);
                }
                timer.drawRight(c, Fonts.TEXT_BOLD, row.time, x + PAD_X + timeWidth(row.time), cy, TIME, timeColor, dt);
            } else {
                float tx = ix + ICON + 7.5f;
                float adv = c.text(Fonts.TEXT_BOLD, row.name, tx, cy, NAME, nameColor);
                if (!row.level.isEmpty()) {
                    HudChrome.chip(c, row.level, tx + adv + 4f, cy, Colors.alpha(accentCol, 0.18f), accentCol);
                }
                timer.drawRight(c, Fonts.TEXT_BOLD, row.time, x + width - PAD_X, cy, TIME, timeColor, dt);
            }
            if (bar.enabled() && row.ticks >= 0) {
                float share = Math.min(1f, row.ticks / (float) Math.max(1, longest.getOrDefault(row.key, row.ticks)));
                HudChrome.bar(c, x + PAD_X, rowY + ROW_H - 3.6f, width - PAD_X * 2f, 1.6f, share, 0f, accentCol, right);
            }
            rowY += ROW_H;
        }
        if (timers.size() > 48) {
            timers.clear();
        }
    }
}

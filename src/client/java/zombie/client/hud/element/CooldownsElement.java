package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Odometer;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Active item cooldowns with a distinctive silhouette instead of another repetitive card table:
 * - "Медальоны" (default): Apple Watch complication pills with a live circular radial gauge around
 *   each item icon and a crisp tabular countdown badge.
 * - "Список": compact glass list with quiet micro-header and horizontal progress bars.
 */
public final class CooldownsElement extends HudElement {
    private static final String VIEW_MEDALS = "Медальоны";
    private static final String VIEW_LIST = "Список";

    private static final float MEDAL_SZ = 26f;
    private static final float MEDAL_GAP = 6f;
    private static final float MICRO_H = 11.5f;
    private static final float ROW_H = 21f;
    private static final float PAD_X = 8f;
    private static final float ICON = 12f;
    private static final float NAME_SIZE = 7.9f;
    private static final float TIME_SIZE = 7.4f;

    private final ModeSetting view = add(new ModeSetting("Вид", VIEW_MEDALS, VIEW_MEDALS, VIEW_LIST));
    private final ModeSetting format = add(new ModeSetting("Время", "Секунды", "Секунды", "Полоской", "Оба"));
    private final BoolSetting names = add(new BoolSetting("Названия предметов", true));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final Map<Identifier, Odometer> timers = new HashMap<>();
    private final Map<Identifier, Float> maxProgress = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private float dt;

    private record Row(Identifier group, ItemStack stack, String name, String time, float share) {
    }

    public CooldownsElement() {
        super("cooldowns", "Cooldowns", Icons.CLOCK, 0f, 0.49f);
        headerSetting(true).visibleWhen(() -> view.is(VIEW_LIST));
        names.visibleWhen(() -> view.is(VIEW_LIST));
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !collect(frame).isEmpty();
    }

    private List<Row> collect(HudFrame frame) {
        List<Row> result = new ArrayList<>();
        Set<Identifier> seen = new HashSet<>();
        if (frame.player != null) {
            ItemCooldownManager manager = frame.player.getItemCooldownManager();
            List<ItemStack> inventory = new ArrayList<>(42);
            for (int i = 0; i < frame.player.getInventory().size(); i++) {
                inventory.add(frame.player.getInventory().getStack(i));
            }
            for (ItemStack stack : inventory) {
                if (stack.isEmpty() || !manager.isCoolingDown(stack)) {
                    continue;
                }
                Identifier group = manager.getGroup(stack);
                if (!seen.add(group)) {
                    continue;
                }
                float progress = manager.getCooldownProgress(stack, 0f);
                if (progress <= 0.001f) {
                    continue;
                }
                float max = Math.max(progress, maxProgress.getOrDefault(group, progress));
                maxProgress.put(group, max);
                float estSeconds = estSeconds(frame.player, stack, progress);
                result.add(new Row(group, stack, shortName(stack), formatSeconds(estSeconds), progress));
            }
        }
        maxProgress.keySet().retainAll(seen);
        if (result.isEmpty() && frame.editing) {
            result.add(new Row(Identifier.ofVanilla("chorus_fruit"), new ItemStack(Items.CHORUS_FRUIT), "Плод хоруса", "0.3s", 0.34f));
            result.add(new Row(Identifier.ofVanilla("ender_pearl"), new ItemStack(Items.ENDER_PEARL), "Эндер-жемчуг", "0.6s", 0.64f));
        }
        return result;
    }

    private static float estSeconds(net.minecraft.entity.player.PlayerEntity player, ItemStack stack, float progress) {
        Item item = stack.getItem();
        if (item == Items.SHIELD) {
            return progress * 5f;
        }
        if (item == Items.GOLDEN_APPLE || item == Items.ENCHANTED_GOLDEN_APPLE) {
            return progress * 3f;
        }
        return progress;
    }

    private static String shortName(ItemStack stack) {
        String s = stack.getName().getString();
        return s.length() > 18 ? s.substring(0, 17) + "…" : s;
    }

    private static String formatSeconds(float sec) {
        return String.format(Locale.ROOT, "%.1fs", Math.max(0f, sec));
    }

    private boolean showTime() {
        return format.is("Секунды") || format.is("Оба");
    }

    private boolean showFill() {
        return format.is("Полоской") || format.is("Оба") || format.is("Секунды");
    }

    private boolean medals() {
        return view.is(VIEW_MEDALS);
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        rows.clear();
        rows.addAll(collect(frame));
        float tw;
        float th;
        if (medals()) {
            int n = Math.max(1, rows.size());
            tw = n * MEDAL_SZ + (n - 1) * MEDAL_GAP;
            th = MEDAL_SZ + (showTime() ? 10.5f : 0f);
        } else {
            float nameW = 0f;
            float timeW = 0f;
            for (Row row : rows) {
                if (names.enabled()) {
                    nameW = Math.max(nameW, Fonts.TEXT_BOLD.width(row.name, NAME_SIZE));
                }
                if (showTime()) {
                    timeW = Math.max(timeW, Fonts.TEXT_BOLD.width(row.time, TIME_SIZE));
                }
            }
            float bodyW = PAD_X * 2f + ICON + 9f + (names.enabled() ? nameW + 14f : 0f) + (showTime() ? Math.max(24f, timeW) : 28f);
            tw = Math.max(96f, bodyW);
            th = (headerOn() ? MICRO_H : 0f) + rows.size() * ROW_H + 5f;
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(26f, panelW.update(dt, tw));
        height = Math.max(26f, panelH.update(dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        if (medals()) {
            float r = MEDAL_SZ * 0.5f;
            for (int i = 0; i < rows.size(); i++) {
                Row row = rows.get(i);
                int col = row.share < 0.25f ? Theme.WARN : Theme.accent;
                float mx = x + i * (MEDAL_SZ + MEDAL_GAP);
                float cx = mx + r;
                float cy = y + r;
                Shape pill = Shape.circle(cx, cy, r);
                HudChrome.plate(c, pill, true);
                HudChrome.gaugeRing(c, cx, cy, r - 3.0f, 1.8f, Math.min(1f, row.share), col);
                if (showTime()) {
                    float tw = Fonts.TEXT_BOLD.width(row.time, 6.2f) + 5.5f;
                    float py = y + MEDAL_SZ + 1.5f;
                    c.textCentered(Fonts.TEXT_BOLD, row.time, cx + 0.4f, py + 4.4f, 6.2f, 0x55000000);
                    c.textCentered(Fonts.TEXT_BOLD, row.time, cx, py + 4.0f, 6.2f,
                            row.share < 0.25f ? Theme.WARN : Colors.alpha(Theme.TEXT, 0.90f));
                }
            }
            return;
        }

        float bodyY = y;
        if (headerOn()) {
            HudChrome.microHeader(c, x, y, width, "COOLDOWNS", String.valueOf(rows.size()), right);
            bodyY = y + MICRO_H;
        }
        HudChrome.frame(c, x, bodyY, width, Math.max(ROW_H, height - (bodyY - y)), 0, right);
        float rowY = bodyY + 2f;
        for (Row row : rows) {
            int col = row.share < 0.25f ? Theme.WARN : Theme.accent;
            float cy = rowY + ROW_H * 0.5f - (showFill() ? 1.2f : 0f);
            float tx = right ? x + width - PAD_X - ICON - 7.5f : x + PAD_X + ICON + 7.5f;
            if (names.enabled()) {
                if (right) {
                    c.textRight(Fonts.TEXT_BOLD, row.name, tx, cy + 0.1f, NAME_SIZE, Theme.TEXT);
                } else {
                    c.text(Fonts.TEXT_BOLD, row.name, tx, cy + 0.1f, NAME_SIZE, Theme.TEXT);
                }
            }
            if (showTime()) {
                Odometer timer = timers.computeIfAbsent(row.group, k -> new Odometer());
                float pillW = Fonts.TEXT_BOLD.width(row.time, TIME_SIZE) + 7f;
                float px = right ? x + PAD_X : x + width - PAD_X - pillW;
                c.rect(px, cy - 5.0f, pillW, 10f, 3.2f, Colors.alpha(col, Theme.DARK ? 0.16f : 0.12f));
                timer.draw(c, Fonts.TEXT_BOLD, row.time, px + pillW - 3.5f, cy + 0.1f, TIME_SIZE, col, dt);
            }
            if (showFill()) {
                HudChrome.bar(c, x + PAD_X, rowY + ROW_H - 3.6f, width - PAD_X * 2f, 1.6f,
                        Math.min(1f, row.share), 0f, col, right);
            }
            rowY += ROW_H;
        }
        if (timers.size() > 48) {
            timers.clear();
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (rows.isEmpty()) {
            return;
        }
        if (medals()) {
            float r = MEDAL_SZ * 0.5f;
            for (int i = 0; i < rows.size(); i++) {
                float cx = i * (MEDAL_SZ + MEDAL_GAP) + r;
                ItemIcons.draw(context, rows.get(i).stack, cx, r, 12.5f);
            }
            return;
        }
        boolean right = alignRight();
        float rowY = (headerOn() ? MICRO_H : 0f) + 2f;
        float ix = right ? width - PAD_X - ICON * 0.5f : PAD_X + ICON * 0.5f;
        for (Row row : rows) {
            float cy = rowY + ROW_H * 0.5f - (showFill() ? 1.2f : 0f);
            ItemIcons.draw(context, row.stack, ix, cy, 12f);
            rowY += ROW_H;
        }
    }
}

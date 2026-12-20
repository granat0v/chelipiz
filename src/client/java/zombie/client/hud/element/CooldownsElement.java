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
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Active item cooldowns: soft smoked glass card with smooth rounded progress fills sweeping
 * behind each row, item icons and crisp tabular countdown timers.
 */
public final class CooldownsElement extends HudElement {
    private static final float HEAD_H = 19f;
    private static final float ROW_H = 22f;
    private static final float PAD_X = 8f;
    private static final float ICON = 12f;
    private static final float NAME_SIZE = 8.6f;
    private static final float TIME_SIZE = 8.4f;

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
        super("cooldowns", "Cooldowns", Icons.CLOCK, 0.5f, 0.62f);
        headerSetting(true);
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
        if (item == Items.ENDER_PEARL) {
            return progress;
        }
        if (item == Items.CHORUS_FRUIT) {
            return progress;
        }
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

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        rows.clear();
        rows.addAll(collect(frame));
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
        float headW = headerOn() ? HudChrome.titleMinWidth("Cooldowns", String.valueOf(rows.size())) : 0f;
        float bodyW = PAD_X * 2f + ICON + 9f + (names.enabled() ? nameW + 14f : 0f) + (showTime() ? Math.max(24f, timeW) : 28f);
        float tw = Math.max(headW, bodyW);
        float th = (headerOn() ? HEAD_H : 3f) + rows.size() * ROW_H + 5f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(112f, panelW.update(dt, tw));
        height = Math.max(26f, panelH.update(dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        HudChrome.frame(c, x, y, width, height, 0, false);
        float rowY = y;
        if (headerOn()) {
            HudChrome.titleRow(c, x, y, width, HEAD_H, Icons.CLOCK, "Cooldowns", String.valueOf(rows.size()), right);
            rowY += HEAD_H + 2f;
        } else {
            rowY += 3f;
        }
        for (Row row : rows) {
            int col = row.share < 0.25f ? Theme.WARN : Theme.accent;
            if (showFill()) {
                float bw = width - 8f;
                float fw = Math.max(8f, bw * Math.min(1f, row.share));
                float fx = right ? x + width - 4f - fw : x + 4f;
                Shape bg = Shape.rect(fx, rowY + 1.5f, fw, ROW_H - 3f, 5f);
                c.fill(bg, Colors.alpha(col, Theme.DARK ? 0.16f : 0.12f));
            }
            float cy = rowY + ROW_H * 0.5f;
            float tx = right ? x + width - PAD_X - ICON - 8f : x + PAD_X + ICON + 8f;
            if (names.enabled()) {
                if (right) {
                    c.textRight(Fonts.TEXT_BOLD, row.name, tx, cy + 0.1f, NAME_SIZE, Theme.TEXT);
                } else {
                    c.text(Fonts.TEXT_BOLD, row.name, tx, cy + 0.1f, NAME_SIZE, Theme.TEXT);
                }
            }
            if (showTime()) {
                Odometer timer = timers.computeIfAbsent(row.group, k -> new Odometer());
                float rx = right ? x + PAD_X + Fonts.TEXT_BOLD.width(row.time, TIME_SIZE) : x + width - PAD_X;
                timer.draw(c, Fonts.TEXT_BOLD, row.time, rx, cy + 0.1f, TIME_SIZE, col, dt);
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
        boolean right = alignRight();
        float rowY = headerOn() ? HEAD_H + 2f : 3f;
        float ix = right ? width - PAD_X - ICON * 0.5f : PAD_X + ICON * 0.5f;
        for (Row row : rows) {
            ItemIcons.draw(context, row.stack, ix, rowY + ROW_H * 0.5f, 12f);
            rowY += ROW_H;
        }
    }
}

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
import zombie.mixin.client.ItemCooldownEntryAccessor;
import zombie.mixin.client.ItemCooldownManagerAccessor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Item cooldowns rendered from scratch as full-width horizontal fill bars inside a faceted glass
 * frame: square item slot, live fill sweep across the entire row, tabular timer and sharp bottom rail.
 */
public final class CooldownsElement extends HudElement {
    private static final float HEAD_H = 16.5f;
    private static final float ROW_H = 21f;
    private static final float SLOT = 15f;
    private static final float PAD_X = 6f;
    private static final float NAME = 8.6f;
    private static final float TIME = 8.8f;
    private static final float NAME_MAX = 84f;

    private final ModeSetting order = add(new ModeSetting("Порядок", "По остатку", "По остатку", "По появлению"));
    private final ModeSetting format = add(new ModeSetting("Остаток", "Секунды", "Секунды", "Проценты"));
    private final BoolSetting names = add(new BoolSetting("Названия предметов", true));
    private final BoolSetting bar = add(new BoolSetting("Полоска времени", true));
    private final BoolSetting attack = add(new BoolSetting("Перезарядка удара", false));
    private final NumberSetting maxRows = add(new NumberSetting("Максимум строк", 5, 1, 10, 1));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final Map<Identifier, ItemStack> stacks = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private final List<Identifier> seen = new ArrayList<>();
    private float dt;

    private record Row(String key, ItemStack stack, String name, float left, float share) {
    }

    public CooldownsElement() {
        super("cooldowns", "Cooldowns", Icons.TIMER, 0.5f, 0.8f);
        headerSetting(true);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || !rows.isEmpty();
    }

    private void collect(HudFrame frame) {
        rows.clear();
        ClientPlayerEntity player = frame.player;
        if (player != null) {
            ItemCooldownManager manager = player.getItemCooldownManager();
            float partial = frame.client.getRenderTickCounter().getTickProgress(true);
            if (manager instanceof ItemCooldownManagerAccessor access) {
                float now = access.zombie$tick() + partial;
                for (Map.Entry<Identifier, ?> entry : access.zombie$entries().entrySet()) {
                    int[] span = span(entry.getValue());
                    if (span == null || span[1] <= span[0]) {
                        continue;
                    }
                    float left = Math.max(0f, span[1] - now) / 20f;
                    float share = Math.max(0f, Math.min(1f, (span[1] - now) / (float) (span[1] - span[0])));
                    if (share <= 0f) {
                        continue;
                    }
                    ItemStack stack = stackFor(player, manager, entry.getKey());
                    String name = Fonts.TEXT.trim(stack.getItem().getName().getString(), NAME, NAME_MAX);
                    rows.add(new Row(entry.getKey().toString(), stack, name, left, share));
                    if (!seen.contains(entry.getKey())) {
                        seen.add(entry.getKey());
                    }
                }
            }
            if (attack.enabled()) {
                float progress = player.getAttackCooldownProgress(partial);
                if (progress < 0.999f) {
                    float total = 1f / Math.max(0.001f, player.getAttackCooldownProgressPerTick()) / 20f;
                    rows.add(new Row("attack", null, "Удар", total * (1f - progress), 1f - progress));
                }
            }
        }
        if (rows.isEmpty() && frame.editing) {
            rows.add(new Row("sample.pearl", new ItemStack(Items.ENDER_PEARL), new ItemStack(Items.ENDER_PEARL).getName().getString(), 0.6f, 0.6f));
            rows.add(new Row("sample.chorus", new ItemStack(Items.CHORUS_FRUIT), new ItemStack(Items.CHORUS_FRUIT).getName().getString(), 0.3f, 0.3f));
        }
        if (order.is("По остатку")) {
            rows.sort((a, b) -> Float.compare(a.left, b.left));
        } else {
            rows.sort((a, b) -> Integer.compare(index(a), index(b)));
        }
        seen.removeIf(id -> rows.stream().noneMatch(r -> r.key.equals(id.toString())));
        int cap = maxRows.get().intValue();
        while (rows.size() > cap) {
            rows.remove(rows.size() - 1);
        }
        if (stacks.size() > 32) {
            stacks.clear();
        }
    }

    private int index(Row row) {
        for (int i = 0; i < seen.size(); i++) {
            if (seen.get(i).toString().equals(row.key)) {
                return i;
            }
        }
        return Integer.MAX_VALUE;
    }

    private static int[] span(Object entry) {
        if (entry instanceof ItemCooldownEntryAccessor e) {
            return new int[]{e.zombie$start(), e.zombie$end()};
        }
        return null;
    }

    private ItemStack stackFor(ClientPlayerEntity player, ItemCooldownManager manager, Identifier group) {
        ItemStack cached = stacks.get(group);
        if (cached != null) {
            return cached;
        }
        ItemStack found = Registries.ITEM.getOptionalValue(group).map(ItemStack::new).orElse(ItemStack.EMPTY);
        if (found.isEmpty()) {
            var inventory = player.getInventory();
            for (int i = 0; i < inventory.size() && found.isEmpty(); i++) {
                ItemStack stack = inventory.getStack(i);
                if (!stack.isEmpty() && group.equals(manager.getGroup(stack))) {
                    found = new ItemStack(stack.getItem());
                }
            }
        }
        if (found.isEmpty()) {
            found = new ItemStack(Items.CLOCK);
        }
        stacks.put(group, found);
        return found;
    }

    private String time(Row row) {
        if (format.is("Проценты")) {
            return Math.round(row.share * 100f) + "%";
        }
        return row.left >= 10f ? String.format(Locale.ROOT, "%.0fs", row.left)
                : String.format(Locale.ROOT, "%.1fs", row.left);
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

    private float rowTop(int i) {
        return (headerOn() ? HEAD_H : 0f) + i * ROW_H;
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        collect(frame);
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            if (names.enabled()) {
                nameW = Math.max(nameW, Fonts.TEXT_BOLD.width(row.name, NAME));
            }
            timeW = Math.max(timeW, timeWidth(time(row)));
        }
        float headW = headerOn() ? HudChrome.tagWidth("COOLDOWNS") + 32f : 0f;
        float content = names.enabled() ? nameW + 14f + timeW : Math.max(timeW, 42f);
        float tw = Math.max(headW, PAD_X * 2f + SLOT + 7f + content);
        float th = (headerOn() ? HEAD_H : 0f) + rows.size() * ROW_H + 1f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(names.enabled() ? 88f : 56f, panelW.update(frame.dt, tw));
        height = Math.max(22f, panelH.update(frame.dt, th));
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
            HudChrome.headerBand(c, x, y, width, HEAD_H, "COOLDOWNS", String.format("%02d", rows.size()),
                    Theme.accent, Theme.ON_ACCENT, right);
            rowY += HEAD_H;
        }
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (i > 0) {
                HudChrome.gridH(c, x, rowY, width, Theme.DARK ? 0x16FFFFFF : 0x14000000);
            }
            boolean ending = row.left < 1f;
            int col = ending ? Theme.WARN : Theme.accent;
            // live horizontal progress wash sweeping across the entire row background
            float fillW = Math.max(2f, (width - 2f) * row.share);
            float fx = right ? x + width - 1f - fillW : x + 1f;
            c.rect(fx, rowY + 0.5f, fillW, ROW_H - 1f, 0f, Colors.alpha(col, 0.14f));
            if (bar.enabled()) {
                HudChrome.railBar(c, x + 1f, rowY + ROW_H - 2f, width - 2f, 1.5f, row.share, 0f, col, right);
            }
            float cy = rowY + ROW_H * 0.5f - (bar.enabled() ? 0.8f : 0f);
            float sx = right ? x + width - PAD_X - SLOT : x + PAD_X;
            HudChrome.cellBox(c, sx, cy - SLOT * 0.5f, SLOT, SLOT, Theme.DARK ? 0x24000000 : 0x16000000,
                    Colors.alpha(col, 0.45f));
            if (row.stack == null) {
                c.icon(Icons.SWORD, sx + SLOT * 0.5f, cy, 9.5f, col);
            }
            String t = time(row);
            if (right) {
                if (names.enabled()) {
                    c.textRight(Fonts.TEXT_BOLD, row.name, sx - 7f, cy, NAME, Theme.TEXT);
                }
                timers.computeIfAbsent(row.key, k -> new Odometer())
                        .draw(c, Fonts.TEXT_BOLD, t, x + PAD_X + timeWidth(t), cy, TIME, ending ? Theme.WARN : Theme.accent, dt);
            } else {
                if (names.enabled()) {
                    c.text(Fonts.TEXT_BOLD, row.name, sx + SLOT + 7f, cy, NAME, Theme.TEXT);
                }
                timers.computeIfAbsent(row.key, k -> new Odometer())
                        .draw(c, Fonts.TEXT_BOLD, t, x + width - PAD_X, cy, TIME, ending ? Theme.WARN : Theme.accent, dt);
            }
            rowY += ROW_H;
        }
        c.popClip();
        if (timers.size() > 32) {
            timers.clear();
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        boolean right = alignRight();
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float rowY = rowTop(i);
            float cy = rowY + ROW_H * 0.5f - (bar.enabled() ? 0.8f : 0f);
            if (row.stack == null || cy + 6f > height) {
                continue;
            }
            float sx = right ? width - PAD_X - SLOT : PAD_X;
            ItemIcons.draw(context, row.stack, sx + SLOT * 0.5f, cy, 11.5f);
        }
    }
}

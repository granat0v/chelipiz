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
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.mixin.client.ItemCooldownEntryAccessor;
import aquamarine.aquamarine2.mixin.client.ItemCooldownManagerAccessor;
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
 * Running item cooldowns (ender pearls, chorus fruit, shields after an axe hit, wind charges and
 * any item with a use cooldown), one row each: the item itself, its name, the time left and a bar.
 * Optionally the attack cooldown of the held weapon joins the list.
 */
public final class CooldownsElement extends HudElement {
    private static final float NAME = 9f;
    private static final float TIME = 9f;

    private final ModeSetting order = add(new ModeSetting("Порядок", "По остатку", "По остатку", "По появлению"));
    private final ModeSetting format = add(new ModeSetting("Остаток", "Секунды", "Секунды", "Проценты"));
    private final BoolSetting names = add(new BoolSetting("Названия предметов", true));
    private final BoolSetting bar = add(new BoolSetting("Полоска времени", true));
    private final BoolSetting attack = add(new BoolSetting("Перезарядка удара", false));
    private final NumberSetting maxRows = add(new NumberSetting("Максимум строк", 5, 1, 10, 1));
    /** Names longer than this are cut with an ellipsis (server items often carry long custom names). */
    private static final float NAME_MAX = 84f;

    private final ListBlock block = new ListBlock();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final Map<Identifier, ItemStack> stacks = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private final List<Identifier> seen = new ArrayList<>();
    private float dt;

    /** One cooldown. {@code stack} is null for the attack row. */
    private record Row(String key, ItemStack stack, String name, float left, float share) {
    }

    public CooldownsElement() {
        super("cooldowns", "Cooldowns", Icons.TIMER, 0.5f, 0.8f);
        views(true, VIEW_FULL);
        iconSideSetting();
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
                float now = access.aquamarine$tick() + partial;
                for (Map.Entry<Identifier, ?> entry : access.aquamarine$entries().entrySet()) {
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
                    // the item's own name, not a server's custom one; clipped so a long name can't stretch the block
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
            return new int[]{e.aquamarine$start(), e.aquamarine$end()};
        }
        return null;
    }

    /** An item for a cooldown group: one from the inventory that belongs to it, or the item with that id. */
    private ItemStack stackFor(ClientPlayerEntity player, ItemCooldownManager manager, Identifier group) {
        ItemStack cached = stacks.get(group);
        if (cached != null) {
            return cached;
        }
        // a plain item of that kind: copies of server items keep their custom models, which can be any size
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
        return row.left >= 10f ? String.format(Locale.ROOT, "%.0f с", row.left)
                : String.format(Locale.ROOT, "%.1f с", row.left);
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

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        collect(frame);
        block.update(view(), headerOn(), iconsRight(alignRight()), frame.dt);
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            if (names.enabled()) {
                nameW = Math.max(nameW, Fonts.TEXT.width(row.name, NAME));
            }
            timeW = Math.max(timeW, timeWidth(time(row)));
        }
        float content = names.enabled() ? nameW + 16f + timeW : Math.max(timeW, 44f);
        float tw = block.width(content, title());
        float th = block.height(rows.size());
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(names.enabled() ? 70f : 50f, panelW.update(frame.dt, tw));
        height = Math.max(20f, panelH.update(frame.dt, th));
    }

    private final ListBlock.Rows lines = new ListBlock.Rows() {
        @Override
        public int count() {
            return rows.size();
        }

        @Override
        public void icon(Canvas c, int index, float cx, float cy) {
            Row row = rows.get(index);
            if (row.stack == null) {
                c.icon(Icons.SWORD, cx, cy, 11f, Theme.accent);
            }
            // items are drawn by the game over the panel, see drawVanilla
        }

        @Override
        public void content(Canvas c, int index, float x, float right, float rowCy) {
            Row row = rows.get(index);
            boolean m = block.mirrored();
            // with the bar the text moves up a little, so the bar has the room under it
            float cy = bar.enabled() ? rowCy - 1.5f : rowCy;
            if (names.enabled()) {
                if (m) {
                    c.textRight(Fonts.TEXT, row.name, right, cy, NAME, Theme.TEXT);
                } else {
                    c.text(Fonts.TEXT, row.name, x, cy, NAME, Theme.TEXT);
                }
            }
            boolean ending = row.left < 1f;
            // with a name the time takes the far end; alone it leans to the icon side
            boolean atRight = names.enabled() != m;
            float timeRight = atRight ? right : x + timeWidth(time(row));
            timers.computeIfAbsent(row.key, k -> new Odometer())
                    .draw(c, Fonts.TEXT_BOLD, time(row), timeRight, cy, TIME, ending ? Theme.accent : Theme.TEXT_DIM, dt);
            if (bar.enabled()) {
                HudStyle.meter(c, x, rowCy + 4.5f, right - x, 1.5f, row.share, 0f, Colors.alpha(Theme.accent, 0.9f), m);
            }
        }
    };

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        block.render(c, frame, x, y, width, height, headerView, icon(), title(), lines, frame.dt);
        if (timers.size() > 32) {
            timers.clear();
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        float cx = block.iconCx(0f, width);
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float cy = block.rowCy(0f, i);
            if (row.stack == null || cy + 6f > height) {
                continue;
            }
            ItemIcons.draw(context, row.stack, cx, cy, ListBlock.ICON);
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

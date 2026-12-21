package zombie.client.hud.element;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;

/**
 * Minimalist smoked-glass inventory overview: clean 9x3 main grid (optionally with the hotbar or
 * packed to filled slots only), crisp counts and slim wear bars rendered over the vanilla item icons.
 */
public final class InventoryElement extends HudElement {
    private static final int COLS = 9;
    private static final float PAD_X = 5.5f;
    private static final float PAD_Y = 5.0f;
    private static final float HEAD_H = 18.5f;
    private static final float GAP = 2.0f;

    private final BoolSetting includeHotbar = add(new BoolSetting("Включая хотбар", false));
    private final BoolSetting compact = add(new BoolSetting("Компактный вид", false));
    private final BoolSetting hideEmpty = add(new BoolSetting("Скрывать пустой", false));
    private final BoolSetting slotBg = add(new BoolSetting("Фон слотов", false));
    private final NumberSetting slotSize = add(new NumberSetting("Размер слотов", 18, 14, 24, 1, "px"));
    private final BoolSetting counts = add(new BoolSetting("Количество", true));
    private final BoolSetting durability = add(new BoolSetting("Полоски прочности", true));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final List<Entry> shown = new ArrayList<>(36);
    private int filledCount;
    private int totalSlots;
    private int cols;
    private int rows;

    private record Entry(ItemStack stack, int slotIndex) {
    }

    public InventoryElement() {
        super("inventory", "Inventory", Icons.GRID, 0.0f, 0.72f);
        headerSetting(true);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (frame.editing) {
            return true;
        }
        return !hideEmpty.enabled() || filledCount > 0;
    }

    private void collect(HudFrame frame) {
        shown.clear();
        filledCount = 0;
        ClientPlayerEntity player = frame.player;
        int start = includeHotbar.enabled() ? 0 : 9;
        totalSlots = 36 - start;
        boolean sample = frame.editing && player != null && isRangeEmpty(player, start);
        if (sample) {
            ItemStack[] demo = demoStacks();
            for (int i = 0; i < totalSlots; i++) {
                ItemStack s = i < demo.length ? demo[i] : ItemStack.EMPTY;
                if (!s.isEmpty()) {
                    filledCount++;
                    shown.add(new Entry(s, i));
                } else if (!compact.enabled()) {
                    shown.add(new Entry(ItemStack.EMPTY, i));
                }
            }
        } else {
            for (int i = start; i < 36; i++) {
                ItemStack s = player == null ? ItemStack.EMPTY : player.getInventory().getStack(i);
                if (!s.isEmpty()) {
                    filledCount++;
                }
                if (!compact.enabled() || !s.isEmpty()) {
                    shown.add(new Entry(s, i - start));
                }
            }
        }
        if (compact.enabled()) {
            int n = Math.max(1, shown.size());
            cols = Math.min(COLS, n);
            rows = (int) Math.ceil(n / (float) COLS);
        } else {
            cols = COLS;
            rows = includeHotbar.enabled() ? 4 : 3;
        }
    }

    private static boolean isRangeEmpty(ClientPlayerEntity player, int start) {
        for (int i = start; i < 36; i++) {
            if (!player.getInventory().getStack(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static ItemStack[] demoStacks() {
        ItemStack pick = new ItemStack(Items.NETHERITE_PICKAXE);
        pick.setDamage((int) (pick.getMaxDamage() * 0.24f));
        return new ItemStack[]{
                new ItemStack(Items.GOLDEN_APPLE, 12),
                new ItemStack(Items.ENDER_PEARL, 8),
                new ItemStack(Items.TOTEM_OF_UNDYING, 1),
                new ItemStack(Items.OBSIDIAN, 64),
                new ItemStack(Items.END_CRYSTAL, 16),
                pick,
                new ItemStack(Items.EXPERIENCE_BOTTLE, 32),
                new ItemStack(Items.ARROW, 48)
        };
    }

    private float slotPx() {
        return slotSize.getFloat();
    }

    private float gridLeft(float x) {
        return x + PAD_X;
    }

    private float gridTop(float y) {
        return y + (headerOn() ? HEAD_H + 2.0f : PAD_Y);
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float sz = slotPx();
        float gw = cols * sz + Math.max(0, cols - 1) * GAP;
        float gh = rows * sz + Math.max(0, rows - 1) * GAP;
        float headW = headerOn() ? HudChrome.titleMinWidth("Inventory", filledCount + "/" + totalSlots) : 0f;
        float tw = Math.max(headW, PAD_X * 2f + gw);
        float th = (headerOn() ? HEAD_H + 2.0f : PAD_Y) + gh + PAD_Y;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(36f, panelW.update(frame.dt, tw));
        height = Math.max(24f, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        HudChrome.frame(c, x, y, width, height, 0, right);
        if (headerOn()) {
            String meta = compact.enabled() ? String.valueOf(filledCount) : filledCount + "/" + totalSlots;
            HudChrome.titleRow(c, x, y, width, HEAD_H - 1f, Icons.GRID, "Inventory", meta, right);
            HudChrome.softLine(c, x + PAD_X, y + HEAD_H - 1f, width - PAD_X * 2f, 0.7f);
        }
        if (compact.enabled() && shown.isEmpty()) {
            return;
        }
        float sz = slotPx();
        float gx = gridLeft(x);
        float gy = gridTop(y);
        float cellR = Math.min(4.2f, Math.max(2.6f, sz * 0.22f));
        boolean drawCells = slotBg.enabled();
        int hotbarStartRow = includeHotbar.enabled() && !compact.enabled() ? 3 : -1;

        if (hotbarStartRow > 0) {
            float divY = gy + hotbarStartRow * (sz + GAP) - GAP * 0.5f;
            HudChrome.softLine(c, gx + 1f, divY, width - PAD_X * 2f - 2f, 0.45f);
        }

        if (drawCells) {
            int cellBg = Theme.DARK ? 0x0CFFFFFF : 0x0A000000;
            int cellEdge = Theme.DARK ? 0x0EFFFFFF : 0x0C000000;
            for (int i = 0; i < shown.size(); i++) {
                int col = i % COLS;
                int row = i / COLS;
                float sx = gx + col * (sz + GAP);
                float sy = gy + row * (sz + GAP);
                if (sx + sz > x + width + 0.5f || sy + sz > y + height + 0.5f) {
                    continue;
                }
                Shape cell = Shape.rect(sx, sy, sz, sz, cellR);
                c.fill(cell, cellBg);
                c.stroke(cell, 0.45f, cellEdge);
            }
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (shown.isEmpty()) {
            return;
        }
        float sz = slotPx();
        float gx = gridLeft(0f);
        float gy = gridTop(0f);
        float itemSize = sz * 0.76f;
        for (int i = 0; i < shown.size(); i++) {
            ItemStack stack = shown.get(i).stack;
            if (stack.isEmpty()) {
                continue;
            }
            int col = i % COLS;
            int row = i / COLS;
            float sx = gx + col * (sz + GAP);
            float sy = gy + row * (sz + GAP);
            if (sx + sz > width + 0.5f || sy + sz > height + 0.5f) {
                continue;
            }
            ItemIcons.draw(context, stack, sx + sz * 0.5f, sy + sz * 0.5f, itemSize);
        }
    }

    @Override
    protected void renderOver(Canvas c, HudFrame frame, float x, float y) {
        if (shown.isEmpty() || (!counts.enabled() && !durability.enabled())) {
            return;
        }
        float sz = slotPx();
        float gx = gridLeft(x);
        float gy = gridTop(y);
        float countFont = Math.max(5.0f, Math.min(6.8f, sz * 0.34f));
        for (int i = 0; i < shown.size(); i++) {
            ItemStack stack = shown.get(i).stack;
            if (stack.isEmpty()) {
                continue;
            }
            int col = i % COLS;
            int row = i / COLS;
            float sx = gx + col * (sz + GAP);
            float sy = gy + row * (sz + GAP);
            if (sx + sz > x + width + 0.5f || sy + sz > y + height + 0.5f) {
                continue;
            }
            if (durability.enabled() && stack.isDamageable() && stack.getMaxDamage() > 0 && stack.getDamage() > 0) {
                float share = Easing.clamp01((stack.getMaxDamage() - stack.getDamage()) / (float) stack.getMaxDamage());
                int barCol = share < 0.2f ? Theme.WARN : Colors.lerp(Theme.WARN, Theme.accent, Easing.clamp01((share - 0.2f) / 0.55f));
                HudChrome.bar(c, sx + 2.5f, sy + sz - 2.3f, sz - 5f, 1.3f, share, 0f, barCol, false);
            }
            if (counts.enabled() && stack.getCount() > 1) {
                String txt = String.valueOf(stack.getCount());
                float tx = sx + sz - 1.2f;
                float ty = sy + sz - countFont * 0.45f - (durability.enabled() && stack.isItemBarVisible() ? 2.1f : 0.6f);
                c.textRight(Fonts.TEXT_BOLD, txt, tx + 0.5f, ty + 0.5f, countFont, 0xA8000000);
                c.textRight(Fonts.TEXT_BOLD, txt, tx, ty, countFont, Theme.DARK ? 0xFFF4F6FA : Theme.TEXT);
            }
        }
    }
}

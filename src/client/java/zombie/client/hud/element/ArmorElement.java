package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;

/**
 * Worn armor rendered from scratch as faceted tactical equipment cells with discrete
 * 5-segment durability bars, slot index tags (H/C/L/B) and bold tabular readouts.
 */
public final class ArmorElement extends HudElement {
    private static final String ROW = "Строкой";
    private static final String COLUMN = "Столбцом";
    private static final EquipmentSlot[] TOP_DOWN = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final float CELL_W = 30f;
    private static final float CELL_COMPACT = 25f;
    private static final float ITEM_BOX = 17f;
    private static final float HEAD_H = 16.5f;
    private static final float COL_ROW_H = 20f;
    private static final float PAD_X = 6f;

    private final ModeSetting layoutMode = add(new ModeSetting("Расположение", ROW, ROW, COLUMN));
    private final ModeSetting durability = add(new ModeSetting("Прочность", "Проценты", "Проценты", "Остаток", "Полоской", "Нет"));
    private final BoolSetting hands = add(new BoolSetting("Предметы в руках", false));
    private final BoolSetting hideEmpty = add(new BoolSetting("Скрывать пустые слоты", true));
    private final BoolSetting wearColor = add(new BoolSetting("Цвет по износу", true));
    private final ModeSetting order = add(new ModeSetting("Порядок", "Шлем первым", "Шлем первым", "Ботинки первыми"));
    private final BoolSetting names = add(new BoolSetting("Названия", false));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final List<Piece> pieces = new ArrayList<>();

    private record Piece(EquipmentSlot slot, ItemStack stack, float share, int left) {
    }

    public ArmorElement() {
        super("armor", "Armor", Icons.ARMOR, 0.74f, 1f);
        headerSetting(true).visibleWhen(this::columnMode);
        names.visibleWhen(this::columnMode);
    }

    private boolean columnMode() {
        return layoutMode.is(COLUMN);
    }

    @Override
    public boolean headerOn() {
        return columnMode() && super.headerOn();
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || !pieces.isEmpty();
    }

    private static String slotTag(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> "H";
            case CHEST -> "C";
            case LEGS -> "L";
            case FEET -> "B";
            case MAINHAND -> "M";
            case OFFHAND -> "O";
            default -> "?";
        };
    }

    private void collect(HudFrame frame) {
        pieces.clear();
        ClientPlayerEntity player = frame.player;
        List<EquipmentSlot> slots = new ArrayList<>(List.of(TOP_DOWN));
        if (order.is("Ботинки первыми")) {
            java.util.Collections.reverse(slots);
        }
        if (hands.enabled()) {
            slots.add(EquipmentSlot.MAINHAND);
            slots.add(EquipmentSlot.OFFHAND);
        }
        boolean any = false;
        for (EquipmentSlot slot : slots) {
            ItemStack stack = player == null ? ItemStack.EMPTY : player.getEquippedStack(slot);
            if (!stack.isEmpty() && slot != EquipmentSlot.MAINHAND && slot != EquipmentSlot.OFFHAND) {
                any = true;
            }
            if (stack.isEmpty() && hideEmpty.enabled()) {
                continue;
            }
            pieces.add(piece(slot, stack));
        }
        if (!any && !frame.editing) {
            pieces.clear();
        }
        if (pieces.isEmpty() && frame.editing) {
            pieces.add(piece(EquipmentSlot.HEAD, damaged(new ItemStack(Items.DIAMOND_HELMET), 0.2f)));
            pieces.add(piece(EquipmentSlot.CHEST, damaged(new ItemStack(Items.DIAMOND_CHESTPLATE), 0.05f)));
            pieces.add(piece(EquipmentSlot.LEGS, damaged(new ItemStack(Items.IRON_LEGGINGS), 0.55f)));
            pieces.add(piece(EquipmentSlot.FEET, damaged(new ItemStack(Items.DIAMOND_BOOTS), 0.86f)));
        }
    }

    private static ItemStack damaged(ItemStack stack, float worn) {
        stack.setDamage((int) (stack.getMaxDamage() * worn));
        return stack;
    }

    private static Piece piece(EquipmentSlot slot, ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageable() || stack.getMaxDamage() <= 0) {
            return new Piece(slot, stack, -1f, 0);
        }
        int left = stack.getMaxDamage() - stack.getDamage();
        return new Piece(slot, stack, left / (float) stack.getMaxDamage(), left);
    }

    private String value(Piece p) {
        if (p.share < 0f || p.stack.isEmpty()) {
            return "";
        }
        return switch (durability.get()) {
            case "Проценты" -> Math.round(p.share * 100f) + "%";
            case "Остаток" -> String.valueOf(p.left);
            default -> "";
        };
    }

    private int color(Piece p) {
        if (!wearColor.enabled() || p.share < 0f) {
            return Theme.TEXT_DIM;
        }
        if (p.share < 0.18f) {
            return Theme.WARN;
        }
        return Colors.lerp(Theme.WARN, Theme.accent, Easing.clamp01((p.share - 0.18f) / 0.55f));
    }

    private boolean textShown() {
        return durability.is("Проценты") || durability.is("Остаток");
    }

    private float cellW() {
        return textShown() ? CELL_W : CELL_COMPACT;
    }

    private float rowH() {
        if (textShown()) {
            return 37f;
        }
        return durability.is("Полоской") ? 30f : 25f;
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float tw;
        float th;
        if (columnMode()) {
            float nameW = 0f;
            float valW = 0f;
            for (Piece p : pieces) {
                if (names.enabled()) {
                    nameW = Math.max(nameW, Fonts.TEXT_BOLD.width(p.stack.getName().getString(), 8.4f));
                }
                valW = Math.max(valW, Fonts.TEXT_BOLD.width(value(p), 8.5f));
            }
            float headW = headerOn() ? HudChrome.tagWidth("ARMOR") + 28f : 0f;
            float content = (names.enabled() ? nameW + 10f : 0f) + (durability.is("Полоской") ? 38f : Math.max(24f, valW));
            tw = Math.max(headW, PAD_X * 2f + 16f + 6f + content);
            th = (headerOn() ? HEAD_H : 0f) + pieces.size() * COL_ROW_H + 1f;
        } else {
            int n = Math.max(1, pieces.size());
            tw = n * cellW();
            th = rowH();
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(24f, panelW.update(frame.dt, tw));
        height = Math.max(22f, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (pieces.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        HudChrome.frame(c, x, y, width, height, 0, true);
        c.pushClip(x, y, width, height);
        if (columnMode()) {
            float rowY = y;
            if (headerOn()) {
                HudChrome.headerBand(c, x, y, width, HEAD_H, "ARMOR", String.format("%02d", pieces.size()),
                        Theme.accent, Theme.ON_ACCENT, right);
                rowY += HEAD_H;
            }
            for (int i = 0; i < pieces.size(); i++) {
                Piece p = pieces.get(i);
                if (i > 0) {
                    HudChrome.gridH(c, x + 4f, rowY, width - 8f, Theme.DARK ? 0x12FFFFFF : 0x12000000);
                }
                int col = color(p);
                float cy = rowY + COL_ROW_H * 0.5f;
                float ix = right ? x + width - PAD_X - 15f : x + PAD_X;
                HudChrome.cellBox(c, ix, cy - 7.5f, 15f, 15f, Theme.DARK ? 0x20000000 : 0x12000000,
                        Colors.alpha(p.share >= 0f ? col : Theme.TEXT_FAINT, 0.35f));
                if (names.enabled()) {
                    if (right) {
                        c.textRight(Fonts.TEXT_BOLD, p.stack.getName().getString(), ix - 6f, cy, 8.4f, Theme.TEXT);
                    } else {
                        c.text(Fonts.TEXT_BOLD, p.stack.getName().getString(), ix + 21f, cy, 8.4f, Theme.TEXT);
                    }
                }
                if (durability.is("Полоской") && p.share >= 0f) {
                    float bw = 34f;
                    float bx = right ? x + PAD_X : x + width - PAD_X - bw;
                    HudChrome.segmentedBar(c, bx, cy - 1.5f, bw, 3f, 5, p.share, 0f, col, right);
                } else if (textShown()) {
                    String v = value(p);
                    if (!v.isEmpty()) {
                        if (right) {
                            c.text(Fonts.TEXT_BOLD, v, x + PAD_X, cy, 8.5f, col);
                        } else {
                            c.textRight(Fonts.TEXT_BOLD, v, x + width - PAD_X, cy, 8.5f, col);
                        }
                    }
                }
                rowY += COL_ROW_H;
            }
        } else {
            float cw = cellW();
            for (int i = 0; i < pieces.size(); i++) {
                Piece p = pieces.get(i);
                float cx = x + i * cw;
                if (i > 0) {
                    HudChrome.gridV(c, cx, y + 3f, height - 6f);
                }
                int col = color(p);
                // subtle slot index tag clear of corner brackets
                c.text(Fonts.TEXT_BOLD, slotTag(p.slot), cx + 3.8f, y + 7.2f, 5.2f, Colors.alpha(Theme.TEXT, 0.56f));
                if (p.stack.isEmpty()) {
                    c.rect(cx + (cw - 8f) * 0.5f, y + 7.5f, 8f, 8f, 1f, Colors.alpha(Theme.TEXT, 0.14f));
                }
                if (p.share >= 0f && (textShown() || durability.is("Полоской"))) {
                    float bw = cw - 7f;
                    float by = y + (textShown() ? height - 12f : height - 5.5f);
                    HudChrome.segmentedBar(c, cx + 3.5f, by, bw, 2.2f, 5, p.share, 0f, col, false);
                }
                if (textShown()) {
                    String v = value(p);
                    if (!v.isEmpty()) {
                        c.textCentered(Fonts.TEXT_BOLD, v, cx + cw * 0.5f, y + height - 5.5f, 7.1f,
                                p.share < 0.18f ? Theme.WARN : Theme.TEXT);
                    }
                }
            }
        }
        c.popClip();
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (columnMode()) {
            boolean right = alignRight();
            float base = headerOn() ? HEAD_H : 0f;
            float ix = right ? width - PAD_X - 15f : PAD_X;
            for (int i = 0; i < pieces.size(); i++) {
                float cy = base + i * COL_ROW_H + COL_ROW_H * 0.5f;
                if (!pieces.get(i).stack.isEmpty() && cy + 6f <= height) {
                    ItemIcons.draw(context, pieces.get(i).stack, ix + 7.5f, cy, 11.5f);
                }
            }
            return;
        }
        float cw = cellW();
        float itemCy = textShown() ? 14.5f : durability.is("Полоской") ? 13f : height * 0.5f;
        for (int i = 0; i < pieces.size(); i++) {
            Piece p = pieces.get(i);
            float cx = i * cw;
            if (!p.stack.isEmpty() && cx + cw <= width + 1f) {
                ItemIcons.draw(context, p.stack, cx + cw * 0.5f, itemCy, 14.5f);
            }
        }
    }
}

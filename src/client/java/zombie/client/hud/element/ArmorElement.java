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
 * Clean floating armor strip: smooth smoked-glass capsule with crisp item icons,
 * slim color-graded durability bars and bold percentage readouts — no grid walls or corner tags.
 */
public final class ArmorElement extends HudElement {
    private static final String ROW = "Строкой";
    private static final String COLUMN = "Столбцом";
    private static final EquipmentSlot[] TOP_DOWN = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final float CELL_W = 29f;
    private static final float CELL_COMPACT = 23f;
    private static final float HEAD_H = 19f;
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
            return 34f;
        }
        return durability.is("Полоской") ? 27f : 23f;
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
                valW = Math.max(valW, Fonts.TEXT_BOLD.width(value(p), 8.4f));
            }
            float headW = headerOn() ? HudChrome.titleMinWidth("Armor", String.valueOf(pieces.size())) : 0f;
            float content = (names.enabled() ? nameW + 10f : 0f) + (durability.is("Полоской") ? 38f : Math.max(24f, valW));
            tw = Math.max(headW, PAD_X * 2f + 16f + 6f + content);
            th = (headerOn() ? HEAD_H : 3f) + pieces.size() * COL_ROW_H + 5f;
        } else {
            int n = Math.max(1, pieces.size());
            tw = n * cellW() + 8f;
            th = rowH();
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(28f, panelW.update(frame.dt, tw));
        height = Math.max(22f, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (pieces.isEmpty()) {
            return;
        }
        boolean right = alignRight();
        if (columnMode()) {
            float rowY = y;
            if (headerOn()) {
                float tw = Math.min(width, HudChrome.tabWidth("Armor", String.valueOf(pieces.size())));
                HudChrome.tab(c, right ? x + width - tw : x, rowY, tw, HEAD_H - 1f, Icons.ARMOR, "Armor",
                        String.valueOf(pieces.size()), right);
                rowY += HEAD_H + 3f;
            }
            for (Piece p : pieces) {
                int col = color(p);
                float rh = COL_ROW_H - 1.5f;
                Shape card = right ? HudChrome.petalR(x, rowY, width, rh, 6.5f, 2f)
                        : HudChrome.petal(x, rowY, width, rh, 6.5f, 2f);
                HudChrome.plate(c, card, true);
                if (p.share >= 0f) {
                    float fw = Math.max(4f, width * p.share);
                    c.fill(Shape.rect(right ? x + width - fw : x, rowY, fw, rh, 3f), Colors.alpha(col, 0.22f));
                }
                float cy = rowY + rh * 0.5f;
                float ix = right ? x + width - PAD_X - 15f : x + PAD_X;
                if (names.enabled()) {
                    if (right) {
                        c.textRight(Fonts.TEXT_BOLD, p.stack.getName().getString(), ix - 5f, cy, 8.2f, Theme.TEXT);
                    } else {
                        c.text(Fonts.TEXT_BOLD, p.stack.getName().getString(), ix + 20f, cy, 8.2f, Theme.TEXT);
                    }
                }
                if (durability.is("Полоской") && p.share >= 0f) {
                    float bw = 34f;
                    float bx = right ? x + PAD_X : x + width - PAD_X - bw;
                    HudChrome.bar(c, bx, cy - 1.6f, bw, 3.2f, p.share, 0f, col, right);
                } else if (textShown()) {
                    String v = value(p);
                    if (!v.isEmpty()) {
                        if (right) {
                            c.text(Fonts.TEXT_BOLD, v, x + PAD_X, cy, 8.2f, col);
                        } else {
                            c.textRight(Fonts.TEXT_BOLD, v, x + width - PAD_X, cy, 8.2f, col);
                        }
                    }
                }
                rowY += COL_ROW_H;
            }
        } else {
            // 4 individual floating liquid-filled glass vials instead of one flat horizontal box!
            float cw = cellW();
            float startX = x + 4f;
            float vialGap = 3f;
            float vialW = cw - vialGap;
            for (int i = 0; i < pieces.size(); i++) {
                Piece p = pieces.get(i);
                float vx = startX + i * cw + vialGap * 0.5f;
                int col = color(p);
                Shape vial = HudChrome.petal(vx, y, vialW, height, 7.5f, 2.5f);
                HudChrome.plate(c, vial, true);
                if (p.share >= 0f) {
                    float pct = Math.max(0.08f, Math.min(1f, p.share));
                    float fh = height * pct;
                    Shape liquid = Shape.rect(vx + 0.5f, y + height - fh, vialW - 1f, fh, 5f);
                    c.shadow(liquid, 7f, Colors.alpha(col, 0.34f), false);
                    c.gradientV(liquid, Colors.alpha(col, 0.42f), Colors.alpha(col, 0.16f));
                    // thin luminous surface line on top of the liquid level
                    Shape line = Shape.rect(vx + 4f, y + height - fh, vialW - 8f, 1.5f, 0.75f);
                    c.fill(line, Colors.alpha(col, 0.92f));
                }
                c.stroke(vial, 0.75f, Colors.alpha(col, 0.45f));
                if (textShown()) {
                    String v = value(p);
                    if (!v.isEmpty()) {
                        c.textCentered(Fonts.TEXT_BOLD, v, vx + vialW * 0.5f, y + height - 6.5f, 7.2f,
                                p.share < 0.18f ? Theme.WARN : 0xFFFFFFFF);
                    }
                }
            }
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (columnMode()) {
            boolean right = alignRight();
            float base = headerOn() ? HEAD_H + 2f : 3f;
            float ix = right ? width - PAD_X - 15f : PAD_X;
            for (int i = 0; i < pieces.size(); i++) {
                float cy = base + i * COL_ROW_H + COL_ROW_H * 0.5f;
                if (!pieces.get(i).stack.isEmpty() && cy + 6f <= height) {
                    ItemIcons.draw(context, pieces.get(i).stack, ix + 7.5f, cy, 12f);
                }
            }
            return;
        }
        float cw = cellW();
        float startX = 4f;
        float itemCy = textShown() ? 11.5f : durability.is("Полоской") ? 11f : height * 0.5f;
        for (int i = 0; i < pieces.size(); i++) {
            Piece p = pieces.get(i);
            float cx = startX + i * cw;
            if (!p.stack.isEmpty() && cx + cw <= width + 1f) {
                ItemIcons.draw(context, p.stack, cx + cw * 0.5f, itemCy, 14.5f);
            }
        }
    }
}

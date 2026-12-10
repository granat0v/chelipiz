package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudStyle;
import aquamarine.aquamarine2.client.hud.ListBlock;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;

/**
 * Worn armor, minimal: the pieces with their durability, in a row (the default) or as a column with
 * a header. Durability can read as a percentage, as uses left, as a thin bar or not at all; the
 * value turns toward the warning color as a piece wears out.
 */
public final class ArmorElement extends HudElement {
    private static final String ROW = "Строкой";
    private static final String COLUMN = "Столбцом";
    private static final EquipmentSlot[] TOP_DOWN = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final float CELL = 24f;
    private static final float TEXT_CELL = 30f;
    private static final float PAD = 4f;
    private static final float GAP = 4f;
    private static final float ITEM = 16f;
    private static final float VALUE = 7.5f;

    private final ModeSetting layoutMode = add(new ModeSetting("Расположение", ROW, ROW, COLUMN));
    private final ModeSetting durability = add(new ModeSetting("Прочность", "Проценты", "Проценты", "Остаток", "Полоской", "Нет"));
    private final BoolSetting hands = add(new BoolSetting("Предметы в руках", false));
    private final BoolSetting hideEmpty = add(new BoolSetting("Скрывать пустые слоты", true));
    private final BoolSetting wearColor = add(new BoolSetting("Цвет по износу", true));
    private final ModeSetting order = add(new ModeSetting("Порядок", "Шлем первым", "Шлем первым", "Ботинки первыми"));
    private final BoolSetting names = add(new BoolSetting("Названия", false));

    private final ListBlock block = new ListBlock();
    private final Anim column = new Anim(0f, 12f);
    private final Anim split = new Anim(0f, 12f);
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final List<Piece> pieces = new ArrayList<>();

    /** One worn item; {@code share} is the durability left, negative for items that do not wear. */
    private record Piece(ItemStack stack, float share, int left) {
    }

    public ArmorElement() {
        super("armor", "Armor", Icons.ARMOR, 0.74f, 1f);
        views(true, VIEW_FULL);
        iconSideSetting();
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
            pieces.add(piece(stack));
        }
        if (!any && !frame.editing) {
            pieces.clear();
        }
        if (pieces.isEmpty() && frame.editing) {
            pieces.add(piece(damaged(new ItemStack(Items.DIAMOND_HELMET), 0.2f)));
            pieces.add(piece(damaged(new ItemStack(Items.DIAMOND_CHESTPLATE), 0.05f)));
            pieces.add(piece(damaged(new ItemStack(Items.IRON_LEGGINGS), 0.55f)));
            pieces.add(piece(damaged(new ItemStack(Items.DIAMOND_BOOTS), 0.86f)));
        }
    }

    private static ItemStack damaged(ItemStack stack, float worn) {
        stack.setDamage((int) (stack.getMaxDamage() * worn));
        return stack;
    }

    private static Piece piece(ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageable() || stack.getMaxDamage() <= 0) {
            return new Piece(stack, -1f, 0);
        }
        int left = stack.getMaxDamage() - stack.getDamage();
        return new Piece(stack, left / (float) stack.getMaxDamage(), left);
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
        if (p.share < 0.15f) {
            return Theme.WARN;
        }
        return Colors.lerp(Theme.WARN, Theme.TEXT_DIM, Easing.clamp01((p.share - 0.15f) / 0.45f));
    }

    private boolean textShown() {
        return durability.is("Проценты") || durability.is("Остаток");
    }

    private float cellH() {
        return textShown() ? CELL + 9f : durability.is("Полоской") ? CELL + 3f : CELL;
    }

    /** Cell width: wide enough for "100%" when the value is printed. */
    private float cellW() {
        return textShown() ? TEXT_CELL : CELL;
    }

    private float gapNow() {
        return HudStyle.GAP_SEMI + (GAP - HudStyle.GAP_SEMI) * split.get();
    }

    private float rowX(float x, int i) {
        float pad = PAD * (1f - split.get());
        return x + pad + i * (cellW() + gapNow());
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        boolean col = columnMode();
        column.update(frame.dt, col ? 1f : 0f);
        split.update(frame.dt, view() == View.FULL ? 0f : 1f);
        block.update(view(), headerOn(), iconsRight(alignRight()), frame.dt);
        float tw;
        float th;
        if (col) {
            float nameW = 0f;
            float valueW = 0f;
            for (Piece p : pieces) {
                if (names.enabled()) {
                    nameW = Math.max(nameW, Fonts.TEXT.width(p.stack.getName().getString(), 9f));
                }
                valueW = Math.max(valueW, Fonts.TEXT_BOLD.width(value(p), 9f));
            }
            float content = (names.enabled() ? nameW + 12f : 0f) + Math.max(valueW, durability.is("Полоской") ? 40f : 0f);
            tw = block.width(Math.max(content, 24f), title());
            th = block.height(pieces.size());
        } else {
            float pad = PAD * (1f - split.get());
            int n = Math.max(1, pieces.size());
            tw = pad * 2f + n * cellW() + (n - 1) * gapNow();
            th = pad * 2f + cellH();
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(20f, panelW.update(frame.dt, tw));
        height = Math.max(20f, panelH.update(frame.dt, th));
    }

    private final ListBlock.Rows lines = new ListBlock.Rows() {
        @Override
        public int count() {
            return pieces.size();
        }

        @Override
        public void icon(Canvas c, int index, float cx, float cy) {
        }

        @Override
        public void content(Canvas c, int index, float x, float right, float cy) {
            Piece p = pieces.get(index);
            boolean m = block.mirrored();
            if (names.enabled()) {
                String name = p.stack.getName().getString();
                if (m) {
                    c.textRight(Fonts.TEXT, name, right, cy, 9f, Theme.TEXT);
                } else {
                    c.text(Fonts.TEXT, name, x, cy, 9f, Theme.TEXT);
                }
            }
            String v = value(p);
            if (!v.isEmpty()) {
                // with a name the value takes the far end; alone it leans to the icon side
                boolean atRight = names.enabled() != m;
                if (atRight) {
                    c.textRight(Fonts.TEXT_BOLD, v, right, cy, 9f, color(p));
                } else {
                    c.text(Fonts.TEXT_BOLD, v, x, cy, 9f, color(p));
                }
            }
            if (durability.is("Полоской") && p.share >= 0f) {
                float bx = names.enabled() ? (m ? x : right - 40f) : x;
                float bw = names.enabled() ? 40f : right - x;
                c.rect(bx, cy - 1f, bw, 2f, 1f, Theme.HAIRLINE);
                c.rect(m && names.enabled() ? bx + bw * (1f - p.share) : bx, cy - 1f, bw * p.share, 2f, 1f,
                        wearColor.enabled() ? color(p) : Theme.accent);
            }
        }
    };

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (pieces.isEmpty()) {
            return;
        }
        if (columnMode()) {
            block.render(c, frame, x, y, width, height, headerView, icon(), title(), lines, frame.dt);
            return;
        }
        float sp = split.get();
        float pad = PAD * (1f - sp);
        if (sp < 0.5f) {
            c.pushAlpha(1f - sp * 2f);
            HudStyle.card(c, Shape.rect(x, y, width, height, HudStyle.R_CARD));
            for (int i = 0; i < pieces.size(); i++) {
                HudStyle.inner(c, Shape.rect(rowX(x, i), y + pad, cellW(), cellH(), Math.max(3f, HudStyle.R_CARD - pad)));
            }
            c.popAlpha();
        }
        float ch = cellH();
        c.pushClip(x - 2f, y - 2f, width + 4f, height + 4f);
        for (int i = 0; i < pieces.size(); i++) {
            float cx = rowX(x, i);
            if (sp > 0.01f) {
                c.pushAlpha(Easing.clamp01(sp * 1.6f));
                HudStyle.card(c, Shape.rect(cx, y + pad, cellW(), ch, HudStyle.R_PIECE));
                c.popAlpha();
            }
            Piece p = pieces.get(i);
            if (p.stack.isEmpty()) {
                c.rect(cx + (cellW() - 10f) * 0.5f, y + pad + 7f, 10f, 10f, 3f, Theme.HAIRLINE);
            }
            if (textShown()) {
                String v = value(p);
                if (!v.isEmpty()) {
                    c.textCentered(Fonts.TEXT_BOLD, v, cx + cellW() * 0.5f, y + pad + CELL + 2.5f, VALUE, color(p));
                }
            } else if (durability.is("Полоской") && p.share >= 0f) {
                float bw = cellW() - 8f;
                float by = y + pad + CELL - 1f;
                HudStyle.meter(c, cx + 4f, by, bw, 2f, p.share, 0f, wearColor.enabled() ? color(p) : Theme.accent, false);
            }
        }
        c.popClip();
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (columnMode()) {
            float cx = block.iconCx(0f, width);
            for (int i = 0; i < pieces.size(); i++) {
                float cy = block.rowCy(0f, i);
                if (!pieces.get(i).stack.isEmpty() && cy + 6f <= height) {
                    ItemIcons.draw(context, pieces.get(i).stack, cx, cy, ListBlock.ICON);
                }
            }
            return;
        }
        float pad = PAD * (1f - split.get());
        for (int i = 0; i < pieces.size(); i++) {
            Piece p = pieces.get(i);
            float x = rowX(0f, i);
            if (!p.stack.isEmpty() && x + cellW() <= width + 1f) {
                ItemIcons.draw(context, p.stack, x + cellW() * 0.5f, pad + CELL * 0.5f, ITEM);
            }
        }
    }

    // ------------------------------------------------------------------ the icon column (semi-split)

    @Override
    protected boolean hold(float lx, float ly) {
        return columnMode() && view() == View.SEMI && block.grabSpine(lx, ly, width, height);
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

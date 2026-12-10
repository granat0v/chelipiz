package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudStyle;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.hud.ListBlock;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.hud.Readouts;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * FPS, ping, speed, position and the rest of {@link Readouts}, laid out as one row, two rows or a
 * labelled column. Each layout has the three views: whole (one surface; two rows are two pills, the
 * shorter one on top, joined by rounded fillets), semi-split (the same body cut by thin straight gaps,
 * tight corners along the cuts; the column gets its own icon column) and split
 * (separate pills of one group). The column also gets the animated header.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float PAD = 10f;
    private static final float CELL_PAD = 9f;
    private static final float ROW_H = 24f;
    private static final float LABEL = 8.5f;
    private static final float DIVIDER = 8f;
    private static final float FILLET = 7f;
    /** Corners along the cuts of the semi-split view. */
    private static final float CUT = 4f;

    private final MultiSetting shownItems = add(new MultiSetting("Показывать", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    private final ModeSetting layoutMode = add(new ModeSetting("Расположение", "Строкой", "Строкой", "В две строки", "Столбцом"));
    private final BoolSetting labels;

    private final Readouts readouts = new Readouts();
    private final ListBlock block = new ListBlock();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Anim topW = new Anim(-1f, 12f);
    private final Anim gap = new Anim(0f, 12f);
    private final Anim topLean = new Anim(0.5f, 10f);
    private final Anim semiK = new Anim(0f, 12f);
    private List<Readouts.Item> items = List.of();
    private Mode mode = Mode.ROW;
    private int split;
    private float labelW;
    private float dt;

    private enum Mode { ROW, TWO_ROWS, COLUMN }

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
        views(true, VIEW_FULL);
        iconSideSetting();
        headerSetting(true).visibleWhen(() -> layoutMode.is("Столбцом"));
        labels = add(new BoolSetting("Подписи", true)).visibleWhen(() -> layoutMode.is("Столбцом"));
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    public boolean headerOn() {
        return mode == Mode.COLUMN && super.headerOn();
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !shownItems.get().isEmpty();
    }

    /** Which screen side the block leans to: -1 left, 0 centered, 1 right. */
    private int side() {
        float[] b = bounds();
        float cx = b[0] + b[2] * 0.5f;
        float sw = lastScreenW;
        if (cx < sw * 0.4f) {
            return -1;
        }
        return cx > sw * 0.6f ? 1 : 0;
    }

    private float lastScreenW = 960f;

    private float cellWidth(Readouts.Item item) {
        return readouts.itemWidth(item) + CELL_PAD * 2f;
    }

    private float gapTarget() {
        return switch (view()) {
            case FULL -> 0f;
            case SEMI -> HudStyle.GAP_SEMI;
            case SPLIT -> HudStyle.GAP_SPLIT + 1f;
        };
    }

    /** Inset of the inner pieces of the semi-split view from the edge of the body. */
    private float inset() {
        return HudStyle.INSET * semiK.get();
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        lastScreenW = frame.screenW;
        items = readouts.collect(frame, shownItems);
        readouts.update(items, frame.dt);
        mode = switch (layoutMode.get()) {
            case "В две строки" -> items.size() > 1 ? Mode.TWO_ROWS : Mode.ROW;
            case "Столбцом" -> Mode.COLUMN;
            default -> Mode.ROW;
        };
        float g = gap.update(frame.dt, gapTarget());
        float in = semiK.update(frame.dt, view() == View.SEMI ? 1f : 0f) * HudStyle.INSET;
        float tw;
        float th;
        float top = 0f;
        switch (mode) {
            case ROW -> {
                if (view() == View.FULL) {
                    tw = PAD * 2f + readouts.rowWidth(items, DIVIDER);
                } else {
                    tw = 0f;
                    for (Readouts.Item item : items) {
                        tw += cellWidth(item);
                    }
                    tw += Math.max(0, items.size() - 1) * g + in * 2f;
                }
                th = ROW_H;
            }
            case TWO_ROWS -> {
                split = readouts.splitShortFirst(items, DIVIDER);
                top = PAD * 2f + readouts.rowWidth(items.subList(0, split), DIVIDER);
                float bottom = PAD * 2f + readouts.rowWidth(items.subList(split, items.size()), DIVIDER);
                // the top pill always stays visibly shorter, so the fillets have room on both sides
                tw = Math.max(bottom, top + FILLET * 2f + 12f) + in * 2f;
                th = ROW_H * 2f + g;
            }
            default -> {
                block.rowH = 16f;
                block.update(view(), headerOn(), iconsRight(side() > 0), frame.dt);
                labelW = 0f;
                float valueW = 0f;
                for (Readouts.Item item : items) {
                    labelW = Math.max(labelW, Fonts.TEXT.width(item.label(), LABEL));
                    valueW = Math.max(valueW, readouts.valuesWidth(item));
                }
                float content = labels.enabled() ? labelW + 16f + valueW : valueW;
                tw = block.width(content, title());
                th = block.height(items.size());
            }
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
            topW.snap(top);
        }
        width = Math.max(40f, panelW.update(frame.dt, tw));
        height = Math.max(16f, panelH.update(frame.dt, th));
        topW.update(frame.dt, top);
    }

    private final ListBlock.Rows column = new ListBlock.Rows() {
        @Override
        public int count() {
            return items.size();
        }

        @Override
        public void icon(Canvas c, int index, float cx, float cy) {
            readouts.drawIcon(c, items.get(index), cx, cy);
        }

        @Override
        public void content(Canvas c, int index, float x, float right, float cy) {
            Readouts.Item item = items.get(index);
            if (block.mirrored()) {
                // on the right side everything leans to the screen edge: values first, labels by the icons
                if (labels.enabled()) {
                    c.textRight(Fonts.TEXT, item.label(), right, cy, LABEL, Theme.TEXT_DIM);
                    readouts.drawValues(c, item, x, cy, dt);
                } else {
                    readouts.drawValues(c, item, right - readouts.valuesWidth(item), cy, dt);
                }
                return;
            }
            if (labels.enabled()) {
                c.text(Fonts.TEXT, item.label(), x, cy, LABEL, Theme.TEXT_DIM);
                readouts.drawValues(c, item, right - readouts.valuesWidth(item), cy, dt);
            } else {
                readouts.drawValues(c, item, x, cy, dt);
            }
        }
    };

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (items.isEmpty()) {
            return;
        }
        switch (mode) {
            case ROW -> renderRow(c, frame, x, y);
            case TWO_ROWS -> renderTwoRows(c, frame, x, y);
            default -> block.render(c, frame, x, y, width, height, headerView, icon(), title(), column, frame.dt);
        }
    }

    private void renderRow(Canvas c, HudFrame frame, float x, float y) {
        float cy = y + height * 0.5f;
        float r = height * 0.5f;
        if (view() == View.FULL) {
            frame.panel(c, Shape.rect(x, y, width, height, r));
            c.pushClip(x, y, width, height);
            readouts.drawRow(c, items, x + PAD, cy, DIVIDER, dt);
            c.popClip();
            return;
        }
        boolean semi = view() == View.SEMI;
        float g = gap.get();
        float in = inset();
        float px = x + in;
        if (semi) {
            // one body holding a lighter piece per readout, like a segmented control
            HudStyle.card(c, Shape.rect(x, y, width, height, r));
            float ph = height - in * 2f;
            for (Readouts.Item item : items) {
                float cw = cellWidth(item);
                HudStyle.inner(c, Shape.rect(px, y + in, cw, ph, ph * 0.5f));
                px += cw + g;
            }
        } else {
            for (Readouts.Item item : items) {
                float cw = cellWidth(item);
                HudStyle.card(c, Shape.rect(px, y, cw, height, r));
                px += cw + g;
            }
        }
        px = x + in;
        c.pushClip(x, y, width, height);
        for (Readouts.Item item : items) {
            readouts.drawRow(c, List.of(item), px + CELL_PAD, cy, DIVIDER, dt);
            px += cellWidth(item) + g;
        }
        c.popClip();
    }

    private void renderTwoRows(Canvas c, HudFrame frame, float x, float y) {
        float g = gap.get();
        float tw = Math.min(topW.get() + inset() * 2f, width - FILLET * 2f - 4f);
        // the shorter top row leans to the screen side the block is on, or stays centered
        float lean = topLean.update(dt, side() * 0.5f + 0.5f);
        float tx = x + (width - tw) * lean;
        float r = ROW_H * 0.5f;
        float bottomY = y + ROW_H + g;
        switch (view()) {
            case FULL -> {
                Shape shape = Shape.rect(tx, y, tw, ROW_H + r).radii(r, r, 0f, 0f)
                        .fillet(x, y + ROW_H, width, ROW_H, r, FILLET);
                frame.panel(c, shape);
            }
            case SEMI -> {
                // one body, as in the whole view, holding a lighter piece for each row
                float in = inset();
                Shape shape = Shape.rect(tx, y, tw, ROW_H + g + r).radii(r, r, 0f, 0f)
                        .fillet(x, bottomY, width, ROW_H, r, FILLET);
                HudStyle.card(c, shape);
                float ph = ROW_H - in - g * 0.5f;
                HudStyle.inner(c, Shape.rect(tx + in, y + in, tw - in * 2f, ph, ph * 0.5f));
                HudStyle.inner(c, Shape.rect(x + in, bottomY + g * 0.5f, width - in * 2f, ph, ph * 0.5f));
            }
            case SPLIT -> {
                Shape topShape = Shape.rect(tx, y, tw, ROW_H, r);
                Shape bottomShape = Shape.rect(x, bottomY, width, ROW_H, r);
                int shadow = Colors.alpha(Theme.SHADOW, 0.6f);
                c.shadow(topShape, 16f, shadow, true);
                c.shadow(bottomShape, 16f, shadow, true);
                frame.surface(c, topShape);
                frame.surface(c, bottomShape);
                c.stroke(topShape, 1f, Theme.HAIRLINE);
                c.stroke(bottomShape, 1f, Theme.HAIRLINE);
            }
        }
        List<Readouts.Item> first = items.subList(0, Math.min(split, items.size()));
        List<Readouts.Item> second = items.subList(Math.min(split, items.size()), items.size());
        c.pushClip(x, y, width, height);
        float firstW = readouts.rowWidth(first, DIVIDER);
        float secondW = readouts.rowWidth(second, DIVIDER);
        readouts.drawRow(c, first, tx + (tw - firstW) * 0.5f, y + ROW_H * 0.5f + (view() == View.FULL ? 1f : 0f), DIVIDER, dt);
        float sx = x + PAD + Math.max(0f, width - PAD * 2f - secondW) * lean;
        readouts.drawRow(c, second, sx, bottomY + ROW_H * 0.5f, DIVIDER, dt);
        c.popClip();
    }

    // ------------------------------------------------------------------ the icon column (semi-split)

    @Override
    protected boolean hold(float lx, float ly) {
        return mode == Mode.COLUMN && view() == View.SEMI && block.grabSpine(lx, ly, width, height);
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

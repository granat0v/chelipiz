package zombie.client.hud.element;

import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.hud.HudStyle;
import zombie.client.hud.ListBlock;
import zombie.client.hud.Readouts;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * FPS, ping, speed, coordinates and the rest of {@link Readouts} in a single unified Liquid Glass
 * style (capsule row, smoothly filleted two-row capsule, or clean ListBlock column).
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float PAD = 11f;
    private static final float ROW_H = 23f;
    private static final float LABEL = 8.2f;
    private static final float DIVIDER = 10f;
    private static final float FILLET = 7f;

    private final MultiSetting shownItems = add(new MultiSetting("Показывать", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    private final ModeSetting layoutMode = add(new ModeSetting("Расположение", "Строкой", "Строкой", "В две строки", "Столбцом"));
    private final BoolSetting labels;

    private final Readouts readouts = new Readouts();
    private final ListBlock block = new ListBlock();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Anim topW = new Anim(-1f, 12f);
    private final Anim topLean = new Anim(0.5f, 10f);
    private List<Readouts.Item> items = List.of();
    private Mode mode = Mode.ROW;
    private int split;
    private float labelW;
    private float dt;
    private float lastScreenW = 960f;

    private enum Mode { ROW, TWO_ROWS, COLUMN }

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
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

    private int side() {
        float[] b = bounds();
        float cx = b[0] + b[2] * 0.5f;
        if (cx < lastScreenW * 0.4f) {
            return -1;
        }
        return cx > lastScreenW * 0.6f ? 1 : 0;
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
        float tw;
        float th;
        float top = 0f;
        switch (mode) {
            case ROW -> {
                tw = PAD * 2f + readouts.rowWidth(items, DIVIDER);
                th = ROW_H;
            }
            case TWO_ROWS -> {
                split = readouts.splitShortFirst(items, DIVIDER);
                top = PAD * 2f + readouts.rowWidth(items.subList(0, split), DIVIDER);
                float bottom = PAD * 2f + readouts.rowWidth(items.subList(split, items.size()), DIVIDER);
                tw = Math.max(bottom, top + FILLET * 2f + 12f);
                th = ROW_H * 2f;
            }
            default -> {
                block.rowH = 16.5f;
                block.update(headerOn(), iconsRight(side() > 0), frame.dt);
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
        width = Math.max(44f, panelW.update(frame.dt, tw));
        height = Math.max(18f, panelH.update(frame.dt, th));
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
        frame.panel(c, Shape.rect(x, y, width, height, r));
        c.pushClip(x, y, width, height);
        HudStyle.glowDot(c, x + 5.5f, cy, 1.4f, Theme.accent, 0.85f);
        readouts.drawRow(c, items, x + PAD + 1f, cy, DIVIDER, dt);
        c.popClip();
    }

    private void renderTwoRows(Canvas c, HudFrame frame, float x, float y) {
        float tw = Math.min(topW.get(), width - FILLET * 2f - 4f);
        float lean = topLean.update(dt, side() * 0.5f + 0.5f);
        float tx = x + (width - tw) * lean;
        float r = ROW_H * 0.5f;
        Shape shape = Shape.rect(tx, y, tw, ROW_H + r).radii(r, r, 0f, 0f)
                .fillet(x, y + ROW_H, width, ROW_H, r, FILLET);
        frame.panel(c, shape);
        List<Readouts.Item> first = items.subList(0, Math.min(split, items.size()));
        List<Readouts.Item> second = items.subList(Math.min(split, items.size()), items.size());
        c.pushClip(x, y, width, height);
        float firstW = readouts.rowWidth(first, DIVIDER);
        float secondW = readouts.rowWidth(second, DIVIDER);
        readouts.drawRow(c, first, tx + (tw - firstW) * 0.5f, y + ROW_H * 0.5f + 0.5f, DIVIDER, dt);
        HudStyle.divider(c, x + 12f, y + ROW_H, width - 24f, 0.7f);
        float sx = x + PAD + Math.max(0f, width - PAD * 2f - secondW) * lean;
        readouts.drawRow(c, second, sx, y + ROW_H * 1.5f, DIVIDER, dt);
        c.popClip();
    }
}

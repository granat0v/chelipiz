package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.hud.Readouts;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * Clean floating telemetry strip: crisp icons, bold tabular readouts and muted units
 * separated by tiny translucent dots inside one smooth smoked-glass capsule — zero harsh grids.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float PAD_X = 10f;
    private static final float GAP = 7.5f;
    private static final float ROW_H = 22f;
    private static final float HEAD_H = 19f;
    private static final float COL_ROW_H = 16.5f;

    private final MultiSetting shownItems = add(new MultiSetting("Показывать", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    private final ModeSetting layoutMode = add(new ModeSetting("Расположение", "Строкой", "Строкой", "В две строки", "Столбцом"));
    private final BoolSetting labels;

    private final Readouts readouts = new Readouts();
    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private List<Readouts.Item> items = List.of();
    private Mode mode = Mode.ROW;
    private int split;
    private float dt;

    private enum Mode { ROW, TWO_ROWS, COLUMN }

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
        labels = add(new BoolSetting("Подписи", true)).visibleWhen(() -> layoutMode.is("Столбцом"));
        headerSetting(false).visibleWhen(() -> layoutMode.is("Столбцом"));
    }

    @Override
    public boolean headerOn() {
        return layoutMode.is("Столбцом") && super.headerOn();
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !shownItems.selected().isEmpty();
    }

    private float rowWidth(List<Readouts.Item> list) {
        return PAD_X * 2f + readouts.rowWidth(list, GAP);
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        items = readouts.collect(frame, shownItems);
        if (items.isEmpty()) {
            width = 48f;
            height = ROW_H;
            return;
        }
        readouts.update(items, frame.dt);
        mode = switch (layoutMode.get()) {
            case "В две строки" -> items.size() > 1 ? Mode.TWO_ROWS : Mode.ROW;
            case "Столбцом" -> Mode.COLUMN;
            default -> Mode.ROW;
        };
        float tw;
        float th;
        switch (mode) {
            case ROW -> {
                tw = Math.max(48f, rowWidth(items));
                th = ROW_H;
            }
            case TWO_ROWS -> {
                split = Math.max(1, (items.size() + 1) / 2);
                tw = Math.max(48f, Math.max(rowWidth(items.subList(0, split)), rowWidth(items.subList(split, items.size()))));
                th = ROW_H * 2f - 2f;
            }
            default -> {
                float lw = 0f;
                float vw = 0f;
                for (Readouts.Item item : items) {
                    lw = Math.max(lw, HudChrome.microWidth(item.label()));
                    vw = Math.max(vw, readouts.valuesWidth(item));
                }
                float headMin = headerOn() ? HudChrome.titleMinWidth("Info", String.valueOf(items.size())) : 0f;
                tw = Math.max(headMin, (labels.enabled() ? lw + 12f : 0f) + vw + PAD_X * 2f + 16f);
                th = (headerOn() ? HEAD_H : 3f) + items.size() * COL_ROW_H + 4f;
            }
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(44f, panelW.update(frame.dt, tw));
        height = Math.max(18f, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (items.isEmpty()) {
            return;
        }
        HudChrome.frame(c, x, y, width, height, Theme.accent, false);
        switch (mode) {
            case ROW -> drawInline(c, items, x + PAD_X, y + height * 0.5f);
            case TWO_ROWS -> {
                List<Readouts.Item> top = items.subList(0, Math.min(split, items.size()));
                List<Readouts.Item> bot = items.subList(Math.min(split, items.size()), items.size());
                drawInline(c, top, x + PAD_X, y + ROW_H * 0.5f);
                HudChrome.softLine(c, x + 8f, y + ROW_H - 1f, width - 16f, 0.7f);
                drawInline(c, bot, x + PAD_X, y + ROW_H + (ROW_H - 2f) * 0.5f);
            }
            default -> drawColumn(c, x, y, alignRight());
        }
    }

    private void drawInline(Canvas c, List<Readouts.Item> list, float startX, float cy) {
        float px = startX;
        for (int i = 0; i < list.size(); i++) {
            Readouts.Item item = list.get(i);
            if (i > 0) {
                HudChrome.dot(c, px + GAP + 0.5f, cy, 1f);
                px += GAP * 2f + 1f;
            }
            readouts.drawIcon(c, item, px + Readouts.ICON * 0.5f, cy);
            readouts.drawValues(c, item, px + Readouts.ICON + Readouts.ICON_GAP, cy, dt);
            px += readouts.itemWidth(item);
        }
    }

    private void drawColumn(Canvas c, float x, float y, boolean right) {
        float rowY = y;
        if (headerOn()) {
            HudChrome.titleRow(c, x, y, width, HEAD_H, Icons.GAUGE, "Info", String.valueOf(items.size()), right);
            rowY += HEAD_H + 1f;
        } else {
            rowY += 3f;
        }
        for (Readouts.Item item : items) {
            float cy = rowY + COL_ROW_H * 0.5f;
            float vw = readouts.valuesWidth(item);
            if (right) {
                readouts.drawIcon(c, item, x + width - PAD_X - Readouts.ICON * 0.5f, cy);
                if (labels.enabled()) {
                    HudChrome.micro(c, item.label(), x + width - PAD_X - 15f - HudChrome.microWidth(item.label()), cy, Theme.TEXT_FAINT);
                }
                readouts.drawValues(c, item, x + PAD_X, cy, dt);
            } else {
                readouts.drawIcon(c, item, x + PAD_X + Readouts.ICON * 0.5f, cy);
                if (labels.enabled()) {
                    HudChrome.micro(c, item.label(), x + PAD_X + 15f, cy, Theme.TEXT_FAINT);
                }
                readouts.drawValues(c, item, x + width - PAD_X - vw, cy, dt);
            }
            rowY += COL_ROW_H;
        }
    }
}

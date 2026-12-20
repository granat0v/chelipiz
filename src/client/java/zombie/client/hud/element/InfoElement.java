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
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * Faceted telemetry strip/matrix/table built from scratch on {@link HudChrome}.
 * Each cell stacks a tracked uppercase micro-label over bold tabular values inside a sharp
 * glass frame with crisp 0.75 px grid rules and corner viewfinder brackets.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float CELL_PAD_X = 8f;
    private static final float ROW_H = 29f;
    private static final float HEAD_H = 16f;
    private static final float COL_ROW_H = 17f;
    private static final float VAL_SIZE = 9.4f;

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

    private static String shortLabel(Readouts.Item item) {
        return switch (item.key()) {
            case "fps" -> "FPS";
            case "ping" -> "PING";
            case "speed" -> "SPD";
            case "xyz" -> "POS";
            case "nether" -> "NETHER";
            case "dir" -> "DIR";
            case "clock" -> "TIME";
            case "server" -> "HOST";
            default -> HudChrome.upper(item.label());
        };
    }

    private float cellWidth(Readouts.Item item) {
        float lw = HudChrome.microWidth(shortLabel(item));
        float vw = readouts.valuesWidth(item);
        return Math.max(lw, vw) + CELL_PAD_X * 2f;
    }

    private float rowTotalWidth(List<Readouts.Item> list) {
        float w = 0f;
        for (Readouts.Item item : list) {
            w += cellWidth(item);
        }
        return w;
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        items = readouts.collect(frame, shownItems);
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
                tw = Math.max(48f, rowTotalWidth(items));
                th = ROW_H;
            }
            case TWO_ROWS -> {
                split = Math.max(1, (items.size() + 1) / 2);
                float w1 = rowTotalWidth(items.subList(0, split));
                float w2 = rowTotalWidth(items.subList(split, items.size()));
                tw = Math.max(48f, Math.max(w1, w2));
                th = ROW_H * 2f;
            }
            default -> {
                float lw = 0f;
                float vw = 0f;
                for (Readouts.Item item : items) {
                    lw = Math.max(lw, HudChrome.microWidth(shortLabel(item)));
                    vw = Math.max(vw, readouts.valuesWidth(item));
                }
                float headMin = headerOn() ? HudChrome.tagWidth("TELEMETRY") + 28f : 0f;
                tw = Math.max(headMin, (labels.enabled() ? lw + 16f : 0f) + vw + 16f);
                th = (headerOn() ? HEAD_H : 0f) + items.size() * COL_ROW_H + 2f;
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
        boolean right = alignRight();
        HudChrome.frame(c, x, y, width, height, Theme.accent, true);
        c.pushClip(x, y, width, height);
        switch (mode) {
            case ROW -> drawStrip(c, items, x, y, width, ROW_H);
            case TWO_ROWS -> {
                List<Readouts.Item> top = items.subList(0, Math.min(split, items.size()));
                List<Readouts.Item> bot = items.subList(Math.min(split, items.size()), items.size());
                drawStrip(c, top, x, y, width, ROW_H);
                HudChrome.gridH(c, x, y + ROW_H, width);
                drawStrip(c, bot, x, y + ROW_H, width, ROW_H);
            }
            default -> drawTable(c, x, y, right);
        }
        c.popClip();
    }

    private void drawStrip(Canvas c, List<Readouts.Item> list, float x, float y, float totalW, float h) {
        if (list.isEmpty()) {
            return;
        }
        float rawW = rowTotalWidth(list);
        float extra = Math.max(0f, totalW - rawW) / list.size();
        float cx = x;
        for (int i = 0; i < list.size(); i++) {
            Readouts.Item item = list.get(i);
            float cw = cellWidth(item) + extra;
            // dark scrim strip across the top of each frame over bright sky backdrops
            c.rect(cx + 0.5f, y + 0.5f, cw - 1f, 11.5f, 0f, Theme.DARK ? 0x3A000000 : 0x10000000);
            c.rect(cx + 0.5f, y + 12f, cw - 1f, h - 12.5f, 0f, Theme.DARK ? 0x20000000 : 0x06000000);
            if (i > 0) {
                HudChrome.gridV(c, cx, y + 1f, h - 2f);
            }
            if (i == 0) {
                HudChrome.gridH(c, x + 0.5f, y + 11.5f, totalW - 1f, Theme.DARK ? 0x26FFFFFF : 0x18000000);
            }
            int lblCol = i == 0 ? Theme.accent : Colors.alpha(Theme.TEXT, 0.88f);
            HudChrome.micro(c, shortLabel(item), cx + CELL_PAD_X, y + 6.5f, lblCol);
            readouts.drawValues(c, item, cx + CELL_PAD_X, y + h - 8.2f, dt);
            cx += cw;
        }
    }

    private void drawTable(Canvas c, float x, float y, boolean right) {
        float rowY = y;
        if (headerOn()) {
            HudChrome.headerBand(c, x, y, width, HEAD_H, "TELEMETRY", String.format("%02d", items.size()),
                    Theme.accent, Theme.ON_ACCENT, right);
            rowY += HEAD_H;
        }
        for (int i = 0; i < items.size(); i++) {
            Readouts.Item item = items.get(i);
            if (i > 0) {
                HudChrome.gridH(c, x + 6f, rowY, width - 12f, Theme.DARK ? 0x12FFFFFF : 0x12000000);
            }
            float cy = rowY + COL_ROW_H * 0.5f + 0.5f;
            float vw = readouts.valuesWidth(item);
            if (right) {
                if (labels.enabled()) {
                    String l = shortLabel(item);
                    HudChrome.micro(c, l, x + width - 8f - HudChrome.microWidth(l), cy, Theme.TEXT_FAINT);
                }
                readouts.drawValues(c, item, x + 8f, cy, dt);
            } else {
                if (labels.enabled()) {
                    HudChrome.micro(c, shortLabel(item), x + 8f, cy, Theme.TEXT_FAINT);
                }
                readouts.drawValues(c, item, x + width - 8f - vw, cy, dt);
            }
            rowY += COL_ROW_H;
        }
    }
}

package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.hud.Readouts;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * FPS, ping, speed, position and the rest of {@link Readouts}, laid out as one row, two rows or a
 * labelled column (HUD setting). Two rows are two pills, the shorter one on top, joined by plain
 * rounded fillets into one shape.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float PAD = 10f;
    private static final float ROW_H = 24f;
    private static final float LINE = 15f;
    private static final float LABEL = 8.5f;
    private static final float DIVIDER = 8f;
    private static final float FILLET = 7f;

    private final Readouts readouts = new Readouts();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Anim topW = new Anim(-1f, 12f);
    private List<Readouts.Item> items = List.of();
    private Mode mode = Mode.ROW;
    private int split;

    private enum Mode { ROW, TWO_ROWS, COLUMN }

    public InfoElement() {
        super("info", "Информация", Icons.GAUGE, 0f, 0f);
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !frame.settings.info.get().isEmpty();
    }

    @Override
    protected void layout(HudFrame frame) {
        items = readouts.collect(frame, frame.settings.info);
        readouts.update(items, frame.dt);
        mode = switch (frame.settings.infoLayout.get()) {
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
                // the top pill always stays visibly shorter, so the fillets have room on both sides
                tw = Math.max(bottom, top + FILLET * 2f + 12f);
                th = ROW_H * 2f;
            }
            default -> {
                float labelW = 0f;
                float valueW = 0f;
                for (Readouts.Item item : items) {
                    labelW = Math.max(labelW, Fonts.TEXT.width(item.label(), LABEL));
                    valueW = Math.max(valueW, readouts.valuesWidth(item));
                }
                tw = PAD + Readouts.ICON + 6f + labelW + 16f + valueW + PAD;
                th = PAD * 2f + items.size() * LINE - 2f;
            }
        }
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
            topW.snap(top);
        }
        width = Math.max(40f, panelW.update(frame.dt, tw));
        height = Math.max(LINE, panelH.update(frame.dt, th));
        topW.update(frame.dt, top);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (items.isEmpty()) {
            return;
        }
        float dt = frame.dt;
        switch (mode) {
            case ROW -> {
                frame.panel(c, Shape.rect(x, y, width, height, height * 0.5f));
                c.pushClip(x, y, width, height);
                readouts.drawRow(c, items, x + PAD, y + height * 0.5f, DIVIDER, dt);
                c.popClip();
            }
            case TWO_ROWS -> {
                float tw = Math.min(topW.get(), width - FILLET * 2f - 4f);
                float tx = x + (width - tw) * 0.5f;
                float r = ROW_H * 0.5f;
                Shape shape = Shape.rect(tx, y, tw, ROW_H + r).radii(r, r, 0f, 0f)
                        .fillet(x, y + ROW_H, width, ROW_H, r, FILLET);
                frame.panel(c, shape);
                List<Readouts.Item> first = items.subList(0, Math.min(split, items.size()));
                List<Readouts.Item> second = items.subList(Math.min(split, items.size()), items.size());
                c.pushClip(x, y, width, height);
                float firstW = readouts.rowWidth(first, DIVIDER);
                float secondW = readouts.rowWidth(second, DIVIDER);
                readouts.drawRow(c, first, x + (width - firstW) * 0.5f, y + ROW_H * 0.5f + 1f, DIVIDER, dt);
                readouts.drawRow(c, second, x + (width - secondW) * 0.5f, y + ROW_H * 1.5f, DIVIDER, dt);
                c.popClip();
            }
            default -> {
                frame.panel(c, Shape.rect(x, y, width, height, 10f));
                c.pushClip(x, y, width, height);
                float right = x + width - PAD;
                for (int i = 0; i < items.size(); i++) {
                    Readouts.Item item = items.get(i);
                    float cy = y + PAD + LINE * 0.5f - 1f + i * LINE;
                    readouts.drawIcon(c, item, x + PAD + Readouts.ICON * 0.5f, cy);
                    c.text(Fonts.TEXT, item.label(), x + PAD + Readouts.ICON + 6f, cy, LABEL, Theme.TEXT_DIM);
                    readouts.drawValues(c, item, right - readouts.valuesWidth(item), cy, dt);
                }
                c.popClip();
            }
        }
    }
}

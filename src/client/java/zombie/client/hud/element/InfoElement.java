package zombie.client.hud.element;

import net.minecraft.client.MinecraftClient;
import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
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

import java.util.ArrayList;
import java.util.List;

/**
 * Quiet Stealth Wave telemetry bar: sits as a single slim macOS-style wave notch hugging only its
 * own content at the top edge (with optional two-tier split, configurable separators, brand mark
 * and independent floating chips).
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final String SEP_LINE = "Линия";
    private static final String SEP_DOT = "Точка";
    private static final String SEP_SPACE = "Пробел";

    private static final String STYLE_BAR = "Единая волна";
    private static final String STYLE_CHIPS = "Раздельные чипы";

    private static final float BAR_H = 21f;
    private static final float SUB_H = 16f;
    private static final float GAP_X = 4f;
    private static final float GAP_Y = 3f;
    private static final float PAD_X = 9.5f;
    private static final float CHIP_PAD = 7.5f;
    private static final float SEP_GAP = 6.5f;

    private final Readouts readouts = new Readouts();
    private final Anim boxW = new Anim(140f, 14f);
    private final Anim boxH = new Anim(BAR_H, 14f);
    private final List<Readouts.Item> topItems = new ArrayList<>();
    private final List<Readouts.Item> bottomItems = new ArrayList<>();

    private final MultiSetting shownItems = add(new MultiSetting("Показывать", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    private final ModeSetting viewStyle = add(new ModeSetting("Компоновка", STYLE_BAR, STYLE_BAR, STYLE_CHIPS));
    private final ModeSetting separator = add(new ModeSetting("Разделители", SEP_LINE, SEP_LINE, SEP_DOT, SEP_SPACE));
    private final BoolSetting brand = add(new BoolSetting("Знак клиента", false));
    private final BoolSetting wordmark = add(new BoolSetting("Надпись Zombie", false));
    private final BoolSetting splitRows = add(new BoolSetting("Два яруса", false));
    private final BoolSetting flipRows = add(new BoolSetting("Вторая строка сверху", false));

    private boolean reordering;
    private float dragStartY;

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
        wordmark.visibleWhen(brand::enabled);
        separator.visibleWhen(() -> viewStyle.is(STYLE_BAR));
        flipRows.visibleWhen(splitRows::enabled);
    }

    @Override
    protected boolean hold(float lx, float ly) {
        if (!splitRows.enabled() || bottomItems.isEmpty()) {
            return false;
        }
        reordering = true;
        dragStartY = ly;
        return true;
    }

    @Override
    protected void clickDrag(float lx, float ly) {
        if (!reordering) {
            return;
        }
        float dy = ly - dragStartY;
        if (dy < -7f && !flipRows.enabled()) {
            flipRows.set(true);
            dragStartY = ly;
        } else if (dy > 7f && flipRows.enabled()) {
            flipRows.set(false);
            dragStartY = ly;
        }
    }

    @Override
    protected void clickRelease(float lx, float ly) {
        if (reordering) {
            reordering = false;
            zombie.client.hud.HudManager.save();
        }
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || !shownItems.get().isEmpty() || brand.enabled();
    }

    private static boolean isBottomKey(String key) {
        return "xyz".equals(key) || "nether".equals(key) || "dir".equals(key) || "server".equals(key);
    }

    private float brandWidth() {
        if (!brand.enabled()) {
            return 0f;
        }
        float w = 10.5f;
        if (wordmark.enabled()) {
            w += 4.5f + Fonts.BRAND.width("Zombie", 8.2f);
        }
        return w;
    }

    private float sepSpan() {
        return separator.is(SEP_SPACE) ? 8.5f : SEP_GAP * 2f + 1f;
    }

    private float barWidth(List<Readouts.Item> list, boolean includeBrand) {
        float w = PAD_X * 2f;
        boolean any = false;
        if (includeBrand) {
            w += brandWidth();
            any = true;
        }
        for (Readouts.Item item : list) {
            if (any) {
                w += sepSpan();
            }
            w += readouts.itemWidth(item);
            any = true;
        }
        return Math.max(28f, w);
    }

    private float chipsWidth(List<Readouts.Item> list, boolean includeBrand) {
        float w = includeBrand ? CHIP_PAD * 2f + brandWidth() + (list.isEmpty() ? 0f : GAP_X) : 0f;
        for (int i = 0; i < list.size(); i++) {
            w += CHIP_PAD * 2f + readouts.itemWidth(list.get(i)) + (i > 0 ? GAP_X : 0f);
        }
        return Math.max(28f, w);
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        List<Readouts.Item> all = readouts.collect(frame, shownItems);
        readouts.update(all, dt);
        topItems.clear();
        bottomItems.clear();
        if (splitRows.enabled()) {
            for (Readouts.Item item : all) {
                if (isBottomKey(item.key())) {
                    bottomItems.add(item);
                } else {
                    topItems.add(item);
                }
            }
            if (topItems.isEmpty() && !bottomItems.isEmpty()) {
                topItems.addAll(bottomItems);
                bottomItems.clear();
            }
        } else {
            topItems.addAll(all);
        }

        boolean chips = viewStyle.is(STYLE_CHIPS);
        float wTop = chips ? chipsWidth(topItems, brand.enabled()) : barWidth(topItems, brand.enabled());
        float wBot = bottomItems.isEmpty() ? 0f : barWidth(bottomItems, false);
        float targetW = Math.max(wTop, wBot);
        float targetH = bottomItems.isEmpty() ? BAR_H : BAR_H + GAP_Y + SUB_H;
        width = boxW.update(dt, Math.max(36f, targetW));
        height = boxH.update(dt, targetH);
    }

    private void drawSep(Canvas c, float cx, float cy) {
        if (separator.is(SEP_LINE)) {
            HudChrome.vSep(c, cx, cy, 9f, 1f);
        } else if (separator.is(SEP_DOT)) {
            HudChrome.dot(c, cx, cy, 1f);
        }
    }

    private float drawBrand(Canvas c, float x, float cy) {
        c.icon(Icons.LOGO, x + 5.2f, cy, 10.5f, Theme.accent);
        float adv = 10.5f;
        if (wordmark.enabled()) {
            adv += 4.5f;
            c.text(Fonts.BRAND, "Zombie", x + adv, cy + 0.35f, 8.2f, Theme.TEXT);
            adv += Fonts.BRAND.width("Zombie", 8.2f);
        }
        return adv;
    }

    /** -1 left, 0 center, 1 right — aligns chips, main bar and second tier to whichever screen edge Info sits on. */
    private int side(HudFrame frame, float x) {
        float cx = x + width * 0.5f;
        return cx < frame.screenW * 0.35f ? -1 : cx > frame.screenW * 0.65f ? 1 : 0;
    }

    private float alignX(float x, float itemW, int side) {
        return switch (side) {
            case 1 -> x + (width - itemW);
            case 0 -> x + (width - itemW) * 0.5f;
            default -> x;
        };
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float dt = frame.dt;
        boolean chips = viewStyle.is(STYLE_CHIPS);
        boolean atTop = atTopEdge();
        float reach = topReach();
        boolean twoTier = !bottomItems.isEmpty();
        boolean flipped = twoTier && flipRows.enabled();
        float mainY = flipped ? y + SUB_H + GAP_Y : y;
        float subY = flipped ? y : y + BAR_H + GAP_Y;
        boolean mainAtTop = atTop && !flipped;
        int align = side(frame, x);

        if (chips) {
            float totalW = chipsWidth(topItems, brand.enabled());
            float px = alignX(x, totalW, align);
            if (brand.enabled()) {
                float bw = CHIP_PAD * 2f + brandWidth();
                if (mainAtTop) {
                    HudChrome.wave(c, px, mainY, bw, BAR_H, reach, 0, false);
                } else {
                    HudChrome.frame(c, px, mainY, bw, BAR_H, 0, false);
                }
                drawBrand(c, px + CHIP_PAD, mainY + BAR_H * 0.5f);
                px += bw + GAP_X;
            }
            for (Readouts.Item item : topItems) {
                float cw = CHIP_PAD * 2f + readouts.itemWidth(item);
                if (mainAtTop) {
                    HudChrome.wave(c, px, mainY, cw, BAR_H, reach, 0, false);
                } else {
                    HudChrome.frame(c, px, mainY, cw, BAR_H, 0, false);
                }
                float midY = mainY + BAR_H * 0.5f;
                readouts.drawIcon(c, item, px + CHIP_PAD + Readouts.ICON * 0.5f, midY);
                readouts.drawValues(c, item, px + CHIP_PAD + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
                px += cw + GAP_X;
            }
        } else {
            float bw = barWidth(topItems, brand.enabled());
            float mx = alignX(x, bw, align);
            boolean flushLeft = mainAtTop && mx <= 1.5f;
            boolean flushRight = mainAtTop && mx + bw >= frame.screenW - 1.5f;
            if (flushLeft || flushRight) {
                HudChrome.cornerWave(c, mx, mainY, bw, BAR_H, reach, flushLeft);
            } else if (mainAtTop) {
                HudChrome.wave(c, mx, mainY, bw, BAR_H, reach, 0, false);
            } else {
                HudChrome.frame(c, mx, mainY, bw, BAR_H, 0, false);
            }
            float qx = mx + PAD_X;
            float midY = mainY + BAR_H * 0.5f;
            boolean any = false;
            if (brand.enabled()) {
                qx += drawBrand(c, qx, midY);
                any = true;
            }
            float step = sepSpan();
            for (Readouts.Item item : topItems) {
                if (any) {
                    drawSep(c, qx + step * 0.5f, midY);
                    qx += step;
                }
                readouts.drawIcon(c, item, qx + Readouts.ICON * 0.5f, midY);
                readouts.drawValues(c, item, qx + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
                qx += readouts.itemWidth(item);
                any = true;
            }
        }

        if (twoTier) {
            float bw = barWidth(bottomItems, false);
            float sx = alignX(x, bw, align);
            if (flipped && atTop) {
                boolean flushLeft = sx <= 1.5f;
                boolean flushRight = sx + bw >= frame.screenW - 1.5f;
                if (flushLeft || flushRight) {
                    HudChrome.cornerWave(c, sx, subY, bw, SUB_H, reach, flushLeft);
                } else {
                    HudChrome.wave(c, sx, subY, bw, SUB_H, reach, 0, false);
                }
            } else {
                Shape sub = HudChrome.cardShape(sx, subY, bw, SUB_H);
                HudChrome.plate(c, sub, true);
            }
            float qx = sx + PAD_X;
            float midY = subY + SUB_H * 0.5f;
            float step = sepSpan();
            for (int i = 0; i < bottomItems.size(); i++) {
                Readouts.Item item = bottomItems.get(i);
                if (i > 0) {
                    drawSep(c, qx + step * 0.5f, midY);
                    qx += step;
                }
                readouts.drawIcon(c, item, qx + Readouts.ICON * 0.5f, midY);
                readouts.drawValues(c, item, qx + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
                qx += readouts.itemWidth(item);
            }
        }
    }
}

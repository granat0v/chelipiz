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

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
        wordmark.visibleWhen(brand::enabled);
        separator.visibleWhen(() -> viewStyle.is(STYLE_BAR));
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !shownItems.get().isEmpty() || brand.enabled();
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

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float dt = frame.dt;
        boolean chips = viewStyle.is(STYLE_CHIPS);
        boolean atTop = atTopEdge();
        float reach = topReach();
        boolean twoTier = !bottomItems.isEmpty();

        if (chips) {
            float px = x;
            if (brand.enabled()) {
                float bw = CHIP_PAD * 2f + brandWidth();
                if (atTop) {
                    HudChrome.wave(c, px, y, bw, BAR_H, reach, 0, false);
                } else {
                    HudChrome.frame(c, px, y, bw, BAR_H, 0, false);
                }
                drawBrand(c, px + CHIP_PAD, y + BAR_H * 0.5f);
                px += bw + GAP_X;
            }
            for (Readouts.Item item : topItems) {
                float cw = CHIP_PAD * 2f + readouts.itemWidth(item);
                if (atTop) {
                    HudChrome.wave(c, px, y, cw, BAR_H, reach, 0, false);
                } else {
                    HudChrome.frame(c, px, y, cw, BAR_H, 0, false);
                }
                float midY = y + BAR_H * 0.5f;
                readouts.drawIcon(c, item, px + CHIP_PAD + Readouts.ICON * 0.5f, midY);
                readouts.drawValues(c, item, px + CHIP_PAD + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
                px += cw + GAP_X;
            }
        } else {
            float bw = barWidth(topItems, brand.enabled());
            boolean flushLeft = atTop && x <= 1.5f;
            boolean flushRight = atTop && x + bw >= frame.screenW - 1.5f;
            if (flushLeft || flushRight) {
                HudChrome.cornerWave(c, x, y, bw, BAR_H, reach, flushLeft);
            } else if (atTop) {
                HudChrome.wave(c, x, y, bw, BAR_H, reach, 0, false);
            } else {
                HudChrome.frame(c, x, y, bw, BAR_H, 0, false);
            }
            float qx = x + PAD_X;
            float midY = y + BAR_H * 0.5f;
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
            float by = y + BAR_H + GAP_Y;
            float bw = barWidth(bottomItems, false);
            Shape sub = HudChrome.cardShape(x, by, bw, SUB_H);
            HudChrome.plate(c, sub, true);
            HudChrome.spine(c, x + 1.2f, by + SUB_H * 0.5f, SUB_H - 7f, 1.5f, Theme.accent, Theme.ACCENT_2);
            float qx = x + PAD_X;
            float midY = by + SUB_H * 0.5f;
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

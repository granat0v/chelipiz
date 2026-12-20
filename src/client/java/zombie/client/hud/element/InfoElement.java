package zombie.client.hud.element;

import net.minecraft.client.MinecraftClient;
import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.hud.Readouts;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;

import java.util.ArrayList;
import java.util.List;

/**
 * Brand-new two-tier telemetry cluster:
 * Left: a glowing gradient brand emblem crest.
 * Top tier: crisp individual telemetry chips (FPS, ping, speed, clock, etc.).
 * Bottom tier: compact floating coordinate/position tag directly underneath.
 */
public final class InfoElement extends HudElement implements HudManager.Ticking {
    private static final float CREST_W = 28f;
    private static final float CHIP_H = 19f;
    private static final float SUB_H = 15.5f;
    private static final float GAP_X = 4.5f;
    private static final float GAP_Y = 3.5f;
    private static final float CHIP_PAD = 7.5f;

    private final Readouts readouts = new Readouts();
    private final Anim boxW = new Anim(120f, 14f);
    private final Anim boxH = new Anim(CHIP_H, 14f);
    private final List<Readouts.Item> topItems = new ArrayList<>();
    private final List<Readouts.Item> bottomItems = new ArrayList<>();

    private final MultiSetting shownItems = add(new MultiSetting("Показывать", Readouts.OPTIONS,
            "FPS", "Пинг", "Скорость", "Координаты"));
    private final BoolSetting brand = add(new BoolSetting("Логотип", true));
    private final BoolSetting splitRows = add(new BoolSetting("Два яруса", true));

    public InfoElement() {
        super("info", "Info", Icons.GAUGE, 0f, 0f);
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !shownItems.get().isEmpty();
    }

    private static boolean isBottomKey(String key) {
        return "xyz".equals(key) || "nether".equals(key) || "dir".equals(key) || "server".equals(key);
    }

    private float chipsRowWidth(List<Readouts.Item> list) {
        float w = 0f;
        for (int i = 0; i < list.size(); i++) {
            w += CHIP_PAD * 2f + readouts.itemWidth(list.get(i)) + (i > 0 ? GAP_X : 0f);
        }
        return w;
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

        float crestSpace = brand.enabled() ? CREST_W + GAP_X : 0f;
        float wTop = chipsRowWidth(topItems);
        float wBot = bottomItems.isEmpty() ? 0f : CHIP_PAD * 2f + readouts.rowWidth(bottomItems, 6.5f);
        float targetW = crestSpace + Math.max(wTop, wBot);
        float targetH = bottomItems.isEmpty() ? Math.max(CHIP_H, brand.enabled() ? 24f : CHIP_H) : CHIP_H + GAP_Y + SUB_H;
        width = boxW.update(dt, Math.max(40f, targetW));
        height = boxH.update(dt, targetH);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float dt = frame.dt;
        float cx = x;
        boolean hasBrand = brand.enabled();
        boolean twoTier = !bottomItems.isEmpty();

        // 1) Glowing gradient brand emblem crest spanning the full cluster height
        if (hasBrand) {
            float ch = twoTier ? height : Math.max(CHIP_H, 24f);
            float cy = twoTier ? y : y + (height - ch) * 0.5f;
            Shape crest = HudChrome.petal(cx, cy, CREST_W, ch, 9f, 3f);
            c.shadow(crest, 13f, Colors.alpha(Theme.accent, 0.50f), false);
            c.gradientV(crest, Theme.accent, Colors.lerp(Theme.accent, Theme.ACCENT_2, 0.85f));
            c.stroke(crest, 0.75f, Colors.alpha(0xFFFFFFFF, 0.35f));
            c.icon(Icons.LOGO, cx + CREST_W * 0.5f, cy + ch * 0.5f, twoTier ? 14f : 12f, Theme.ON_ACCENT);
            cx += CREST_W + GAP_X;
        }

        // 2) Top tier: individual floating obsidian-glass telemetry chips
        float px = cx;
        for (Readouts.Item item : topItems) {
            float cw = CHIP_PAD * 2f + readouts.itemWidth(item);
            HudChrome.frame(c, px, y, cw, CHIP_H, Theme.accent, false);
            float midY = y + CHIP_H * 0.5f;
            readouts.drawIcon(c, item, px + CHIP_PAD + Readouts.ICON * 0.5f, midY);
            readouts.drawValues(c, item, px + CHIP_PAD + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
            px += cw + GAP_X;
        }

        // 3) Bottom tier: compact location / server readout bar with glowing spine
        if (twoTier) {
            float by = y + CHIP_H + GAP_Y;
            float bw = CHIP_PAD * 2f + readouts.rowWidth(bottomItems, 6.5f);
            Shape sub = HudChrome.petal(cx, by, bw, SUB_H, 6.5f, 2f);
            HudChrome.plate(c, sub, true);
            HudChrome.spine(c, cx + 1.5f, by + SUB_H * 0.5f, SUB_H - 6f, 2f, Theme.accent, Theme.ACCENT_2);
            float qx = cx + CHIP_PAD + 1f;
            float midY = by + SUB_H * 0.5f;
            for (int i = 0; i < bottomItems.size(); i++) {
                Readouts.Item item = bottomItems.get(i);
                if (i > 0) {
                    HudChrome.dot(c, qx + 6.5f + 0.5f, midY, 1f);
                    qx += 14f;
                }
                readouts.drawIcon(c, item, qx + Readouts.ICON * 0.5f, midY);
                readouts.drawValues(c, item, qx + Readouts.ICON + Readouts.ICON_GAP, midY, dt);
                qx += readouts.itemWidth(item);
            }
        }
    }
}

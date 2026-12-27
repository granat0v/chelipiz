package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.List;

/**
 * Quiet macOS-inspired Stealth Wave notification banners: smoked matte glass with soft ambient
 * lift shadows, crisp tinted icon badge, clean two-line typography, and a hairline lifetime bar.
 */
public final class NotificationsElement extends HudElement {
    private static final float CARD_H = 30f;
    private static final float GAP = 5.0f;
    private static final float PAD_X = 8.5f;
    private static final float MIN_W = 142f;
    private static final float MAX_W = 248f;

    public enum Tone { INFO, GOOD, BAD }

    public static final String SEPARATE = "Отдельно";
    public static final String ISLAND = "В острове";

    private final ModeSetting place = add(new ModeSetting("Где показывать", SEPARATE, SEPARATE, ISLAND));
    private final NumberSetting duration = add(new NumberSetting("Длительность", 3.8, 1.5, 8.0, 0.1, " с"));
    private final NumberSetting limit = add(new NumberSetting("Максимум сразу", 4, 1, 8, 1));
    private final BoolSetting timeLine = add(new BoolSetting("Полоса времени", true));

    private final List<Toast> toasts = new ArrayList<>();
    private final List<Toast> sample = new ArrayList<>();
    private float clock;

    public NotificationsElement() {
        super("notifications", "Notifications", Icons.BELL, 1f, 0.84f);
        duration.visibleWhen(() -> !inIsland());
        limit.visibleWhen(() -> !inIsland());
        timeLine.visibleWhen(() -> !inIsland());
        sample.add(new Toast("FakePlayer", "Модуль включён", Icons.CHECK_CIRCLE, 0xFF56C2A3, 100f));
        sample.add(new Toast("Config", "Профиль сохранён", Icons.CHECK, 0, 100f));
    }

    public boolean inIsland() {
        return place.is(ISLAND);
    }

    public List<zombie.client.module.setting.Setting<?>> islandSettings() {
        return List.of(place);
    }

    public void push(String title, String body, int icon, Tone tone) {
        int col = switch (tone) {
            case GOOD -> 0xFF56C2A3;
            case BAD -> Theme.WARN;
            default -> Theme.accent;
        };
        push(title, body, icon, col);
    }

    public void push(String title, String body, int icon, int color) {
        if (inIsland()) {
            zombie.client.hud.HudManager.ISLAND.showEvent(icon, title, body, color != 0 ? color : Theme.accent);
            return;
        }
        int max = Math.max(1, (int) Math.round(limit.get()));
        toasts.add(0, new Toast(title, body, icon, color, duration.getFloat()));
        while (toasts.size() > max) {
            toasts.remove(toasts.size() - 1).life = 0f;
        }
    }

    public void push(int icon, String title, String text, int color) {
        push(title, text, icon, color);
    }

    public void pushToggle(int icon, String title, boolean on) {
        push(title, on ? "Включён" : "Выключен", icon, on ? 0xFF56C2A3 : Theme.TEXT_DIM);
    }

    public void moduleToggle(String name, boolean enabled) {
        push(name, enabled ? "Включён" : "Выключен", enabled ? Icons.CHECK : Icons.CLOSE,
                enabled ? 0xFF56C2A3 : Theme.TEXT_DIM);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (inIsland()) {
            return false;
        }
        return !toasts.isEmpty() || frame.editing;
    }

    private List<Toast> active(HudFrame frame) {
        return toasts.isEmpty() && frame.editing ? sample : toasts;
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        clock += dt;
        toasts.removeIf(t -> {
            t.age += dt;
            t.presence.update(dt, t.age < t.life ? 1f : 0f);
            return t.age >= t.life && t.presence.get() < 0.01f;
        });

        List<Toast> list = active(frame);
        float maxW = MIN_W;
        float yOff = 0f;
        for (int i = list.size() - 1; i >= 0; i--) {
            Toast t = list.get(i);
            if (list == sample) {
                t.presence.snap(1f);
                t.age = (clock * 0.4f + i * 0.35f) % 1f * 0.4f;
                t.life = 1f;
            }
            float p = Easing.outCubic(t.presence.get());
            t.w = Math.min(MAX_W, Math.max(MIN_W,
                    PAD_X * 2f + 30f + Math.max(Fonts.TEXT_BOLD.width(t.title, 7.9f), Fonts.TEXT.width(t.body, 7.0f))));
            maxW = Math.max(maxW, t.w);
            t.yOff.target(yOff);
            if (t.fresh) {
                t.yOff.snap(yOff);
                t.fresh = false;
            }
            t.yOff.update(dt);
            yOff += (CARD_H + GAP) * p;
        }
        width = maxW;
        height = Math.max(CARD_H, yOff - GAP);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        List<Toast> list = active(frame);
        for (Toast t : list) {
            float p = Easing.outCubic(t.presence.get());
            if (p < 0.02f) {
                continue;
            }
            float cw = Math.min(width, t.w);
            float rx = (right ? x + width - cw : x) + (1f - p) * (right ? 18f : -18f);
            float ry = y + height - CARD_H - t.yOff.get();
            float cy = ry + CARD_H * 0.5f - (timeLine.enabled() ? 0.6f : 0f);
            int col = t.color != 0 ? t.color : Theme.accent;

            c.pushAlpha(p);
            HudChrome.frame(c, rx, ry, cw, CARD_H, 0, right);

            // Refined circular status medallion (iOS/macOS banner language)
            float badge = 18.5f;
            float bx = right ? rx + cw - PAD_X - badge : rx + PAD_X;
            Shape bs = Shape.circle(bx + badge * 0.5f, cy, badge * 0.5f);
            c.fill(bs, Colors.alpha(col, Theme.DARK ? 0.16f : 0.12f));
            c.stroke(bs, 0.55f, Colors.alpha(col, 0.28f));
            c.icon(t.icon, bx + badge * 0.5f, cy, 8.8f, col);

            if (right) {
                float tx = bx - 8f;
                c.textRight(Fonts.TEXT_BOLD, t.title, tx, cy - 4.4f, 7.9f, Theme.TEXT);
                c.textRight(Fonts.TEXT, t.body, tx, cy + 4.9f, 7.0f, Theme.TEXT_DIM);
            } else {
                float tx = bx + badge + 8f;
                c.text(Fonts.TEXT_BOLD, t.title, tx, cy - 4.4f, 7.9f, Theme.TEXT);
                c.text(Fonts.TEXT, t.body, tx, cy + 4.9f, 7.0f, Theme.TEXT_DIM);
            }

            if (timeLine.enabled()) {
                float rem = Easing.clamp01(1f - t.age / Math.max(0.05f, t.life));
                HudChrome.bar(c, rx + PAD_X + 2f, ry + CARD_H - 3.0f, cw - PAD_X * 2f - 4f, 1.0f, rem, rem,
                        Colors.alpha(Theme.TEXT, 0.42f), right);
            }
            c.popAlpha();
        }
    }

    private static final class Toast {
        final String title;
        final String body;
        final int icon;
        final int color;
        float life;
        float age;
        float w = MIN_W;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 11f);
        final Spring yOff = new Spring(0f, 240f, 22f);

        Toast(String title, String body, int icon, int color, float life) {
            this.title = title;
            this.body = body;
            this.icon = icon;
            this.color = color;
            this.life = life;
        }
    }
}

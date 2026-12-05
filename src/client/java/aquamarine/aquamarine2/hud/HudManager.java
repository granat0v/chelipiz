package aquamarine.aquamarine2.hud;

import aquamarine.aquamarine2.config.Config;
import aquamarine.aquamarine2.render.FontRenderer;
import aquamarine.aquamarine2.render.ShapeBatch;
import aquamarine.aquamarine2.theme.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.number.StyledNumberFormat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Owns every HUD element, notification queue and session stats; render is
 * driven from InGameHudMixin.
 */
public final class HudManager {
    public final Config config;

    public final Watermark watermark = new Watermark();
    public final Fps fps = new Fps();
    public final Island island = new Island();
    public final Info info = new Info();
    public final ScoreboardPanel scoreboard = new ScoreboardPanel();
    public final Notifications notifications = new Notifications();
    public final Clock clock = new Clock();
    public final Session session = new Session();

    private final List<HudElement> elements = new ArrayList<>();

    private long sessionStart = System.currentTimeMillis();
    private final List<Notice> queue = new ArrayList<>();
    private long lastNotify = -10_000;
    private boolean elementErrorLogged;

    public HudManager(Config config) {
        this.config = config;
        elements.add(watermark);
        elements.add(fps);
        elements.add(island);
        elements.add(info);
        elements.add(scoreboard);
        elements.add(notifications);
        elements.add(clock);
        elements.add(session);
        for (HudElement e : elements) e.loadConfig(config);
    }

    public List<HudElement> elements() { return elements; }

    public long sessionMillis() { return System.currentTimeMillis() - sessionStart; }

    /** Queue a toast notification. */
    public void notify(String title, String body, int kind) {
        long now = System.currentTimeMillis();
        queue.add(new Notice(title, body, kind, now));
        lastNotify = now;
    }

    public void render(ShapeBatch batch, FontRenderer fonts, Theme theme, int fbW, int fbH, float time) {
        // expire old toasts
        long now = System.currentTimeMillis();
        Iterator<Notice> it = queue.iterator();
        while (it.hasNext()) {
            if (now - it.next().shownAt > 4200) it.remove();
        }
        for (HudElement e : elements) {
            if (e.enabled && e.visible(config)) {
                try {
                    e.render(batch, fonts, theme, fbW, fbH, time, this);
                } catch (Throwable t) {
                    if (!elementErrorLogged) {
                        elementErrorLogged = true;
                        System.err.println("[aquamarine2] HUD element '" + e.id + "' failed:");
                        t.printStackTrace();
                    }
                }
            }
        }
        for (HudElement e : elements) {
            try {
                e.saveConfig(config);
            } catch (Throwable ignored) {
            }
        }
    }

    public boolean hasVisibleNotifications() { return !queue.isEmpty(); }
    public List<Notice> notices() { return queue; }

    /** Toast presentation state. */
    public static final class Notice {
        public final String title, body;
        public final int kind; // 0 info, 1 success, 2 warn, 3 error
        public final long shownAt;
        public Notice(String title, String body, int kind, long shownAt) {
            this.title = title; this.body = body; this.kind = kind; this.shownAt = shownAt;
        }
        public float age() { return (System.currentTimeMillis() - shownAt) / 1000f; }
    }

    // ------------------------------------------------------------ elements
    public abstract static class HudElement {
        public final String id;
        public boolean enabled = true;
        public float fx, fy;   // fraction of screen

        protected HudElement(String id, float fx, float fy) {
            this.id = id; this.fx = fx; this.fy = fy;
        }

        public boolean visible(Config c) { return true; }

        public void loadConfig(Config c) {
            enabled = switch (id) {
                case "watermark" -> c.hudWatermark;
                case "fps" -> c.hudFps;
                case "island" -> c.hudIsland;
                case "info" -> c.hudInfo;
                case "scoreboard" -> c.hudScoreboard;
                case "notifications" -> c.hudNotifications;
                case "clock" -> c.hudClock;
                case "session" -> c.hudSession;
                default -> true;
            };
            fx = switch (id) {
                case "watermark" -> c.watermarkX;
                case "fps" -> c.fpsX;
                case "island" -> c.islandX;
                case "info" -> c.infoX;
                case "scoreboard" -> c.scoreboardX;
                case "notifications" -> c.notifX;
                case "clock" -> c.clockX;
                case "session" -> c.sessionX;
                default -> fx;
            };
            fy = switch (id) {
                case "watermark" -> c.watermarkY;
                case "fps" -> c.fpsY;
                case "island" -> c.islandY;
                case "info" -> c.infoY;
                case "scoreboard" -> c.scoreboardY;
                case "notifications" -> c.notifY;
                case "clock" -> c.clockY;
                case "session" -> c.sessionY;
                default -> fy;
            };
        }

        public void saveConfig(Config c) {
            switch (id) {
                case "watermark" -> { c.hudWatermark = enabled; c.watermarkX = fx; c.watermarkY = fy; }
                case "fps" -> { c.hudFps = enabled; c.fpsX = fx; c.fpsY = fy; }
                case "island" -> { c.hudIsland = enabled; c.islandX = fx; c.islandY = fy; }
                case "info" -> { c.hudInfo = enabled; c.infoX = fx; c.infoY = fy; }
                case "scoreboard" -> { c.hudScoreboard = enabled; c.scoreboardX = fx; c.scoreboardY = fy; }
                case "notifications" -> { c.hudNotifications = enabled; c.notifX = fx; c.notifY = fy; }
                case "clock" -> { c.hudClock = enabled; c.clockX = fx; c.clockY = fy; }
                case "session" -> { c.hudSession = enabled; c.sessionX = fx; c.sessionY = fy; }
                default -> {}
            }
        }

        public abstract void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h,
                                    float time, HudManager mgr);

        /** Editor bounds (px) — approximate, used by the HUD editor page. */
        public float editX(int w) { return fx * w; }
        public float editY(int h) { return fy * h; }
    }

    // ------------------------------------------------------ concrete widgets
    public static final class Watermark extends HudElement {
        public Watermark() { super("watermark", 0.02f, 0.03f); }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            float s = 18f * m.config.hudScale;
            float x = fx * w, y = fy * h;
            float logoH = s * 1.5f;
            float lw = aquamarine.aquamarine2.render.Logo.draw(b, x, y, logoH, 0xFFFFFFFF);
            float tx = x + lw + 6;
            f.draw(b, "aquamarine", tx, y + (logoH - s) * 0.5f - 1, s, t.text, FontRenderer.Weight.SEMI);
            float nameW = f.width("aquamarine", s, FontRenderer.Weight.SEMI);
            f.draw(b, "2", tx + nameW + 3, y + (logoH - s) * 0.5f - 1, s, t.accent, FontRenderer.Weight.SEMI);
        }
    }

    public static final class Fps extends HudElement {
        private float shown = -1;

        public Fps() { super("fps", 0.02f, 0.10f); }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            int fps = aquamarine.aquamarine2.util.FpsCounter.get();
            if (shown < 0) shown = fps;
            shown += (fps - shown) * 0.08f;
            float s = 15f * m.config.hudScale;
            float x = fx * w, y = fy * h;
            String label = String.valueOf(Math.round(shown));
            float tw = f.widthMono(label, s, FontRenderer.Mono.MEDIUM);
            float pw = tw + 22, ph = s + 12;
            b.shadow(x, y, pw, ph, ph / 2, 8, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.accent, 90));
            b.rectGrad(x, y, pw, ph, ph / 2, t.panel, t.panelAlt);
            b.stroke(x, y, pw, ph, ph / 2, 1f, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, 150), 0, 0);
            f.drawMono(b, label, x + 11, y + (ph - s) * 0.5f - 1, s, t.accent, FontRenderer.Mono.MEDIUM);
            f.drawMono(b, " fps", x + 11 + tw, y + (ph - s) * 0.5f - 1, s, t.textDim, FontRenderer.Mono.REGULAR);
        }
    }

    public static final class Island extends HudElement {
        private final aquamarine.aquamarine2.anim.Anim.Value expand = new aquamarine.aquamarine2.anim.Anim.Value(0);

        public Island() { super("island", 0.5f, 0.03f); }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            boolean hasNotice = m.hasVisibleNotifications();
            float target = hasNotice ? 1f : 0f;
            if (Math.abs(expand.value - target) > 0.001f) {
                aquamarine.aquamarine2.anim.Anim.to(expand, target, hasNotice ? 320 : 480,
                        aquamarine.aquamarine2.anim.Anim::easeOutBack);
            }
            float s = 13f * m.config.hudScale;
            float pillW = 92 + expand.value * 150;
            float pillH = 30 + expand.value * 16;
            float x = fx * w - pillW / 2, y = fy * h;

            b.shadow(x, y, pillW, pillH, pillH / 2, 12, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.accent, 110));
            b.rectGrad(x, y, pillW, pillH, pillH / 2, t.panel, t.panelAlt);
            float phase = time * t.waveSpeed;
            b.stroke(x, y, pillW, pillH, pillH / 2, 1.4f, t.accent, t.waveAmp, phase);

            // always-on: time + fps
            String clockStr = m.clock.nowString();
            float cx = x + 14;
            f.drawMono(b, clockStr, cx, y + (pillH - s) * 0.5f - 1, s, t.text, FontRenderer.Mono.MEDIUM);
            float cw = f.widthMono(clockStr, s, FontRenderer.Mono.MEDIUM);
            aquamarine.aquamarine2.render.Icons.dot(b, cx + cw + 10, y + pillH / 2, 2.2f, t.accent);
            String fpsStr = aquamarine.aquamarine2.util.FpsCounter.get() + " fps";
            f.drawMono(b, fpsStr, cx + cw + 18, y + (pillH - s) * 0.5f - 1, s, t.textDim, FontRenderer.Mono.REGULAR);

            // expanded: latest notification
            if (expand.value > 0.02f && !m.notices().isEmpty()) {
                Notice n = m.notices().get(m.notices().size() - 1);
                float innerX = x + pillW - 150;
                f.draw(b, n.title, innerX, y + 6, s + 1, t.text, FontRenderer.Weight.SEMI);
                f.draw(b, n.body, innerX, y + 6 + s + 4, s - 1, t.textDim, FontRenderer.Weight.REGULAR);
            }
        }
    }

    public static final class Info extends HudElement {
        public Info() { super("info", 0.98f, 0.03f); }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            float s = 13f * m.config.hudScale;
            int fps = aquamarine.aquamarine2.util.FpsCounter.get();
            int ping = aquamarine.aquamarine2.util.NetInfo.ping();
            String coords = aquamarine.aquamarine2.util.NetInfo.coords();
            String[] lines = {fps + " fps", ping + " ms", coords};
            float maxW = 0;
            for (String l : lines) maxW = Math.max(maxW, f.widthMono(l, s, FontRenderer.Mono.REGULAR));
            float pw = maxW + 24, lh = s + 7, ph = lines.length * lh + 14;
            float x = fx * w - pw, y = fy * h;
            b.shadow(x, y, pw, ph, 12, 10, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.bg, 160));
            b.rectGrad(x, y, pw, ph, 12, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.panel, 235), t.panelAlt);
            b.stroke(x, y, pw, ph, 12, 1f, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, 130), 0, 0);
            float ty = y + 9;
            for (int i = 0; i < lines.length; i++) {
                float tw = f.widthMono(lines[i], s, FontRenderer.Mono.REGULAR);
                f.drawMono(b, lines[i], x + pw - 12 - tw, ty, s,
                        i == 0 ? t.accent : t.textDim, i == 0 ? FontRenderer.Mono.MEDIUM : FontRenderer.Mono.REGULAR);
                ty += lh;
            }
        }
    }

    public static final class Clock extends HudElement {
        public Clock() { super("clock", 0.98f, 0.88f); }

        public String nowString() {
            java.text.SimpleDateFormat fmt = new java.text.SimpleDateFormat("HH:mm");
            return fmt.format(new java.util.Date());
        }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            float s = 16f * m.config.hudScale;
            String timeStr = nowString();
            String dateStr = new java.text.SimpleDateFormat("EEE, MMM d").format(new java.util.Date());
            float tw = Math.max(f.widthMono(timeStr, s, FontRenderer.Mono.SEMI),
                    f.widthMono(dateStr, 11f, FontRenderer.Mono.REGULAR));
            float pw = tw + 26, ph = 46;
            float x = fx * w - pw, y = fy * h;
            b.shadow(x, y, pw, ph, 12, 10, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.bg, 170));
            b.rectGrad(x, y, pw, ph, 12, t.panel, t.panelAlt);
            b.stroke(x, y, pw, ph, 12, 1f, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, 130), t.waveAmp * 0.5f, time * t.waveSpeed);
            f.drawMono(b, timeStr, x + 13, y + 7, s, t.text, FontRenderer.Mono.SEMI);
            f.drawMono(b, dateStr, x + 13, y + 7 + s + 3, 11f, t.textDim, FontRenderer.Mono.REGULAR);
        }
    }

    public static final class Session extends HudElement {
        public Session() { super("session", 0.02f, 0.88f); }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            float s = 13f * m.config.hudScale;
            long ms = m.sessionMillis();
            String play = String.format("%02d:%02d:%02d", ms / 3600000, (ms / 60000) % 60, (ms / 1000) % 60);
            String[] lines = {"session", play};
            float pw = Math.max(f.width("session", s, FontRenderer.Weight.SEMI),
                    f.widthMono(play, s, FontRenderer.Mono.REGULAR)) + 26;
            float ph = 44;
            float x = fx * w, y = fy * h;
            b.shadow(x, y, pw, ph, 12, 10, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.bg, 170));
            b.rectGrad(x, y, pw, ph, 12, t.panel, t.panelAlt);
            b.stroke(x, y, pw, ph, 12, 1f, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, 130), 0, 0);
            f.draw(b, lines[0], x + 13, y + 7, s, t.textDim, FontRenderer.Weight.SEMI);
            f.drawMono(b, lines[1], x + 13, y + 9 + s, s, t.accent, FontRenderer.Mono.MEDIUM);
        }
    }

    /** Custom right-side scoreboard sidebar (replaces vanilla via mixin). */
    public static final class ScoreboardPanel extends HudElement {
        public ScoreboardPanel() { super("scoreboard", 0.98f, 0.18f); }

        @Override
        public boolean visible(Config c) { return c.customScoreboard; }

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            try {
                MinecraftClient client = MinecraftClient.getInstance();
                if (client.player == null) return;
                var scoreboard = client.world.getScoreboard();
                var objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
                if (objective == null) return;

                var entries = scoreboard.getScoreboardEntries(objective);
                if (entries == null || entries.isEmpty()) return;

                var fmt = objective.getNumberFormatOr(StyledNumberFormat.RED);
                float s = 13f * m.config.hudScale;
                float pad = 12;
                float rowH = s + 8;

                // measure
                String title = objective.getDisplayName().asTruncatedString(64);
                float titleW = f.width(title, s + 1, FontRenderer.Weight.SEMI);
                float maxW = titleW;
                java.util.List<String[]> rows = new java.util.ArrayList<>();
                for (var e : entries) {
                    if (e.hidden()) continue;
                    String name = e.name().asTruncatedString(64);
                    String value = e.formatted(fmt).asTruncatedString(64);
                    rows.add(new String[]{name, value});
                    maxW = Math.max(maxW, f.width(name, s, FontRenderer.Weight.REGULAR)
                            + f.widthMono(value, s, FontRenderer.Mono.MEDIUM) + 14);
                }
                if (rows.isEmpty()) return;

                float pw = maxW + pad * 2;
                float ph = pad * 2 + s + 6 + rows.size() * rowH;
                float x = fx * w - pw, y = fy * h;
                b.shadow(x, y, pw, ph, 14, 14, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.bg, 190));
                b.rectGrad(x, y, pw, ph, 14, t.panel, t.panelAlt);
                float phase = time * t.waveSpeed;
                b.stroke(x, y, pw, ph, 14, 1.4f, t.accent, t.waveAmp, phase);

                f.draw(b, title, x + pad, y + pad, s + 1, t.text, FontRenderer.Weight.SEMI);
                float ty = y + pad + s + 6;
                for (String[] row : rows) {
                    // subtle divider
                    b.rect(x + pad, ty - 3, pw - pad * 2, 1f, 0.5f,
                            aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, 70));
                    f.draw(b, row[0], x + pad, ty, s, t.text, FontRenderer.Weight.REGULAR);
                    float vw = f.widthMono(row[1], s, FontRenderer.Mono.MEDIUM);
                    f.drawMono(b, row[1], x + pw - pad - vw, ty, s, t.accent, FontRenderer.Mono.MEDIUM);
                    ty += rowH;
                }
            } catch (Throwable ignored) {
                // scoreboard absent (title screen / minigame without sidebar)
            }
        }
    }

    public static final class Notifications extends HudElement {
        public Notifications() { super("notifications", 0.98f, 0.30f); }

        @Override
        public boolean visible(Config c) { return true; } // queue drives visibility

        @Override
        public void render(ShapeBatch b, FontRenderer f, Theme t, int w, int h, float time, HudManager m) {
            List<Notice> notices = m.notices();
            if (notices.isEmpty()) return;
            float s = 14f * m.config.hudScale;
            float pw = 220, ph = 52, gap = 8;
            float x = fx * w - pw;
            float y = fy * h;
            long now = System.currentTimeMillis();
            // top-most = newest
            for (int i = notices.size() - 1; i >= 0; i--) {
                Notice n = notices.get(i);
                float age = (now - n.shownAt) / 1000f;
                float slide = age < 0.25f ? (1f - age / 0.25f) * 30f : 0f;
                float fade = age > 3.6f ? Math.max(0f, 1f - (age - 3.6f) / 0.6f) : 1f;
                int alpha = Math.round(fade * 255);
                float yy = y + (notices.size() - 1 - i) * (ph + gap) + slide;
                int accent = switch (n.kind) {
                    case 1 -> aquamarine.aquamarine2.util.ColorUtil.hsl(145, 0.7f, 0.55f, alpha);
                    case 2 -> aquamarine.aquamarine2.util.ColorUtil.hsl(38, 0.9f, 0.6f, alpha);
                    case 3 -> aquamarine.aquamarine2.util.ColorUtil.hsl(0, 0.75f, 0.6f, alpha);
                    default -> aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.accent, alpha);
                };
                b.shadow(x - slide, yy, pw, ph, 12, 10, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.bg, alpha * 170 / 255));
                b.rectGrad(x - slide, yy, pw, ph, 12,
                        aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.panel, alpha),
                        aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.panelAlt, alpha));
                b.rect(x - slide, yy + 9, 3.5f, ph - 18, 2f, accent);
                b.stroke(x - slide, yy, pw, ph, 12, 1f,
                        aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.border, alpha * 130 / 255), 0, 0);
                f.draw(b, n.title, x - slide + 14, yy + 9, s, aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.text, alpha),
                        FontRenderer.Weight.SEMI);
                f.draw(b, n.body, x - slide + 14, yy + 9 + s + 4, s - 2,
                        aquamarine.aquamarine2.util.ColorUtil.withAlpha(t.textDim, alpha), FontRenderer.Weight.REGULAR);
            }
        }
    }
}

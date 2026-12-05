package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.font.FontManagerAq;
import aquamarine.aquamarine2.client.gui.Anim;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.modules.Modules;
import aquamarine.aquamarine2.client.render.Draw;
import aquamarine.aquamarine2.client.settings.BooleanSetting;
import aquamarine.aquamarine2.client.theme.Style;
import net.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Heads-up display drawn with the custom pipeline right after the vanilla
 * HUD pass: watermark + animated FPS, info corner, custom scoreboard,
 * notification stack. Every element is a soft glass "island".
 */
public final class HudRenderer {
    private static final FontManagerAq.Family F = FontManagerAq.Family.INTER;
    private static final FontManagerAq.Family MONO = FontManagerAq.Family.MONO;
    private static final FontManagerAq.Weight REG = FontManagerAq.Weight.REGULAR;
    private static final FontManagerAq.Weight MED = FontManagerAq.Weight.MEDIUM;
    private static final FontManagerAq.Weight SEMI = FontManagerAq.Weight.SEMIBOLD;
    private static final FontManagerAq.Weight BOLD = FontManagerAq.Weight.BOLD;

    private static final Anim FPS = new Anim(60, 6);
    private static long lastNanos = System.nanoTime();

    private HudRenderer() {
    }

    /** Called at the tail of {@code InGameHud.render} while no screen is open. */
    public static void render() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        long now = System.nanoTime();
        double dt = Math.min(0.05, (now - lastNanos) / 1_000_000_000.0);
        lastNanos = now;

        GpuTextureView view = client.getFramebuffer().getColorAttachmentView();
        float sw = client.getWindow().getScaledWidth();
        float sh = client.getWindow().getScaledHeight();
        float time = (float) (now / 1_000_000_000.0 % 3600.0);

        Modules.HUDModule hud = ModuleManager.hud();
        boolean glass = hud == null || hud.blurBehindHud.get();

        Draw.begin(view, sw, sh, time);

        boolean showWatermark = hud == null || hud.watermark.get();
        boolean showFps = hud == null || hud.fps.get();
        if (showWatermark || showFps) drawWatermark(client, sw, dt, glass, showWatermark, showFps);
        if (hud == null || hud.info.get()) drawInfo(client, sw, glass);
        if (hud == null || hud.scoreboard.get()) drawScoreboard(client, sw, sh, glass);

        drawNotifications(dt);
        Draw.end();
    }

    // ------------------------------------------------------------------ islands

    private static void island(double x, double y, double w, double h, boolean glass) {
        double r = Math.min(10, Style.radius() + 1);
        Draw.shadow(x, y, w, h, r, Style.shadowSize() * 0.7, Style.shadowColor());
        int bg = Style.background();
        if (!glass) {
            bg = (bg & 0x00FFFFFF) | (12 << 24);
        } else {
            int a = Math.min(255, ((bg >>> 24) & 0xFF) + 18);
            bg = (bg & 0x00FFFFFF) | (a << 24);
        }
        Draw.roundRect(x, y, w, h, r, bg);
        Draw.stroke(x, y, w, h, r, 1, Style.stroke());
    }

    // ------------------------------------------------------------------ watermark + fps

    private static void drawWatermark(MinecraftClient client, float sw, double dt, boolean glass,
                                      boolean showName, boolean showFps) {
        double s = Style.hudScale();
        double x = 8 * s;
        double y = 8 * s;
        double h = 24 * s;
        double pad = 10 * s;

        FPS.setTarget(client.getCurrentFps());
        FPS.update(dt);
        String fps = Integer.toString(Math.max(0, (int) Math.round(FPS.get())));

        double nameSize = 12 * s;
        double fpsSize = 12 * s;
        double labelSize = 9 * s;

        double nameW = showName ? Draw.textWidth(F, SEMI, "aquamarine", nameSize) : 0;
        double fpsW = showFps ? Draw.textWidth(MONO, BOLD, fps, fpsSize) : 0;
        double fpsLabelW = showFps ? Draw.textWidth(F, REG, "fps", labelSize) : 0;
        double dot = 5 * s;
        double gap = 8 * s;
        double divider = 1 * s;

        double w = pad
            + (showName ? dot + gap + nameW + gap + divider + gap : 0)
            + (showFps ? fpsW + 4 * s + fpsLabelW : 0)
            + pad;
        if (w <= pad * 2 + 1) return;
        island(x, y, w, h, glass);

        double cursor = x + pad;
        double cy = y + h / 2;

        if (showName) {
            Draw.circle(cursor + dot / 2, cy, dot / 2 + 0.5, Style.accent());
            cursor += dot + gap;
            double baseline = y + (h - nameSize) / 2 - 1;
            Draw.text(F, SEMI, "aquamarine", cursor, baseline, nameSize, Style.text());
            cursor += nameW + gap;
            Draw.rect(cursor, y + 6 * s, divider, h - 12 * s, Style.stroke());
            cursor += divider + gap;
        }

        if (showFps) {
            double fBaseline = y + (h - fpsSize) / 2 - 1;
            Draw.text(MONO, BOLD, fps, cursor, fBaseline, fpsSize, Style.accent());
            Draw.text(F, REG, "fps", cursor + fpsW + 4 * s, fBaseline + 2 * s, labelSize, Style.textDim());
        }
    }

    // ------------------------------------------------------------------ info corner

    private static void drawInfo(MinecraftClient client, float sw, boolean glass) {
        double s = Style.hudScale();
        double pad = 10 * s;
        double lineH = 13 * s;
        double ts = 11 * s;
        double monoTs = 11 * s;

        ServerInfo server = client.getCurrentServerEntry();
        String serverName = server != null ? server.name : "singleplayer";
        String serverAddr = server != null ? server.address : "";

        int ping = 0;
        if (client.getNetworkHandler() != null && client.player != null) {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            if (entry != null) ping = entry.getLatency();
        }

        String coords = String.format(Locale.ROOT, "%d  %d  %d",
            (int) Math.floor(client.player.getX()),
            (int) Math.floor(client.player.getY()),
            (int) Math.floor(client.player.getZ()));

        String line1 = serverAddr.isEmpty() ? serverName : serverAddr;
        String pingText = serverAddr.isEmpty() ? "" : ping + " ms";

        double line1W = Draw.textWidth(F, MED, line1, ts);
        double pingW = Draw.textWidth(MONO, MED, pingText, monoTs);
        double barsW = 12 * s;
        double coordsW = Draw.textWidth(MONO, REG, coords, monoTs);
        double dimW = Draw.textWidth(F, REG, dimensionName(client), 9 * s);

        double contentW = Math.max(line1W + (pingText.isEmpty() ? 0 : 6 * s + barsW + 4 * s + pingW),
            Math.max(coordsW, dimW));
        double w = contentW + pad * 2;
        double h = lineH * 2 + pad * 1.4;
        double x = sw - 8 * s - w;
        double y = 8 * s;
        island(x, y, w, h, glass);

        double t1 = y + pad * 0.6;
        Draw.text(F, MED, line1, x + pad, t1, ts, Style.text());

        if (!pingText.isEmpty()) {
            double barsX = x + pad + line1W + 6 * s;
            double barsY = t1 + 4 * s;
            drawPingBars(barsX, barsY, barsW, 7 * s, ping, s);
            Draw.text(MONO, MED, pingText, barsX + barsW + 4 * s, t1, monoTs, Style.textDim());
        }

        double t2 = t1 + lineH;
        Draw.text(MONO, REG, coords, x + pad, t2, monoTs, Style.textDim());

        String dim = dimensionName(client);
        double dimTextW = Draw.textWidth(F, REG, dim, 9 * s);
        Draw.text(F, REG, dim, x + w - pad - dimTextW, t2 + 1 * s, 9 * s, Style.accent());
    }

    private static String dimensionName(MinecraftClient client) {
        if (client.world == null) return "";
        String path = client.world.getRegistryKey().getValue().getPath();
        return switch (path) {
            case "overworld" -> "overworld";
            case "the_nether" -> "nether";
            case "the_end" -> "the end";
            default -> path.replace('_', ' ');
        };
    }

    private static void drawPingBars(double x, double y, double w, double h, double ping, double s) {
        int quality = ping <= 0 ? 3 : ping < 60 ? 3 : ping < 120 ? 2 : 1;
        int color = quality == 3 ? 0xFF4ADE80 : quality == 2 ? 0xFFFBBF24 : 0xFFF87171;
        double barW = (w - 2 * s) / 3;
        for (int i = 0; i < 3; i++) {
            double bh = h * (0.45 + i * 0.275);
            int c = i < quality ? color : (Style.stroke() & 0x00FFFFFF) | (90 << 24);
            Draw.roundRect(x + i * (barW + s), y + h - bh, barW, bh, 1, c);
        }
    }

    // ------------------------------------------------------------------ scoreboard

    private static void drawScoreboard(MinecraftClient client, float sw, float sh, boolean glass) {
        if (client.world == null || client.player == null) return;

        Scoreboard scoreboard = client.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) return;

        List<ScoreboardEntry> entries = new ArrayList<>();
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            if (!entry.hidden()) entries.add(entry);
        }
        if (entries.isEmpty()) return;

        entries.sort(Comparator.comparingInt((ScoreboardEntry e) -> e.value()).reversed());
        if (entries.size() > 15) entries = entries.subList(0, 15);

        double s = Style.hudScale();
        double pad = 10 * s;
        double rowH = 13 * s;
        double titleSize = 12 * s;
        double rowSize = 11 * s;

        String title = objective.getDisplayName().getString();
        double titleW = Draw.textWidth(F, SEMI, title, titleSize);

        double maxNameW = 0;
        double maxValueW = 0;
        for (ScoreboardEntry entry : entries) {
            String name = entry.name().getString();
            String value = Integer.toString(entry.value());
            maxNameW = Math.max(maxNameW, Draw.textWidth(F, REG, name, rowSize));
            maxValueW = Math.max(maxValueW, Draw.textWidth(MONO, MED, value, rowSize));
        }

        double rowGap = 6 * s;
        double w = Math.max(titleW, maxNameW + rowGap + maxValueW) + pad * 2;
        double h = pad + titleSize + 4 * s + entries.size() * rowH + pad * 0.6;
        double x = sw - 8 * s - w;

        // sit below the info corner
        double infoH = 13 * s * 2 + 10 * s * 1.4;
        double y = 8 * s + infoH + 10 * s;
        if (y + h > sh - 8 * s) y = Math.max(8 * s, sh - 8 * s - h);

        island(x, y, w, h, glass);

        double ty = y + pad * 0.7;
        Draw.text(F, SEMI, title, x + pad, ty, titleSize, Style.accent());
        Draw.rect(x + pad, ty + titleSize + 3 * s, w - pad * 2, 1, Style.stroke());

        double ry = ty + titleSize + 7 * s;
        for (ScoreboardEntry entry : entries) {
            String name = entry.name().getString();
            String value = Integer.toString(entry.value());
            Draw.text(F, REG, name, x + pad, ry, rowSize, Style.text());
            double vw = Draw.textWidth(MONO, MED, value, rowSize);
            Draw.text(MONO, MED, value, x + w - pad - vw, ry, rowSize, Style.accent());
            ry += rowH;
        }
    }

    // ------------------------------------------------------------------ notifications

    /** Also invoked from the ClickGUI so alerts stay visible while it is open. */
    public static void drawNotifications(double dt) {
        MinecraftClient client = MinecraftClient.getInstance();
        var hud = ModuleManager.hud();
        if (hud != null && !hud.notifications.get()) {
            NotificationManager.update(dt);
            return;
        }

        float sw = client.getWindow().getScaledWidth();
        float sh = client.getWindow().getScaledHeight();
        List<NotificationManager.Notification> list = NotificationManager.update(dt);
        if (list.isEmpty()) return;

        double s = Style.hudScale();
        double w = 178 * s;
        double h = 40 * s;
        double gap = 6 * s;
        double pad = 10 * s;
        double titleSize = 11 * s;
        double bodySize = 10 * s;

        for (int i = 0; i < list.size(); i++) {
            NotificationManager.Notification n = list.get(i);
            double slide = n.slide.get();
            double fade = n.fade.get();
            if (fade <= 0.01) continue;

            double x = sw - 8 * s - w + (1 - slide) * (w + 16 * s);
            double y = sh - 8 * s - (i + 1) * (h + gap) + gap;

            int alpha = (int) (fade * 255);
            double r = Math.min(10, Style.radius() + 1);

            int bg = Style.background();
            bg = (bg & 0x00FFFFFF) | (Math.min(255, (((bg >>> 24) & 0xFF) + 24)) << 24);
            Draw.shadow(x, y, w, h, r, Style.shadowSize() * 0.6, scaleAlpha(Style.shadowColor(), fade));
            Draw.roundRect(x, y, w, h, r, scaleAlpha(bg, fade));
            Draw.stroke(x, y, w, h, r, 1, scaleAlpha(Style.stroke(), fade));
            Draw.roundRect(x, y + 5 * s, 3, h - 10 * s, 1.5, scaleAlpha(n.accent, fade));

            double tx = x + pad;
            double ty = y + pad * 0.7;
            Draw.text(F, SEMI, Draw.fit(F, SEMI, n.title, titleSize, w - pad * 2 - 6 * s),
                tx, ty, titleSize, scaleAlpha(Style.text(), fade));
            Draw.text(F, REG, Draw.fit(F, REG, n.body, bodySize, w - pad * 2 - 6 * s),
                tx, ty + titleSize + 3 * s, bodySize, scaleAlpha(Style.textDim(), fade));

            // accent progress line showing the remaining time
            double progress = Math.max(0, Math.min(1, 1 - n.age / 4.2));
            Draw.roundRect(x + pad, y + h - 5 * s, (w - pad * 2) * progress, 2, 1,
                scaleAlpha(n.accent, fade));
        }
    }

    private static int scaleAlpha(int argb, double factor) {
        int a = (int) (((argb >>> 24) & 0xFF) * factor);
        return (argb & 0x00FFFFFF) | (Math.max(0, Math.min(255, a)) << 24);
    }
}

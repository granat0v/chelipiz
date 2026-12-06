package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BooleanSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.SliderSetting;
import aquamarine.aquamarine2.client.render.Anim;
import aquamarine.aquamarine2.client.render.Blur;
import aquamarine.aquamarine2.client.render.Font;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Icons;
import aquamarine.aquamarine2.client.render.Render2D;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.util.Util;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/** In-game HUD: island, watermark, info, scoreboard, notifications, keystrokes, armor, target. */
public final class Hud {
    private Hud() {
    }

    private static float fpsShown = 60f;
    private static float pingShown = 0f;
    private static float islandW = 0f;
    private static float targetHealth = 0f;
    private static float targetHealthShown = 0f;
    private static String targetName = "";
    private static float targetDist = 0f;
    private static boolean hasTarget;

    public static void render(DrawContext ctx) {
        if (!Config.hudEnabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        Fonts.ensureLoaded();
        if (!Fonts.MAIN.loaded()) return;

        float dt = Aquamarine2Client.frameDelta();
        Theme theme = ThemeManager.current();
        Module blurMod = ModuleManager.get("blur");
        boolean useBlur = blurMod != null && blurMod.enabled && Blur.available();

        Render2D.begin(mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight(),
                mc.getWindow().getFramebufferWidth(), mc.getWindow().getFramebufferHeight(),
                mc.getWindow().getScaleFactor());
        if (useBlur) {
            SliderSetting s = blurMod.get("Strength");
            Blur.capture(s != null ? (float) s.value * theme.blur : theme.blur);
        }

        fpsShown = Util.damp(fpsShown, mc.getCurrentFps(), 8f, dt);
        int ping = getPing(mc);
        pingShown = Util.damp(pingShown, ping, 6f, dt);

        if (ModuleManager.enabled("island")) drawIsland(mc, theme, dt);
        if (ModuleManager.enabled("watermark")) drawWatermark(mc, theme);
        if (ModuleManager.enabled("info")) drawInfo(mc, theme);
        if (ModuleManager.enabled("scoreboard")) drawScoreboard(mc, theme);
        if (ModuleManager.enabled("notifications")) drawNotifications(theme, dt);
        if (ModuleManager.enabled("keystrokes")) drawKeystrokes(mc, theme);
        if (ModuleManager.enabled("targethud")) drawTarget(mc, theme, dt);
        Render2D.end();

        if (ModuleManager.enabled("armor")) drawArmor(ctx, mc, theme);
    }

    // ---------- shared helpers ----------

    public static void panel(float x, float y, float w, float h, float r, Theme theme) {
        Module shadow = ModuleManager.get("shadow");
        if (shadow != null && shadow.enabled) {
            SliderSetting soft = shadow.get("Softness");
            float s = soft != null ? (float) soft.value : 0.6f;
            float strength = theme.shadow * (0.3f + s * 0.7f);
            for (int i = 3; i >= 1; i--) {
                float grow = i * (2f + s * 6f);
                Render2D.roundedRect(x - grow, y - grow + i * 1.5f, w + grow * 2, h + grow * 2, r + grow,
                        Util.alpha(0xFF000000, 0.10f * strength * (4f - i) / 3f));
            }
        }
        Module blur = ModuleManager.get("blur");
        if (blur != null && blur.enabled && Blur.available()) {
            Blur.render(x, y, w, h, r, 0.92f);
        }
        Render2D.roundedRect(x, y, w, h, r, Util.alpha(theme.panel, 0.86f));
        Render2D.roundedOutline(x, y, w, h, r, 1f, Util.alpha(0xFFFFFFFF, 0.07f));
    }

    static float[] anchorPos(Module m, float w, float h) {
        ModeSetting a = m.get("Anchor");
        SliderSetting ox = m.get("X");
        SliderSetting oy = m.get("Y");
        int idx = a != null ? a.index : 0;
        float oxv = ox != null ? (float) ox.value : 0f;
        float oyv = oy != null ? (float) oy.value : 0f;
        int sw = Render2D.screenW(), sh = Render2D.screenH();
        float x, y;
        switch (idx) {
            case 1 -> { x = sw - w + oxv; y = oyv; }
            case 2 -> { x = oxv; y = sh - h + oyv; }
            case 3 -> { x = sw - w + oxv; y = sh - h + oyv; }
            case 4 -> { x = (sw - w) / 2f + oxv; y = oyv; }
            case 5 -> { x = (sw - w) / 2f + oxv; y = sh - h + oyv; }
            default -> { x = oxv; y = oyv; }
        }
        return new float[]{x, y};
    }

    static float scaleOf(Module m) {
        SliderSetting s = m.get("Scale");
        return s != null ? (float) s.value : 1f;
    }

    static boolean boolOf(Module m, String name, boolean def) {
        BooleanSetting b = m.get(name);
        return b != null ? b.value : def;
    }

    static int getPing(MinecraftClient mc) {
        try {
            if (mc.getNetworkHandler() == null || mc.player == null) return 0;
            var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return entry != null ? entry.getLatency() : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /** Odometer-style rolling digits (no layout jitter, slides between values). */
    static void drawRolling(String text, float x, float y, float size, int color, Font font) {
        float digitH = font.height(size);
        float penX = x;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                font.draw(String.valueOf(c), penX, y, size, color);
                penX += font.measure(String.valueOf(c), size);
                continue;
            }
            float w = font.measure("0", size);
            Render2D.scissor(penX - 1f, y - 2f, w + 2f, digitH + 4f);
            font.draw(String.valueOf(c), penX, y, size, color);
            if (c < '9') {
                font.draw(String.valueOf((char) (c + 1)), penX, y - digitH, size, color);
            }
            Render2D.clearScissor();
            penX += w;
        }
    }

    // ---------- elements ----------

    private static void drawIsland(MinecraftClient mc, Theme theme, float dt) {
        Module m = ModuleManager.get("island");
        float s = scaleOf(m);
        boolean showFps = boolOf(m, "Show FPS", true);
        boolean showPing = boolOf(m, "Show Ping", true);
        boolean showTime = boolOf(m, "Show Time", true);
        float h = 26f * s;
        float pad = 10f * s;
        Font f = Fonts.MAIN;
        String fpsText = String.valueOf(Math.round(fpsShown));
        String pingText = Math.round(pingShown) + " ms";
        String timeText = Util.formatClock(mc.world.getTimeOfDay());

        float contentW = pad * 2 + 16f * s;
        contentW += f.measure("Aquamarine", 11f * s, false) + 8f * s;
        if (showFps) contentW += f.measure(fpsText, 11f * s, true) + 16f * s;
        if (showPing) contentW += f.measure(pingText, 11f * s, true) + 16f * s;
        if (showTime) contentW += f.measure(timeText, 11f * s, true) + pad;
        islandW = Util.damp(islandW == 0 ? contentW : islandW, contentW, 10f, dt);
        float w = islandW;
        float x = (Render2D.screenW() - w) / 2f;
        float y = 6f;
        panel(x, y, w, h, h * 0.5f, theme);

        float cx = x + pad;
        float cy = y + h / 2f;
        if (Fonts.logoTexture() > 0) {
            Render2D.textured(cx, cy - 8f * s, 16f * s, 16f * s, Fonts.logoTexture(), theme.text);
        } else {
            Icons.sparkles(cx + 8f * s, cy, 14f * s, theme.accent);
        }
        cx += 16f * s + 6f * s;
        f.draw("Aquamarine", cx, cy - f.height(11f * s) / 2f, 11f * s, theme.text, true);
        cx += f.measure("Aquamarine", 11f * s, false) + 8f * s;
        if (showFps) {
            drawRolling(fpsText, cx, cy - f.height(11f * s) / 2f, 11f * s, theme.accent, f);
            cx += f.measure(fpsText, 11f * s, true) + 16f * s;
        }
        if (showPing) {
            f.draw(pingText, cx, cy - f.height(11f * s) / 2f, 11f * s, theme.textDim, false, true);
            cx += f.measure(pingText, 11f * s, true) + 16f * s;
        }
        if (showTime) {
            f.draw(timeText, cx, cy - f.height(11f * s) / 2f, 11f * s, theme.textDim, false, true);
        }
        Module waves = ModuleManager.get("waves");
        if (waves != null && waves.enabled) {
            SliderSetting sp = waves.get("Speed");
            Render2D.neonWave(x + 14f, y + h - 1f, w - 28f, 1.2f, sp != null ? (float) sp.value : 1f,
                    System.currentTimeMillis() / 1000f, theme.accent, 0.5f);
        }
    }

    private static void drawWatermark(MinecraftClient mc, Theme theme) {
        Module m = ModuleManager.get("watermark");
        float s = scaleOf(m);
        Font disp = Fonts.DISPLAY;
        Font f = Fonts.MAIN;
        String fpsText = String.valueOf(Math.round(fpsShown));
        float h = 24f * s;
        float w = 12f * s + 16f * s + 6f * s + disp.measure("AQUAMARINE", 11f * s) + 8f * s
                + f.measure("1.21.11", 9f * s) + (boolOf(m, "Show FPS", true) ? 10f * s + f.measure(fpsText, 9f * s, true) : 0) + 10f * s;
        float[] pos = anchorPos(m, w, h);
        panel(pos[0], pos[1], w, h, 8f * s, theme);
        float cx = pos[0] + 12f * s;
        float cy = pos[1] + h / 2f;
        if (Fonts.logoTexture() > 0) {
            Render2D.textured(cx, cy - 8f * s, 16f * s, 16f * s, Fonts.logoTexture(), theme.text);
        } else {
            Icons.sparkles(cx + 8f * s, cy, 14f * s, theme.accent);
        }
        cx += 16f * s + 6f * s;
        disp.draw("AQUAMARINE", cx, cy - disp.height(11f * s) / 2f, 11f * s, theme.text);
        cx += disp.measure("AQUAMARINE", 11f * s) + 8f * s;
        f.draw("1.21.11", cx, cy - f.height(9f * s) / 2f, 9f * s, theme.textDim);
        cx += f.measure("1.21.11", 9f * s) + 10f * s;
        if (boolOf(m, "Show FPS", true)) {
            f.draw(fpsText, cx, cy - f.height(9f * s) / 2f, 9f * s, theme.accent, false, true);
        }
    }

    private static void drawInfo(MinecraftClient mc, Theme theme) {
        Module m = ModuleManager.get("info");
        float s = scaleOf(m);
        Font f = Fonts.MAIN;
        List<String[]> rows = new ArrayList<>();
        if (boolOf(m, "Show FPS", true)) rows.add(new String[]{"gauge", "FPS", String.valueOf(Math.round(fpsShown))});
        if (boolOf(m, "Show Ping", true)) rows.add(new String[]{"bolt", "Ping", Math.round(pingShown) + " ms"});
        if (boolOf(m, "Show Coords", true)) {
            rows.add(new String[]{"pin", "XYZ", String.format("%.0f / %.0f / %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ())});
        }
        if (boolOf(m, "Show Time", true)) rows.add(new String[]{"clock", "Time", Util.formatClock(mc.world.getTimeOfDay())});
        if (boolOf(m, "Show Playtime", true)) rows.add(new String[]{"user", "Session", Util.formatTime(Aquamarine2Client.sessionTicks)});
        if (rows.isEmpty()) return;
        float rowH = 15f * s;
        float pad = 8f * s;
        float w = 0;
        for (String[] r : rows) {
            w = Math.max(w, 14f * s + 6f * s + f.measure(r[1], 9f * s) + 10f * s + f.measure(r[2], 9f * s, true));
        }
        w += pad * 2;
        float h = rows.size() * rowH + pad * 2 - 4f * s;
        float[] pos = anchorPos(m, w, h);
        panel(pos[0], pos[1], w, h, 8f * s, theme);
        float y = pos[1] + pad - 2f * s;
        for (String[] r : rows) {
            float cy = y + rowH / 2f;
            Icons.draw(r[0], pos[0] + pad + 7f * s, cy, 11f * s, theme.accent);
            f.draw(r[1], pos[0] + pad + 14f * s + 6f * s, cy - f.height(9f * s) / 2f, 9f * s, theme.textDim);
            f.draw(r[2], pos[0] + w - pad - f.measure(r[2], 9f * s, true), cy - f.height(9f * s) / 2f, 9f * s, theme.text, false, true);
            y += rowH;
        }
    }

    private static void drawScoreboard(MinecraftClient mc, Theme theme) {
        Module m = ModuleManager.get("scoreboard");
        float s = scaleOf(m);
        Scoreboard board = mc.world.getScoreboard();
        ScoreboardObjective obj = board.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (obj == null) return;
        Collection<ScoreboardEntry> entries = board.getScoreboardEntries(obj);
        List<ScoreboardEntry> sorted = new ArrayList<>();
        for (ScoreboardEntry e : entries) {
            if (!e.hidden()) sorted.add(e);
        }
        sorted.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed());
        if (sorted.size() > 15) sorted = sorted.subList(0, 15);
        if (sorted.isEmpty()) return;
        Font f = Fonts.MAIN;
        boolean showTitle = boolOf(m, "Show Title", true);
        String title = showTitle ? obj.getDisplayName().getString() : "";
        float rowH = 14f * s;
        float pad = 8f * s;
        float w = 0;
        List<String> lines = new ArrayList<>();
        for (ScoreboardEntry e : sorted) {
            String line = e.name().getString() + "  " + e.value();
            lines.add(line);
            w = Math.max(w, f.measure(line, 9f * s));
        }
        if (showTitle) w = Math.max(w, f.measure(title, 10f * s, true));
        w += pad * 2;
        float h = lines.size() * rowH + pad * 2 + (showTitle ? 16f * s : 0);
        float[] pos = anchorPos(m, w, h);
        panel(pos[0], pos[1], w, h, 8f * s, theme);
        float y = pos[1] + pad;
        if (showTitle) {
            f.draw(title, pos[0] + pad, y, 10f * s, theme.accent, true);
            Render2D.rect(pos[0] + pad, y + 13f * s, w - pad * 2, 1f, Util.alpha(theme.accent, 0.35f));
            y += 16f * s;
        }
        for (String line : lines) {
            f.draw(line, pos[0] + pad, y, 9f * s, theme.text);
            y += rowH;
        }
    }

    private static void drawNotifications(Theme theme, float dt) {
        Module m = ModuleManager.get("notifications");
        float s = scaleOf(m);
        SliderSetting dur = m.get("Duration");
        float duration = dur != null ? (float) dur.value : 4f;
        NotificationManager.tick(duration);
        List<NotificationManager.Notification> list = NotificationManager.list();
        if (list.isEmpty()) return;
        Font f = Fonts.MAIN;
        float pad = 8f * s;
        float h = 30f * s;
        float gap = 6f * s;
        // measure stack height for anchor math
        float totalH = list.size() * h + (list.size() - 1) * gap;
        float maxW = 0;
        for (NotificationManager.Notification n : list) {
            maxW = Math.max(maxW, f.measure(n.title, 10f * s, true) + pad * 2 + 14f * s);
            maxW = Math.max(maxW, f.measure(n.text, 9f * s) + pad * 2 + 14f * s);
        }
        float[] pos = anchorPos(m, maxW, totalH);
        float y = pos[1];
        long now = System.currentTimeMillis();
        for (NotificationManager.Notification n : list) {
            float age = (now - n.createdMs) / 1000f;
            float inT = Math.min(1f, age / 0.25f);
            float outT = Math.min(1f, Math.max(0f, (duration - age) / 0.3f));
            float alpha = Math.min(inT, outT);
            float slide = (1f - Anim.easeOutCubic(inT)) * 24f;
            float w = Math.max(f.measure(n.title, 10f * s, true), f.measure(n.text, 9f * s)) + pad * 2 + 14f * s;
            float x = pos[0] + (maxW - w) + slide;
            Render2D.setGlobalAlpha(alpha);
            panel(x, y, w, h, 8f * s, theme);
            int accent = switch (n.type) {
                case SUCCESS -> 0xFF4FE3A5;
                case WARNING -> 0xFFFFC94D;
                case ERROR -> 0xFFFF5C5C;
                default -> theme.accent;
            };
            Render2D.roundedRect(x + 4f * s, y + 6f * s, 3f * s, h - 12f * s, 1.5f * s, accent);
            f.draw(n.title, x + pad + 10f * s, y + 5f * s, 10f * s, theme.text, true);
            f.draw(n.text, x + pad + 10f * s, y + 16f * s, 9f * s, theme.textDim);
            Render2D.setGlobalAlpha(1f);
            y += h + gap;
        }
    }

    private static void drawKeystrokes(MinecraftClient mc, Theme theme) {
        Module m = ModuleManager.get("keystrokes");
        float s = scaleOf(m);
        long handle = mc.getWindow().getHandle();
        boolean w = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_W) == GLFW.GLFW_PRESS;
        boolean a = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_A) == GLFW.GLFW_PRESS;
        boolean sd = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_S) == GLFW.GLFW_PRESS;
        boolean d = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_D) == GLFW.GLFW_PRESS;
        boolean lmb = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean rmb = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        Font f = Fonts.MAIN;
        float key = 18f * s;
        float gap = 3f * s;
        float wTotal = key * 3 + gap * 2;
        float hTotal = key * 2 + gap + 16f * s + gap;
        float[] pos = anchorPos(m, wTotal, hTotal);
        float x = pos[0], y = pos[1];
        keyCap(x + key + gap, y, key, key, "W", w, theme, s, f);
        keyCap(x, y + key + gap, key, key, "A", a, theme, s, f);
        keyCap(x + key + gap, y + key + gap, key, key, "S", sd, theme, s, f);
        keyCap(x + (key + gap) * 2, y + key + gap, key, key, "D", d, theme, s, f);
        float my = y + (key + gap) * 2;
        float half = (wTotal - gap) / 2f;
        keyCap(x, my, half, 16f * s, boolOf(m, "Show CPS", true) ? Aquamarine2Client.cpsLeft() + "" : "LMB", lmb, theme, s, f);
        keyCap(x + half + gap, my, half, 16f * s, boolOf(m, "Show CPS", true) ? Aquamarine2Client.cpsRight() + "" : "RMB", rmb, theme, s, f);
    }

    private static void keyCap(float x, float y, float w, float h, String label, boolean pressed, Theme theme, float s, Font f) {
        Render2D.roundedRect(x, y, w, h, 5f * s, pressed ? Util.alpha(theme.accent, 0.85f) : Util.alpha(theme.panelAlt, 0.9f));
        Render2D.roundedOutline(x, y, w, h, 5f * s, 1f, Util.alpha(0xFFFFFFFF, pressed ? 0.25f : 0.08f));
        f.drawCentered(label, x + w / 2f, y + h / 2f - f.height(9f * s) / 2f, 9f * s, pressed ? 0xFF0A0F12 : theme.text, true);
    }

    private static void drawTarget(MinecraftClient mc, Theme theme, float dt) {
        Module m = ModuleManager.get("targethud");
        float s = scaleOf(m);
        HitResult hit = mc.crosshairTarget;
        Entity target = null;
        if (hit instanceof EntityHitResult ehr) target = ehr.getEntity();
        hasTarget = target != null && target.isAlive() && !(target instanceof PlayerEntity p && p == mc.player);
        if (hasTarget) {
            targetName = target.getName().getString();
            targetDist = mc.player.distanceTo(target);
            if (target instanceof LivingEntity le) {
                targetHealth = le.getHealth();
                targetHealthShown = Util.damp(targetHealthShown == 0 ? targetHealth : targetHealthShown, targetHealth, 10f, dt);
            } else {
                targetHealth = 0;
                targetHealthShown = 0;
            }
        }
        if (!hasTarget && targetHealthShown <= 0.01f) return;
        Font f = Fonts.MAIN;
        float w = 150f * s;
        float h = (boolOf(m, "Show Health", true) ? 34f : 22f) * s;
        float[] pos = anchorPos(m, w, h);
        float alpha = hasTarget ? 1f : Math.max(0f, targetHealthShown / 20f);
        Render2D.setGlobalAlpha(alpha);
        panel(pos[0], pos[1], w, h, 8f * s, theme);
        f.draw(targetName, pos[0] + 8f * s, pos[1] + 5f * s, 10f * s, theme.text, true);
        if (boolOf(m, "Show Distance", true)) {
            String d = String.format("%.1f m", targetDist);
            f.draw(d, pos[0] + w - 8f * s - f.measure(d, 9f * s), pos[1] + 6f * s, 9f * s, theme.textDim, false, true);
        }
        if (boolOf(m, "Show Health", true)) {
            float bw = w - 16f * s;
            float bx = pos[0] + 8f * s;
            float by = pos[1] + 20f * s;
            Render2D.roundedRect(bx, by, bw, 6f * s, 3f * s, Util.alpha(0xFFFFFFFF, 0.10f));
            float frac = Util.clamp(targetHealthShown / 20f, 0f, 1f);
            int hc = frac > 0.5f ? 0xFF4FE3A5 : (frac > 0.25f ? 0xFFFFC94D : 0xFFFF5C5C);
            if (frac > 0.01f) Render2D.roundedRect(bx, by, bw * frac, 6f * s, 3f * s, hc);
            String hp = String.format("%.0f", targetHealthShown);
            f.draw(hp, bx + bw / 2f - f.measure(hp, 8f * s, true) / 2f, by - 1f, 8f * s, theme.text, false, true);
        }
        Render2D.setGlobalAlpha(1f);
    }

    private static void drawArmor(DrawContext ctx, MinecraftClient mc, Theme theme) {
        Module m = ModuleManager.get("armor");
        float s = scaleOf(m);
        PlayerEntity player = mc.player;
        List<ItemStack> stacks = new ArrayList<>();
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        for (EquipmentSlot es : slots) {
            ItemStack st = player.getEquippedStack(es);
            if (!st.isEmpty()) stacks.add(st);
        }
        if (stacks.isEmpty()) return;
        float slot = 20f * s;
        float gap = 3f * s;
        float w = stacks.size() * slot + (stacks.size() - 1) * gap;
        float h = slot + (boolOf(m, "Show Durability", true) ? 6f * s : 0);
        float[] pos = anchorPos(m, w, h);
        panel(pos[0], pos[1], w, h, 6f * s, theme);
        float x = pos[0];
        for (ItemStack st : stacks) {
            ctx.drawItem(st, (int) x, (int) pos[1]);
            if (boolOf(m, "Show Durability", true) && st.getMaxDamage() > 0) {
                float frac = 1f - (float) st.getDamage() / st.getMaxDamage();
                Render2D.rect(x + 2f, pos[1] + slot + 1f, slot - 4f, 2.5f, Util.alpha(0xFFFFFFFF, 0.15f));
                Render2D.rect(x + 2f, pos[1] + slot + 1f, (slot - 4f) * frac, 2.5f, theme.accent);
            }
            x += slot + gap;
        }
    }
}

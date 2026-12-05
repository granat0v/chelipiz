package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Dynamic Island HUD pill at top-center:
 * Displays the tinted Aquamarine clover emblem, client title, live rolling FPS / Ping / Speed / Clock,
 * and smoothly expands dynamically when modules are toggled.
 */
public final class IslandModule extends HudElement {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    public final BooleanSetting showFps = new BooleanSetting("Show FPS", true);
    public final BooleanSetting showPing = new BooleanSetting("Show Ping", true);
    public final BooleanSetting showSpeed = new BooleanSetting("Show Speed", false);
    public final BooleanSetting showTime = new BooleanSetting("Show Clock", true);
    public final BooleanSetting dynamicEvents = new BooleanSetting("Dynamic Events", true);

    private final Anim smoothFps = new Anim(60f);
    private final Anim animatedWidth = new Anim(180f);
    private final Anim eventBlend = new Anim(0f);

    private final RollingCounter fpsCounter = new RollingCounter(8);
    private final RollingCounter pingCounter = new RollingCounter(6);
    private final RollingCounter speedCounter = new RollingCounter(8);
    private final RollingCounter clockCounter = new RollingCounter(5);

    private String eventModule = "";
    private boolean eventState = true;
    private long eventTimestamp = 0L;

    private String cachedFps = "60 fps";
    private String cachedPing = "0 ms";
    private String cachedSpeed = "0.0 m/s";
    private String cachedClock = "12:00";

    public IslandModule() {
        super("Island", Anchor.TOP_CENTER, "Dynamic Island bar with emblem, rolling telemetry and live event morphing");
        addSetting(showFps);
        addSetting(showPing);
        addSetting(showSpeed);
        addSetting(showTime);
        addSetting(dynamicEvents);
        enabled = true;
    }

    public void pushEvent(String moduleName, boolean enabledState) {
        if (!dynamicEvents.get()) return;
        this.eventModule = moduleName;
        this.eventState = enabledState;
        this.eventTimestamp = System.currentTimeMillis();
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        ThemeSettings ts = Aquamarine.get().themes().settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        smoothFps.setTarget(mc.getCurrentFps());
        int fps = Math.max(0, Math.round(smoothFps.update(8f)));
        cachedFps = fps + " fps";

        int ping = 0;
        if (mc.player != null && mc.getNetworkHandler() != null) {
            var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (entry != null) ping = Math.max(0, entry.getLatency());
        }
        cachedPing = ping + " ms";

        double bps = 0.0;
        if (mc.player != null) {
            double dx = mc.player.getX() - mc.player.lastRenderX;
            double dz = mc.player.getZ() - mc.player.lastRenderZ;
            bps = Math.hypot(dx, dz) * 20.0;
        }
        cachedSpeed = String.format(Locale.ROOT, "%.1f m/s", bps);
        cachedClock = LocalTime.now().format(TIME_FMT);

        boolean hasActiveEvent = dynamicEvents.get() && (System.currentTimeMillis() - eventTimestamp < 1750L);
        eventBlend.setTarget(hasActiveEvent ? 1f : 0f);
        float ev = eventBlend.update(ts.animSpeed * 1.2f);

        float normalW = 24f + p.width("Aquamarine", 0.96f * fs) + 10f;
        if (showFps.get()) normalW += 12f + fpsCounter.width(s, cachedFps, 0.92f * fs);
        if (showPing.get()) normalW += 12f + pingCounter.width(s, cachedPing, 0.92f * fs);
        if (showSpeed.get()) normalW += 12f + speedCounter.width(s, cachedSpeed, 0.92f * fs);
        if (showTime.get()) normalW += 12f + clockCounter.width(s, cachedClock, 0.92f * fs);

        String evLabel = eventModule + (eventState ? "  Enabled" : "  Disabled");
        float eventW = 30f + p.width(evLabel, 0.95f * fs) + 14f;

        float targetW = Maths.lerp(normalW, Math.max(normalW * 0.85f, eventW), ev);
        animatedWidth.setTarget(targetW);
        this.width = animatedWidth.update(ts.animSpeed * 1.35f);
        this.height = 24f * fs;
    }

    @Override
    public void renderHud(float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float pillR = height * 0.5f;
        Renderer.panelChrome(x, y, width, height, pillR, 0f, alpha, ts.hudBlur, 0.85f);

        Renderer.pushScissor(x + 1f, y, width - 2f, height);

        float logoSize = 13f * fs;
        float lx = x + 8.5f;
        float ly = y + (height - logoSize) * 0.5f;
        if (ts.glow) {
            Renderer.glow(lx, ly, logoSize, logoSize, logoSize * 0.5f, 7f, Color.mulAlpha(tm.accent(), 0.38f * alpha));
        }
        Renderer.logo(lx, ly, logoSize, Color.mulAlpha(tm.accent(), alpha));

        float ev = eventBlend.value();
        float normAlpha = alpha * (1f - Maths.clamp(ev * 1.35f, 0f, 1f));
        float evAlpha = alpha * Maths.clamp((ev - 0.15f) * 1.2f, 0f, 1f);

        if (normAlpha > 0.02f) {
            float cx = lx + logoSize + 6.5f;
            float textY = y + (height - p.height(0.96f * fs)) * 0.5f;
            p.draw("Aquamarine", cx, textY, 0.96f * fs, Color.mulAlpha(t.text, normAlpha));
            cx += p.width("Aquamarine", 0.96f * fs) + 7f;

            float monoY = y + (height - s.height(0.92f * fs)) * 0.5f;
            if (showFps.get()) {
                drawDotSep(cx, y + height * 0.5f, Color.mulAlpha(t.text2, normAlpha * 0.55f));
                cx += 7f;
                cx += fpsCounter.draw(s, cachedFps, cx, monoY, 0.92f * fs, Color.mulAlpha(tm.accent(), normAlpha), 14f) + 5f;
            }
            if (showPing.get()) {
                drawDotSep(cx, y + height * 0.5f, Color.mulAlpha(t.text2, normAlpha * 0.55f));
                cx += 7f;
                cx += pingCounter.draw(s, cachedPing, cx, monoY, 0.92f * fs, Color.mulAlpha(t.text2, normAlpha), 14f) + 5f;
            }
            if (showSpeed.get()) {
                drawDotSep(cx, y + height * 0.5f, Color.mulAlpha(t.text2, normAlpha * 0.55f));
                cx += 7f;
                cx += speedCounter.draw(s, cachedSpeed, cx, monoY, 0.92f * fs, Color.mulAlpha(t.text2, normAlpha), 14f) + 5f;
            }
            if (showTime.get()) {
                drawDotSep(cx, y + height * 0.5f, Color.mulAlpha(t.text2, normAlpha * 0.55f));
                cx += 7f;
                clockCounter.draw(s, cachedClock, cx, monoY, 0.92f * fs, Color.mulAlpha(t.text, normAlpha), 12f);
            }
        }

        if (evAlpha > 0.02f) {
            float cx = lx + logoSize + 8f;
            int statusCol = eventState ? 0xFF34D399 : 0xFFF43F5E;
            Renderer.circle(cx + 2f, y + height * 0.5f, 2.4f, Color.mulAlpha(statusCol, evAlpha));
            cx += 9f;
            float ty = y + (height - p.height(0.95f * fs)) * 0.5f;
            p.draw(eventModule, cx, ty, 0.95f * fs, Color.mulAlpha(t.text, evAlpha));
            cx += p.width(eventModule, 0.95f * fs) + 7f;
            String stateStr = eventState ? "Enabled" : "Disabled";
            s.draw(stateStr, cx, y + (height - s.height(0.88f * fs)) * 0.5f, 0.88f * fs, Color.mulAlpha(statusCol, evAlpha));
        }

        Renderer.popScissor();
    }

    private void drawDotSep(float cx, float cy, int col) {
        Renderer.circle(cx + 1.5f, cy, 1.3f, col);
    }
}

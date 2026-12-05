package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NotificationManager {

    public enum Kind { INFO, SUCCESS, WARNING, ERROR }

    public static class Toast {
        public final String title;
        public final String body;
        public final Kind kind;
        public final long createdAt;
        public final long durationMs;
        public final Anim progress = new Anim(0f);
        public final Anim ySlot = new Anim(0f);
        public boolean yInitialized = false;

        public Toast(String title, String body, Kind kind, long durationMs) {
            this.title = title;
            this.body = body;
            this.kind = kind;
            this.createdAt = System.currentTimeMillis();
            this.durationMs = durationMs;
        }
    }

    private final List<Toast> toasts = new ArrayList<>();

    public void push(String title, String body, Kind kind) {
        push(title, body, kind, 2600L);
    }

    public void push(String title, String body, Kind kind, long durationMs) {
        if (toasts.size() >= 6) toasts.remove(0);
        toasts.add(new Toast(title, body, kind, durationMs));
    }

    public void render() {
        if (toasts.isEmpty()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();

        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer primary = Aquamarine.get().fonts().primary();
        FontRenderer secondary = Aquamarine.get().fonts().secondary();

        long now = System.currentTimeMillis();
        float margin = 12f;
        float targetY = sh - margin;

        Iterator<Toast> it = toasts.iterator();
        while (it.hasNext()) {
            Toast toast = it.next();
            long age = now - toast.createdAt;
            boolean expiring = age > toast.durationMs;
            toast.progress.setTarget(expiring ? 0f : 1f);
            float p = toast.progress.update(ts.animSpeed * 1.15f);
            if (expiring && p < 0.02f) {
                it.remove();
                continue;
            }

            float fs = ts.fontScale;
            float titleW = primary.width(toast.title, 0.94f * fs);
            float bodyW = secondary.width(toast.body, 0.88f * fs);
            float cardW = Math.max(158f, Math.max(titleW, bodyW) + 34f);
            float cardH = 38f * fs;

            targetY -= cardH;
            if (!toast.yInitialized) {
                toast.ySlot.snap(targetY);
                toast.yInitialized = true;
            } else {
                toast.ySlot.setTarget(targetY);
            }
            float y = toast.ySlot.update(ts.animSpeed * 1.25f);
            targetY -= 6f;

            float slideOffset = (1f - Maths.easeOutCubic(p)) * (cardW + 24f);
            float x = sw - margin - cardW + slideOffset;
            float alpha = Maths.clamp(p, 0f, 1f);

            int kindCol = switch (toast.kind) {
                case SUCCESS -> 0xFF34D399;
                case WARNING -> 0xFFFBBF24;
                case ERROR -> 0xFFF43F5E;
                case INFO -> tm.accent();
            };

            Renderer.panelChrome(x, y, cardW, cardH, ts.cornerRadius, 0f, alpha, ts.hudBlur, 0.65f);

            // Status indicator dot + soft glow
            float dotX = x + 12f;
            float dotY = y + cardH * 0.5f - 1f;
            if (ts.glow) {
                Renderer.glow(dotX - 3f, dotY - 3f, 6f, 6f, 3f, 7f, Color.mulAlpha(kindCol, 0.45f * alpha));
            }
            Renderer.circle(dotX, dotY, 2.8f, Color.mulAlpha(kindCol, alpha));

            primary.draw(toast.title, x + 22f, y + 6.5f * fs, 0.94f * fs, Color.mulAlpha(t.text, alpha));
            secondary.draw(toast.body, x + 22f, y + 19.5f * fs, 0.86f * fs, Color.mulAlpha(t.text2, alpha));

            // Remaining lifetime hairline bar at bottom
            float lifeFrac = 1f - Maths.clamp(age / (float) Math.max(1L, toast.durationMs), 0f, 1f);
            if (lifeFrac > 0.01f) {
                float barMaxW = cardW - ts.cornerRadius * 1.6f;
                float barX = x + ts.cornerRadius * 0.8f;
                Renderer.roundRect(barX, y + cardH - 2.4f, barMaxW * lifeFrac, 1.5f, 0.75f,
                                   Color.mulAlpha(kindCol, 0.78f * alpha));
            }
        }
    }
}

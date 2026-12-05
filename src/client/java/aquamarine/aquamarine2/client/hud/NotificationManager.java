package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.FontAtlas;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.I18nClient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class NotificationManager {
    public static final NotificationManager INSTANCE = new NotificationManager();

    public enum Kind {
        ENABLED, DISABLED, INFO
    }

    private static final class Toast {
        final String title;
        final String message;
        final Kind kind;
        final long createdMs;
        final long durationMs;
        float slideAnim = 0.0f;
        float yAnim = -1.0f;

        Toast(String title, String message, Kind kind, long durationMs) {
            this.title = title;
            this.message = message;
            this.kind = kind;
            this.createdMs = System.currentTimeMillis();
            this.durationMs = durationMs;
        }
    }

    private final List<Toast> toasts = new ArrayList<>();
    private boolean enabled = true;

    private NotificationManager() {
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void pushModuleToggle(Module module, boolean state) {
        if (!enabled) return;
        push(
                module.name(),
                state ? I18nClient.tr("Модуль включён", "Enabled") : I18nClient.tr("Модуль выключен", "Disabled"),
                state ? Kind.ENABLED : Kind.DISABLED,
                1900L
        );
    }

    public void pushInfo(String title, String message) {
        if (!enabled) return;
        push(title, message, Kind.INFO, 2400L);
    }

    private synchronized void push(String title, String message, Kind kind, long durationMs) {
        if (toasts.size() >= 5) {
            toasts.removeFirst();
        }
        toasts.add(new Toast(title, message, kind, durationMs));
    }

    public synchronized void render(RenderEngine r, ClientTheme theme, VisualStyleSettings style, float dt) {
        if (!enabled || toasts.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        FontAtlas titleFont = r.fonts().medium();
        FontAtlas subFont = r.fonts().regular();

        float margin = 12.0f;
        float cardH = 38.0f;
        float gap = 6.0f;
        float baseBottomY = r.screenHeight() - margin - cardH;

        int index = 0;
        Iterator<Toast> it = toasts.iterator();
        while (it.hasNext()) {
            Toast t = it.next();
            long age = now - t.createdMs;
            if (age > t.durationMs + 260L) {
                it.remove();
                continue;
            }
            boolean closing = age > t.durationMs;
            t.slideAnim = Anim.damp(t.slideAnim, closing ? 0.0f : 1.0f, 14.0f, dt);

            float textW = Math.max(
                    r.measureText(titleFont, t.title, 12.5f),
                    r.measureText(subFont, t.message, 11.0f)
            );
            float cardW = Math.max(154.0f, textW + 46.0f);

            float targetY = baseBottomY - index * (cardH + gap);
            if (t.yAnim < 0.0f) {
                t.yAnim = targetY;
            } else {
                t.yAnim = Anim.damp(t.yAnim, targetY, 15.0f, dt);
            }

            float alphaFactor = ColorUtil.clamp01(t.slideAnim);
            float x = r.screenWidth() - margin - cardW + (1.0f - Anim.easeOutCubic(alphaFactor)) * (cardW + 18.0f);
            float y = t.yAnim;
            float rad = Math.min(10.0f, style.cornerRadius);

            if (style.shadowEnabled && alphaFactor > 0.05f) {
                r.drawSoftShadow(x, y, cardW, cardH, rad, rad, rad, rad,
                        style.shadowBlur * 0.7f, 0.0f, 3.0f,
                        ColorUtil.mulAlpha(style.resolveShadowColor(theme), alphaFactor), true);
            }

            int glass = ColorUtil.withAlphaF(theme.surfaceBase(), style.glassOpacity * alphaFactor);
            int border = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity * alphaFactor);
            r.drawFrostedRect(x, y, cardW, cardH, rad, rad, rad, rad, glass, border, 1.0f, style.blurEnabled, 0.01f);

            int statusColor = switch (t.kind) {
                case ENABLED -> theme.accent1();
                case DISABLED -> theme.textMuted();
                case INFO -> theme.accent2();
            };

            // Status indicator pill on left + icon
            float pillCy = y + cardH * 0.5f;
            r.drawCircle(x + 16.0f, pillCy, 9.0f, ColorUtil.withAlphaF(statusColor, 0.16f * alphaFactor));
            SpriteAtlas.Icon ic = switch (t.kind) {
                case ENABLED -> SpriteAtlas.Icon.CHECK;
                case DISABLED -> SpriteAtlas.Icon.CLOSE;
                case INFO -> SpriteAtlas.Icon.LAYERS;
            };
            r.drawIcon(ic, x + 10.5f, pillCy - 5.5f, 11.0f, ColorUtil.withAlphaF(statusColor, alphaFactor));

            r.drawText(titleFont, t.title, x + 31.0f, y + 6.5f, 12.5f, ColorUtil.mulAlpha(theme.textPrimary(), alphaFactor));
            r.drawText(subFont, t.message, x + 31.0f, y + 20.5f, 11.0f, ColorUtil.mulAlpha(theme.textSecondary(), alphaFactor));

            // Subtle progress hairline along bottom
            float lifeFrac = 1.0f - ColorUtil.clamp01((float) age / (float) t.durationMs);
            if (lifeFrac > 0.01f) {
                r.drawRoundedRect(x + rad * 0.6f, y + cardH - 2.0f, (cardW - rad * 1.2f) * lifeFrac, 1.5f, 0.75f,
                        ColorUtil.withAlphaF(statusColor, 0.72f * alphaFactor));
            }

            index++;
        }
    }
}

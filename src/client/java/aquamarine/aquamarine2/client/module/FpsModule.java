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
import aquamarine.aquamarine2.client.util.Time;
import net.minecraft.client.MinecraftClient;

import java.util.Locale;

/**
 * Dedicated FPS readout with mechanical rolling counter, frame-time (ms), and optional smooth sparkline.
 * Fixed/stabilized width ensures zero panel shaking at all times.
 */
public final class FpsModule extends HudElement {

    public final BooleanSetting showFrameTime = new BooleanSetting("Show Frame ms", true);
    public final BooleanSetting sparkline = new BooleanSetting("Frametime Graph", true);

    private final Anim smoothFps = new Anim(60f);
    private final RollingCounter fpsCounter = new RollingCounter(8);
    private final RollingCounter msCounter = new RollingCounter(7);
    private final float[] history = new float[36];
    private int head = 0;
    private long lastSampleMs = 0L;

    private String fpsText = "60 fps";
    private String msText = "16.7 ms";

    public FpsModule() {
        super("FPS", Anchor.TOP_LEFT, "Rolling FPS counter with frametime readout and smooth sparkline");
        addSetting(showFrameTime);
        addSetting(sparkline);
        enabled = true;
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        ThemeSettings ts = Aquamarine.get().themes().settings();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        int raw = mc.getCurrentFps();
        smoothFps.setTarget(raw);
        int disp = Math.max(0, Math.round(smoothFps.update(9f)));
        fpsText = disp + " fps";

        float ms = Time.dt() * 1000f;
        msText = String.format(Locale.ROOT, "%.1f ms", Maths.clamp(ms, 0.1f, 99.9f));

        long now = System.currentTimeMillis();
        if (now - lastSampleMs >= 65L) {
            history[head] = Maths.clamp(disp, 0f, 360f);
            head = (head + 1) % history.length;
            lastSampleMs = now;
        }

        float w = 18f + fpsCounter.width(s, "9999 fps", 0.98f * fs);
        if (showFrameTime.get()) {
            w += 10f + msCounter.width(s, "99.9 ms", 0.88f * fs);
        }
        this.width = (float) Math.ceil(Math.max(96f, w));
        this.height = (sparkline.get() ? 34f : 22f) * fs;
    }

    @Override
    public void renderHud(float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        Renderer.panelChrome(x, y, width, height, ts.cornerRadius, 0f, alpha, ts.hudBlur, 0.72f);

        float textY = sparkline.get() ? y + 5.5f * fs : y + (height - s.height(0.98f * fs)) * 0.5f;
        fpsCounter.draw(s, fpsText, x + 8.5f, textY, 0.98f * fs, Color.mulAlpha(tm.accent(), alpha), 15f);

        if (showFrameTime.get()) {
            float mw = msCounter.width(s, msText, 0.86f * fs);
            msCounter.draw(s, msText, x + width - 8.5f - mw, textY + 0.5f, 0.86f * fs,
                           Color.mulAlpha(t.text2, alpha), 12f);
        }

        if (sparkline.get()) {
            float gx = x + 8.5f;
            float gw = width - 17f;
            float gyTop = y + height - 12f * fs;
            float gh = 7.5f * fs;

            float maxV = 60f;
            for (float v : history) if (v > maxV) maxV = v;

            int lineCol = Color.mulAlpha(tm.accent(), 0.78f * alpha);
            float prevX = gx;
            float prevY = gyTop + gh * (1f - history[head] / maxV);
            for (int i = 1; i < history.length; i++) {
                int idx = (head + i) % history.length;
                float nx = gx + gw * (i / (float) (history.length - 1));
                float ny = gyTop + gh * (1f - history[idx] / maxV);
                Renderer.line(prevX, prevY, nx, ny, 1.25f, lineCol);
                prevX = nx;
                prevY = ny;
            }
        }
    }
}

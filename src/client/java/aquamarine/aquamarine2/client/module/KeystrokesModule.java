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
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Interactive glass Keystrokes HUD widget (WASD + Mouse Buttons + Rolling CPS).
 */
public final class KeystrokesModule extends HudElement {

    public final BooleanSetting mouseButtons = new BooleanSetting("Mouse & CPS", true);
    public final BooleanSetting spaceBar = new BooleanSetting("Space Bar", true);

    private final Anim wAnim = new Anim(0f);
    private final Anim aAnim = new Anim(0f);
    private final Anim sAnim = new Anim(0f);
    private final Anim dAnim = new Anim(0f);
    private final Anim lmbAnim = new Anim(0f);
    private final Anim rmbAnim = new Anim(0f);
    private final Anim jmpAnim = new Anim(0f);

    private final Deque<Long> leftClicks = new ArrayDeque<>();
    private final Deque<Long> rightClicks = new ArrayDeque<>();
    private boolean prevAttack = false;
    private boolean prevUse = false;

    private final RollingCounter lCpsCounter = new RollingCounter(6);
    private final RollingCounter rCpsCounter = new RollingCounter(6);

    public KeystrokesModule() {
        super("Keystrokes", Anchor.TOP_LEFT, "WASD, mouse buttons and rolling CPS keystrokes widget");
        addSetting(mouseButtons);
        addSetting(spaceBar);
        enabled = false;
    }

    @Override
    public void onClientTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        long now = System.currentTimeMillis();
        boolean atk = mc.options.attackKey.isPressed();
        boolean use = mc.options.useKey.isPressed();
        if (atk && !prevAttack) leftClicks.addLast(now);
        if (use && !prevUse) rightClicks.addLast(now);
        prevAttack = atk;
        prevUse = use;
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000L) leftClicks.removeFirst();
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000L) rightClicks.removeFirst();
    }

    @Override
    public void measure() {
        float fs = Aquamarine.get().themes().settings().fontScale;
        float key = 24f * fs;
        float gap = 3.5f * fs;
        this.width = key * 3f + gap * 2f;
        float h = key * 2f + gap;
        if (mouseButtons.get()) h += gap + 20f * fs;
        if (spaceBar.get()) h += gap + 11f * fs;
        this.height = h;
    }

    @Override
    public void renderHud(float alpha) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;
        float speed = ts.animSpeed * 1.6f;

        boolean kw = mc.options != null && mc.options.forwardKey.isPressed();
        boolean ka = mc.options != null && mc.options.leftKey.isPressed();
        boolean ks = mc.options != null && mc.options.backKey.isPressed();
        boolean kd = mc.options != null && mc.options.rightKey.isPressed();
        boolean kl = mc.options != null && mc.options.attackKey.isPressed();
        boolean kr = mc.options != null && mc.options.useKey.isPressed();
        boolean kj = mc.options != null && mc.options.jumpKey.isPressed();

        wAnim.setTarget(kw ? 1f : 0f);
        aAnim.setTarget(ka ? 1f : 0f);
        sAnim.setTarget(ks ? 1f : 0f);
        dAnim.setTarget(kd ? 1f : 0f);
        lmbAnim.setTarget(kl ? 1f : 0f);
        rmbAnim.setTarget(kr ? 1f : 0f);
        jmpAnim.setTarget(kj ? 1f : 0f);

        float key = 24f * fs;
        float gap = 3.5f * fs;

        drawKey(x + key + gap, y, key, key, "W", null, null, wAnim.update(speed), alpha, p, s, tm, t, ts);
        float row2 = y + key + gap;
        drawKey(x, row2, key, key, "A", null, null, aAnim.update(speed), alpha, p, s, tm, t, ts);
        drawKey(x + key + gap, row2, key, key, "S", null, null, sAnim.update(speed), alpha, p, s, tm, t, ts);
        drawKey(x + (key + gap) * 2f, row2, key, key, "D", null, null, dAnim.update(speed), alpha, p, s, tm, t, ts);

        float curY = row2 + key + gap;
        if (mouseButtons.get()) {
            long now = System.currentTimeMillis();
            while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000L) leftClicks.removeFirst();
            while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000L) rightClicks.removeFirst();

            float mw = (width - gap) * 0.5f;
            float mh = 20f * fs;
            drawKey(x, curY, mw, mh, "LMB", leftClicks.size() + " cps", lCpsCounter,
                    lmbAnim.update(speed), alpha, p, s, tm, t, ts);
            drawKey(x + mw + gap, curY, mw, mh, "RMB", rightClicks.size() + " cps", rCpsCounter,
                    rmbAnim.update(speed), alpha, p, s, tm, t, ts);
            curY += mh + gap;
        }
        if (spaceBar.get()) {
            float sh = 11f * fs;
            float pr = jmpAnim.update(speed);
            drawKey(x, curY, width, sh, "", null, null, pr, alpha, p, s, tm, t, ts);
            int barCol = Color.lerp(t.text2, tm.accent(), pr);
            Renderer.roundRect(x + width * 0.28f, curY + sh * 0.5f - 0.8f, width * 0.44f, 1.6f, 0.8f,
                               Color.mulAlpha(barCol, alpha));
        }
    }

    private void drawKey(float kx, float ky, float kw, float kh, String label, String sub, RollingCounter counter,
                         float press, float alpha, FontRenderer p, FontRenderer s,
                         ThemeManager tm, Theme t, ThemeSettings ts) {
        float r = Math.min(ts.cornerRadius * 0.72f, kh * 0.42f);
        Renderer.themedShadow(kx, ky, kw, kh, r, alpha * 0.7f);
        if (ts.hudBlur && ts.blur) {
            Renderer.blurRoundRect(kx, ky, kw, kh, r, 0.9f * alpha);
        }
        int fill = Color.lerp(tm.panelBg(), Color.withAlpha(tm.accent(), 95), press * 0.75f);
        int border = Color.lerp(t.border, Color.withAlpha(tm.accent(), 200), press);
        if (ts.glow && press > 0.03f) {
            Renderer.glow(kx, ky, kw, kh, r, ts.glowRadius * 0.65f, Color.mulAlpha(tm.accent(), 0.35f * press * alpha));
        }
        Renderer.roundRectBorder(kx, ky, kw, kh, r, Color.mulAlpha(fill, alpha), 1f, Color.mulAlpha(border, alpha));

        float fs = ts.fontScale;
        int txtCol = Color.mulAlpha(Color.lerp(t.text, 0xFFFFFFFF, press * 0.5f), alpha);
        if (sub != null && counter != null) {
            p.drawCentered(label, kx + kw * 0.5f, ky + 2.2f * fs, 0.82f * fs, txtCol);
            float cw = counter.width(s, sub, 0.72f * fs);
            counter.draw(s, sub, kx + (kw - cw) * 0.5f, ky + kh - s.height(0.72f * fs) - 2f * fs,
                         0.72f * fs, Color.mulAlpha(t.text2, alpha), 14f);
        } else if (!label.isEmpty()) {
            p.drawCentered(label, kx + kw * 0.5f, ky + (kh - p.height(0.92f * fs)) * 0.5f, 0.92f * fs, txtCol);
        }
    }
}

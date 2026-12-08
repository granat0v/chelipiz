package aquamarine.aquamarine2.client.replay;

import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Glass;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

/**
 * The replay player: the world keeps running, our recorded entities are drawn instead of the real ones and the
 * camera is ours. A glass bar at the bottom: play / pause, the timeline, speed and the camera.
 * <p>
 * Keys: Space play/pause, arrows ±1 s, comma/period one tick, 1/2/3 camera, Esc leave. Mouse: drag the timeline
 * to scrub, drag elsewhere to turn the camera, the wheel to zoom (orbit) or change the flight speed (free).
 */
public final class ReplayScreen extends net.minecraft.client.gui.screen.Screen implements UiLayer {
    private static final float[] SPEEDS = {0.25f, 0.5f, 1f, 2f};
    private static final String[] CAMERAS = {"Orbit", "Free", "POV"};
    private static final String[] CAMERA_NAMES = {"Орбита", "Свободная", "От лица"};

    private static ReplayScreen current;

    final ReplayClip clip;
    private final ModeSetting cameraSetting;
    private float time;
    private boolean playing = true;
    private int speed = 2;
    int cameraMode;
    private boolean hudWasHidden;

    // camera state
    float orbitYaw;
    float orbitPitch = 22f;
    float orbitDistance = 7f;
    double freeX;
    double freeY;
    double freeZ;
    float freeYaw;
    float freePitch;
    float flySpeed = 6f;
    private boolean freeInit;

    // ui
    private final Anim shown = new Anim(0f, 8f);
    private final Anim[] hover = {new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)};
    private boolean scrubbing;
    private boolean turning;
    private float barX;
    private float barY;
    private float barW;
    private float barH;
    private float lineX;
    private float lineW;
    private float playX;
    private float speedX;
    private float speedW;
    private float camX;
    private float camW;
    private float idle;

    public ReplayScreen(ReplayClip clip, ModeSetting camera) {
        super(Text.literal("Replay"));
        this.clip = clip;
        this.cameraSetting = camera;
        for (int i = 0; i < CAMERAS.length; i++) {
            if (camera.is(CAMERAS[i])) {
                cameraMode = i;
            }
        }
        ReplayClip.Frame first = clip.frame(0);
        orbitYaw = first.yaw() + 180f;
    }

    /** The open player, or null. */
    public static ReplayScreen current() {
        return current;
    }

    /** Fractional frame index being shown. */
    public float frame() {
        return Math.min(clip.size() - 1, time * 20f);
    }

    @Override
    protected void init() {
        if (current != this) {
            hudWasHidden = client.options.hudHidden;
        }
        current = this;
        client.options.hudHidden = true;
    }

    @Override
    public void removed() {
        if (current == this) {
            current = null;
            client.options.hudHidden = hudWasHidden;
        }
        cameraSetting.set(CAMERAS[cameraMode]);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    // ------------------------------------------------------------------ camera

    /** Free flight: WASD, Space up, Shift down, Ctrl faster, polled every frame. */
    private void fly(float dt) {
        ReplayClip.Frame f = clip.frame(Math.round(frame()));
        if (!freeInit) {
            freeX = f.camX();
            freeY = f.camY();
            freeZ = f.camZ();
            freeYaw = f.yaw();
            freePitch = f.pitch();
            freeInit = true;
        }
        if (cameraMode != 1) {
            return;
        }
        long w = client.getWindow().getHandle();
        float fwd = (down(w, GLFW.GLFW_KEY_W) ? 1f : 0f) - (down(w, GLFW.GLFW_KEY_S) ? 1f : 0f);
        float side = (down(w, GLFW.GLFW_KEY_D) ? 1f : 0f) - (down(w, GLFW.GLFW_KEY_A) ? 1f : 0f);
        float up = (down(w, GLFW.GLFW_KEY_SPACE) ? 1f : 0f)
                - (down(w, GLFW.GLFW_KEY_LEFT_SHIFT) ? 1f : 0f);
        float k = flySpeed * dt * (down(w, GLFW.GLFW_KEY_LEFT_CONTROL) ? 2.5f : 1f);
        double yaw = Math.toRadians(freeYaw);
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);
        freeX += (-sin * fwd - cos * side) * k;
        freeZ += (cos * fwd - sin * side) * k;
        freeY += up * k;
    }

    private static boolean down(long window, int key) {
        return GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
    }

    // ------------------------------------------------------------------ ui

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        if (playing && !scrubbing) {
            time += dt * SPEEDS[speed];
            if (time >= clip.seconds()) {
                time = clip.seconds();
                playing = false;
            }
        }
        if (cameraMode == 0 && !turning) {
            orbitYaw += dt * 9f * (playing ? 1f : 0.35f);
        }
        fly(dt);
        float sw = c.width() / AquaRenderer.uiScale();
        float sh = c.height() / AquaRenderer.uiScale();
        float e = Easing.outCubic(shown.update(dt, 1f));

        // the bar hides itself when the mouse is idle during playback
        idle += dt;
        float barAlpha = playing && idle > 2.5f && !scrubbing ? Math.max(0.25f, 1f - (idle - 2.5f) * 2f) : 1f;

        barW = Math.min(620f, sw - 40f);
        barH = 46f;
        barX = (sw - barW) * 0.5f;
        barY = sh - barH - 18f + (1f - e) * 20f;
        c.pushAlpha(e * barAlpha);
        Glass.pane(c, Shape.rect(barX, barY, barW, barH, barH * 0.5f), 22f);
        float cy = barY + barH * 0.5f;

        // play / pause
        playX = barX + 8f;
        boolean overPlay = inside(mx, my, playX, barY + 7f, 32f, 32f);
        float hp = hover[0].update(dt, overPlay ? 1f : 0f);
        c.circle(playX + 16f, cy, 16f, Colors.lerp(Theme.accent, Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.25f), hp));
        c.icon(playing ? Icons.PAUSE : Icons.PLAY, playX + 16f + (playing ? 0f : 1f), cy, 12f, 0xFF0B1014);

        // time
        String now = String.format(Locale.ROOT, "%.1f", time);
        String all = String.format(Locale.ROOT, "%.1f с", clip.seconds());
        float tx = playX + 42f;
        float nw = c.text(Fonts.TEXT_BOLD, now, tx, cy, 10f, Theme.TEXT);
        float aw = c.text(Fonts.TEXT, " / " + all, tx + nw, cy, 9f, Theme.TEXT_DIM);

        // camera and speed chips on the right
        String camLabel = CAMERA_NAMES[cameraMode];
        camW = Fonts.TEXT.width(camLabel, 9f) + 30f;
        camX = barX + barW - 10f - camW;
        boolean overCam = inside(mx, my, camX, cy - 11f, camW, 22f);
        float hc = hover[1].update(dt, overCam ? 1f : 0f);
        c.rect(camX, cy - 11f, camW, 22f, 11f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, hc));
        c.icon(cameraMode == 2 ? Icons.EYE : cameraMode == 1 ? Icons.MOVE : Icons.COMPASS, camX + 12f, cy, 10f, Theme.accent);
        c.text(Fonts.TEXT, camLabel, camX + 22f, cy, 9f, Theme.TEXT);

        String speedLabel = SPEEDS[speed] == (int) SPEEDS[speed] ? (int) SPEEDS[speed] + "×"
                : String.valueOf(SPEEDS[speed]).replace("0.", ".") + "×";
        speedW = Fonts.TEXT_BOLD.width(speedLabel, 9f) + 18f;
        speedX = camX - 6f - speedW;
        boolean overSpeed = inside(mx, my, speedX, cy - 11f, speedW, 22f);
        float hs = hover[2].update(dt, overSpeed ? 1f : 0f);
        c.rect(speedX, cy - 11f, speedW, 22f, 11f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, hs));
        c.textCentered(Fonts.TEXT_BOLD, speedLabel, speedX + speedW * 0.5f, cy, 9f, Theme.TEXT);

        // timeline
        lineX = tx + nw + aw + 14f;
        lineW = speedX - 14f - lineX;
        float k = clip.seconds() <= 0f ? 0f : time / clip.seconds();
        boolean overLine = inside(mx, my, lineX - 4f, cy - 10f, lineW + 8f, 20f);
        float hl = hover[3].update(dt, overLine || scrubbing ? 1f : 0f);
        float th = 4f + 2f * hl;
        c.rect(lineX, cy - th * 0.5f, lineW, th, th * 0.5f, Colors.alpha(Theme.TEXT_FAINT, 0.35f));
        c.rect(lineX, cy - th * 0.5f, Math.max(th, lineW * k), th, th * 0.5f, Theme.accent);
        // second ticks
        for (int s = 1; s < (int) clip.seconds() + 1; s++) {
            float x = lineX + lineW * (s / Math.max(0.01f, clip.seconds()));
            if (x < lineX + lineW - 2f) {
                c.rect(x - 0.5f, cy + th * 0.5f + 2f, 1f, 3f, 0f, Colors.alpha(Theme.TEXT_FAINT, 0.6f));
            }
        }
        float knob = 5f + 2f * hl;
        c.circle(lineX + lineW * k, cy, knob, 0xFFFFFFFF);
        c.circle(lineX + lineW * k, cy, knob - 2f, Theme.accent);
        c.popAlpha();

        // the hint at the top, fading out
        float hintA = e * Math.max(0f, Math.min(1f, (4f - shownTime) / 0.35f));
        shownTime += dt;
        if (hintA > 0.01f) {
            String hint = cameraMode == 1
                    ? "WASD — полёт · ЛКМ — обзор · колесо — скорость · Esc — выйти"
                    : cameraMode == 0 ? "ЛКМ — повернуть · колесо — приблизить · 1 2 3 — камера · Esc — выйти"
                    : "Пробел — пауза · ← → — перемотка · 1 2 3 — камера · Esc — выйти";
            float hw = Fonts.TEXT.width(hint, 9f) + 26f;
            c.pushAlpha(hintA);
            Shape pill = Shape.rect((sw - hw) * 0.5f, 18f, hw, 24f, 12f);
            c.fill(pill, Theme.solidPanel());
            c.stroke(pill, 1f, Theme.HAIRLINE);
            c.icon(Icons.PLAY, (sw - hw) * 0.5f + 13f, 30f, 8f, Theme.accent);
            c.text(Fonts.TEXT, hint, (sw - hw) * 0.5f + 21f, 30f, 9f, Theme.TEXT);
            c.popAlpha();
        }
    }

    private float shownTime;

    private static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }

    private void scrubTo(float mx) {
        float k = Math.max(0f, Math.min(1f, (mx - lineX) / Math.max(1f, lineW)));
        time = k * clip.seconds();
    }

    // ------------------------------------------------------------------ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        idle = 0f;
        if (click.button() != 0) {
            return true;
        }
        float cy = barY + barH * 0.5f;
        if (inside(mx, my, playX, barY + 7f, 32f, 32f)) {
            togglePlay();
        } else if (inside(mx, my, camX, cy - 11f, camW, 22f)) {
            setCamera((cameraMode + 1) % CAMERAS.length);
        } else if (inside(mx, my, speedX, cy - 11f, speedW, 22f)) {
            speed = (speed + 1) % SPEEDS.length;
        } else if (inside(mx, my, lineX - 4f, cy - 12f, lineW + 8f, 24f)) {
            scrubbing = true;
            scrubTo(mx);
        } else if (!inside(mx, my, barX, barY, barW, barH)) {
            turning = true;
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        idle = 0f;
        if (scrubbing) {
            scrubTo(AquaRenderer.fromGuiScaled(click.x()));
        } else if (turning) {
            float k = 0.35f;
            if (cameraMode == 0) {
                orbitYaw += (float) offsetX * k;
                orbitPitch = Math.max(-10f, Math.min(80f, orbitPitch + (float) offsetY * k));
            } else if (cameraMode == 1) {
                freeYaw += (float) offsetX * k;
                freePitch = Math.max(-89f, Math.min(89f, freePitch + (float) offsetY * k));
            }
        }
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        scrubbing = false;
        turning = false;
        return true;
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        idle = 0f;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        idle = 0f;
        if (cameraMode == 0) {
            orbitDistance = Math.max(2.5f, Math.min(24f, orbitDistance * (float) Math.pow(0.88, verticalAmount)));
        } else if (cameraMode == 1) {
            flySpeed = Math.max(1f, Math.min(40f, flySpeed * (float) Math.pow(1.2, verticalAmount)));
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        idle = 0f;
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE -> close();
            case GLFW.GLFW_KEY_SPACE -> {
                if (cameraMode != 1) {
                    togglePlay();
                }
            }
            case GLFW.GLFW_KEY_P, GLFW.GLFW_KEY_K -> togglePlay();
            case GLFW.GLFW_KEY_LEFT -> time = Math.max(0f, time - 1f);
            case GLFW.GLFW_KEY_RIGHT -> time = Math.min(clip.seconds(), time + 1f);
            case GLFW.GLFW_KEY_COMMA -> {
                playing = false;
                time = Math.max(0f, time - 0.05f);
            }
            case GLFW.GLFW_KEY_PERIOD -> {
                playing = false;
                time = Math.min(clip.seconds(), time + 0.05f);
            }
            case GLFW.GLFW_KEY_1 -> setCamera(0);
            case GLFW.GLFW_KEY_2 -> setCamera(1);
            case GLFW.GLFW_KEY_3 -> setCamera(2);
            case GLFW.GLFW_KEY_UP -> speed = Math.min(SPEEDS.length - 1, speed + 1);
            case GLFW.GLFW_KEY_DOWN -> speed = Math.max(0, speed - 1);
            default -> {
                return true;
            }
        }
        return true;
    }

    private void togglePlay() {
        if (!playing && time >= clip.seconds() - 0.01f) {
            time = 0f;
        }
        playing = !playing;
    }

    private void setCamera(int mode) {
        if (mode == 1 && cameraMode != 1) {
            // free flight starts where the camera is now
            double[] pos = ReplayCamera.lastPos();
            if (pos != null) {
                freeX = pos[0];
                freeY = pos[1];
                freeZ = pos[2];
                freeYaw = (float) pos[3];
                freePitch = (float) pos[4];
                freeInit = true;
            }
        }
        cameraMode = mode;
        shownTime = 0f;
    }
}

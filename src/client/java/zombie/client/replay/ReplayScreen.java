package zombie.client.replay;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.Perspective;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/**
 * The replay player: the world keeps running, recorded entities replace the real ones and the camera is ours.
 * Supports up to 3-minute clips, true first-person POV playback, saving recordings to PC as {@code .zrep}
 * files, and opening previously saved recordings straight from the player bar.
 */
public final class ReplayScreen extends net.minecraft.client.gui.screen.Screen implements UiLayer {
    private static final float[] SPEEDS = {0.25f, 0.5f, 1f, 2f};
    private static final String[] CAMERAS = {"Orbit", "Free", "POV"};
    private static final String[] CAMERA_NAMES = {"Орбита", "Свободная", "От 1-го лица"};

    private static ReplayScreen current;

    ReplayClip clip;
    private final ModeSetting cameraSetting;
    private float time;
    private boolean playing = true;
    private int speed = 2;
    int cameraMode;
    private boolean hudWasHidden;
    private Perspective savedPerspective;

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

    // save & browser state
    private volatile boolean saving;
    private volatile String statusText;
    private volatile float statusTimer;
    private boolean libraryOpen;
    private boolean openLibraryPending;
    private List<ReplayStorage.SavedReplay> savedList = List.of();

    public void openLibraryOnStart() {
        this.openLibraryPending = true;
    }
    private float libX, libY, libW, libH;
    private float libOpenFolderX, libOpenFolderY, libOpenFolderW, libOpenFolderH;

    // ui
    private final Anim shown = new Anim(0f, 8f);
    private final Anim[] hover = {
            new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f),
            new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)
    };
    private boolean scrubbing;
    private boolean turning;
    private float barX, barY, barW, barH;
    private float lineX, lineW;
    private float playX;
    private float saveX, libBtnX;
    private float speedX, speedW;
    private float camX, camW;
    private float idle;
    private float shownTime;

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

    /** Fractional frame index being shown, accounting for clip sample rate (10 Hz or 20 Hz). */
    public float frame() {
        return clip.frameIndex(time);
    }

    @Override
    protected void init() {
        if (current != this) {
            hudWasHidden = client.options.hudHidden;
            savedPerspective = client.options.getPerspective();
        }
        current = this;
        client.options.hudHidden = true;
        if (openLibraryPending) {
            openLibraryPending = false;
            libraryOpen = true;
            savedList = ReplayStorage.list();
        }
        syncPerspective();
    }

    @Override
    public void removed() {
        if (current == this) {
            current = null;
            client.options.hudHidden = hudWasHidden;
            if (savedPerspective != null) {
                client.options.setPerspective(savedPerspective);
            }
            ReplayRenderer.clearCache();
        }
        cameraSetting.set(CAMERAS[cameraMode]);
    }

    private void syncPerspective() {
        if (client == null || client.options == null) {
            return;
        }
        if (cameraMode == 2) {
            client.options.setPerspective(Perspective.FIRST_PERSON);
        } else if (savedPerspective != null) {
            client.options.setPerspective(savedPerspective);
        }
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

    private static String fmtTime(float secs) {
        if (secs >= 60f) {
            int total = Math.max(0, Math.round(secs));
            return (total / 60) + ":" + String.format(Locale.ROOT, "%02d", total % 60);
        }
        return String.format(Locale.ROOT, "%.1f", Math.max(0f, secs));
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
        if (statusTimer > 0f) {
            statusTimer = Math.max(0f, statusTimer - dt);
        }
        fly(dt);

        float sw = c.width() / AquaRenderer.uiScale();
        float sh = c.height() / AquaRenderer.uiScale();
        float e = Easing.outCubic(shown.update(dt, 1f));

        idle += dt;
        float barAlpha = playing && idle > 2.5f && !scrubbing && !libraryOpen
                ? Math.max(0.28f, 1f - (idle - 2.5f) * 2f) : 1f;

        barW = Math.min(720f, sw - 36f);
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
        String now = fmtTime(time);
        String all = fmtTime(clip.seconds()) + (clip.seconds() >= 60f ? "" : " с");
        float tx = playX + 42f;
        float nw = c.text(Fonts.TEXT_BOLD, now, tx, cy, 10f, Theme.TEXT);
        float aw = c.text(Fonts.TEXT, " / " + all, tx + nw, cy, 9f, Theme.TEXT_DIM);

        // right-side controls: [speed] [camera] [save] [library]
        libBtnX = barX + barW - 34f;
        boolean overLib = inside(mx, my, libBtnX, cy - 12f, 24f, 24f);
        float hLib = hover[5].update(dt, overLib || libraryOpen ? 1f : 0f);
        c.rect(libBtnX, cy - 12f, 24f, 24f, 12f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, hLib));
        c.icon(Icons.FOLDER, libBtnX + 12f, cy, 10.5f, libraryOpen ? Theme.accent : Theme.TEXT);

        saveX = libBtnX - 28f;
        boolean overSave = inside(mx, my, saveX, cy - 12f, 24f, 24f);
        float hSave = hover[4].update(dt, overSave ? 1f : 0f);
        c.rect(saveX, cy - 12f, 24f, 24f, 12f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, hSave));
        c.icon(Icons.SAVE, saveX + 12f, cy, 10.5f, saving ? Theme.TEXT_DIM : Theme.accent);

        String camLabel = CAMERA_NAMES[cameraMode];
        camW = Fonts.TEXT.width(camLabel, 9f) + 30f;
        camX = saveX - 6f - camW;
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
        lineW = Math.max(40f, speedX - 14f - lineX);
        float dur = Math.max(0.01f, clip.seconds());
        float k = Math.max(0f, Math.min(1f, time / dur));
        boolean overLine = inside(mx, my, lineX - 4f, cy - 10f, lineW + 8f, 20f);
        float hl = hover[3].update(dt, overLine || scrubbing ? 1f : 0f);
        float th = 4f + 2f * hl;
        c.rect(lineX, cy - th * 0.5f, lineW, th, th * 0.5f, Colors.alpha(Theme.TEXT_FAINT, 0.35f));
        c.rect(lineX, cy - th * 0.5f, Math.max(th, lineW * k), th, th * 0.5f, Theme.accent);

        int tickStep = dur > 90f ? 15 : dur > 30f ? 5 : 1;
        for (int s = tickStep; s < (int) dur; s += tickStep) {
            float x = lineX + lineW * (s / dur);
            if (x < lineX + lineW - 2f) {
                c.rect(x - 0.5f, cy + th * 0.5f + 2f, 1f, 3f, 0f, Colors.alpha(Theme.TEXT_FAINT, 0.55f));
            }
        }
        float knob = 5f + 2f * hl;
        c.circle(lineX + lineW * k, cy, knob, 0xFFFFFFFF);
        c.circle(lineX + lineW * k, cy, knob - 2f, Theme.accent);
        c.popAlpha();

        // golden-emerald totem flash overlay in POV mode when a totem popped during the recorded clip
        if (cameraMode == 2) {
            float f = frame();
            int i = (int) Math.floor(f);
            ReplayClip.HandState h = clip.frame(i).hand();
            if (h != null && h.totemProgress() > 0.02f) {
                float ta = Math.min(1f, h.totemProgress()) * 0.28f;
                c.rect(0f, 0f, sw, sh, 0f, Colors.alpha(0xFFFDE047, ta));
            }
        }

        // saved recordings drawer
        if (libraryOpen) {
            renderLibrary(c, mx, my, e);
        }

        // status pill (save/load confirmation)
        if (statusTimer > 0f && statusText != null) {
            float sa = e * Math.min(1f, statusTimer * 2f);
            float pw = Fonts.TEXT.width(statusText, 9f) + 26f;
            c.pushAlpha(sa);
            Shape pill = Shape.rect((sw - pw) * 0.5f, 18f, pw, 24f, 12f);
            c.fill(pill, Theme.solidPanel());
            c.stroke(pill, 1f, Theme.HAIRLINE);
            c.icon(Icons.CHECK, (sw - pw) * 0.5f + 13f, 30f, 8.5f, Theme.accent);
            c.text(Fonts.TEXT, statusText, (sw - pw) * 0.5f + 22f, 30f, 9f, Theme.TEXT);
            c.popAlpha();
        } else {
            float hintA = e * Math.max(0f, Math.min(1f, (4f - shownTime) / 0.35f));
            shownTime += dt;
            if (hintA > 0.01f) {
                String hint = cameraMode == 1
                        ? "WASD — полёт · ЛКМ — обзор · колесо — скорость · Esc — выйти"
                        : cameraMode == 0 ? "ЛКМ — повернуть · колесо — приблизить · 1 2 3 — камера · Esc — выйти"
                        : "От 1-го лица · Пробел — пауза · ← → — перемотка · Сохранить: дискета";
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
    }

    private void renderLibrary(Canvas c, float mx, float my, float e) {
        libW = 300f;
        int rows = Math.max(1, Math.min(6, savedList.size()));
        libH = 44f + rows * 28f;
        libX = barX + barW - libW;
        libY = barY - libH - 10f;
        c.pushAlpha(e);
        Glass.pane(c, Shape.rect(libX, libY, libW, libH, 14f), 18f);
        c.text(Fonts.TEXT_BOLD, "Сохранённые записи", libX + 12f, libY + 18f, 9.5f, Theme.TEXT);

        String folderLbl = "Открыть папку";
        libOpenFolderW = Fonts.TEXT.width(folderLbl, 8.2f) + 14f;
        libOpenFolderH = 18f;
        libOpenFolderX = libX + libW - libOpenFolderW - 10f;
        libOpenFolderY = libY + 9f;
        boolean overFolder = inside(mx, my, libOpenFolderX, libOpenFolderY, libOpenFolderW, libOpenFolderH);
        c.rect(libOpenFolderX, libOpenFolderY, libOpenFolderW, libOpenFolderH, 9f,
                overFolder ? Theme.SURFACE_ACTIVE : Theme.SURFACE);
        c.textCentered(Fonts.TEXT, folderLbl, libOpenFolderX + libOpenFolderW * 0.5f,
                libOpenFolderY + libOpenFolderH * 0.5f, 8.2f, Theme.accent);

        float ry = libY + 34f;
        if (savedList.isEmpty()) {
            c.text(Fonts.TEXT, "Пока нет записей в папке replays/", libX + 12f, ry + 12f, 8.5f, Theme.TEXT_DIM);
        } else {
            int max = Math.min(6, savedList.size());
            for (int i = 0; i < max; i++) {
                ReplayStorage.SavedReplay item = savedList.get(i);
                float iy = ry + i * 28f;
                boolean over = inside(mx, my, libX + 8f, iy, libW - 16f, 24f);
                c.rect(libX + 8f, iy, libW - 16f, 24f, 8f, over ? Theme.SURFACE_ACTIVE : Colors.alpha(Theme.SURFACE, 0.45f));
                String shortName = item.fileName().replace("replay-", "").replace(".zrep", "");
                c.text(Fonts.TEXT, Fonts.TEXT.trim(shortName, 8.5f, 165f), libX + 16f, iy + 12f, 8.5f, Theme.TEXT);
                String meta = fmtTime(item.seconds()) + " · " + item.sizeLabel();
                c.textRight(Fonts.TEXT, meta, libX + libW - 16f, iy + 12f, 8f, Theme.TEXT_DIM);
            }
        }
        c.popAlpha();
    }

    private void saveCurrentAsync() {
        if (saving) {
            return;
        }
        saving = true;
        statusText = "Сохранение…";
        statusTimer = 5f;
        ReplayClip snapshot = clip;
        Thread t = new Thread(() -> {
            try {
                Path p = ReplayStorage.save(snapshot);
                statusText = "Сохранено: replays/" + p.getFileName();
                savedList = ReplayStorage.list();
            } catch (Exception ex) {
                statusText = "Ошибка сохранения: " + ex.getMessage();
            } finally {
                saving = false;
                statusTimer = 4f;
            }
        }, "zombie-replay-save");
        t.setDaemon(true);
        t.start();
    }

    private void loadReplayAsync(ReplayStorage.SavedReplay item) {
        statusText = "Загрузка…";
        statusTimer = 5f;
        libraryOpen = false;
        Thread t = new Thread(() -> {
            try {
                ReplayClip loaded = ReplayStorage.load(item.path());
                client.execute(() -> {
                    clip = loaded;
                    time = 0f;
                    playing = true;
                    freeInit = false;
                    ReplayRenderer.clearCache();
                    ReplayClip.Frame first = loaded.frame(0);
                    orbitYaw = first.yaw() + 180f;
                    statusText = "Открыто: " + item.fileName();
                    statusTimer = 3.5f;
                });
            } catch (Exception ex) {
                statusText = "Не удалось открыть запись";
                statusTimer = 3.5f;
            }
        }, "zombie-replay-load");
        t.setDaemon(true);
        t.start();
    }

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
        if (libraryOpen) {
            if (inside(mx, my, libOpenFolderX, libOpenFolderY, libOpenFolderW, libOpenFolderH)) {
                ReplayStorage.openFolder();
                return true;
            }
            if (inside(mx, my, libX, libY, libW, libH)) {
                float ry = libY + 34f;
                int max = Math.min(6, savedList.size());
                for (int i = 0; i < max; i++) {
                    float iy = ry + i * 28f;
                    if (inside(mx, my, libX + 8f, iy, libW - 16f, 24f)) {
                        loadReplayAsync(savedList.get(i));
                        return true;
                    }
                }
                return true;
            }
            libraryOpen = false;
        }

        float cy = barY + barH * 0.5f;
        if (inside(mx, my, playX, barY + 7f, 32f, 32f)) {
            togglePlay();
        } else if (inside(mx, my, saveX, cy - 12f, 24f, 24f)) {
            saveCurrentAsync();
        } else if (inside(mx, my, libBtnX, cy - 12f, 24f, 24f)) {
            libraryOpen = !libraryOpen;
            if (libraryOpen) {
                savedList = ReplayStorage.list();
            }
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
            case GLFW.GLFW_KEY_ESCAPE -> {
                if (libraryOpen) {
                    libraryOpen = false;
                } else {
                    close();
                }
            }
            case GLFW.GLFW_KEY_SPACE -> {
                if (cameraMode != 1) {
                    togglePlay();
                }
            }
            case GLFW.GLFW_KEY_P, GLFW.GLFW_KEY_K -> togglePlay();
            case GLFW.GLFW_KEY_S -> {
                if (cameraMode != 1 || input.hasCtrl()) {
                    saveCurrentAsync();
                }
            }
            case GLFW.GLFW_KEY_LEFT -> time = Math.max(0f, time - (clip.seconds() > 60f ? 5f : 1f));
            case GLFW.GLFW_KEY_RIGHT -> time = Math.min(clip.seconds(), time + (clip.seconds() > 60f ? 5f : 1f));
            case GLFW.GLFW_KEY_COMMA -> {
                playing = false;
                time = Math.max(0f, time - clip.ticksPerFrame() / 20f);
            }
            case GLFW.GLFW_KEY_PERIOD -> {
                playing = false;
                time = Math.min(clip.seconds(), time + clip.ticksPerFrame() / 20f);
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
        syncPerspective();
        shownTime = 0f;
    }
}

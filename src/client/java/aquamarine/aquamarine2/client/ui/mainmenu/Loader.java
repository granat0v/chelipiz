package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.mixin.client.ConnectScreenAccessor;
import aquamarine.aquamarine2.mixin.client.LevelLoadingScreenAccessor;
import aquamarine.aquamarine2.mixin.client.ProgressScreenAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

/**
 * Our loading screen for joining worlds and servers and for saving: the dark room, a small breathing mark, one line
 * saying what is going on and a short hairline of progress - nothing else. The vanilla screens keep working (they tick, close themselves,
 * keep their buttons); only their drawing is replaced. When the loading is over the layer fades out over whatever
 * comes next instead of cutting.
 */
public final class Loader {
    private static final float LINGER = 0.45f;

    private static boolean requested;
    private static String caption = "";
    private static String detail = "";
    private static float progress = -1f;
    /** Vanilla cancel button of the connecting screen, in GUI-scaled units, or null. */
    private static int[] cancelRect;

    private static float age;
    private static float shown;
    private static float linger = -1f;
    private static String lastCaption = "";
    private static long lastNanos;

    private Loader() {
    }

    /** Called instead of drawing a vanilla loading screen; false when the screen is not one of ours to replace. */
    public static boolean intercept(Screen screen) {
        if (!MainMenu.loadersOn() || MenuScene.broken()) {
            return false;
        }
        if (screen instanceof LevelLoadingScreen s) {
            float p = ((LevelLoadingScreenAccessor) s).aquamarine$getLoadProgress();
            request(Lang.t("Loading world"), "", p > 0.002f ? p : -1f, null);
            return true;
        }
        if (screen instanceof ConnectScreen s) {
            Text status = ((ConnectScreenAccessor) s).aquamarine$getStatus();
            int w = screen.width;
            int h = screen.height;
            request(Lang.t("Connecting"), status == null ? "" : status.getString(), -1f,
                    new int[]{w / 2 - 100, h / 4 + 132, 200, 20});
            return true;
        }
        if (screen instanceof ProgressScreen s) {
            ProgressScreenAccessor a = (ProgressScreenAccessor) s;
            if (a.aquamarine$isDone()) {
                // vanilla closes the screen from its render method
                return false;
            }
            Text title = a.aquamarine$getTitle();
            Text task = a.aquamarine$getTask();
            int p = a.aquamarine$getProgress();
            request(title == null ? Lang.t("Loading") : title.getString(), task == null ? "" : task.getString(),
                    p > 0 ? p / 100f : -1f, null);
            return true;
        }
        if (screen instanceof MessageScreen) {
            request(screen.getTitle().getString(), "", -1f, null);
            return true;
        }
        return false;
    }

    private static void request(String title, String sub, float value, int[] cancel) {
        requested = true;
        caption = title == null ? "" : title;
        detail = sub == null ? "" : sub;
        progress = value;
        cancelRect = cancel;
    }

    /** Something to draw this frame (a request or the fade-out after the last one). */
    public static boolean pending() {
        return requested || linger >= 0f;
    }

    /** Draws the layer (room by OpenGL, the rest on {@code c}, flushed by the caller). */
    public static void render(Canvas c, float mx, float my) {
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        float alpha;
        if (requested) {
            if (linger >= 0f || age == 0f) {
                age = linger >= 0f ? Math.max(age, 0.6f) : 0f;
            }
            linger = -1f;
            age += dt;
            alpha = 1f;
            if (!caption.equals(lastCaption)) {
                lastCaption = caption;
            }
        } else {
            if (linger < 0f) {
                linger = 0f;
            }
            linger += dt;
            alpha = 1f - Easing.inOutCubic(Math.min(1f, linger / LINGER));
            if (linger >= LINGER) {
                linger = -1f;
                age = 0f;
                shown = 0f;
                requested = false;
                return;
            }
        }
        boolean live = requested;
        requested = false;

        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float in = Easing.outCubic(Math.min(1f, age / 0.6f));

        // the dark room only - no big splash logo: a small mark, one line of text and a hairline
        MenuScene.Frame f = new MenuScene.Frame();
        f.alpha = alpha;
        f.glow = 0.2f;
        f.lightY = 0.04f;
        f.fade = 1f;
        f.logo = false;
        f.barAlpha = 0f;
        MenuScene.render(f);

        float cx = w * 0.5f;
        float cy = h * 0.5f;
        c.pushAlpha(alpha * in);
        float breath = 0.5f + 0.5f * (float) Math.sin(age * 2.0f);
        c.shadow(Shape.circle(cx, cy - 26f, 12f), 22f, Colors.withAlpha(Theme.accent, (int) (34 + 26 * breath)), false);
        c.icon(Icons.LOGO, cx, cy - 26f, 24f, Colors.lerp(Colors.withAlpha(Theme.accent, 200), Theme.accent, breath));

        c.textCentered(Fonts.TEXT_BOLD, caption, cx, cy + 4f, 11.5f, MainMenuScreen.INK);
        float ly = cy + 18f;
        if (!detail.isEmpty()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9.5f, 380f), cx, ly, 9.5f, MainMenuScreen.INK_FAINT);
            ly += 13f;
        }

        // progress: a short hairline with a soft glowing head; unknown length: a light gliding along it
        float bw = 120f;
        float by = ly;
        float bx = cx - bw * 0.5f;
        c.fadeLine(Shape.rect(bx - 10f, by, bw + 20f, 1.5f, 0.75f), 0x24FFFFFF);
        if (progress >= 0f) {
            float k = 1f - (float) Math.exp(-dt * 6f);
            shown += (Math.max(shown, progress) - shown) * k;
            float fw = Math.max(2f, bw * Math.min(1f, shown));
            c.gradientH(Shape.rect(bx, by, fw, 1.5f, 0.75f), Colors.withAlpha(Theme.accent, 60), Theme.accent);
            c.shadow(Shape.circle(bx + fw, by + 0.75f, 1.6f), 7f, Colors.withAlpha(Theme.accent, 150), false);
            c.textCentered(Fonts.TEXT, Math.round(Math.min(1f, shown) * 100f) + "%", cx, by + 11f, 8.5f,
                    MainMenuScreen.INK_FAINT);
        } else {
            float t = (float) ((Math.sin(age * 1.8f) + 1.0) * 0.5);
            float sw2 = 36f;
            float sx = bx + (bw - sw2) * Easing.inOutCubic(t);
            c.fadeLine(Shape.rect(sx, by, sw2, 1.5f, 0.75f), Theme.accent);
        }

        // the vanilla cancel button keeps working under ours
        if (live && cancelRect != null) {
            Window window = MinecraftClient.getInstance().getWindow();
            float k = (float) window.getScaleFactor() / AquaRenderer.uiScale();
            float x = cancelRect[0] * k;
            float y = cancelRect[1] * k;
            float bw2 = cancelRect[2] * k;
            float bh = cancelRect[3] * k;
            String label = Lang.t("Cancel");
            float lw = Fonts.TEXT_BOLD.width(label, 12f) + 36f;
            float px = x + (bw2 - lw) * 0.5f;
            boolean hover = mx >= x && mx <= x + bw2 && my >= y && my <= y + bh;
            Shape pill = Shape.rect(px, y + (bh - 26f) * 0.5f, lw, 26f, 13f);
            c.fill(pill, hover ? 0x26FFFFFF : 0x14FFFFFF);
            c.stroke(pill, 1f, hover ? 0x40FFFFFF : 0x22FFFFFF);
            c.textCentered(Fonts.TEXT_BOLD, label, x + bw2 * 0.5f, y + bh * 0.5f, 12f, hover ? MainMenuScreen.INK : MainMenuScreen.INK_DIM);
        }
        c.popAlpha();
    }
}

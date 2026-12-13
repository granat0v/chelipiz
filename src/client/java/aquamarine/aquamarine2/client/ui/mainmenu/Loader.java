package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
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
 * Our loading screen for joining worlds and servers and for saving: the night meadow, the lying
 * flower growing white with the loading, the name written by hand under it and one line saying what
 * is going on. The vanilla screens keep working (they tick, close themselves, keep their buttons);
 * only their drawing is replaced. When the loading is over the layer fades out over whatever comes
 * next instead of cutting.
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
    private static float linger = -1f;
    private static long lastNanos;

    private Loader() {
    }

    /** Called instead of drawing a vanilla loading screen; false when the screen is not one of ours to replace. */
    public static boolean intercept(Screen screen) {
        if (!MainMenu.loadersOn()) {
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

    /** Draws the layer over the game and the vanilla interface. */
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
        } else {
            if (linger < 0f) {
                linger = 0f;
            }
            linger += dt;
            alpha = 1f - Easing.inOutCubic(Math.min(1f, linger / LINGER));
            if (linger >= LINGER) {
                linger = -1f;
                age = 0f;
                requested = false;
                return;
            }
        }
        boolean live = requested;
        requested = false;

        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();

        // the meadow behind, calm and dark, then the flower and the hand-written name
        MenuWorld.MAIN.paint(c, w, h, dt, -1000f, -1000f, 1f, 0.55f, false);
        c.fill(Shape.rect(0f, 0f, w, h, 0f), 0x3804060F);
        LoadScreen.paint(c, w, h, progress, alpha, age, caption, detail);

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
            c.textCentered(Fonts.TEXT_BOLD, label, x + bw2 * 0.5f, y + bh * 0.5f, 12f,
                    hover ? 0xFFF2F4F8 : Colors.withAlpha(0xDCE1EA, 176));
        }
    }
}

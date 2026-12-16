package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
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
 * Our loading screen for joining worlds and servers and for saving: the night garden behind, a lying flower in
 * the middle that warms from grey glass to white as the work progresses, and the name "Aquamarine" written
 * under it with a pen, stroke by stroke. One line says what is going on. The vanilla screens keep working (they
 * tick, close themselves, keep their buttons); only their drawing is replaced. When the loading is over the
 * layer fades out over whatever comes next instead of cutting.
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

    /** Draws the layer on {@code c}, flushed by the caller. */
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

        float k = 1f - (float) Math.exp(-dt * 6f);
        shown += (Math.max(shown, progress < 0f ? shown : progress) - shown) * k;

        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        art(c, shown, caption, alpha, -1f);
        float in = Easing.outCubic(Math.min(1f, age / 0.6f));
        c.pushAlpha(alpha * in);
        float cx = w * 0.5f;
        float detailY = h * 0.5f + h * 0.185f;
        if (!detail.isEmpty()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9.5f, 380f), cx, detailY, 9.5f,
                    Colors.withAlpha(0xC6D2E6, 190));
        }

        // the vanilla cancel button keeps working under ours
        if (live && cancelRect != null) {
            Window window = MinecraftClient.getInstance().getWindow();
            float scale = (float) window.getScaleFactor() / AquaRenderer.uiScale();
            float x = cancelRect[0] * scale;
            float y = cancelRect[1] * scale;
            float bw = cancelRect[2] * scale;
            float bh = cancelRect[3] * scale;
            String label = Lang.t("Cancel");
            float lw = Fonts.TEXT_BOLD.width(label, 12f) + 36f;
            float px = x + (bw - lw) * 0.5f;
            boolean hover = mx >= x && mx <= x + bw && my >= y && my <= y + bh;
            Shape pill = Shape.rect(px, y + (bh - 26f) * 0.5f, lw, 26f, 13f);
            c.fill(pill, hover ? 0x26FFFFFF : 0x14FFFFFF);
            c.stroke(pill, 1f, hover ? 0x40FFFFFF : 0x22FFFFFF);
            c.textCentered(Fonts.TEXT_BOLD, label, x + bw * 0.5f, y + bh * 0.5f, 12f, hover ? 0xFFF2F4F8 : 0xB0DCE1EA);
        }
        c.popAlpha();
    }

    /**
     * The loading screen art: the garden, the lying flower that warms to white with {@code progress} and the
     * pen-written name below it. {@code exit} 0..1 fades the whole thing out; -1 keeps it fully there.
     */
    public static void art(Canvas c, float progress, String caption, float alpha, float exit) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float out = exit < 0f ? 0f : Easing.inOutCubic(Easing.clamp01(exit));
        float a = alpha * (1f - out);
        c.pushAlpha(a);
        // our background: the night garden at rest
        Garden.paint(c, w, h, 0f, 1f, false);
        // a soft dark veil so the flower and the writing read clearly
        c.fill(Shape.rect(0f, 0f, w, h), 0x540A1024);

        float cx = w * 0.5f;
        float cy = h * 0.42f;
        float p = progress < 0f
                ? 0.35f + 0.25f * (float) Math.sin(System.nanoTime() / 1.0e9 * 1.6f)
                : Easing.clamp01(progress);
        lyingFlower(c, cx, cy, h * 0.14f, p);

        // the name is written under the flower, quickly, like a pen stroke
        float size = h * 0.052f;
        float write = Math.max(0.12f, p) * 1.15f;
        int ink = Colors.lerp(0xB6C2D8, 0xF6F9FF, p);
        Handwriting.paint(c, cx, cy + h * 0.145f, size, -0.30f, write, Colors.withAlpha(ink, 235));
        if (caption != null && !caption.isEmpty()) {
            c.textCentered(Fonts.TEXT_BOLD, caption, cx, cy + h * 0.235f, 11.5f, Colors.withAlpha(0xDCE4F2, 220));
        }
        // a hairline of progress under everything
        float bw = w * 0.16f;
        float by = cy + h * 0.265f;
        c.fadeLine(Shape.rect(cx - bw * 0.5f - 10f, by, bw + 20f, 1.5f, 0.75f), 0x24FFFFFF);
        float fw = Math.max(2f, bw * p);
        c.gradientH(Shape.rect(cx - bw * 0.5f, by, fw, 1.5f, 0.75f), Colors.withAlpha(Theme.accent, 60), Theme.accent);
        c.shadow(Shape.circle(cx - bw * 0.5f + fw, by + 0.75f, 1.6f), 7f, Colors.withAlpha(Theme.accent, 150), false);
        c.popAlpha();
    }

    /** A flower lying on its side: five petals, a heart and a short stem, warming from grey glass to white. */
    private static void lyingFlower(Canvas c, float cx, float cy, float r, float p) {
        // grey, a little transparent at the start; white and bright at the end
        int body = Colors.lerp(0x6E8098, 0xF4F8FF, Easing.inOutCubic(p));
        int alpha = (int) (150 + 105 * Easing.inOutCubic(p));
        int argb = (alpha << 24) | (body & 0xFFFFFF);
        float glow = 6f + 22f * p;
        c.shadow(Shape.circle(cx, cy, r * 0.7f), glow * 2.4f, Colors.withAlpha(0x9FC0FF, (int) (30 + 60 * p)), false);
        // the petals lean to the right as if the flower lay down
        float tilt = -0.55f;
        for (int i = 0; i < 5; i++) {
            float a = tilt + i * (float) (Math.PI * 2 / 5);
            float dx = (float) Math.cos(a);
            float dy = (float) Math.sin(a) * 0.62f;   // squashed: it is lying
            c.line(cx - dx * r * 0.1f, cy - dy * r * 0.1f, cx + dx * r, cy + dy * r, r * 0.42f, argb);
            c.circle(cx + dx * r, cy + dy * r, r * 0.21f, argb);
        }
        c.circle(cx, cy, r * 0.34f, (alpha << 24) | Colors.lerp(0x8A7A62, 0xFFE9C8, p));
        c.circle(cx - r * 0.08f, cy - r * 0.1f, r * 0.15f, (alpha << 24) | 0xFFFFF4E2);
        // a stem off to the left with a leaf
        float sx = cx - r * 1.02f;
        float sy = cy + r * 0.28f;
        c.line(cx - r * 0.2f, cy + r * 0.1f, sx, sy, r * 0.09f, argb);
        c.line(sx + r * 0.28f, sy - r * 0.06f, sx + r * 0.62f, sy - r * 0.5f, r * 0.16f,
                (alpha << 24) | (Colors.lerp(0x5E7462, 0xD6E8CE, p) & 0xFFFFFF));
    }
}

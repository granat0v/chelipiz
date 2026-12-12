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
 * Aquamarine loading treatment on the existing dark menu backdrop: a flat flower brightens from graphite to white,
 * handwritten lettering is revealed in strokes, and the vanilla screens continue to tick and receive input.
 */
public final class Loader {
    private static final float LINGER = 0.45f;

    private static boolean requested;
    private static String caption = "";
    private static String detail = "";
    private static float progress = -1f;
    private static int[] cancelRect;

    private static float age;
    private static float shown;
    private static float linger = -1f;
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
            ProgressScreenAccessor accessor = (ProgressScreenAccessor) s;
            if (accessor.aquamarine$isDone()) {
                return false;
            }
            Text title = accessor.aquamarine$getTitle();
            Text task = accessor.aquamarine$getTask();
            int p = accessor.aquamarine$getProgress();
            request(title == null ? Lang.t("Loading") : title.getString(),
                    task == null ? "" : task.getString(), p > 0 ? p / 100f : -1f, null);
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

    /** Draws the loading treatment; before a world exists it also covers the cancelled vanilla screen with the room. */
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
                shown = 0f;
                requested = false;
                return;
            }
        }
        boolean live = requested;
        requested = false;

        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float in = Easing.outCubic(Math.min(1f, age / 0.55f));
        float cx = w * 0.5f;
        float cy = h * 0.5f;
        if (MinecraftClient.getInstance().world == null) {
            MenuScene.Frame backdrop = new MenuScene.Frame();
            backdrop.alpha = alpha;
            backdrop.glow = 0.2f;
            backdrop.lightY = 0.04f;
            MenuScene.render(backdrop);
        }
        c.pushAlpha(alpha * in);

        float progressShown = progress >= 0f ? shown : -1f;
        drawFlower(c, cx, cy - 43f, 27f, progressShown, age);
        drawWordmark(c, cx, cy + 2f, age, progressShown, 38f);

        c.textCentered(Fonts.TEXT_BOLD, caption, cx, cy + 38f, 11.5f, MainMenuScreen.INK);
        float lineY = cy + 53f;
        if (!detail.isEmpty()) {
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(detail, 9.5f, 380f), cx, lineY, 9.5f,
                    MainMenuScreen.INK_FAINT);
            lineY += 13f;
        }

        drawProgress(c, cx, lineY, 138f, progress, dt, age, true);

        if (live && cancelRect != null) {
            drawCancel(c, mx, my);
        }
        c.popAlpha();
    }

    /** Shared by the early resource splash and the in-game loading screen. */
    public static void renderSplash(Canvas c, float progress, float alpha, float time) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float cx = w * 0.5f;
        float cy = h * 0.5f;
        float in = Easing.outCubic(Math.min(1f, time / 0.4f));
        c.pushAlpha(alpha * in);
        drawFlower(c, cx, cy - 24f, 30f, progress, time);
        drawWordmark(c, cx, cy + 21f, time, progress, 43f);
        drawProgress(c, cx, cy + 54f, 142f, progress, 0f, time, false);
        c.popAlpha();
    }

    private static void drawFlower(Canvas c, float cx, float cy, float radius, float progress, float time) {
        float fill = progress < 0f ? 0.18f + 0.08f * (0.5f + 0.5f * (float) Math.sin(time * 2f))
                : Easing.clamp01(progress);
        int petal = Colors.lerp(0xFF596273, 0xFFF6FAFF, fill);
        int center = Colors.lerp(0xFF46505F, 0xFFFFF2C8, fill);
        float sway = (float) Math.sin(time * 0.72f) * 0.035f;
        c.shadow(Shape.circle(cx, cy, radius * 0.42f), radius * 1.4f,
                Colors.withAlpha(Colors.lerp(0xFF8994A6, Theme.accent, fill), (int) (18 + fill * 45)), false);
        for (int i = 0; i < 8; i++) {
            float angle = i * (float) (Math.PI * 0.25) + sway;
            float px = cx + (float) Math.cos(angle) * radius * 0.34f;
            float py = cy + (float) Math.sin(angle) * radius * 0.34f;
            int tone = Colors.lerp(petal, 0xFFFFFFFF, 0.08f + 0.09f * (float) Math.sin(i * 1.7f + time));
            c.icon(Icons.DROP, px, py, radius * 0.76f, angle + (float) Math.PI * 0.5f, tone);
        }
        c.circle(cx, cy, radius * 0.2f, center);
        if (fill > 0.35f) {
            c.shadow(Shape.circle(cx, cy, radius * 0.18f), radius * 0.75f,
                    Colors.withAlpha(0xFFF9F4D7, (int) (20 + fill * 56)), false);
        }
    }

    /** Script letters appear progressively; a moving highlight and underline make the pen stroke feel alive. */
    private static void drawWordmark(Canvas c, float cx, float cy, float time, float progress, float size) {
        String word = "Aquamarine";
        float width = Fonts.HANDWRITTEN.width(word, size);
        float x = cx - width * 0.5f;
        float reveal = progress < 0f ? Easing.clamp01(time / 1.4f)
                : Easing.clamp01(progress * 1.12f);
        reveal = Math.max(reveal, Easing.outCubic(Easing.clamp01(time / 1.4f)) * 0.58f);

        c.text(Fonts.HANDWRITTEN, word, x, cy, size, 0x7EBBC7D8);
        if (reveal > 0.001f) {
            c.pushClip(x - 2f, cy - size * 0.85f, width * reveal + 4f, size * 1.75f);
            c.text(Fonts.HANDWRITTEN, word, x, cy, size, 0xFFF8FBFF);
            c.popClip();
            float head = x + width * reveal;
            c.shadow(Shape.rect(head - 0.6f, cy - size * 0.42f, 1.2f, size * 0.84f, 0.6f), 7f,
                    Colors.withAlpha(Theme.accent, 96), false);
        }
        float underline = Easing.outCubic(Easing.clamp01(time / 1.05f));
        c.line(cx - width * 0.44f, cy + size * 0.48f, cx - width * 0.44f + width * 0.88f * underline,
                cy + size * 0.48f, 1.25f, Colors.withAlpha(Theme.accent, 170));
    }

    private static void drawProgress(Canvas c, float cx, float y, float width, float progress, float dt,
                                     float time, boolean showPercent) {
        float x = cx - width * 0.5f;
        c.fadeLine(Shape.rect(x - 10f, y, width + 20f, 1.5f, 0.75f), 0x34FFFFFF);
        if (progress >= 0f) {
            float k = 1f - (float) Math.exp(-dt * 6f);
            shown += (Math.max(shown, progress) - shown) * k;
            float fill = Math.min(1f, shown);
            float fw = Math.max(2f, width * fill);
            c.gradientH(Shape.rect(x, y, fw, 1.6f, 0.8f), Colors.withAlpha(Theme.accent, 80), Theme.accent);
            c.shadow(Shape.circle(x + fw, y + 0.8f, 1.7f), 7f, Colors.withAlpha(Theme.accent, 150), false);
            if (showPercent) {
                c.textCentered(Fonts.TEXT, Math.round(fill * 100f) + "%", cx, y + 12f, 8.5f,
                        MainMenuScreen.INK_FAINT);
            }
        } else {
            float phase = (float) ((Math.sin(time * 1.8f) + 1.0) * 0.5);
            float span = 38f;
            float sx = x + (width - span) * Easing.inOutCubic(phase);
            c.fadeLine(Shape.rect(sx, y, span, 1.6f, 0.8f), Theme.accent);
        }
    }

    private static void drawCancel(Canvas c, float mx, float my) {
        Window window = MinecraftClient.getInstance().getWindow();
        float k = (float) window.getScaleFactor() / AquaRenderer.uiScale();
        float x = cancelRect[0] * k;
        float y = cancelRect[1] * k;
        float width = cancelRect[2] * k;
        float height = cancelRect[3] * k;
        String label = Lang.t("Cancel");
        float buttonW = Fonts.TEXT_BOLD.width(label, 12f) + 36f;
        float buttonX = x + (width - buttonW) * 0.5f;
        boolean hover = mx >= x && mx <= x + width && my >= y && my <= y + height;
        Shape pill = Shape.rect(buttonX, y + (height - 26f) * 0.5f, buttonW, 26f, 13f);
        c.fill(pill, hover ? 0x2CFFFFFF : 0x16FFFFFF);
        c.stroke(pill, 1f, hover ? 0x4AFFFFFF : 0x28FFFFFF);
        c.textCentered(Fonts.TEXT_BOLD, label, x + width * 0.5f, y + height * 0.5f, 12f,
                hover ? MainMenuScreen.INK : MainMenuScreen.INK_DIM);
    }
}

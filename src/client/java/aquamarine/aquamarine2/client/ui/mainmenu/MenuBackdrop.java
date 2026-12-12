package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/**
 * Routes the existing menu renderer: the flower garden beneath the title screen, the dark room beneath other
 * vanilla menus and the flower loading mark above resource-loading screens.
 */
public final class MenuBackdrop {
    private static boolean roomRequested;

    private static boolean splashRequested;
    private static boolean splashVisible;
    private static float splashProgress;
    private static float splashExit = -1f;
    private static float splashAlpha = 1f;
    private static float splashAge;
    private static long splashNanos;
    private static float splashShown;

    private MenuBackdrop() {
    }

    /** The panorama of a vanilla menu is about to be drawn; true when our existing room replaces it. */
    public static boolean replacePanorama() {
        if (!MainMenu.skinOn() || MenuScene.broken()) {
            return false;
        }
        roomRequested = true;
        return true;
    }

    /** A vanilla screen requested the room for this frame, so its blur must not cover our backdrop. */
    public static boolean roomThisFrame() {
        return roomRequested;
    }

    /** Right before the vanilla GUI pass. */
    public static void renderUnderGui() {
        boolean room = roomRequested;
        roomRequested = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null || MenuScene.broken() || splashCovers()) {
            return;
        }
        Screen screen = mc.currentScreen;
        if (screen instanceof MainMenuScreen menu) {
            menu.renderScene(true);
            return;
        }
        if (screen instanceof ClickGuiScreen gui && gui.parent() instanceof MainMenuScreen menu) {
            menu.renderScene(false);
            return;
        }
        if (screen instanceof ClickGuiScreen && MainMenu.skinOn()) {
            room = true;
        }
        if (room) {
            MenuScene.Frame frame = new MenuScene.Frame();
            frame.glow = 0.28f;
            frame.lightY = 0f;
            MenuScene.render(frame);
        }
    }

    // ------------------------------------------------------------------ resource loading splash

    /**
     * Called by the resource-loading overlay.
     *
     * @param progress 0..1
     * @param fadeIn   0..1 for reload overlays, 1 at startup
     * @param exit     -1 while loading, then 0..1 during fade-out
     * @param startup  retained for the existing mixin call; the flower loader is shared in both cases
     */
    public static void requestSplash(float progress, float fadeIn, float exit, boolean startup) {
        splashRequested = true;
        splashProgress = progress;
        splashExit = exit;
        float out = exit < 0f ? 0f : Easing.inOutCubic(Easing.clamp01((exit - 0.35f) / 0.65f));
        splashAlpha = Easing.clamp01(fadeIn) * (1f - out);
    }

    /** True while the full-opacity splash hides the screen beneath it. */
    public static boolean splashCovers() {
        return splashRequested && splashAlpha >= 0.999f;
    }

    /** Draws the existing dark room, then the UI overlay is painted through the same Canvas as the rest of the client. */
    public static void renderSplash() {
        splashVisible = false;
        if (!splashRequested) {
            splashAge = 0f;
            splashNanos = 0L;
            splashShown = 0f;
            return;
        }
        splashRequested = false;
        long now = System.nanoTime();
        float dt = splashNanos == 0L ? 0f : Math.min(0.1f, (now - splashNanos) / 1.0e9f);
        splashNanos = now;
        splashAge += dt;
        float k = 1f - (float) Math.exp(-dt * 5f);
        splashShown += (Math.max(splashShown, splashProgress) - splashShown) * k;
        if (splashAge <= dt) {
            splashShown = splashProgress;
        }

        float exit = splashExit < 0f ? 0f : Easing.clamp01(splashExit);
        MenuScene.Frame frame = new MenuScene.Frame();
        frame.alpha = splashAlpha;
        frame.glow = 0.3f;
        frame.lightY = 0.04f;
        frame.fade = Easing.clamp01(splashAge / 0.5f) * 0.6f + 0.4f;
        MenuScene.render(frame);
        splashVisible = splashAlpha > 0.001f;
        if (splashExit >= 0f && exit >= 1f) {
            splashVisible = false;
        }
    }

    public static boolean splashUiVisible() {
        return splashVisible;
    }

    public static void renderSplashUi(Canvas canvas) {
        if (splashVisible) {
            Loader.renderSplash(canvas, splashShown, splashAlpha, splashAge);
        }
    }
}

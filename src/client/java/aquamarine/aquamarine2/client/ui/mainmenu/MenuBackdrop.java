package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/**
 * Decides what the menu backdrop draws each frame: the night garden under the vanilla menus and under the
 * ClickGui opened from the main menu (the main menu paints its own scene on top, so its intro can cover the
 * screen), and the loading splash over everything while resources load. The splash at the very first start of
 * the game is the white opening of the intro; the splash of a resource reload is the loading screen art.
 */
public final class MenuBackdrop {
    private static boolean roomRequested;
    private static boolean decor;
    private static boolean sceneInteractive;

    // splash of this frame
    private static boolean splashRequested;
    private static float splashProgress;
    private static float splashExit = -1f;
    private static float splashAlpha = 1f;
    private static float splashAge;
    private static long splashNanos;
    private static float splashShown;
    private static boolean splashStartup;

    private MenuBackdrop() {
    }

    /** The panorama of a vanilla menu is about to be drawn; true when we draw the garden instead. */
    public static boolean replacePanorama() {
        return MainMenu.backgroundsOn();
    }

    /** A vanilla menu asked for the backdrop this frame. */
    public static boolean roomThisFrame() {
        return roomRequested;
    }

    /** The scene painter should draw into the under-gui pass this frame. */
    public static boolean sceneThisFrame() {
        return roomRequested;
    }

    /** Right before the vanilla GUI pass: decides what the under-gui canvas needs. */
    public static void renderUnderGui() {
        roomRequested = false;
        decor = false;
        sceneInteractive = true;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null || splashCovers()) {
            return;
        }
        Screen screen = mc.currentScreen;
        if (screen instanceof MainMenuScreen) {
            // the main menu paints its own scene in the over-gui pass (its intro covers everything)
            return;
        }
        if (screen instanceof ClickGuiScreen gui && gui.parent() instanceof MainMenuScreen) {
            roomRequested = true;
            decor = true;
            sceneInteractive = false;
            return;
        }
        if (MainMenu.backgroundsOn()) {
            roomRequested = true;
        }
    }

    /** Paints the garden into the under-gui canvas. */
    public static void paintScene(Canvas c) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        MinecraftClient mc = MinecraftClient.getInstance();
        float mx = (float) (mc.mouse.getX() * mc.getWindow().getFramebufferWidth()
                / Math.max(1, mc.getWindow().getWidth())) / AquaRenderer.uiScale();
        float my = (float) (mc.mouse.getY() * mc.getWindow().getFramebufferHeight()
                / Math.max(1, mc.getWindow().getHeight())) / AquaRenderer.uiScale();
        if (sceneInteractive) {
            Garden.mouse(mx, my);
        }
        if (Intro.running()) {
            Intro.paint(c, w, h, 0f, loadDone(), sceneInteractive, 1f);
        } else {
            Garden.paint(c, w, h, 0f, 1f, sceneInteractive);
            if (decor) {
                Garden.decor(c, w, h, 1f);
            }
        }
    }

    // ------------------------------------------------------------------ splash

    /**
     * The resource loading overlay asks for its frame.
     *
     * @param progress 0..1
     * @param fadeIn   0..1 the overlay appearing over the game (reloads), 1 at startup
     * @param exit     -1 while loading, then 0..1 of the way out
     */
    public static void requestSplash(float progress, float fadeIn, float exit, boolean startup) {
        splashRequested = true;
        splashStartup = startup;
        splashProgress = progress;
        splashExit = exit;
        float out = exit < 0f ? 0f : Easing.inOutCubic(Easing.clamp01((exit - 0.35f) / 0.65f));
        splashAlpha = Easing.clamp01(fadeIn) * (1f - out);
    }

    /** The splash hides everything under it this frame. */
    public static boolean splashCovers() {
        return splashRequested && splashAlpha >= 0.999f;
    }

    /** True once the game has finished loading (the intro may leave its white opening). */
    public static boolean loadDone() {
        return splashExit >= 0f;
    }

    /** At the very end of the frame: the splash, if the overlay asked for it. */
    public static void renderSplash() {
        if (!splashRequested) {
            splashAge = 0f;
            splashNanos = 0L;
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
        float e = splashExit < 0f ? 0f : Easing.clamp01(splashExit);
        float alpha = splashAlpha;
        if (splashStartup && MainMenu.menuOn()) {
            // the white opening of the intro: the page and the ASCII flower (it holds while the game loads)
            float w = MinecraftClient.getInstance().getWindow().getFramebufferWidth() / AquaRenderer.uiScale();
            float h = MinecraftClient.getInstance().getWindow().getFramebufferHeight() / AquaRenderer.uiScale();
            AquaRenderer.paintOverlay(c -> Intro.paint(c, w, h, 0f, loadDone(), false, alpha));
            return;
        }
        // a resource reload: the loading screen art with the flower and the pen-written wordmark
        AquaRenderer.paintOverlay(c -> Loader.art(c, splashShown, "", alpha, e));
    }
}

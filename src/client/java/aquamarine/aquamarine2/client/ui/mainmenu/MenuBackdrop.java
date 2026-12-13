package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/**
 * Decides what is drawn under the menus each frame: our night meadow under the main menu (and under
 * the ClickGui opened from it), the same meadow dimmed under every other menu that would draw the
 * panorama, and the loading splash over everything while resources load.
 */
public final class MenuBackdrop {
    private static boolean roomRequested;

    // splash of this frame
    private static boolean splashRequested;
    private static float splashProgress;
    private static float splashExit = -1f;
    private static float splashAlpha = 1f;
    private static float splashAge;
    private static long splashNanos;

    private MenuBackdrop() {
    }

    /** The panorama of a vanilla menu is about to be drawn; true when we draw the meadow instead. */
    public static boolean replacePanorama() {
        if (!MainMenu.backgroundsOn()) {
            return false;
        }
        roomRequested = true;
        return true;
    }

    /** A vanilla menu asked for the room this frame. */
    public static boolean roomThisFrame() {
        return roomRequested;
    }

    /** Right before the vanilla GUI pass. */
    public static void renderUnderGui() {
        boolean room = roomRequested;
        roomRequested = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null || splashCovers()) {
            return;
        }
        Screen screen = mc.currentScreen;
        if (screen instanceof MainMenuScreen menu) {
            AquaRenderer.paintLayer(c -> menu.renderScene(c, true));
            return;
        }
        if (screen instanceof ClickGuiScreen gui) {
            if (gui.parent() instanceof MainMenuScreen menu) {
                AquaRenderer.paintLayer(c -> menu.renderScene(c, false));
                return;
            }
            room = MainMenu.backgroundsOn();
        }
        if (room) {
            AquaRenderer.paintLayer(MenuBackdrop::paintRoom);
        }
    }

    /** The quiet meadow under the other menus. */
    static void paintRoom(Canvas c) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        MenuWorld.MAIN.paint(c, w, h, 0.016f, -1000f, -1000f, 1f, 0.72f, false);
        c.fill(aquamarine.aquamarine2.client.render.Shape.rect(0f, 0f, w, h, 0f), 0x5404060F);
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
        splashProgress = progress;
        splashExit = exit;
        float out = exit < 0f ? 0f : Easing.inOutCubic(Easing.clamp01((exit - 0.35f) / 0.65f));
        splashAlpha = Easing.clamp01(fadeIn) * (1f - out);
    }

    /** The splash hides everything under it this frame. */
    public static boolean splashCovers() {
        return splashRequested && splashAlpha >= 0.999f;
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
        float alpha = splashAlpha;
        float age = splashAge;
        float progress = splashExit >= 0f ? 1f : splashProgress;
        AquaRenderer.paintLayer(c -> {
            float w = c.width() / AquaRenderer.uiScale();
            float h = c.height() / AquaRenderer.uiScale();
            MenuWorld.MAIN.paint(c, w, h, dt, -1000f, -1000f, 1f, 0.55f, false);
            c.fill(aquamarine.aquamarine2.client.render.Shape.rect(0f, 0f, w, h, 0f), 0x3804060F);
            LoadScreen.paint(c, w, h, progress, alpha, age, null, null);
        });
    }
}

package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import aquamarine.aquamarine2.client.render.Canvas;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/** Routes the title, vanilla-menu and loading backdrops to the generated aurora and crystal meshes. */
public final class MenuBackdrop {
    private static boolean rendererReady;
    private static boolean roomRequested;
    private static boolean roomDrawn;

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

    /** The custom UI pipeline is usable only after the first resource reload has produced its shaders and atlases. */
    public static boolean rendererReady() {
        return rendererReady;
    }

    /** Updated by the splash mixin while a resource reload is in flight. */
    public static void setRendererReady(boolean ready) {
        rendererReady = ready;
    }

    /** A vanilla panorama is about to be drawn; the custom field replaces it. */
    public static boolean replacePanorama() {
        if (!MainMenu.backgroundsOn()) {
            return false;
        }
        roomRequested = true;
        return true;
    }

    /** True for the garden frame currently covering a vanilla panorama, so its blur can be skipped. */
    public static boolean roomThisFrame() {
        return roomRequested || roomDrawn;
    }

    /** Called before the vanilla GUI pass. Coordinates are logical units. */
    public static void renderUnderGui(Canvas c, float w, float h, float mx, float my) {
        boolean room = roomRequested;
        roomRequested = false;
        roomDrawn = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null || splashCovers()) {
            return;
        }
        Screen screen = mc.currentScreen;
        if (screen instanceof MainMenuScreen menu) {
            menu.renderScene(c, w, h, mx, my, true);
            return;
        }
        if (screen instanceof ClickGuiScreen gui && gui.parent() instanceof MainMenuScreen menu) {
            menu.renderScene(c, w, h, mx, my, false);
            return;
        }
        if (room && MainMenu.backgroundsOn()) {
            long now = System.nanoTime();
            float time = (now % 100_000_000_000L) / 1.0e9f;
            MenuArt.drawGarden(c, w, h, time, 1f);
            MenuArt.drawQuietFlowers(c, w, h, time, 0.8f);
            roomDrawn = true;
        }
    }

    // ------------------------------------------------------------------ loading overlay

    /**
     * A resource-loading overlay asked for its frame.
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

    /** True when the resource overlay is opaque enough to hide the screen underneath. */
    public static boolean splashCovers() {
        return splashRequested && splashAlpha >= 0.999f;
    }

    /** Used by AquaRenderer to include the loading overlay in its normal Canvas flush. */
    public static boolean splashPending() {
        return splashRequested;
    }

    /** Draws the startup/reload flower layer at the top of the current Canvas. */
    public static void renderSplash(Canvas c, float w, float h) {
        if (!splashRequested) {
            splashAge = 0f;
            splashNanos = 0L;
            splashShown = 0f;
            return;
        }
        splashRequested = false;
        long now = System.nanoTime();
        float dt = splashNanos == 0L ? 0f : Math.min(0.1f, Math.max(0f, (now - splashNanos) / 1.0e9f));
        splashNanos = now;
        splashAge += dt;
        float k = 1f - (float) Math.exp(-dt * 5f);
        splashShown += (Math.max(splashShown, splashProgress) - splashShown) * k;
        if (splashAge <= dt) {
            splashShown = splashProgress;
        }
        String caption = splashStartup ? "" : "Loading resources";
        MenuArt.drawLoading(c, w, h, splashAge, splashExit >= 0f ? 1f : splashShown, caption, "", splashAlpha);
    }
}

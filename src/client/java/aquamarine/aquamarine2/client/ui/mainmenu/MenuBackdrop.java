package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/**
 * Decides what the menu backdrop draws each frame: the full scene under our main menu (and under the ClickGui opened
 * from it), the room under every other menu that would draw the panorama, and the loading splash over everything
 * while resources load.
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
    private static float splashShown;
    private static boolean splashStartup;
    /** The startup splash showed the hand rising; the main menu's intro picks it up from there. */
    private static boolean handIntro;
    private static final MenuRig SPLASH_RIG = new MenuRig();

    /** True once after the startup splash showed the hand: the main menu then skips its own rise. */
    static boolean consumeHandIntro() {
        boolean was = handIntro;
        handIntro = false;
        return was;
    }

    private MenuBackdrop() {
    }

    /** The panorama of a vanilla menu is about to be drawn; true when we draw the room instead. */
    public static boolean replacePanorama() {
        if (!MainMenu.backgroundsOn() || MenuScene.broken()) {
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
        if (mc.world != null || MenuScene.broken() || splashCovers()) {
            return;
        }
        Screen screen = mc.currentScreen;
        if (screen instanceof MainMenuScreen menu) {
            menu.renderScene(true);
            return;
        }
        if (screen instanceof ClickGuiScreen gui) {
            if (gui.parent() instanceof MainMenuScreen menu) {
                menu.renderScene(false);
                return;
            }
            room = MainMenu.backgroundsOn();
        }
        if (room) {
            MenuScene.Frame f = new MenuScene.Frame();
            f.glow = 0.28f;
            f.lightY = 0.0f;
            MenuScene.render(f);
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
        aquamarine.aquamarine2.client.module.impl.MainMenu menu = aquamarine.aquamarine2.client.module.impl.MainMenu.get();
        if (splashStartup && (menu == null || menu.hand.isEnabled() && menu.menu.isEnabled())) {
            handSplash(e);
            return;
        }
        MenuScene.Frame f = new MenuScene.Frame();
        f.alpha = splashAlpha;
        f.glow = 0.3f + 0.25f * Easing.clamp01(splashAge / 1.2f);
        f.lightY = 0.04f;
        f.fade = Easing.clamp01(splashAge / 0.5f) * 0.6f + 0.4f;
        f.logo = true;
        f.logoGrow = Easing.outCubic(Easing.clamp01((splashAge - 0.1f) / 0.9f));
        f.logoAlpha = (1f - Easing.inOutCubic(Easing.clamp01(e * 1.6f))) * Easing.clamp01(splashAge / 0.3f);
        f.logoSize = 0.15f * (1f + 0.06f * Easing.outCubic(e));
        f.progress = splashExit >= 0f ? 1f : splashShown;
        f.barAlpha = (1f - Easing.clamp01(e * 2.5f)) * Easing.clamp01((splashAge - 0.3f) / 0.4f);
        MenuScene.render(f);
    }

    /**
     * The game is starting: nothing but the hand. It rises out of the dark holding the phone (switched off) the
     * same way the main menu's intro does, then rests and breathes while the game loads. As loading ends the
     * breathing settles into the exact pose the main menu continues from, so the hand never jumps.
     */
    private static void handSplash(float exit) {
        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = mc.getWindow().getFramebufferWidth();
        float sh = Math.max(1f, mc.getWindow().getFramebufferHeight());
        float aspect = sw / sh;
        float t = splashAge;
        float rise = Easing.outCubic(Easing.clamp01((t - 0.15f) / 1.9f));
        MenuRig rig = SPLASH_RIG;
        rig.scale = 2.55f;
        rig.x = 0.4f;
        rig.y = -13f + (13f - 0.25f) * rise;
        rig.roll = -0.22f + 0.25f * rise;
        rig.pitch = -0.62f + 0.67f * rise;
        rig.yaw = -0.45f + 0.45f * rise;
        // resting while the game loads, calming down to the hand-over pose once loading is done
        float calm = 1f - Easing.inOutCubic(Easing.clamp01(exit / 0.3f));
        float idle = Easing.clamp01((t - 1.6f) / 1.4f) * calm;
        rig.y += idle * 0.07f * (float) Math.sin(t * 1.05f);
        rig.roll += idle * 0.012f * (float) Math.sin(t * 0.77f + 1.3f);
        rig.yaw += idle * 0.05f * (float) Math.sin(t * 0.61f);
        rig.pitch += idle * 0.03f * (float) Math.sin(t * 0.83f + 0.4f);
        rig.update();
        if (rise > 0.99f) {
            handIntro = true;
        }
        MenuScene.Frame f = new MenuScene.Frame();
        f.alpha = splashAlpha;
        f.scene = true;
        f.rig = rig;
        f.phone = null;
        f.power = 0f;
        f.glow = 0.16f;
        f.lightX = rig.x / (5f * aspect) * 0.45f;
        f.lightY = -0.12f;
        f.fade = Easing.clamp01(t / 0.6f);
        f.logo = false;
        f.barAlpha = 0f;
        MenuScene.render(f);
    }
}

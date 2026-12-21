package zombie.client.ui;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.InterfaceModule;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;

/**
 * Draws interface surfaces in the material picked in the client settings: liquid glass (refracting
 * bevel and a specular rim) or plain blur. Strength values scale those of the current theme.
 */
public final class Material {
    private static InterfaceModule module;

    private Material() {
    }

    private static InterfaceModule module() {
        if (module == null) {
            module = ModuleManager.get(InterfaceModule.class);
        }
        return module;
    }

    public static boolean menuGlass() {
        return module().menu.is(InterfaceModule.GLASS);
    }

    public static boolean hudGlass() {
        return module().hud.is(InterfaceModule.GLASS);
    }

    /** Strength of the backdrop blur for this frame, in [0, 2] (1 = the theme's own blur at 100%). */
    public static float blurStrength() {
        return Math.max(0f, Math.min(2f, Theme.BLUR * (float) (module().blur.get() / 100.0)));
    }

    /** Whether surfaces should sample the blurred backdrop at all. */
    public static boolean blurOn() {
        return blurStrength() > 0.02f || menuGlass() || hudGlass();
    }

    /** Width of the curved edge band of a glass pane. */
    public static float bevel() {
        return (10f + 10f * Theme.GLASS) * (float) (module().bevel.get() / 100.0);
    }

    public static float refraction() {
        return (7f + 15f * Theme.GLASS) * (float) (module().refraction.get() / 100.0);
    }

    public static int highlight() {
        float k = (float) (module().highlight.get() / 100.0);
        int a = Math.min(255, Math.round((Theme.HIGHLIGHT >>> 24) * k));
        return Colors.withAlpha(Theme.HIGHLIGHT, a);
    }

    /** Translucent tint for glass panes so refracted world detail stays vivid while text stays crisp. */
    private static int glassTint(int tint, float scale) {
        int a = Math.round(((tint >>> 24) & 0xFF) * scale);
        return Colors.withAlpha(tint, Math.max(48, Math.min(Theme.DARK ? 148 : 158, a)));
    }

    /** A surface of the menu (panel, search) in the menu material, tinted with the theme background. */
    public static void menu(Canvas c, Shape shape, int tint) {
        if (menuGlass()) {
            c.glass(shape, glassTint(tint, Theme.DARK ? 0.62f : 0.64f), bevel(), refraction(), highlight());
        } else {
            c.backdrop(shape, tint);
        }
    }

    /** A HUD surface in the HUD material. */
    public static void hud(Canvas c, Shape shape, int tint) {
        if (hudGlass()) {
            float minDim = Math.min(shape.width(), shape.height());
            // Cap bevel/refraction relative to panel thickness so slim top bars never form diagonal 45-degree corner seams
            float b = Math.min(bevel() * 0.55f, Math.max(2.0f, minDim * 0.30f));
            float r = Math.min(refraction() * 0.48f, Math.max(2.0f, minDim * 0.24f));
            c.glass(shape, glassTint(tint, Theme.DARK ? 0.50f : 0.54f), b, r, highlight());
        } else if (Theme.BLUR > 0.02f && module().blur.get() > 0.0) {
            c.backdrop(shape, tint);
        } else {
            c.fill(shape, Theme.solidPanel());
        }
    }
}

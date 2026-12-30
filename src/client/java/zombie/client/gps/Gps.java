package zombie.client.gps;

import zombie.client.command.Reply;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

import java.util.Locale;

/**
 * The point set with {@code .gps}: a small pill above the hotbar with an arrow turning towards it and the distance.
 * Cleared on arrival, in another dimension it only says so.
 */
public final class Gps {
    private static boolean active;
    private static double tx;
    private static double ty;
    private static double tz;
    private static boolean hasY;
    private static String dimension;
    private static final Anim SHOWN = new Anim(0f, 9f);
    private static float arrow;
    private static boolean arrowSet;

    private Gps() {
    }

    public static boolean active() {
        return active;
    }

    public static void set(double x, Double y, double z, String dim) {
        tx = x;
        tz = z;
        hasY = y != null;
        ty = y == null ? 0 : y;
        dimension = dim;
        active = true;
        arrowSet = false;
    }

    public static void clear() {
        active = false;
    }

    public static String describe() {
        return hasY ? String.format(Locale.ROOT, "%d %d %d", (int) Math.floor(tx), (int) Math.floor(ty), (int) Math.floor(tz))
                : String.format(Locale.ROOT, "%d %d", (int) Math.floor(tx), (int) Math.floor(tz));
    }

    private static String currentDimension(ClientPlayerEntity player) {
        return player.getEntityWorld().getRegistryKey().getValue().toString();
    }

    public static String dimensionOf(ClientPlayerEntity player) {
        return player == null ? null : currentDimension(player);
    }

    private static String formatDistance(double d) {
        if (d >= 10000) {
            return String.format(Locale.ROOT, "%.1f km", d / 1000.0);
        }
        return (int) Math.round(d) + " m";
    }
}

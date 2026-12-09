package aquamarine.aquamarine2.client.gps;

import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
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

    public static void draw(Canvas c, HudFrame frame) {
        ClientPlayerEntity player = frame.player;
        float a = SHOWN.update(frame.dt, active && player != null ? 1f : 0f);
        if (a <= 0.004f || player == null) {
            return;
        }
        boolean here = dimension == null || dimension.equals(currentDimension(player));
        double dx = tx + 0.5 - player.getX();
        double dz = tz + 0.5 - player.getZ();
        double dist = Math.sqrt(dx * dx + dz * dz);
        if (active && here && dist < 2.5 && (!hasY || Math.abs(ty - player.getY()) < 3)) {
            active = false;
            Reply.good("Вы на месте: " + describe());
        }
        float target = 0f;
        if (here) {
            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            target = MathHelper.wrapDegrees(yaw - player.getYaw(frame.client.getRenderTickCounter().getTickProgress(false)));
        }
        if (!arrowSet) {
            arrow = target;
            arrowSet = true;
        }
        arrow += MathHelper.wrapDegrees(target - arrow) * (1f - (float) Math.exp(-frame.dt * 14f));

        String main = here ? formatDistance(dist) : "другое измерение";
        String sub = describe();
        float size = 10.5f;
        float subSize = 8.5f;
        float w = 30f + Fonts.TEXT_BOLD.width(main, size) + 8f + Fonts.TEXT.width(sub, subSize) + 12f;
        float h = 24f;
        float x = (frame.screenW - w) * 0.5f;
        float y = frame.screenH - 96f + (1f - Easing.outCubic(a)) * 8f;
        c.pushAlpha(a);
        Shape pill = Shape.rect(x, y, w, h, h * 0.5f);
        frame.panel(c, pill);
        float ax = x + 15f;
        float ay = y + h * 0.5f;
        if (here) {
            c.icon(Icons.CHEVRON_DOWN, ax, ay, 13f, (float) Math.toRadians(arrow) + (float) Math.PI, Theme.accent);
        } else {
            c.icon(Icons.GLOBE, ax, ay, 11f, Colors.alpha(Theme.TEXT, 0.7f));
        }
        float tx0 = x + 27f;
        c.text(Fonts.TEXT_BOLD, main, tx0, ay + 0.5f, size, Theme.TEXT);
        c.text(Fonts.TEXT, sub, tx0 + Fonts.TEXT_BOLD.width(main, size) + 8f, ay + 0.5f, subSize, Colors.alpha(Theme.TEXT, 0.5f));
        c.popAlpha();
    }

    private static String formatDistance(double d) {
        if (d >= 10000) {
            return String.format(Locale.ROOT, "%.1f км", d / 1000.0);
        }
        return (int) Math.round(d) + " м";
    }
}

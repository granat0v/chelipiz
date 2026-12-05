package aquamarine.aquamarine2.client.modules.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

/**
 * Frame and movement statistics used by the HUD.
 */
public class HudStats {
    private static int frames;
    private static int fps;
    private static long lastFpsTime = System.currentTimeMillis();

    private static double lastX, lastY, lastZ;
    private static long lastMoveTime;
    private static double speed;

    private HudStats() {}

    public static void onFrame() {
        frames++;
        long now = System.currentTimeMillis();
        if (now - lastFpsTime >= 500) {
            fps = (int) Math.round(frames * 1000.0 / (now - lastFpsTime));
            frames = 0;
            lastFpsTime = now;
        }
    }

    public static void onTick(MinecraftClient mc) {
        if (mc.player == null) return;

        long now = System.currentTimeMillis();
        if (lastMoveTime == 0) {
            lastX = mc.player.getX();
            lastY = mc.player.getY();
            lastZ = mc.player.getZ();
            lastMoveTime = now;
            return;
        }

        double dt = (now - lastMoveTime) / 1000.0;
        if (dt >= 0.25) {
            double dx = mc.player.getX() - lastX;
            double dy = mc.player.getY() - lastY;
            double dz = mc.player.getZ() - lastZ;
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            speed = dist / dt;
            lastX = mc.player.getX();
            lastY = mc.player.getY();
            lastZ = mc.player.getZ();
            lastMoveTime = now;
        }
    }

    public static int fps() {
        return Math.max(fps, 1);
    }

    public static double speed() {
        return speed;
    }

    public static String facing(MinecraftClient mc) {
        if (mc.player == null) return "";
        float yaw = MathHelper.wrapDegrees(mc.player.getYaw());

        String[] dirs = {"Ю", "ЮЗ", "З", "СЗ", "С", "СВ", "В", "ЮВ"};
        int idx = Math.floorMod((int) Math.floor((yaw + 22.5f) / 45.0f), 8);
        // yaw 0 = south (+Z)
        return dirs[idx];
    }

    public static int ping(MinecraftClient mc) {
        if (mc.player == null || mc.getNetworkHandler() == null) return 0;
        var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return entry != null ? entry.getLatency() : 0;
    }
}

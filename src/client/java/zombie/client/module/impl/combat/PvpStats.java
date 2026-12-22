package zombie.client.module.impl.combat;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;

/**
 * Счётчики PvP-сессии: время, дистанция, CPS.
 */
public class PvpStats extends Module {

    private static PvpStats instance;

    private long startMillis;
    private double lastX;
    private double lastZ;
    private boolean hasLast;
    private double distance;
    private final Deque<Long> clicks = new ArrayDeque<>();
    private boolean attackWasDown;

    public PvpStats() {
        super("PvpStats", "Считает время сессии, дистанцию и CPS", ModuleCategory.COMBAT);
        instance = this;
    }

    public static PvpStats get() {
        return instance;
    }

    @Override
    protected void onEnable() {
        startMillis = System.currentTimeMillis();
        distance = 0;
        hasLast = false;
        clicks.clear();
        attackWasDown = false;
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        double x = client.player.getX();
        double z = client.player.getZ();
        if (hasLast) {
            double dx = x - lastX;
            double dz = z - lastZ;
            distance += Math.sqrt(dx * dx + dz * dz);
        }
        lastX = x;
        lastZ = z;
        hasLast = true;

        long now = System.currentTimeMillis();
        boolean down = client.options.attackKey.isPressed();
        if (down && !attackWasDown) {
            clicks.addLast(now);
        }
        attackWasDown = down;
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) {
            clicks.removeFirst();
        }
    }

    public long seconds() {
        return (System.currentTimeMillis() - startMillis) / 1000L;
    }

    public double distance() {
        return distance;
    }

    public int cps() {
        return clicks.size();
    }

    public String summary() {
        return String.format(Locale.ROOT, "Время: %dс, дистанция: %.1f м, CPS: %d",
                seconds(), distance(), cps());
    }
}

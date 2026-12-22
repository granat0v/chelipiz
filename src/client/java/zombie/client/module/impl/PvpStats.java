package zombie.client.module.impl;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.render.font.Icons;

/** Session counters: time, distance and clicks per second. */
public final class PvpStats extends Module {
    private final ActionSetting reset = add(new ActionSetting("Reset", Icons.REFRESH, this::reset));

    private long startMillis;
    private double lastX;
    private double lastZ;
    private boolean hasLast;
    private double distance;
    private final Deque<Long> clicks = new ArrayDeque<>();
    private boolean attackWasDown;

    public PvpStats() {
        super("PvpStats", "Session counters: time, distance and clicks per second", Category.PLAYER);
        reset();
    }

    private void reset() {
        startMillis = System.currentTimeMillis();
        distance = 0;
        hasLast = false;
        clicks.clear();
        attackWasDown = false;
    }

    @Override
    protected void onEnable() {
        reset();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        double x = mc.player.getX();
        double z = mc.player.getZ();
        if (hasLast) {
            double dx = x - lastX;
            double dz = z - lastZ;
            distance += Math.sqrt(dx * dx + dz * dz);
        }
        lastX = x;
        lastZ = z;
        hasLast = true;

        long now = System.currentTimeMillis();
        boolean down = mc.options.attackKey.isPressed();
        if (down && !attackWasDown) {
            clicks.addLast(now);
        }
        attackWasDown = down;
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) {
            clicks.removeFirst();
        }
    }

    @Override
    public String suffix() {
        return cps() + " CPS";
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
        return String.format(Locale.ROOT, "%d s, %.1f m, %d CPS", seconds(), distance(), cps());
    }
}

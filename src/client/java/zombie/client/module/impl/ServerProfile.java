package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ModeSetting;

/**
 * Tunes the quiet combat modules to the anticheat strictness of the selected server.
 * When the module is off, the limits are lifted (aggressive values).
 */
public final class ServerProfile extends Module {
    private static ServerProfile instance;

    private final ModeSetting server = add(new ModeSetting("Server", "DonutSMP", "DonutSMP", "FunTime", "CrystalPvP"));

    public ServerProfile() {
        super("ServerProfile", "Tunes quiet combat modules to the anticheat strictness of the selected server", Category.COMBAT);
        instance = this;
        enabledByDefault();
    }

    public static String current() {
        return instance == null ? "DonutSMP" : instance.server.get();
    }

    /** Human-like clicks per second, lower bound for the current profile. */
    public static double minCps() {
        if (!limits()) {
            return 10;
        }
        return switch (current()) {
            case "FunTime" -> 8;
            case "CrystalPvP" -> 11;
            default -> 9;
        };
    }

    /** Human-like clicks per second, upper bound for the current profile. */
    public static double maxCps() {
        if (!limits()) {
            return 20;
        }
        return switch (current()) {
            case "FunTime" -> 11;
            case "CrystalPvP" -> 16;
            default -> 13;
        };
    }

    /** Max crosshair turn per tick, degrees. */
    public static float turnPerTick() {
        if (!limits()) {
            return 120f;
        }
        return switch (current()) {
            case "FunTime" -> 18f;
            case "CrystalPvP" -> 65f;
            default -> 32f;
        };
    }

    /** Random human-like delay before a trigger hit, milliseconds. */
    public static long triggerDelayMs() {
        long min;
        long max;
        if (!limits()) {
            min = 15;
            max = 50;
        } else {
            switch (current()) {
                case "FunTime" -> { min = 90; max = 180; }
                case "CrystalPvP" -> { min = 35; max = 90; }
                default -> { min = 60; max = 130; }
            }
        }
        return min + (long) (ThreadLocalRandom.current().nextDouble() * (max - min + 1));
    }

    private static boolean limits() {
        return instance == null || instance.isEnabled();
    }

    @Override
    public String suffix() {
        return server.get();
    }
}

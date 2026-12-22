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
    private final ModeSetting anticheat = add(new ModeSetting("Anticheat", "Grim", "Grim", "Polar", "Off"));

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

    /** Selected anticheat flavour: Grim, Polar or Off. */
    public static String anticheatMode() {
        return instance == null ? "Grim" : instance.anticheat.get();
    }

    /** Grim audits the mouse-quantum of rotations; snap steps to the sensitivity GCD. */
    public static boolean gcdRotations() {
        return "Grim".equals(anticheatMode());
    }

    /** Max silent-look divergence from the camera look (MoveFix safety cone), degrees. */
    public static float moveFixConeDeg() {
        return switch (anticheatMode()) {
            case "Grim" -> 55f;
            case "Polar" -> 80f;
            default -> 180f;
        };
    }

    /** Effective reach cap for the extended-reach module, blocks. */
    public static double reachCap() {
        return switch (anticheatMode()) {
            case "Grim" -> 3.0;
            case "Polar" -> 3.05;
            default -> 3.2;
        };
    }

    /** Extra randomness multiplier for click intervals (Polar models distributions). */
    public static double clickChaos() {
        return switch (anticheatMode()) {
            case "Grim" -> 1.0;
            case "Polar" -> 1.35;
            default -> 0.6;
        };
    }

    @Override
    public String suffix() {
        return server.get();
    }
}

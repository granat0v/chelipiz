package aquamarine.aquamarine2.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;

/** Ping + coordinates helpers for the Info HUD corner. */
public final class NetInfo {
    private NetInfo() {}

    public static int ping() {
        try {
            MinecraftClient c = MinecraftClient.getInstance();
            if (c.player == null || c.getNetworkHandler() == null) return 0;
            PlayerListEntry e = c.getNetworkHandler().getPlayerListEntry(c.player.getUuid());
            return e != null ? e.getLatency() : 0;
        } catch (Throwable t) {
            return 0;
        }
    }

    public static String coords() {
        try {
            MinecraftClient c = MinecraftClient.getInstance();
            if (c.player == null) return "0 0 0";
            return String.format("%.0f %.0f %.0f", c.player.getX(), c.player.getY(), c.player.getZ());
        } catch (Throwable t) {
            return "0 0 0";
        }
    }
}

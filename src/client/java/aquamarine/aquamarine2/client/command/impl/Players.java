package aquamarine.aquamarine2.client.command.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

import java.util.ArrayList;
import java.util.List;

/** Names for suggestions. */
final class Players {
    private Players() {
    }

    static List<String> online() {
        MinecraftClient mc = MinecraftClient.getInstance();
        List<String> out = new ArrayList<>();
        if (mc.getNetworkHandler() == null) {
            return out;
        }
        String self = mc.getSession() == null ? "" : mc.getSession().getUsername();
        for (PlayerListEntry e : mc.getNetworkHandler().getPlayerList()) {
            String name = e.getProfile().name();
            if (!name.equalsIgnoreCase(self)) {
                out.add(name);
            }
        }
        out.sort(String.CASE_INSENSITIVE_ORDER);
        return out;
    }
}

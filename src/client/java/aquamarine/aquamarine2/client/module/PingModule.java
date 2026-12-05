package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/** Server latency HUD card with rolling millisecond counter. */
public final class PingModule extends HudElement {

    private final RollingCounter pingCounter = new RollingCounter(7);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 84f;

    public PingModule() {
        super("Ping", Anchor.TOP_RIGHT, "Network latency readout with rolling counter");
        enabled = false;
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        int ping = 0;
        if (mc.player != null && mc.getNetworkHandler() != null) {
            var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (entry != null) ping = Math.max(0, entry.getLatency());
        }
        lines = List.of(HudCard.Line.kvCounter("Ping", ping + " ms", pingCounter));
        float[] sz = HudCard.measure(null, lines);
        if (sz[0] > latchedWidth || latchedWidth - sz[0] > 20f) latchedWidth = sz[0];
        this.width = latchedWidth;
        this.height = sz[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, null, lines, alpha);
    }
}

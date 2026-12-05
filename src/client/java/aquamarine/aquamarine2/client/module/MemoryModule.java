package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.RollingCounter;

import java.util.List;
import java.util.Locale;

/** JVM heap utilization HUD card with rolling percentage counter. */
public final class MemoryModule extends HudElement {

    private final RollingCounter memCounter = new RollingCounter(12);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 114f;

    public MemoryModule() {
        super("Memory", Anchor.TOP_RIGHT, "JVM heap memory utilization readout");
        enabled = false;
    }

    @Override
    public void measure() {
        Runtime rt = Runtime.getRuntime();
        long maxMb = Math.max(1L, rt.maxMemory() / (1024L * 1024L));
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / (1024L * 1024L);
        int pct = (int) Math.min(100L, (usedMb * 100L) / maxMb);
        String txt = String.format(Locale.ROOT, "%d%% · %dM", pct, usedMb);
        lines = List.of(HudCard.Line.kvCounter("RAM", txt, memCounter));
        float[] sz = HudCard.measure(null, lines);
        if (sz[0] > latchedWidth || latchedWidth - sz[0] > 24f) latchedWidth = sz[0];
        this.width = latchedWidth;
        this.height = sz[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, null, lines, alpha);
    }
}

package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.Maths;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.util.List;
import java.util.Locale;

/** Estimated server tick rate (TPS) HUD card and telemetry provider. */
public final class TpsModule extends HudElement {

    private long lastWorldTicks = -1L;
    private long lastNano = -1L;
    private float estimatedTps = 20.0f;

    private final RollingCounter tpsCounter = new RollingCounter(8);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 88f;

    public TpsModule() {
        super("TPS", Anchor.TOP_RIGHT, "Estimated server tick rate with rolling readout");
        enabled = false;
    }

    public float currentTps() {
        return estimatedTps;
    }

    public void sampleWorldTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null) {
            estimatedTps = 20.0f;
            lastWorldTicks = -1L;
            return;
        }
        long wt = mc.world.getTime();
        long now = System.nanoTime();
        if (lastWorldTicks >= 0L && wt > lastWorldTicks && lastNano > 0L) {
            double dtSec = (now - lastNano) / 1_000_000_000.0;
            if (dtSec > 0.25) {
                float instant = (float) ((wt - lastWorldTicks) / dtSec);
                instant = Maths.clamp(instant, 0f, 20f);
                estimatedTps = Maths.lerp(estimatedTps, instant, 0.25f);
                lastWorldTicks = wt;
                lastNano = now;
            }
        } else if (lastWorldTicks < 0L || wt < lastWorldTicks) {
            lastWorldTicks = wt;
            lastNano = now;
        }
    }

    @Override
    public void onClientTick() {
        sampleWorldTick();
    }

    @Override
    public void measure() {
        lines = List.of(HudCard.Line.kvCounter("TPS", String.format(Locale.ROOT, "%.1f", estimatedTps), tpsCounter));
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

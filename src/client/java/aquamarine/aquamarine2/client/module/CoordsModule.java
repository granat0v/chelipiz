package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Standalone Coordinates HUD card with rolling numbers and optional Nether mirror. */
public final class CoordsModule extends HudElement {

    public final BooleanSetting netherMirror = new BooleanSetting("Nether Mirror", true);

    private final RollingCounter xyzCounter = new RollingCounter(17);
    private final RollingCounter mirrorCounter = new RollingCounter(14);
    private final List<HudCard.Line> lines = new ArrayList<>();
    private float latchedWidth = 128f;

    public CoordsModule() {
        super("Coordinates", Anchor.BOTTOM_LEFT, "Position readout with rolling numbers and dimension mirror");
        addSetting(netherMirror);
        enabled = false;
    }

    @Override
    public void measure() {
        lines.clear();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            lines.add(HudCard.Line.kv("XYZ", "0  0  0"));
        } else {
            String xyz = String.format(Locale.ROOT, "%d  %d  %d",
                    (int) Math.floor(mc.player.getX()),
                    (int) Math.floor(mc.player.getY()),
                    (int) Math.floor(mc.player.getZ()));
            lines.add(HudCard.Line.kvCounter("XYZ", xyz, xyzCounter));
            if (netherMirror.get()) {
                boolean nether = mc.world.getRegistryKey().getValue().getPath().contains("nether");
                double k = nether ? 8.0 : 0.125;
                String m = String.format(Locale.ROOT, "%d  %d",
                        (int) Math.floor(mc.player.getX() * k),
                        (int) Math.floor(mc.player.getZ() * k));
                lines.add(HudCard.Line.kvCounter(nether ? "Overworld" : "Nether", m, mirrorCounter));
            }
        }
        float[] sz = HudCard.measure(null, lines);
        if (sz[0] > latchedWidth || latchedWidth - sz[0] > 26f) latchedWidth = sz[0];
        this.width = latchedWidth;
        this.height = sz[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, null, lines, alpha);
    }
}

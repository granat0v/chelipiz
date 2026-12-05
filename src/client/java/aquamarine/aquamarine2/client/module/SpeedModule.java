package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.ModeSetting;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;

import java.util.List;
import java.util.Locale;

/** Horizontal movement velocity HUD card with rolling digits. */
public final class SpeedModule extends HudElement {

    public final ModeSetting unit = new ModeSetting("Unit", "m/s", "m/s", "km/h");

    private final Anim smoothBps = new Anim(0f);
    private final RollingCounter speedCounter = new RollingCounter(9);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 96f;

    public SpeedModule() {
        super("Speed", Anchor.BOTTOM_LEFT, "Smooth horizontal speed counter");
        addSetting(unit);
        enabled = false;
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        float bps = 0f;
        if (mc.player != null) {
            double dx = mc.player.getX() - mc.player.lastRenderX;
            double dz = mc.player.getZ() - mc.player.lastRenderZ;
            bps = (float) (Math.hypot(dx, dz) * 20.0);
        }
        smoothBps.setTarget(bps);
        float val = Math.max(0f, smoothBps.update(10f));
        String txt = unit.is("km/h")
                ? String.format(Locale.ROOT, "%.1f km/h", val * 3.6f)
                : String.format(Locale.ROOT, "%.2f m/s", val);
        lines = List.of(HudCard.Line.kvCounter("Speed", txt, speedCounter));
        float[] sz = HudCard.measure(null, lines);
        if (sz[0] > latchedWidth || latchedWidth - sz[0] > 22f) latchedWidth = sz[0];
        this.width = latchedWidth;
        this.height = sz[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, null, lines, alpha);
    }
}

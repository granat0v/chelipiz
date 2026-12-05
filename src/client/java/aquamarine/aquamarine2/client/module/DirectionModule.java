package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

import java.util.List;
import java.util.Locale;

/** Compass cardinal & yaw/pitch HUD card. */
public final class DirectionModule extends HudElement {

    private final RollingCounter yawCounter = new RollingCounter(10);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 104f;

    public DirectionModule() {
        super("Direction", Anchor.TOP_LEFT, "Cardinal direction and yaw readout");
        enabled = false;
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            lines = List.of(HudCard.Line.kv("Dir", "N  0°"));
        } else {
            float yaw = MathHelper.wrapDegrees(mc.player.getYaw());
            int idx = Math.round(((yaw + 180f) % 360f) / 45f) % 8;
            if (idx < 0) idx += 8;
            String card = switch (idx) {
                case 0 -> "N";
                case 1 -> "NE";
                case 2 -> "E";
                case 3 -> "SE";
                case 4 -> "S";
                case 5 -> "SW";
                case 6 -> "W";
                default -> "NW";
            };
            lines = List.of(HudCard.Line.kvCounter(card, String.format(Locale.ROOT, "%+.1f°", yaw), yawCounter));
        }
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

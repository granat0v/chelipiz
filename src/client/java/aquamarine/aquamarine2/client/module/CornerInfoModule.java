package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.RollingCounter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Structured corner telemetry card: XYZ, Nether/Overworld mirror, Facing, Speed, TPS & FPS
 * with mechanical rolling digit counters and stabilized card width so nothing ever jitters.
 */
public final class CornerInfoModule extends HudElement {

    public final BooleanSetting showHeader = new BooleanSetting("Header Bar", true);
    public final BooleanSetting showCoords = new BooleanSetting("Coordinates", true);
    public final BooleanSetting showNether = new BooleanSetting("Dimension Mirror", true);
    public final BooleanSetting showFacing = new BooleanSetting("Facing & Yaw", true);
    public final BooleanSetting showSpeed = new BooleanSetting("Movement Speed", true);
    public final BooleanSetting showPerf = new BooleanSetting("FPS & TPS", true);

    private final RollingCounter xyzCounter = new RollingCounter(17);
    private final RollingCounter dimCounter = new RollingCounter(15);
    private final RollingCounter speedCounter = new RollingCounter(8);
    private final RollingCounter perfCounter = new RollingCounter(15);
    private final Anim smoothFps = new Anim(60f);
    private float latchedWidth = 148f;

    private final List<HudCard.Line> lines = new ArrayList<>();

    public CornerInfoModule() {
        super("CornerInfo", Anchor.BOTTOM_LEFT, "Compact corner telemetry card with rolling numbers");
        addSetting(showHeader);
        addSetting(showCoords);
        addSetting(showNether);
        addSetting(showFacing);
        addSetting(showSpeed);
        addSetting(showPerf);
        enabled = true;
    }

    @Override
    public void measure() {
        MinecraftClient mc = MinecraftClient.getInstance();
        lines.clear();

        if (mc.player != null && mc.world != null) {
            if (showCoords.get()) {
                String xyz = String.format(Locale.ROOT, "%d  %d  %d",
                        (int) Math.floor(mc.player.getX()),
                        (int) Math.floor(mc.player.getY()),
                        (int) Math.floor(mc.player.getZ()));
                lines.add(HudCard.Line.kvCounter("XYZ", xyz, xyzCounter));
            }
            if (showNether.get()) {
                boolean inNether = mc.world.getRegistryKey().getValue().getPath().contains("nether");
                double scale = inNether ? 8.0 : 0.125;
                String label = inNether ? "Overworld" : "Nether";
                String mirror = String.format(Locale.ROOT, "%d  %d",
                        (int) Math.floor(mc.player.getX() * scale),
                        (int) Math.floor(mc.player.getZ() * scale));
                lines.add(HudCard.Line.kvCounter(label, mirror, dimCounter));
            }
            if (showFacing.get()) {
                float yaw = MathHelper.wrapDegrees(mc.player.getYaw());
                String dir = cardinal(yaw);
                lines.add(HudCard.Line.kv("Facing", String.format(Locale.ROOT, "%s (%+.0f°)", dir, yaw)));
            }
            if (showSpeed.get()) {
                double dx = mc.player.getX() - mc.player.lastRenderX;
                double dz = mc.player.getZ() - mc.player.lastRenderZ;
                double bps = Math.hypot(dx, dz) * 20.0;
                lines.add(HudCard.Line.kvCounter("Speed", String.format(Locale.ROOT, "%.2f m/s", bps), speedCounter));
            }
        }

        if (showPerf.get()) {
            smoothFps.setTarget(mc.getCurrentFps());
            int fps = Math.max(0, Math.round(smoothFps.update(8f)));
            TpsModule tpsMod = Aquamarine.get().modules().get(TpsModule.class);
            float tps = tpsMod != null ? tpsMod.currentTps() : 20.0f;
            lines.add(HudCard.Line.kvCounter("Perf", String.format(Locale.ROOT, "%d fps · %.1f tps", fps, tps), perfCounter));
        }

        if (lines.isEmpty()) {
            lines.add(HudCard.Line.kv("Client", "Aquamarine"));
        }

        String title = showHeader.get() ? "Telemetry" : null;
        float[] m = HudCard.measure(title, lines);
        if (m[0] > latchedWidth || latchedWidth - m[0] > 28f) {
            latchedWidth = m[0];
        }
        this.width = latchedWidth;
        this.height = m[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, showHeader.get() ? "Telemetry" : null, lines, alpha);
    }

    private static String cardinal(float yaw) {
        int idx = Math.round(((yaw + 180f) % 360f) / 45f) % 8;
        if (idx < 0) idx += 8;
        return switch (idx) {
            case 0 -> "N";
            case 1 -> "NE";
            case 2 -> "E";
            case 3 -> "SE";
            case 4 -> "S";
            case 5 -> "SW";
            case 6 -> "W";
            default -> "NW";
        };
    }
}

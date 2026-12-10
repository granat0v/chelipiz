package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.util.math.MathHelper;

/**
 * Draws your reach as a soft ring on the ground around you, so you can read exactly how far you can hit without
 * swinging at air. The ring follows your reach exactly, breathes gently and fades with distance so it never
 * clutters the middle of the screen.
 */
public final class ReachIndicator extends VisualModule {
    private final ModeSetting style = add(new ModeSetting("Style", "Ring", "Ring", "Disc", "Arc")
            .describe("Ring: a soft ring. Disc: a filled disc. Arc: a ring only in front of you"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final BoolSetting dynamic = add(new BoolSetting("Use real reach", true)
            .describe("Follow the reach you actually have (block, sword, ranged...) instead of a fixed value"));
    private final NumberSetting reach = add(new NumberSetting("Reach", 4.5, 1, 12, 0.5).suffix("б")
            .visibleWhen(() -> !dynamic.isEnabled())
            .describe("The radius drawn when not following the real reach"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 65, 10, 100, 5).suffix("%"));

    private float shown;
    private long lastFrame;

    public ReachIndicator() {
        super("ReachIndicator", "Your reach drawn as a soft ring on the ground around you");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    protected void onEnable() {
        shown = 0f;
    }

    private float currentReach() {
        if (dynamic.isEnabled() && mc.player != null) {
            return (float) mc.player.getBlockInteractionRange();
        }
        return reach.getFloat();
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1.0e9f);
        lastFrame = now;
        if (mc.player == null) {
            return;
        }
        float target = currentReach();
        shown += (target - shown) * (float) (1f - Math.exp(-dt * 14f));
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        double py = mc.player.getY() - 0.02;
        float a = opacity.getFloat() / 100f;
        WorldFx.glow(glow.isEnabled() ? 1.0f : 0f);
        float breath = 1f + 0.03f * (float) Math.sin(WorldFx.time() * 1.6f);
        float r = shown * breath;
        if (style.is("Disc")) {
            WorldFx.ground(false, WorldFx.DISC, px, py, pz, r * 2f, 0f, alpha(colorB(), a * 0.12f));
            WorldFx.ground(true, WorldFx.DISC, px, py, pz, r * 2f, 0f, alpha(colorA(), a * 0.2f));
        }
        int segments = style.is("Arc") ? 16 : 40;
        if (style.is("Arc")) {
            // only the front arc: from -60° to +60° around the look direction
            float yaw = (float) Math.toRadians(mc.player.getYaw());
            float half = (float) Math.toRadians(60f);
            WorldFx.band(false, WorldFx.LENS_RING, px, py, pz, r * 0.92f, py, r, segments,
                    t -> {
                        float ang = t * (float) Math.PI * 2f;
                        float d = ang - yaw;
                        d = MathHelper.wrapDegrees((float) Math.toDegrees(d));
                        if (Math.abs(d) > 60f) {
                            return 0;
                        }
                        float k = 1f - Math.abs(d) / 60f;
                        return alpha(gradient(t), a * k);
                    },
                    t -> alpha(colorB(), a * 0.4f));
        } else {
            WorldFx.band(false, WorldFx.LENS_RING, px, py, pz, r * 0.92f, py, r, segments,
                    t -> alpha(gradient(t), a), t -> alpha(colorB(), a * 0.4f));
        }
    }
}

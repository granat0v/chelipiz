package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;

/**
 * A faint grid of the chunk boundaries on the ground around you, so you can read exactly where one chunk ends and
 * the next begins - handy for building, redstone and anything that depends on chunk loading. The lines lie flat
 * on the ground at your feet and fade with distance.
 */
public final class ChunkGrid extends VisualModule {
    private static final int CHUNK = 16;

    private final ModeSetting style = add(new ModeSetting("Style", "Lines", "Lines", "Dots", "Edges")
            .describe("Lines: the boundaries. Dots: a dot at each corner. Edges: a soft glow along the boundaries"));
    private final BoolSetting glow = add(new BoolSetting("Glow", false));
    private final NumberSetting range = add(new NumberSetting("Range", 3, 1, 8, 1).suffix("чанка"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 50, 10, 100, 5).suffix("%"));

    public ChunkGrid() {
        super("ChunkGrid", "A faint grid of the chunk boundaries on the ground around you");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.player == null) {
            return;
        }
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        double py = mc.player.getY() - 0.02;
        int range = (int) this.range.getFloat();
        int cx = (int) Math.floor(px / CHUNK) * CHUNK;
        int cz = (int) Math.floor(pz / CHUNK) * CHUNK;
        float a = opacity.getFloat() / 100f;
        WorldFx.glow(glow.isEnabled() ? 0.8f : 0f);
        int c = alpha(colorA(), a);
        int cb = alpha(colorB(), a * 0.5f);
        for (int i = -range; i <= range; i++) {
            double x0 = cx + i * CHUNK;
            double z0 = cz + i * CHUNK;
            if (style.is("Dots")) {
                WorldFx.sphere3D(true, WorldFx.MOTE, x0, py + 0.05, z0, 0.12f, 8, 6,
                        new float[]{0.4f, 0.7f, 0.5f}, c);
            } else if (style.is("Edges")) {
                // a soft ground disc along each boundary, like a glowing seam
                WorldFx.ground(true, WorldFx.DISC, x0, py, pz, CHUNK * 2f, 0f, cb);
                WorldFx.ground(true, WorldFx.DISC, px, py, z0, CHUNK * 2f, 0f, cb);
            } else {
                if (Math.abs(x0 - px) < range * CHUNK) {
                    WorldFx.streak(false, WorldFx.STRIP, x0, py, cz - range * CHUNK,
                            x0, py, cz + range * CHUNK, 0.04f, c, cb);
                }
                if (Math.abs(z0 - pz) < range * CHUNK) {
                    WorldFx.streak(false, WorldFx.STRIP, cx - range * CHUNK, py, z0,
                            cx + range * CHUNK, py, z0, 0.04f, c, cb);
                }
            }
        }
    }
}

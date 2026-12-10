package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.block.BlockState;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;

/**
 * A glowing line from the player to the block the crosshair is on, with a marker at the end. Useful for reading
 * heights, distances and where a ray lands without wandering around. The line is drawn as a soft beam with a
 * pulsing head; through-walls and the marker style are yours to choose.
 */
public final class BlockTracer extends VisualModule {
    private final ModeSetting style = add(new ModeSetting("Style", "Beam", "Beam", "Ribbon", "Pillar", "Dot")
            .describe("Beam: a soft column of light. Ribbon: a flat tape. Pillar: a solid beam. Dot: only the marker"));
    private final BoolSetting throughWalls = add(new BoolSetting("Through walls", false));
    private final BoolSetting marker = add(new BoolSetting("Marker", true)
            .describe("A ring and a glow at the hit block"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 80, 10, 100, 5).suffix("%"));

    private boolean has;
    private float appear;
    private double sx, sy, sz;
    private double tx, ty, tz;
    private long lastFrame;

    public BlockTracer() {
        super("BlockTracer", "A glowing ray to the block your crosshair is on, with a marker");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    protected void onEnable() {
        has = false;
        appear = 0f;
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1.0e9f);
        lastFrame = now;
        boolean target = false;
        if (mc.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK
                && !mc.options.hudHidden && mc.player != null) {
            BlockPos pos = hit.getBlockPos();
            if (mc.world.getWorldBorder().contains(pos)) {
                BlockState state = mc.world.getBlockState(pos);
                if (!state.isAir()) {
                    VoxelShape shape = state.getOutlineShape(mc.world, pos);
                    if (!shape.isEmpty()) {
                        Box b = shape.getBoundingBox();
                        // the marker sits on the hit point of the block, the line starts at the player's eye
                        tx = hit.getPos().x;
                        ty = hit.getPos().y;
                        tz = hit.getPos().z;
                        sx = mc.player.getX();
                        sy = mc.player.getY() + mc.player.getStandingEyeHeight();
                        sz = mc.player.getZ();
                        target = true;
                    }
                }
            }
        }
        if (target) {
            if (!has) {
                has = true;
            }
        } else {
            has = false;
        }
        appear = Easing.clamp01(appear + (target ? dt : -dt) * 8f);
        if (!has || appear <= 0.001f) {
            return;
        }
        float a = Easing.outCubic(appear) * opacity.getFloat() / 100f;
        WorldFx.xray(throughWalls.isEnabled());
        WorldFx.glow(glow.isEnabled() ? 1.2f : 0f);
        int c = alpha(colorA(), a);
        switch (style.get()) {
            case "Ribbon" -> WorldFx.ribbon(false, WorldFx.STRIP,
                    new double[]{sx, sy, sz, tx, ty, tz}, 2, 0.05f, colorGradient(a));
            case "Pillar" -> {
                WorldFx.box(sx - 0.04, sy, sz - 0.04, tx + 0.04, ty + 0.04, tz + 0.04,
                        alpha(colorB(), a * 0.18f), c, 0.05f, false);
            }
            case "Dot" -> {
                // nothing here: only the marker is drawn
            }
            default -> WorldFx.streak(false, WorldFx.BEAM, sx, sy, sz, tx, ty, tz, 0.07f, c, alpha(colorB(), a * 0.5f));
        }
        if (marker.isEnabled()) {
            double pulse = 1f + 0.12f * (float) Math.sin(WorldFx.time() * 3f);
            float r = (float) (0.42f * pulse);
            WorldFx.band(false, WorldFx.LENS_RING, tx, ty + 0.02, tz, r * 0.82f, ty + 0.02, r, 24,
                    t -> alpha(colorA(), a), t -> alpha(colorB(), a * 0.5f));
            WorldFx.sphere3D(true, WorldFx.ORB, tx, ty + 0.02, tz, 0.11f, 12, 8,
                    new float[]{0.4f, 0.7f, 0.5f}, alpha(colorB(), a * 0.6f));
        }
    }

    private WorldFx.Gradient colorGradient(float a) {
        return t -> alpha(colorA(), a);
    }
}

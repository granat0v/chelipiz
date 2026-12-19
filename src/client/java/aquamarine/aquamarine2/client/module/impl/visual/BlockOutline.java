package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.Easing;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

/**
 * The frame around the block you look at, redrawn by a shader: every face draws its own border, so the edges meet
 * exactly in the corners (no overshooting lines, no seams). Plain edges with a soft fill, or animated faces: space,
 * aurora or hologram. The whole block or only the face you look at; optionally seen through other blocks. The box
 * glides from block to block and fades in and out instead of jumping.
 */
public final class BlockOutline extends VisualModule {
    private static BlockOutline instance;

    private final ModeSetting mode = add(new ModeSetting("Mode", "Both", "Both", "Outline", "Fill", "Space", "Aurora",
            "Hologram")
            .describe("Both / Outline / Fill: glowing edges and a soft fill. Space: a drifting nebula with stars. "
                    + "Aurora: curtains of light flow over the faces. Hologram: a grid with a scan line"));
    private final ModeSetting area = add(new ModeSetting("Area", "Block", "Block", "Face")
            .describe("Block: the whole block. Face: only the side you are looking at"));
    private final BoolSetting throughWalls = add(new BoolSetting("Through blocks", false)
            .describe("Draw the frame over blocks in front of it"));
    private final NumberSetting width = add(new NumberSetting("Line width", 2.5, 0.5, 6.0, 0.25).suffix("px")
            .visibleWhen(() -> !mode.is("Fill")));
    private final NumberSetting fillOpacity = add(new NumberSetting("Fill opacity", 22, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Both") || mode.is("Fill")));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 100, 10, 100, 1).suffix("%")
            .describe("How strong the outline line itself is"));
    private final BoolSetting glide = add(new BoolSetting("Glide", true)
            .describe("The frame slides between blocks"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));

    private final double[] box = new double[6];
    private final double[] goal = new double[6];
    private Direction side = Direction.UP;
    private float appear;
    private boolean has;
    private long lastFrame;

    public BlockOutline() {
        super("BlockOutline", "A smooth glowing frame around the block you look at");
        instance = this;
    }

    public static BlockOutline active() {
        BlockOutline self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    @Override
    public String getSuffix() {
        return mode.get();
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
                && !mc.options.hudHidden) {
            BlockPos pos = hit.getBlockPos();
            BlockState state = mc.world.getBlockState(pos);
            if (!state.isAir() && mc.world.getWorldBorder().contains(pos)) {
                VoxelShape shape = state.getOutlineShape(mc.world, pos);
                if (!shape.isEmpty()) {
                    Box b = shape.getBoundingBox();
                    double e = 0.002;
                    goal[0] = pos.getX() + b.minX - e;
                    goal[1] = pos.getY() + b.minY - e;
                    goal[2] = pos.getZ() + b.minZ - e;
                    goal[3] = pos.getX() + b.maxX + e;
                    goal[4] = pos.getY() + b.maxY + e;
                    goal[5] = pos.getZ() + b.maxZ + e;
                    side = hit.getSide();
                    target = true;
                }
            }
        }
        if (target) {
            if (!has || !glide.isEnabled() || appear <= 0.01f) {
                System.arraycopy(goal, 0, box, 0, 6);
                has = true;
            } else {
                float k = 1f - (float) Math.exp(-dt * 22f);
                for (int i = 0; i < 6; i++) {
                    box[i] += (goal[i] - box[i]) * k;
                }
            }
        }
        appear = Easing.clamp01(appear + (target ? dt : -dt) * 7f);
        if (!has || appear <= 0.001f) {
            return;
        }
        float a = Easing.outCubic(appear);
        double cx = (box[0] + box[3]) * 0.5;
        double cy = (box[1] + box[4]) * 0.5;
        double cz = (box[2] + box[5]) * 0.5;
        double dist = Math.max(0.5, WorldFx.distance(cx, cy, cz));
        // keep the line width in pixels roughly constant with distance
        float line = (float) (width.getFloat() * 0.0035 * dist);
        WorldFx.xray(throughWalls.isEnabled());
        int style = switch (mode.get()) {
            case "Space" -> WorldFx.EDGE_SPACE;
            case "Aurora" -> WorldFx.EDGE_AURORA;
            case "Hologram" -> WorldFx.EDGE_HOLO;
            default -> WorldFx.EDGE;
        };
        boolean plain = style == WorldFx.EDGE;
        int fill = plain && !mode.is("Outline") ? alpha(colorB(), fillOpacity.getFloat() / 100f * a) : 0;
        int edge = mode.is("Fill") ? 0 : alpha(colorA(), a * opacity.getFloat() / 100f);
        // the animated styles (space / aurora / hologram) flow their colour around like the other effects, so the
        // gradient travels and Rainbow actually rainbows; the plain edge keeps the static accent
        float phase = WorldFx.time() * 0.3f;
        // one bloom pass over the whole frame: soft light with no overlap seams at the corners
        WorldFx.glow(glow.isEnabled() ? 1.3f : 0f);
        if (area.is("Face")) {
            face(fill, edge, line, style, a, plain ? 0f : phase);
            return;
        }
        if (plain) {
            WorldFx.box(box[0], box[1], box[2], box[3], box[4], box[5], fill, edge, line, false);
        } else {
            WorldFx.edgeBox(box[0], box[1], box[2], box[3], box[4], box[5],
                    alpha(gradient(phase), a * opacity.getFloat() / 100f), line, style, false);
        }
    }

    /** Only the face you look at, lifted a hair off the block. {@code phase} is 0 for the plain edge. */
    private void face(int fill, int edge, float line, int style, float a, float phase) {
        double x0 = box[0];
        double y0 = box[1];
        double z0 = box[2];
        double x1 = box[3];
        double y1 = box[4];
        double z1 = box[5];
        double o = 0.002;
        double q0x, q0y, q0z, q1x, q1y, q1z, q2x, q2y, q2z, q3x, q3y, q3z;
        float w;
        float h;
        switch (side) {
            case DOWN -> {
                w = (float) (x1 - x0);
                h = (float) (z1 - z0);
                q0x = x0; q0y = y0 - o; q0z = z0;
                q1x = x1; q1y = y0 - o; q1z = z0;
                q2x = x1; q2y = y0 - o; q2z = z1;
                q3x = x0; q3y = y0 - o; q3z = z1;
            }
            case NORTH -> {
                w = (float) (x1 - x0);
                h = (float) (y1 - y0);
                q0x = x0; q0y = y0; q0z = z0 - o;
                q1x = x1; q1y = y0; q1z = z0 - o;
                q2x = x1; q2y = y1; q2z = z0 - o;
                q3x = x0; q3y = y1; q3z = z0 - o;
            }
            case SOUTH -> {
                w = (float) (x1 - x0);
                h = (float) (y1 - y0);
                q0x = x0; q0y = y0; q0z = z1 + o;
                q1x = x1; q1y = y0; q1z = z1 + o;
                q2x = x1; q2y = y1; q2z = z1 + o;
                q3x = x0; q3y = y1; q3z = z1 + o;
            }
            case WEST -> {
                w = (float) (z1 - z0);
                h = (float) (y1 - y0);
                q0x = x0 - o; q0y = y0; q0z = z0;
                q1x = x0 - o; q1y = y0; q1z = z1;
                q2x = x0 - o; q2y = y1; q2z = z1;
                q3x = x0 - o; q3y = y1; q3z = z0;
            }
            case EAST -> {
                w = (float) (z1 - z0);
                h = (float) (y1 - y0);
                q0x = x1 + o; q0y = y0; q0z = z0;
                q1x = x1 + o; q1y = y0; q1z = z1;
                q2x = x1 + o; q2y = y1; q2z = z1;
                q3x = x1 + o; q3y = y1; q3z = z0;
            }
            default -> {
                w = (float) (x1 - x0);
                h = (float) (z1 - z0);
                q0x = x0; q0y = y1 + o; q0z = z0;
                q1x = x1; q1y = y1 + o; q1z = z0;
                q2x = x1; q2y = y1 + o; q2z = z1;
                q3x = x0; q3y = y1 + o; q3z = z1;
            }
        }
        if (fill != 0) {
            WorldFx.quad(false, WorldFx.FILL, q0x, q0y, q0z, fill, q1x, q1y, q1z, fill, q2x, q2y, q2z, fill,
                    q3x, q3y, q3z, fill);
        }
        int c = style == WorldFx.EDGE ? edge : alpha(gradient(phase), a * opacity.getFloat() / 100f);
        if (c != 0) {
            WorldFx.edgeFace(false, style, c, line, w, h, q0x, q0y, q0z, q1x, q1y, q1z, q2x, q2y, q2z,
                    q3x, q3y, q3z);
        }
    }
}

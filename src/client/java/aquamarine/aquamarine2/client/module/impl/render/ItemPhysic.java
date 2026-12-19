package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.item.ItemPhysicState;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Dropped items obey physics: they tumble end over end while they fly (faster the faster they move), then settle
 * and lie flat on the ground like real objects, with a stable random turn instead of the vanilla bobbing spin.
 * Flat items lie on their face, blocks sit on one of their sides; a stack of flat items becomes a little pile.
 */
public final class ItemPhysic extends Module {
    private static ItemPhysic instance;

    private final NumberSetting size = add(new NumberSetting("Item size", 100, 40, 150, 1).suffix("%")
            .describe("Size of dropped items compared to vanilla"));
    private final NumberSetting spin = add(new NumberSetting("Flip speed", 100, 0, 300, 5).suffix("%")
            .describe("How fast items turn over while they fly"));
    private final NumberSetting settle = add(new NumberSetting("Settle speed", 100, 25, 300, 5).suffix("%")
            .describe("How quickly an item comes to rest after landing"));
    private final BoolSetting yawSpin = add(new BoolSetting("Spin in air", true)
            .describe("Also turns items around the vertical axis while they fly"));

    private static final class Phys {
        float pitch = 90f;
        float yaw;
        long last;
        boolean seen;
    }

    private final Map<ItemEntity, Phys> phys = new WeakHashMap<>();
    private net.minecraft.world.World lastWorld;

    public ItemPhysic() {
        super("ItemPhysic", "Dropped items tumble in the air and lie flat on the ground", Category.VISUALS);
        instance = this;
    }

    @Override
    protected void onDisable() {
        phys.clear();
        lastWorld = null;
    }

    public static void update(ItemEntity entity, ItemPhysicState state, float tickDelta) {
        ItemPhysic self = instance;
        if (self == null || !self.isEnabled()) {
            state.aquamarine$setPhysic(false, 0f, 0f, 1f);
            return;
        }
        net.minecraft.world.World w = entity.getEntityWorld();
        if (w != self.lastWorld) {
            self.phys.clear();
            self.lastWorld = w;
        }
        Phys p = self.phys.computeIfAbsent(entity, e -> new Phys());
        long now = System.nanoTime();
        float dt = p.last == 0L ? 0f : Math.min(0.1f, (now - p.last) / 1.0e9f);
        p.last = now;
        boolean flat = true;
        if (!p.seen) {
            p.seen = true;
            p.yaw = entity.uniqueOffset * 57.29578f;
            // items that spawned already lying stay lying; thrown ones start upright and fall over
            p.pitch = entity.isOnGround() ? 90f : 0f;
        }
        double vx = entity.getVelocity().x;
        double vy = entity.getVelocity().y;
        double vz = entity.getVelocity().z;
        float speed = (float) Math.sqrt(vx * vx + vy * vy + vz * vz);
        float spinK = self.spin.getFloat() / 100f;
        if (!entity.isOnGround() && !entity.isTouchingWater()) {
            // tumble: a base turn plus more with speed
            p.pitch += (220f + speed * 900f) * spinK * dt;
            if (self.yawSpin.isEnabled()) {
                p.yaw += (40f + speed * 160f) * spinK * dt;
            }
        } else {
            // settle on the nearest resting angle: face down (flat items) or a side (blocks share the same 90 grid)
            float step = 180f;
            float target = Math.round((p.pitch - 90f) / step) * step + 90f;
            float k = 1f - (float) Math.exp(-dt * 9f * self.settle.getFloat() / 100f);
            p.pitch += (target - p.pitch) * k;
            if (entity.isTouchingWater()) {
                // floating: gentle rocking
                p.pitch = target + (float) Math.sin(now / 6.0e8 + entity.uniqueOffset) * 8f;
            }
        }
        p.pitch %= 360f;
        state.aquamarine$setPhysic(flat, p.pitch, p.yaw, self.size.getFloat() / 100f);
    }

    /** Draws the item lying / tumbling. Returns false to let vanilla render it. */
    public static boolean render(ItemEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue,
                                 Random random) {
        if (state.itemRenderState.isEmpty()) {
            return true;
        }
        ItemPhysicState ps = (ItemPhysicState) state;
        Box box = state.itemRenderState.getModelBoundingBox();
        float scale = ps.aquamarine$scale();
        float cx = (float) ((box.minX + box.maxX) * 0.5);
        float cy = (float) ((box.minY + box.maxY) * 0.5);
        float cz = (float) ((box.minZ + box.maxZ) * 0.5);
        float hy = (float) (box.getLengthY() * 0.5);
        float hz = (float) (box.getLengthZ() * 0.5);
        boolean block = box.getLengthZ() > 0.0625 * 1.01;
        float pitch = ps.aquamarine$pitch();
        if (block) {
            // blocks rest on any side: bring the angle onto the 90 grid around their own centre
            pitch = pitch - 90f;
        }
        float rad = pitch * 0.017453292f;
        // height of the rotated box above the ground: exact for a box turned around X
        float lift = (Math.abs((float) Math.cos(rad)) * hy + Math.abs((float) Math.sin(rad)) * hz) * scale;
        int count = Math.max(1, state.renderedAmount);
        if (!block && count > 1) {
            // a pile of flat items is thicker
            lift += Math.abs((float) Math.sin(rad)) * (float) box.getLengthZ() * 1.5f * (count - 1) * 0.5f * scale;
        }
        matrices.push();
        matrices.translate(0f, lift + 0.005f, 0f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(ps.aquamarine$yaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        matrices.scale(scale, scale, scale);
        matrices.translate(-cx, -cy, -cz);
        ItemEntityRenderer.render(matrices, queue, state.light, state, random, box);
        matrices.pop();
        return true;
    }
}

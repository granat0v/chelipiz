package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.fxutil.Easing;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * The acted-out kill animations of {@link KillEffect}, played by the <b>real model</b> of the enemy: a snapshot of
 * its render state is taken at the moment of death (skin, second layer, armour, cape, held items) and drawn by the
 * game's own renderer every frame, with the joints of the model and the whole body posed by the animation
 * ({@code PosedModelMixin}, {@code PosedRendererMixin}, {@code PosedHeldItemMixin}):
 * <ul>
 *     <li><b>Harakiri</b>: the enemy takes its weapon (an iron sword if it held none), drops to its knees, raises the
 *     blade, turns it on itself and drives it in, doubles over, falls forward onto the ground and burns away into
 *     embers;</li>
 *     <li><b>Hologram</b>: a flickering, scanning hologram of the enemy rises out of the body, slowly turning, and is
 *     wiped away from the top;</li>
 *     <li><b>Crucify</b>: a wooden cross bursts out of the ground, the enemy is lifted onto it arms spread, hangs
 *     with its head dropped, and both sink back into the earth.</li>
 * </ul>
 * Angles are in the model's own space (y down, the front towards -z, radians); whole-body moves are in blocks.
 */
public final class KillPoses {
    public static final int HARAKIRI = 0;
    public static final int HOLOGRAM = 1;
    public static final int CRUCIFY = 2;

    static final float[] DURATION = {5.3f, 3.4f, 5.6f};
    /** One model pixel of a player, in blocks. */
    private static final float PX = 0.9375f / 16f;
    private static final float CROSS_BAR = 2.35f;
    private static final float PI = (float) Math.PI;

    private static final Map<EntityRenderState, Body> POSED = new IdentityHashMap<>();

    /** One acted-out kill. */
    public static final class Body {
        public final int type;
        public final LivingEntityRenderState state;
        public final double x;
        public final double y;
        public final double z;
        /** Body yaw, radians (forward = (-sin, cos)). */
        public final float yaw;
        public final float height;
        public final long start;
        final Arm weaponArm;
        final boolean player;

        // ---- the pose of this frame
        public float t;
        final float[] head = new float[3];
        final float[] rightArm = new float[3];
        final float[] leftArm = new float[3];
        final float[] rightLeg = new float[3];
        final float[] leftLeg = new float[3];
        /** The torso bending forward at the hips (model). */
        float lean;
        /** Whole body: sideways sway, sinking, falling forward around the hips, lifting, turning. */
        float sway;
        float drop;
        float fall;
        float pivotY;
        float pivotZ;
        float lift;
        float spin;
        /** The held blade turning about the fist (radians about the arm's x axis). */
        float itemTurn;
        /** 0..1 burnt away (Harakiri's end). */
        public float dissolve;
        /** Hologram: shown from the feet up to this height (0..1) and its opacity. */
        public float wipe = 1f;
        public float holoAlpha;

        boolean bled;
        final List<double[]> drops = new ArrayList<>();
        final List<double[]> embers = new ArrayList<>();
        final Random random;
        float[] cross;

        Body(int type, LivingEntity entity, LivingEntityRenderState state, long start, Arm weaponArm) {
            this.type = type;
            this.state = state;
            this.x = entity.getX();
            this.y = entity.getY();
            this.z = entity.getZ();
            this.yaw = (float) Math.toRadians(entity.bodyYaw);
            this.height = entity.getHeight();
            this.start = start;
            this.weaponArm = weaponArm;
            this.player = state instanceof PlayerEntityRenderState;
            this.random = new Random(start ^ entity.getId());
        }

        /** Drawn through our own pass (burning away, hologram) instead of straight into the frame. */
        public boolean masked() {
            return type == HOLOGRAM || dissolve > 0f;
        }

        /** How high the whole body is lifted this frame (blocks). */
        public float lift() {
            return lift;
        }

        /** Blocks per model pixel for this body. */
        float px() {
            return player ? PX : height / 32f;
        }
    }

    private KillPoses() {
    }

    /** The pose of a render state that belongs to an acted-out kill, or null (called from the model mixins). */
    public static Body posed(EntityRenderState state) {
        return POSED.isEmpty() ? null : POSED.get(state);
    }

    /** Takes a snapshot of the dying entity as the game would draw it; null when it cannot be drawn that way. */
    static Body create(int type, LivingEntity entity, long now) {
        MinecraftClient mc = MinecraftClient.getInstance();
        EntityRenderState snapshot;
        try {
            snapshot = mc.getEntityRenderDispatcher().getAndUpdateRenderState(entity, 1f);
        } catch (RuntimeException e) {
            return null;
        }
        if (!(snapshot instanceof LivingEntityRenderState state)) {
            return null;
        }
        clean(state, entity);
        Arm weaponArm = Arm.RIGHT;
        if (state instanceof ArmedEntityRenderState armed) {
            weaponArm = armed.mainArm;
            if (type == HARAKIRI) {
                weapon(armed, entity, mc);
            }
        }
        Body body = new Body(type, entity, state, now, weaponArm);
        if (type == CRUCIFY) {
            body.cross = crossVoxels();
        }
        POSED.put(state, body);
        pose(body, now);
        return body;
    }

    static void release(Body body) {
        POSED.remove(body.state);
    }

    static void releaseAll() {
        POSED.clear();
    }

    /** The body as it stood: no death tilt, no red flash, no name, no shadow, standing still. */
    private static void clean(LivingEntityRenderState s, LivingEntity entity) {
        s.deathTime = 0f;
        s.hurt = false;
        s.shaking = false;
        s.invisible = false;
        s.invisibleToPlayer = false;
        s.onFire = false;
        s.displayName = null;
        s.nameLabelPos = null;
        s.leashDatas = null;
        s.shadowPieces.clear();
        s.shadowRadius = 0f;
        s.outlineColor = 0;
        s.relativeHeadYaw = 0f;
        s.pitch = 0f;
        s.bodyYaw = entity.bodyYaw;
        s.limbSwingAmplitude = 0f;
        s.limbSwingAnimationProgress = 0f;
        s.pose = EntityPose.STANDING;
        s.sneaking = false;
        s.sleepingDirection = null;
        s.usingRiptide = false;
        if (s instanceof BipedEntityRenderState b) {
            b.isInSneakingPose = false;
            b.isGliding = false;
            b.isSwimming = false;
            b.hasVehicle = false;
            b.isUsingItem = false;
            b.leaningPitch = 0f;
            b.crossbowPullTime = 0f;
            b.itemUseTime = 0f;
        }
        if (s instanceof ArmedEntityRenderState a) {
            a.handSwingProgress = 0f;
        }
        if (s instanceof PlayerEntityRenderState p) {
            p.playerName = null;
            p.spectator = false;
            p.applyFlyingRotation = false;
            p.glidingTicks = 0f;
        }
    }

    /** Its own weapon in the main hand (an iron sword when it held none); the other hand is freed to grip the hilt. */
    private static void weapon(ArmedEntityRenderState armed, LivingEntity entity, MinecraftClient mc) {
        boolean right = armed.mainArm == Arm.RIGHT;
        ItemStack held = right ? armed.rightHandItem : armed.leftHandItem;
        String id = held == null || held.isEmpty() ? "" : Registries.ITEM.getId(held.getItem()).getPath();
        boolean blade = id.contains("sword") || id.endsWith("_axe") || id.contains("trident") || id.contains("spear")
                || id.contains("mace");
        if (!blade) {
            ItemStack sword = new ItemStack(Items.IRON_SWORD);
            ItemRenderState target = right ? armed.rightHandItemState : armed.leftHandItemState;
            mc.getItemModelManager().updateForLivingEntity(target, sword, right
                    ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND, entity);
            if (right) {
                armed.rightHandItem = sword;
            } else {
                armed.leftHandItem = sword;
            }
        }
        if (right) {
            armed.leftHandItemState.clear();
            armed.leftHandItem = ItemStack.EMPTY;
        } else {
            armed.rightHandItemState.clear();
            armed.rightHandItem = ItemStack.EMPTY;
        }
        armed.rightArmPose = BipedEntityModel.ArmPose.EMPTY;
        armed.leftArmPose = BipedEntityModel.ArmPose.EMPTY;
    }

    // ================================================================== the animation

    private static float ease(float t) {
        t = Easing.clamp01(t);
        return t * t * (3f - 2f * t);
    }

    private static void set(float[] a, float pitch, float yaw, float roll) {
        a[0] = pitch;
        a[1] = yaw;
        a[2] = roll;
    }

    /** Works out this frame's pose. */
    public static void pose(Body b, long now) {
        float t = KillEffect.debugPoseTime >= 0f ? KillEffect.debugPoseTime : (now - b.start) / 1000f;
        b.t = t;
        set(b.head, 0f, 0f, 0f);
        set(b.rightArm, 0f, 0f, 0f);
        set(b.leftArm, 0f, 0f, 0f);
        set(b.rightLeg, 0f, 0f, 0f);
        set(b.leftLeg, 0f, 0f, 0f);
        b.lean = 0f;
        b.sway = 0f;
        b.drop = 0f;
        b.fall = 0f;
        b.lift = 0f;
        b.spin = 0f;
        b.itemTurn = 0f;
        b.dissolve = 0f;
        b.wipe = 1f;
        b.holoAlpha = 0f;
        switch (b.type) {
            case HARAKIRI -> poseHarakiri(b, t);
            case HOLOGRAM -> poseHologram(b, t);
            default -> poseCrucify(b, t);
        }
    }

    private static void poseHarakiri(Body b, float t) {
        float px = b.px();
        float kneel = ease((t - 0.25f) / 0.75f);
        float raise = ease((t - 0.95f) / 0.6f);
        float prep = ease((t - 1.65f) / 0.55f);
        float thrust = Easing.outExpo(Easing.clamp01((t - 2.3f) / 0.12f));
        float bend = ease((t - 2.75f) / 0.7f);
        float fallT = Easing.clamp01((t - 3.5f) / 0.6f);
        float fallK = (float) Math.pow(fallT, 2.6);
        // a heavy body lands and settles with one small bounce
        float settle = t > 4.1f ? (float) Math.sin(Math.min(1f, (t - 4.1f) / 0.35f) * Math.PI) * 0.07f : 0f;
        b.dissolve = Easing.clamp01((t - 4.35f) / 0.9f);

        // a stagger before the knees give
        b.sway = (1f - kneel) * (float) Math.sin(t * 9f) * 0.05f * Math.min(1f, t / 0.25f);

        // on its knees: the legs fold back flat behind it and the hips come down to the ground
        b.drop = kneel * 10f * px;
        // the torso: upright, a jolt with the blow, then it doubles over
        float shudder = t > 2.42f && t < 3.1f ? (float) Math.sin(t * 70f) * 0.03f * (3.1f - t) / 0.68f : 0f;
        b.lean = 0.10f * thrust + 0.42f * bend + shudder;
        // falls forward over its knees (the hips stay put), never deeper than the ground
        b.fall = (1.47f - b.lean) * fallK - settle;
        b.pivotY = 12f * px;
        b.pivotZ = -0.04f;
        // legs stay flat on the ground whatever the body does
        float legs = 1.42f * kneel - b.fall;
        set(b.rightLeg, legs, 0.05f * kneel, 0.06f * kneel);
        set(b.leftLeg, legs, -0.05f * kneel, -0.06f * kneel);

        // arms: hanging -> the blade held out -> drawn back high -> driven into the belly
        float pitch = -0.12f + (-0.95f + 0.12f) * raise + (-1.75f + 0.95f) * prep + (-0.62f + 1.75f) * thrust;
        // both fists meet on the hilt in front of the body: an arm held forward turns in with its yaw, a hanging
        // one with its roll
        float inward = 0.5f * raise;
        float yawIn = inward * (float) Math.sin(-pitch);
        float rollIn = inward * (float) Math.cos(pitch);
        set(b.rightArm, pitch, -yawIn, -rollIn);
        set(b.leftArm, pitch, yawIn, rollIn);
        // the blade (an angle in the body's side view: 0 down, +pi/2 back into the body, -pi/2 ahead): held ahead,
        // turned on itself while held out, tip down over the belly when raised high, straight in with the blow
        float natural = pitch - PI / 2f;
        float blade = natural + (PI / 2f - natural) * ease((t - 0.95f) / 0.7f);
        blade += (0.3f - blade) * prep;
        blade += (PI / 2f - blade) * thrust;
        b.itemTurn = blade - natural;
        // looks at the blade, then the head drops
        set(b.head, -0.22f * raise * (1f - thrust) + 0.18f * thrust + 0.5f * bend, 0f, 0.12f * fallK);
    }

    private static void poseHologram(Body b, float t) {
        float spread = ease(t / 1.2f);
        set(b.rightArm, -0.1f * spread, 0f, 0.38f * spread);
        set(b.leftArm, -0.1f * spread, 0f, -0.38f * spread);
        set(b.rightLeg, 0f, 0f, 0.06f * spread);
        set(b.leftLeg, 0f, 0f, -0.06f * spread);
        set(b.head, -0.22f * spread, 0f, 0f);
        b.lift = Easing.outCubic(Easing.clamp01(t / 2.6f)) * 1.7f + (float) Math.sin(t * 2.4f) * 0.03f;
        b.spin = t * 0.7f;
        float appear = Easing.clamp01(t / 0.3f);
        float flicker = 0.88f + 0.12f * (float) (Math.sin(t * 41.0) * Math.sin(t * 13.0));
        b.holoAlpha = appear * flicker;
        b.wipe = 1f - Easing.clamp01((t - 2.6f) / 0.8f);
    }

    private static void poseCrucify(Body b, float t) {
        float px = b.px();
        float up = ease((t - 0.2f) / 0.55f);
        float droop = ease((t - 0.9f) / 0.8f);
        float sink = ease((t - 4.4f) / 1.0f);
        // arms along the bar, a little above level as the weight hangs from the wrists
        float arms = PI / 2f * up + 0.1f * droop;
        set(b.rightArm, -0.04f * up, 0f, arms);
        set(b.leftArm, -0.04f * up, 0f, -arms);
        // legs together, feet crossed
        set(b.rightLeg, 0.06f * up, 0.08f * up, 0.045f * up);
        set(b.leftLeg, 0.06f * up, -0.08f * up, -0.045f * up);
        // the head drops to one side
        set(b.head, 0.55f * droop, 0f, 0.24f * droop);
        b.lean = 0.08f * droop;
        b.sway = (float) Math.sin(t * 1.3f) * 0.025f * droop;
        float shoulder = 22f * px;
        b.lift = (CROSS_BAR - shoulder) * up + crossRise(t) * up - 3.6f * sink - 0.04f * droop;
    }

    /** The cross bursting out of the ground (offset of its foot, blocks; 0 = standing on the ground). */
    private static float crossRise(float t) {
        float c = Easing.clamp01(t / 0.45f);
        float back = 1.70158f * 1.3f;
        float u = c - 1f;
        float rise = 1f + (back + 1f) * u * u * u + back * u * u;
        return -3.4f * (1f - rise);
    }

    // ================================================================== applied by the mixins

    /** The joints (after the vanilla angles were set). */
    public static void applyModel(BipedEntityModel<?> m, Body b) {
        joint(m.head, b.head);
        m.body.resetTransform();
        joint(m.rightArm, b.rightArm);
        joint(m.leftArm, b.leftArm);
        joint(m.rightLeg, b.rightLeg);
        joint(m.leftLeg, b.leftLeg);
        if (b.lean != 0f) {
            hip(m.head, b.lean);
            hip(m.body, b.lean);
            hip(m.rightArm, b.lean);
            hip(m.leftArm, b.lean);
        }
    }

    private static void joint(ModelPart part, float[] a) {
        part.resetTransform();
        part.pitch = a[0];
        part.yaw = a[1];
        part.roll = a[2];
    }

    /** Turns a part of the upper body around the hips (the torso bending), not around its own pivot. */
    private static void hip(ModelPart part, float a) {
        float cos = (float) Math.cos(a);
        float sin = (float) Math.sin(a);
        float dy = part.originY - 12f;
        float dz = part.originZ;
        part.originY = 12f + dy * cos - dz * sin;
        part.originZ = dy * sin + dz * cos;
        part.pitch += a;
    }

    /** The whole body, right after the renderer turned it to its yaw (blocks; up +y, the front towards -z). */
    public static void applyBody(MatrixStack matrices, Body b) {
        if (b.spin != 0f) {
            matrices.multiply(RotationAxis.POSITIVE_Y.rotation(b.spin));
        }
        if (b.lift != 0f || b.drop != 0f) {
            matrices.translate(0f, b.lift - b.drop, 0f);
        }
        if (b.sway != 0f) {
            matrices.multiply(RotationAxis.POSITIVE_Z.rotation(b.sway));
        }
        if (b.fall != 0f) {
            matrices.translate(0f, b.pivotY, b.pivotZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotation(-b.fall));
            matrices.translate(0f, -b.pivotY, -b.pivotZ);
        }
    }

    /** The held blade, in the arm's frame: turned about the fist. */
    public static void applyItem(MatrixStack matrices, Body b, Arm arm) {
        if (b.itemTurn == 0f || arm != b.weaponArm) {
            return;
        }
        float hx = (arm == Arm.LEFT ? 1f : -1f) / 16f;
        matrices.translate(hx, 0.625f, -0.125f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotation(b.itemTurn));
        matrices.translate(-hx, -0.625f, 0.125f);
    }

    // ================================================================== what is drawn around the body (WorldFx)

    /** Blood, embers, the cross, the projector; false when the kill is over. */
    static boolean render(KillEffect fx, Body b, long now, float dt) {
        pose(b, now);
        if (b.t >= DURATION[b.type] && (KillEffect.debugPoseTime < 0f || KillEffect.debugPoseTime >= 9f)) {
            return false;
        }
        float t = b.t;
        float fwdX = -(float) Math.sin(b.yaw);
        float fwdZ = (float) Math.cos(b.yaw);
        switch (b.type) {
            case HARAKIRI -> {
                float px = b.px();
                if (!b.bled && t > 2.38f) {
                    b.bled = true;
                    double bx = b.x + fwdX * 0.2;
                    double by = b.y + 14f * px - b.drop;
                    double bz = b.z + fwdZ * 0.2;
                    for (int i = 0; i < 16; i++) {
                        double a = b.random.nextDouble() * Math.PI * 2;
                        double sp = 0.4 + b.random.nextDouble() * 0.7;
                        b.drops.add(new double[]{bx, by, bz, Math.cos(a) * sp * 0.6 + fwdX * 0.9,
                                0.6 + b.random.nextDouble() * 1.1, Math.sin(a) * sp * 0.6 + fwdZ * 0.9, 0.0});
                    }
                }
                drawDrops(b, dt);
                embers(b, dt, fwdX, fwdZ);
            }
            case HOLOGRAM -> {
                float a = b.holoAlpha * (1f - Easing.clamp01((t - 2.8f) / 0.6f));
                int beam = fx.gradient(0.3f);
                WorldFx.ground(true, WorldFx.RING, b.x, b.y + 0.03, b.z, 1.6f + 0.2f * (float) Math.sin(t * 6f), t,
                        KillEffect.alphaOf(beam, 0.7f * a));
                WorldFx.streak(true, WorldFx.BEAM, b.x, b.y, b.z, b.x, b.y + b.lift + 1.0, b.z, 0.9f,
                        KillEffect.alphaOf(beam, 0.35f * a), KillEffect.alphaOf(beam, 0f));
            }
            default -> drawCross(b, t);
        }
        return true;
    }

    /** Burning away: embers rise from where the body is burning (it lies forward, the head burns first). */
    private static void embers(Body b, float dt, float fwdX, float fwdZ) {
        if (b.dissolve > 0f && b.dissolve < 0.95f) {
            int n = Math.round(dt * 160f);
            for (int i = 0; i < n; i++) {
                // along the body lying on the ground: hips at 0, head at ~1.45 blocks ahead
                float along = Math.max(0f, 1f - b.dissolve - 0.15f + b.random.nextFloat() * 0.3f) * 1.45f;
                double side = (b.random.nextDouble() - 0.5) * 0.5;
                double ex = b.x + fwdX * along - fwdZ * side;
                double ez = b.z + fwdZ * along + fwdX * side;
                double ey = b.y + 0.08 + b.random.nextDouble() * 0.25;
                b.embers.add(new double[]{ex, ey, ez, (b.random.nextDouble() - 0.5) * 0.3,
                        0.5 + b.random.nextDouble() * 0.9, (b.random.nextDouble() - 0.5) * 0.3, 0.0,
                        0.7 + b.random.nextDouble() * 0.9});
            }
        }
        if (b.embers.isEmpty()) {
            return;
        }
        b.embers.removeIf(e -> e[6] > e[7]);
        for (double[] e : b.embers) {
            e[6] += dt;
            // hot air: they rise, slow down and drift
            e[4] = e[4] * (1.0 - dt * 0.8) + dt * 0.2;
            e[0] += e[3] * dt + Math.sin(e[6] * 5.0 + e[7] * 9.0) * 0.12 * dt;
            e[1] += e[4] * dt;
            e[2] += e[5] * dt;
            float k = (float) (e[6] / e[7]);
            float a = (k < 0.15f ? k / 0.15f : 1f) * (1f - k);
            int colour = aquamarine.aquamarine2.client.fxutil.ColorUtil.lerp(0xFFFFD58A, 0xFFFF5A1F, k);
            WorldFx.billboard(true, WorldFx.EMBER, e[0], e[1], e[2], 0.06f * (1f - 0.5f * k), (float) e[7] * 7f,
                    KillEffect.alphaOf(colour, a));
        }
    }

    private static float hash(int n) {
        n = (n << 13) ^ n;
        return ((n * (n * n * 15731 + 789221) + 1376312589) & 0x7FFFFFFF) / 2147483647f;
    }

    private static void drawDrops(Body b, float dt) {
        if (b.drops.isEmpty()) {
            return;
        }
        for (double[] d : b.drops) {
            d[6] += dt;
            d[4] -= 9.0 * dt;
            d[0] += d[3] * dt;
            d[1] += d[4] * dt;
            d[2] += d[5] * dt;
            if (d[1] < b.y + 0.02) {
                d[1] = b.y + 0.02;
                d[3] = 0;
                d[4] = 0;
                d[5] = 0;
            }
            float a = 1f - Easing.clamp01(((float) d[6] - 1.6f) / 0.8f);
            if (a > 0.01f) {
                WorldFx.billboard(false, WorldFx.DROP, d[0], d[1], d[2], 0.06f, 0f,
                        (Math.round(a * 230f) << 24) | 0x7A0E12);
            }
        }
    }

    // ------------------------------------------------------------------ the cross

    /** Voxels of the cross in its own space (blocks): x, y, z, colour bits; foot at 0. */
    private static float[] crossVoxels() {
        List<float[]> list = new ArrayList<>();
        float cell = 0.1f;
        // the upright: 0.3 x 3.2 x 0.3, the bar: 2.0 x 0.3 x 0.3 at CROSS_BAR
        addBeam(list, -0.15f, 0f, -0.15f, 3, 32, 3, cell, true);
        addBeam(list, -1.0f, CROSS_BAR - 0.15f, -0.15f, 20, 3, 3, cell, false);
        float[] out = new float[list.size() * 4];
        for (int i = 0; i < list.size(); i++) {
            System.arraycopy(list.get(i), 0, out, i * 4, 4);
        }
        return out;
    }

    private static void addBeam(List<float[]> list, float x0, float y0, float z0, int nx, int ny, int nz, float cell,
                                boolean vertical) {
        for (int i = 0; i < nx; i++) {
            for (int j = 0; j < ny; j++) {
                for (int k = 0; k < nz; k++) {
                    if (i != 0 && j != 0 && k != 0 && i != nx - 1 && j != ny - 1 && k != nz - 1) {
                        continue;
                    }
                    float px = x0 + (i + 0.5f) * cell;
                    float py = y0 + (j + 0.5f) * cell;
                    float pz = z0 + (k + 0.5f) * cell;
                    // where the bar crosses the upright there is only one beam
                    if (!vertical && Math.abs(px) < 0.15f) {
                        continue;
                    }
                    // oak: grain along the beam, darker knots, a little noise per pixel
                    int along = vertical ? j : i;
                    int across = vertical ? i + k * 3 : j + k * 3;
                    float grain = 0.88f + 0.12f * (float) Math.sin(across * 2.3f + along * 0.15f + hash(across) * 3f);
                    float knot = hash(along * 31 + across) > 0.965f ? 0.72f : 1f;
                    float noise = 0.92f + 0.08f * hash(i * 977 + j * 131 + k * 17 + (vertical ? 0 : 5000));
                    float v = grain * knot * noise;
                    int r = Math.min(255, Math.round(0x9C * v));
                    int g = Math.min(255, Math.round(0x7A * v));
                    int b = Math.min(255, Math.round(0x4A * v));
                    int c = 0xFF000000 | r << 16 | g << 8 | b;
                    list.add(new float[]{px, py, pz, Float.intBitsToFloat(c)});
                }
            }
        }
    }


    private static void drawCross(Body b, float t) {
        float[] v = b.cross;
        if (v == null) {
            return;
        }
        float sink = ease((t - 4.4f) / 1.0f);
        double foot = crossRise(t) - 3.6 * sink;
        // behind the body: past its back (2 model pixels) and half the beam
        float back = -(2f * b.px() + 0.17f);
        float c = (float) Math.cos(b.yaw);
        float s = (float) Math.sin(b.yaw);
        float half = 0.05f;
        WorldFx.opaque(true);
        for (int i = 0; i < v.length; i += 4) {
            float lx = v[i];
            float ly = v[i + 1];
            float lz = v[i + 2] + back;
            double wx = b.x + lx * c - lz * s;
            double wz = b.z + lx * s + lz * c;
            double wy = b.y + foot + ly;
            if (wy < b.y - 0.05) {
                // still under the ground
                continue;
            }
            WorldFx.cubeAxes(wx, wy, wz, half, half, half, c, 0f, s, 0f, 1f, 0f, -s, 0f, c,
                    Float.floatToRawIntBits(v[i + 3]), null);
        }
        // ropes around the wrists once the body hangs
        float up = ease((t - 0.2f) / 0.55f);
        if (up > 0.5f && sink < 0.95f) {
            for (int side = -1; side <= 1; side += 2) {
                float wristX = side * 13.5f * b.px();
                double ry = b.y + foot + CROSS_BAR;
                double rx = b.x + wristX * c - (back + 0.02f) * s;
                double rz = b.z + wristX * s + (back + 0.02f) * c;
                WorldFx.cubeAxes(rx, ry, rz, 0.06f, 0.17f, 0.21f, c, 0f, s, 0f, 1f, 0f, -s, 0f, c, 0xFF6E5A3A, null);
            }
        }
        WorldFx.opaque(false);
        // earth thrown up as it bursts out and as it sinks back
        float dust = t < 0.6f ? 1f - t / 0.6f : (t > 4.4f && t < 5.2f ? 0.6f : 0f);
        if (dust > 0f) {
            for (int k = 0; k < 6; k++) {
                double a = k * 1.047 + t * 2.0;
                double r = 0.3 + (t % 0.6) * 1.4;
                WorldFx.billboard(false, WorldFx.SMOKE, b.x + Math.cos(a) * r, b.y + 0.15 + (t % 0.6) * 0.5,
                        b.z + Math.sin(a) * r, 0.5f, (float) a, (Math.round(dust * 150f) << 24) | 0x6B5236);
            }
        }
    }
}

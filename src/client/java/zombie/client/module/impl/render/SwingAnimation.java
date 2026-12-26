package zombie.client.module.impl.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AttackAura;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;
import zombie.client.render.font.Icons;

/**
 * Custom first-person attack/swing animations with 16 handcrafted modes, smooth curve blending,
 * configurable speed (via {@code LivingEntity.getHandSwingDuration}), power, tilt, impact scale,
 * multi-spins and classic 1.8 sword-block stance.
 */
public final class SwingAnimation extends Module {
    public static final String MODE_SMOOTH = "Smooth";
    public static final String MODE_SELF = "Self";
    public static final String MODE_GLIDE = "Glide";
    public static final String MODE_SWIPE = "Swipe";
    public static final String MODE_SWIPE_BACK = "Swipe Back";
    public static final String MODE_SPIN = "Spin";
    public static final String MODE_SPIN_Y = "Spin Y";
    public static final String MODE_STAB = "Stab";
    public static final String MODE_PUNCH = "Punch";
    public static final String MODE_BLOCK_18 = "Block 1.8";
    public static final String MODE_BLOCK_17 = "Block 1.7";
    public static final String MODE_DOWN = "Down";
    public static final String MODE_TWIST = "Twist";
    public static final String MODE_FLIP = "Flip";
    public static final String MODE_WAVE = "Wave";
    public static final String MODE_VANILLA = "Vanilla";

    private static SwingAnimation instance;

    private final ModeSetting mode = add(new ModeSetting("Swing mode", MODE_SMOOTH,
            MODE_SMOOTH, MODE_SELF, MODE_GLIDE, MODE_SWIPE, MODE_SWIPE_BACK,
            MODE_SPIN, MODE_SPIN_Y, MODE_STAB, MODE_PUNCH,
            MODE_BLOCK_18, MODE_BLOCK_17, MODE_DOWN, MODE_TWIST, MODE_FLIP, MODE_WAVE, MODE_VANILLA)
            .describe("First-person swing animation style"));
    private final ModeSetting hands = add(new ModeSetting("Swing hands", "Both hands",
            "Both hands", "Main hand", "Off hand")
            .describe("Which hands use the custom swing animation"));
    private final NumberSetting speed = add(new NumberSetting("Swing speed", 1.0, 0.2, 3.0, 0.05).suffix("x")
            .describe("Controls swing animation duration (higher = faster)"));
    private final NumberSetting power = add(new NumberSetting("Swing power", 100, 20, 200, 5).suffix("%")
            .describe("Scales the travel distance and rotation angle of the swing"));
    private final NumberSetting smoothness = add(new NumberSetting("Smoothness", 35, 0, 100, 5).suffix("%")
            .describe("Blends the swing curve into a softer ease-in-out motion"));
    private final NumberSetting spins = add(new NumberSetting("Spins", 1, 1, 3, 1)
            .describe("Number of full rotations per swing")
            .visibleWhen(() -> mode.is(MODE_SPIN) || mode.is(MODE_SPIN_Y) || mode.is(MODE_FLIP)));
    private final NumberSetting swingScale = add(new NumberSetting("Swing scale", 1.0, 0.7, 1.35, 0.02).suffix("x")
            .describe("Dynamic scale pulse at the peak of the swing"));
    private final NumberSetting tiltX = add(new NumberSetting("Tilt X", 0, -90, 90, 1).suffix("°"));
    private final NumberSetting tiltY = add(new NumberSetting("Tilt Y", 0, -90, 90, 1).suffix("°"));
    private final NumberSetting tiltZ = add(new NumberSetting("Tilt Z", 0, -90, 90, 1).suffix("°"));
    private final NumberSetting offX = add(new NumberSetting("Swing X", 0.0, -0.5, 0.5, 0.02));
    private final NumberSetting offY = add(new NumberSetting("Swing Y", 0.0, -0.5, 0.5, 0.02));
    private final NumberSetting offZ = add(new NumberSetting("Swing Z", 0.0, -0.5, 0.5, 0.02));
    private final BoolSetting swordBlock = add(new BoolSetting("Sword block", false)
            .describe("Tilts held swords into the classic 1.8 guard stance"));
    private final ModeSetting blockMode = add(new ModeSetting("Block mode", "While RMB", "While RMB", "Always")
            .visibleWhen(swordBlock::isEnabled));
    private final BoolSetting auraOnly = add(new BoolSetting("Aura only", false)
            .describe("Only plays custom swing when AttackAura has a target or attack key is held"));
    private final BoolSetting onlyWeapons = add(new BoolSetting("Only weapons", false)
            .describe("Limits custom swings to swords, axes, trident and mace"));
    private final BoolSetting noEquipDip = add(new BoolSetting("No equip dip", false)
            .describe("Removes the downward item dip when swapping slots or hitting"));
    @SuppressWarnings("unused")
    private final ActionSetting resetBtn = add(new ActionSetting("Reset swing", Icons.REFRESH, this::resetAll)
            .describe("Restores all SwingAnimation settings to defaults"));

    public SwingAnimation() {
        super("SwingAnimation", "Custom first-person swing animations with 16 styles, speed, tilt and sword block",
                Category.VISUALS);
        instance = this;
    }

    public static SwingAnimation active() {
        SwingAnimation self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    public static boolean noEquipDip() {
        SwingAnimation self = active();
        return self != null && self.noEquipDip.isEnabled();
    }

    public static int adjustDuration(int vanillaTicks) {
        SwingAnimation self = active();
        if (self == null) {
            return vanillaTicks;
        }
        float sp = Math.max(0.2f, self.speed.getFloat());
        if (Math.abs(sp - 1f) < 0.01f) {
            return vanillaTicks;
        }
        return Math.max(1, Math.min(40, Math.round(vanillaTicks / sp)));
    }

    public static boolean handles(Hand hand, Arm arm, ItemStack stack) {
        SwingAnimation self = active();
        if (self == null) {
            return false;
        }
        if (self.hands.is("Main hand") && hand != Hand.MAIN_HAND) {
            return false;
        }
        if (self.hands.is("Off hand") && hand != Hand.OFF_HAND) {
            return false;
        }
        if (self.auraOnly.isEnabled()) {
            MinecraftClient mc = MinecraftClient.getInstance();
            boolean attacking = AttackAura.currentTarget() != null
                    || (mc.options != null && mc.options.attackKey.isPressed());
            if (!attacking) {
                return false;
            }
        }
        if (self.onlyWeapons.isEnabled() && !isWeapon(stack)) {
            return false;
        }
        return true;
    }

    private static boolean isWeapon(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (stack.isIn(ItemTags.SWORDS) || stack.isOf(Items.TRIDENT) || stack.isOf(Items.MACE)) {
            return true;
        }
        String path = net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getPath();
        return path.endsWith("_axe");
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    private void resetAll() {
        for (Setting<?> s : getSettings()) {
            if (s != resetBtn) {
                s.reset();
            }
        }
    }

    private boolean isDefaultVanilla() {
        return mode.is(MODE_VANILLA)
                && Math.abs(power.getFloat() - 100f) < 0.5f
                && Math.abs(smoothness.getFloat()) < 0.5f
                && Math.abs(swingScale.getFloat() - 1f) < 0.005f
                && Math.abs(tiltX.getFloat()) < 0.5f
                && Math.abs(tiltY.getFloat()) < 0.5f
                && Math.abs(tiltZ.getFloat()) < 0.5f
                && Math.abs(offX.getFloat()) < 0.005f
                && Math.abs(offY.getFloat()) < 0.005f
                && Math.abs(offZ.getFloat()) < 0.005f;
    }

    /** Optional classic 1.8 tilted sword guard stance applied after equip offset when not actively using item. */
    public static void applyIdleBlock(MatrixStack matrices, Hand hand, Arm arm, ItemStack stack, boolean activeUse) {
        SwingAnimation self = active();
        if (self == null || !self.swordBlock.isEnabled() || activeUse || hand != Hand.MAIN_HAND) {
            return;
        }
        if (stack == null || !stack.isIn(ItemTags.SWORDS)) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (self.blockMode.is("While RMB") && (mc.options == null || !mc.options.useKey.isPressed())) {
            return;
        }
        int dir = arm == Arm.RIGHT ? 1 : -1;
        matrices.translate(dir * -0.09f, 0.08f, 0.04f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * 30.0f));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-62.0f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * 60.0f));
    }

    /** Replaces {@code HeldItemRenderer.swingArm}. Returns true when vanilla should be cancelled. */
    public static boolean applySwing(MatrixStack matrices, Hand hand, int armX, Arm arm,
                                     float swingProgress, ItemStack stack) {
        SwingAnimation self = active();
        if (self == null || !handles(hand, arm, stack) || self.isDefaultVanilla()) {
            return false;
        }
        float raw = MathHelper.clamp(swingProgress, 0f, 1f);
        float p = self.blendSmooth(raw);
        float dir = armX;
        float k = self.power.getFloat() / 100f;
        float sinP = MathHelper.sin(p * (float) Math.PI);
        float sinSqrt = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
        float sinSqrt2 = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI * 2f);
        float sinSq = MathHelper.sin(p * p * (float) Math.PI);
        int spinCount = Math.max(1, self.spins.getInt());

        // User dynamic offset + tilt (ramps smoothly with the swing envelope so resting pose is untouched)
        if (sinP > 1e-4f) {
            matrices.translate(
                    dir * self.offX.getFloat() * sinP,
                    self.offY.getFloat() * sinP,
                    self.offZ.getFloat() * sinP);
            float tx = self.tiltX.getFloat() * sinP;
            float ty = self.tiltY.getFloat() * sinP;
            float tz = self.tiltZ.getFloat() * sinP;
            if (Math.abs(ty) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * ty));
            if (Math.abs(tx) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(tx));
            if (Math.abs(tz) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * tz));
        }

        // Dynamic impact scale pulse
        float scTarget = self.swingScale.getFloat();
        if (Math.abs(scTarget - 1f) > 0.005f && sinP > 1e-4f) {
            float sc = 1f + (scTarget - 1f) * sinP;
            matrices.scale(sc, sc, sc);
        }

        switch (self.mode.get()) {
            case MODE_VANILLA -> applyVanilla(matrices, dir, sinP, sinSqrt, sinSqrt2, sinSq, k);
            case MODE_SMOOTH -> {
                float e = MathHelper.sin(p * (float) Math.PI);
                matrices.translate(dir * (-0.18f * e * k), 0.14f * e * k, -0.14f * e * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (45f - 28f * e * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-16f * e * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-74f * e * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -45f));
            }
            case MODE_SELF -> {
                matrices.translate(dir * (-0.28f * sinSqrt * k), 0.12f * sinSqrt2 * k, -0.22f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (76f - 24f * sinSq * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-18f * sinSqrt * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-84f * sinSqrt * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -45f));
            }
            case MODE_GLIDE -> {
                float ease = (float) Math.sin(p * Math.PI);
                matrices.translate(dir * (-0.36f * ease * k), 0.06f * MathHelper.sin(p * (float) Math.PI * 2f) * k, -0.10f * ease * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (42f + 16f * ease * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-38f * ease * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-68f * ease * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -42f));
            }
            case MODE_SWIPE -> {
                float s = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
                matrices.translate(dir * (-0.42f * s * k), 0.10f * sinP * k, -0.16f * s * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (60f - 58f * s * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-45f * s * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-78f * s * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -55f));
            }
            case MODE_SWIPE_BACK -> {
                float s = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
                matrices.translate(dir * (0.20f * s * k), -0.06f * sinP * k, -0.16f * s * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (-30f + 70f * s * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (38f * s * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-72f * s * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * 25f));
            }
            case MODE_SPIN -> {
                float spinAngle = p * 360f * spinCount * k;
                matrices.translate(0f, 0.08f * sinP * k, -0.10f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-spinAngle));
            }
            case MODE_SPIN_Y -> {
                float spinAngle = p * 360f * spinCount * k;
                matrices.translate(0f, 0.06f * sinP * k, -0.12f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * spinAngle));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-26f * sinP * k));
            }
            case MODE_STAB -> {
                float lunge = MathHelper.sin(p * (float) Math.PI);
                float snap = (float) Math.pow(lunge, 0.72);
                matrices.translate(dir * (-0.12f * snap * k), 0.14f * snap * k, -0.52f * snap * k);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-88f * snap * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (20f * snap * k)));
            }
            case MODE_PUNCH -> {
                float punch = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
                matrices.translate(dir * (-0.22f * punch * k), 0.18f * sinP * k, -0.34f * punch * k);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-54f * punch * k));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-24f * punch * k)));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (36f * punch * k)));
            }
            case MODE_BLOCK_18 -> {
                // Classic 1.8 guard hit: tilted sword facing diagonally with crisp downward slash
                matrices.translate(dir * -0.10f, 0.06f, 0.02f);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * 32f));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-78f * sinSqrt * k * 0.65f - 18f * (1f - (1f - sinP) * 0.4f)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-26f * sinSqrt * k)));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (48f - 48f * sinSq * k * 0.55f)));
            }
            case MODE_BLOCK_17 -> {
                // Subtle classic 1.7 tilted slash keeping the weapon crisp and upright
                matrices.translate(dir * (-0.16f * sinSqrt * k), 0.08f * sinP * k, -0.14f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (45f - 20f * sinSq * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-14f * sinSqrt * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-62f * sinSqrt * k));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -45f));
            }
            case MODE_DOWN -> {
                // Ultra-clean PvP downward chop: minimal center obstruction
                float d = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
                matrices.translate(dir * (-0.06f * d * k), -0.22f * d * k, -0.16f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-68f * d * k));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-10f * d * k)));
            }
            case MODE_TWIST -> {
                float tw = MathHelper.sin(p * (float) Math.PI);
                matrices.translate(dir * (-0.22f * tw * k), 0.14f * tw * k, -0.20f * tw * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (55f - 95f * tw * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-72f * tw * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-88f * tw * k));
            }
            case MODE_FLIP -> {
                float flip = p * 360f * spinCount * k;
                matrices.translate(dir * (-0.08f * sinP * k), 0.20f * sinP * k, -0.12f * sinP * k);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-flip));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (28f * sinP * k)));
            }
            case MODE_WAVE -> {
                float w1 = MathHelper.sin(p * (float) Math.PI * 2f);
                float w2 = MathHelper.sin(p * (float) Math.PI);
                matrices.translate(dir * (-0.24f * w2 * k + 0.08f * w1 * k), 0.14f * w1 * k, -0.14f * w2 * k);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (38f * w1 * k)));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * (-28f * w1 * k)));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-62f * w2 * k));
            }
            default -> applyVanilla(matrices, dir, sinP, sinSqrt, sinSqrt2, sinSq, k);
        }
        return true;
    }

    /** Replaces {@code HeldItemRenderer.applySwingOffset} when called directly (e.g. bare arm swing). */
    public static boolean applyArmSwing(MatrixStack matrices, Hand hand, Arm arm,
                                        float swingProgress, ItemStack stack) {
        SwingAnimation self = active();
        if (self == null || !handles(hand, arm, stack) || self.isDefaultVanilla()) {
            return false;
        }
        int armX = arm == Arm.RIGHT ? 1 : -1;
        float p = self.blendSmooth(MathHelper.clamp(swingProgress, 0f, 1f));
        float k = self.power.getFloat() / 100f;
        float sinSq = MathHelper.sin(p * p * (float) Math.PI);
        float sinSqrt = MathHelper.sin(MathHelper.sqrt(p) * (float) Math.PI);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(armX * (45f + sinSq * -20f * k)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(armX * sinSqrt * -20f * k));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(sinSqrt * -80f * k));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(armX * -45f));
        return true;
    }

    private static void applyVanilla(MatrixStack matrices, float dir, float sinP, float sinSqrt,
                                     float sinSqrt2, float sinSq, float k) {
        matrices.translate(dir * (-0.4f * sinSqrt * k), 0.2f * sinSqrt2 * k, -0.2f * sinP * k);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * (45f + sinSq * -20f * k)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * sinSqrt * -20f * k));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(sinSqrt * -80f * k));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * -45f));
    }

    private float blendSmooth(float raw) {
        float sm = smoothness.getFloat() / 100f;
        if (sm <= 0.01f) {
            return raw;
        }
        // Smoothstep easing curve blended smoothly against linear swingProgress
        float eased = raw * raw * (3f - 2f * raw);
        return MathHelper.lerp(sm, raw, eased);
    }
}

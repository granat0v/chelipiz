package zombie.client.module.impl.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;
import zombie.client.render.font.Icons;

/**
 * Full first-person hand/item ViewModel customizer: 9 one-click presets, per-hand position/rotation/scale
 * (with automatic mirroring), equip styles, smooth eating/drinking, compact totem & shield scaling,
 * idle breathing motion and damped camera-turn sway.
 */
public final class CustomHand extends Module {
    public static final String PRESET_CUSTOM = "Custom";
    public static final String PRESET_DEFAULT = "Default";
    public static final String PRESET_COMPACT = "Compact";
    public static final String PRESET_WIDE_PVP = "Wide PvP";
    public static final String PRESET_CLOSE = "Close";
    public static final String PRESET_LOW = "Low";
    public static final String PRESET_SWORD_18 = "Sword 1.8";
    public static final String PRESET_DOOM = "Doom";
    public static final String PRESET_TACTICAL = "Tactical";

    private static CustomHand instance;

    private final ModeSetting preset = add(new ModeSetting("Hand preset", PRESET_CUSTOM,
            PRESET_CUSTOM, PRESET_DEFAULT, PRESET_COMPACT, PRESET_WIDE_PVP,
            PRESET_CLOSE, PRESET_LOW, PRESET_SWORD_18, PRESET_DOOM, PRESET_TACTICAL)
            .describe("Instant ready-made hand layout, or Custom to tune every axis yourself"));
    private final BoolSetting mirror = add(new BoolSetting("Mirror offhand", true)
            .describe("Automatically mirrors Main hand X, Yaw and Roll onto the Off hand")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM)));
    private final ModeSetting editHand = add(new ModeSetting("Edit hand", "Main hand", "Main hand", "Off hand")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled()));

    // ---- Main hand manual sliders
    private final NumberSetting mainX = add(new NumberSetting("Main X", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainY = add(new NumberSetting("Main Y", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainZ = add(new NumberSetting("Main Z", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainScale = add(new NumberSetting("Main scale", 1.0, 0.25, 2.0, 0.02).suffix("x")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainPitch = add(new NumberSetting("Main pitch", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainYaw = add(new NumberSetting("Main yaw", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));
    private final NumberSetting mainRoll = add(new NumberSetting("Main roll", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && (mirror.isEnabled() || editHand.is("Main hand"))));

    // ---- Off hand manual sliders
    private final NumberSetting offX = add(new NumberSetting("Off X", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offY = add(new NumberSetting("Off Y", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offZ = add(new NumberSetting("Off Z", 0.0, -1.5, 1.5, 0.02)
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offScale = add(new NumberSetting("Off scale", 1.0, 0.25, 2.0, 0.02).suffix("x")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offPitch = add(new NumberSetting("Off pitch", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offYaw = add(new NumberSetting("Off yaw", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));
    private final NumberSetting offRoll = add(new NumberSetting("Off roll", 0, -180, 180, 1).suffix("°")
            .visibleWhen(() -> preset.is(PRESET_CUSTOM) && !mirror.isEnabled() && editHand.is("Off hand")));

    // ---- Equip & Eat animations
    private final ModeSetting equipMode = add(new ModeSetting("Equip mode", "Normal",
            "Normal", "Static", "Slow", "Slide")
            .describe("Static disables swap dip; Slide glides items in from the side"));
    private final NumberSetting equipSpeed = add(new NumberSetting("Equip speed", 1.0, 0.2, 2.0, 0.05).suffix("x")
            .visibleWhen(() -> !equipMode.is("Static")));
    private final ModeSetting eatMode = add(new ModeSetting("Eat animation", "Normal",
            "Normal", "Smooth", "Static", "Custom")
            .describe("Smooth softens eating/drinking bounce; Static holds items still"));
    private final NumberSetting eatShake = add(new NumberSetting("Eat shake", 35, 0, 150, 5).suffix("%")
            .visibleWhen(() -> eatMode.is("Custom")));
    private final NumberSetting eatY = add(new NumberSetting("Eat Y", 0.0, -0.5, 0.5, 0.02)
            .visibleWhen(() -> eatMode.is("Custom")));

    // ---- Quick item-specific ergonomics
    private final NumberSetting totemScale = add(new NumberSetting("Totem scale", 1.0, 0.3, 1.5, 0.05).suffix("x")
            .describe("Extra scale multiplier for Totem of Undying"));
    private final NumberSetting shieldScale = add(new NumberSetting("Shield scale", 1.0, 0.3, 1.5, 0.05).suffix("x")
            .describe("Extra scale multiplier for Shield"));
    private final NumberSetting shieldY = add(new NumberSetting("Shield Y", 0.0, -0.6, 0.4, 0.02)
            .describe("Vertical offset for Shield to free up PvP vision"));
    private final NumberSetting foodScale = add(new NumberSetting("Food scale", 1.0, 0.4, 1.4, 0.05).suffix("x")
            .describe("Extra scale multiplier for edible/drinkable items"));

    // ---- Visibility
    private final BoolSetting hideOffhand = add(new BoolSetting("Hide offhand", false)
            .describe("Hides your off-hand item completely in first person"));
    private final BoolSetting hideEmpty = add(new BoolSetting("Hide empty hand", false)
            .describe("Hides your bare arm when holding nothing"));
    private final BoolSetting applyMaps = add(new BoolSetting("Apply to maps", false)
            .describe("Also transforms filled maps in first person"));

    // ---- Living motion polish
    private final BoolSetting breathing = add(new BoolSetting("Idle breathing", false)
            .describe("Subtle organic breathing sway while holding items"));
    private final NumberSetting breathAmp = add(new NumberSetting("Breath amp", 1.0, 0.2, 2.0, 0.05).suffix("x")
            .visibleWhen(breathing::isEnabled));
    private final BoolSetting cameraSway = add(new BoolSetting("Camera sway", false)
            .describe("Smooth inertia lag when turning the camera"));
    private final NumberSetting swayAmount = add(new NumberSetting("Sway amount", 1.0, 0.2, 2.0, 0.05).suffix("x")
            .visibleWhen(cameraSway::isEnabled));

    @SuppressWarnings("unused")
    private final ActionSetting resetBtn = add(new ActionSetting("Reset hand", Icons.REFRESH, this::resetAll)
            .describe("Restores all CustomHand settings to defaults"));

    // ---- Motion state (updated once per frame on render thread)
    private long lastNs;
    private float swayYaw;
    private float swayPitch;
    private float prevPlayerYaw;
    private float prevPlayerPitch;
    private boolean swayInit;
    private float slideEquip;

    public CustomHand() {
        super("CustomHand", "First-person ViewModel customizer: presets, position, rotation, scale, equip and sway",
                Category.VISUALS);
        instance = this;
    }

    public static CustomHand active() {
        CustomHand self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    @Override
    public String getSuffix() {
        return preset.get();
    }

    private void resetAll() {
        for (Setting<?> s : getSettings()) {
            if (s != resetBtn) {
                s.reset();
            }
        }
    }

    public static boolean shouldHide(Hand hand, ItemStack stack) {
        CustomHand self = active();
        if (self == null) {
            return false;
        }
        if (self.hideOffhand.isEnabled() && hand == Hand.OFF_HAND) {
            return true;
        }
        return self.hideEmpty.isEnabled() && (stack == null || stack.isEmpty());
    }

    public static float adjustEquip(float equipProgress) {
        CustomHand self = active();
        if (self == null) {
            return SwingAnimation.noEquipDip() ? 0f : equipProgress;
        }
        self.slideEquip = equipProgress;
        return switch (self.equipMode.get()) {
            case "Static", "Slide" -> 0f;
            case "Slow" -> MathHelper.clamp((float) Math.pow(Math.max(0f, equipProgress), 0.72)
                    * Math.max(0.2f, self.equipSpeed.getFloat()), 0f, 1.25f);
            default -> MathHelper.clamp(equipProgress * Math.max(0.2f, self.equipSpeed.getFloat()), 0f, 1.25f);
        };
    }

    private void updateMotion() {
        long now = System.nanoTime();
        if (lastNs != 0L && (now - lastNs) < 1_500_000L) {
            return; // keep identical sway for main hand and off hand rendered in the same frame
        }
        float dt = lastNs == 0L ? 0.016f : MathHelper.clamp((now - lastNs) / 1.0e9f, 0.0015f, 0.05f);
        lastNs = now;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !cameraSway.isEnabled()) {
            swayYaw = 0f;
            swayPitch = 0f;
            swayInit = false;
            return;
        }
        float py = mc.player.getYaw();
        float pp = mc.player.getPitch();
        if (!swayInit) {
            prevPlayerYaw = py;
            prevPlayerPitch = pp;
            swayInit = true;
            return;
        }
        float dy = MathHelper.clamp(MathHelper.wrapDegrees(py - prevPlayerYaw), -14f, 14f);
        float dp = MathHelper.clamp(pp - prevPlayerPitch, -14f, 14f);
        prevPlayerYaw = py;
        prevPlayerPitch = pp;
        float k = 1f - (float) Math.exp(-dt * 12f);
        swayYaw = MathHelper.lerp(k, swayYaw, dy);
        swayPitch = MathHelper.lerp(k, swayPitch, dp);
    }

    /** Applies hand pose at the hand pivot (called from {@code applyEquipOffset} RETURN). */
    public static void applyPose(MatrixStack matrices, Hand hand, Arm arm, ItemStack stack,
                                 boolean activeUse, float tickProgress) {
        CustomHand self = active();
        if (self == null) {
            return;
        }
        if (stack != null && stack.isOf(Items.FILLED_MAP) && !self.applyMaps.isEnabled()) {
            return;
        }
        self.applyTransform(matrices, hand, arm, stack, true);
    }

    /** Applies hand pose to empty bare arm inside {@code renderArmHoldingItem}. */
    public static void applyArmPose(MatrixStack matrices, Arm arm) {
        CustomHand self = active();
        if (self == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Hand hand = (mc.player != null && mc.player.getMainArm() == arm) ? Hand.MAIN_HAND : Hand.OFF_HAND;
        self.applyTransform(matrices, hand, arm, ItemStack.EMPTY, false);
    }

    private void applyTransform(MatrixStack matrices, Hand hand, Arm arm, ItemStack stack, boolean withSlide) {
        updateMotion();
        int dir = arm == Arm.RIGHT ? 1 : -1;
        boolean isMain = hand == Hand.MAIN_HAND;

        // Resolve base (x, y, z, scale, pitch, yaw, roll) from preset or manual sliders
        float px, py, pz, sc, rx, ry, rz;
        switch (preset.get()) {
            case PRESET_DEFAULT -> {
                px = 0f; py = 0f; pz = 0f; sc = 1f; rx = 0f; ry = 0f; rz = 0f;
            }
            case PRESET_COMPACT -> {
                px = dir * 0.06f; py = -0.06f; pz = 0.08f; sc = 0.72f; rx = 0f; ry = 0f; rz = 0f;
            }
            case PRESET_WIDE_PVP -> {
                px = dir * 0.16f; py = -0.04f; pz = 0.04f; sc = 0.84f; rx = -4f; ry = dir * -8f; rz = dir * 4f;
            }
            case PRESET_CLOSE -> {
                px = dir * -0.06f; py = 0.05f; pz = -0.18f; sc = 1.15f; rx = 2f; ry = 0f; rz = 0f;
            }
            case PRESET_LOW -> {
                px = dir * 0.04f; py = -0.22f; pz = 0.04f; sc = 0.86f; rx = 6f; ry = 0f; rz = 0f;
            }
            case PRESET_SWORD_18 -> {
                px = dir * -0.04f; py = 0.02f; pz = -0.04f; sc = 0.90f; rx = -12f; ry = dir * 16f; rz = dir * -6f;
            }
            case PRESET_DOOM -> {
                px = isMain ? dir * -0.56f : dir * 0.18f;
                py = isMain ? -0.04f : -0.45f;
                pz = -0.12f;
                sc = isMain ? 0.95f : 0.65f;
                rx = 0f; ry = 0f; rz = 0f;
            }
            case PRESET_TACTICAL -> {
                px = dir * -0.08f; py = -0.06f; pz = -0.10f; sc = 0.88f; rx = -10f; ry = dir * -14f; rz = dir * 12f;
            }
            default -> {
                if (isMain || mirror.isEnabled()) {
                    px = dir * mainX.getFloat();
                    py = mainY.getFloat();
                    pz = mainZ.getFloat();
                    sc = mainScale.getFloat();
                    rx = mainPitch.getFloat();
                    ry = dir * mainYaw.getFloat();
                    rz = dir * mainRoll.getFloat();
                } else {
                    px = dir * offX.getFloat();
                    py = offY.getFloat();
                    pz = offZ.getFloat();
                    sc = offScale.getFloat();
                    rx = offPitch.getFloat();
                    ry = dir * offYaw.getFloat();
                    rz = dir * offRoll.getFloat();
                }
            }
        }

        // Slide equip transition
        if (withSlide && equipMode.is("Slide") && slideEquip > 0.001f) {
            float slideMul = MathHelper.clamp(slideEquip / Math.max(0.2f, equipSpeed.getFloat()), 0f, 1.4f);
            px += dir * slideMul * 0.58f;
            rz += dir * slideMul * -24f;
        }

        // Idle breathing & camera inertia sway
        if (breathing.isEnabled()) {
            float t = (System.nanoTime() % 60_000_000_000L) / 1.0e9f;
            float amp = breathAmp.getFloat();
            py += MathHelper.sin(t * 1.9f) * 0.011f * amp;
            px += MathHelper.cos(t * 0.95f) * 0.006f * amp * dir;
            rz += MathHelper.sin(t * 1.3f) * 0.7f * amp * dir;
        }
        if (cameraSway.isEnabled()) {
            float sa = swayAmount.getFloat();
            px += -swayYaw * 0.0045f * sa;
            py += swayPitch * 0.0038f * sa;
            rz += -swayYaw * 0.25f * sa;
            rx += swayPitch * 0.20f * sa;
        }

        // Item-specific quick ergonomics
        if (stack != null && !stack.isEmpty()) {
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                sc *= totemScale.getFloat();
            } else if (stack.isOf(Items.SHIELD)) {
                sc *= shieldScale.getFloat();
                py += shieldY.getFloat();
            } else {
                UseAction act = stack.getUseAction();
                if (act == UseAction.EAT || act == UseAction.DRINK) {
                    sc *= foodScale.getFloat();
                }
            }
        }

        matrices.translate(px, py, pz);
        if (Math.abs(ry) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(ry));
        if (Math.abs(rx) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rx));
        if (Math.abs(rz) > 0.01f) matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rz));
        if (Math.abs(sc - 1f) > 0.002f) {
            matrices.scale(sc, sc, sc);
        }
    }

    /** Optional override for eating/drinking jitter. Returns true when vanilla transform should be cancelled. */
    public static boolean applyEat(MatrixStack matrices, float tickProgress, Arm arm,
                                   ItemStack stack, PlayerEntity player) {
        CustomHand self = active();
        if (self == null || self.eatMode.is("Normal")) {
            return false;
        }
        float f = (float) player.getItemUseTimeLeft() - tickProgress + 1.0f;
        int maxUse = Math.max(1, stack.getMaxUseTime(player));
        float g = MathHelper.clamp(f / (float) maxUse, 0f, 1f);
        float shakeMul;
        float extraY = 0f;
        float h2;
        switch (self.eatMode.get()) {
            case "Smooth" -> {
                shakeMul = 0.22f;
                h2 = 1.0f - (float) Math.pow(g, 18.0);
            }
            case "Static" -> {
                shakeMul = 0f;
                h2 = 0.85f * MathHelper.clamp((1f - g) * 6f, 0f, 1f);
            }
            default -> {
                shakeMul = self.eatShake.getFloat() / 100f;
                extraY = self.eatY.getFloat();
                h2 = 1.0f - (float) Math.pow(g, 27.0);
            }
        }
        if (g < 0.8f && shakeMul > 0.001f) {
            float bob = MathHelper.abs(MathHelper.cos(f / 4.0f * (float) Math.PI) * 0.1f) * shakeMul;
            matrices.translate(0.0f, bob, 0.0f);
        }
        int dir = arm == Arm.RIGHT ? 1 : -1;
        matrices.translate(h2 * 0.6f * dir, h2 * -0.5f + extraY, 0.0f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(dir * h2 * 90.0f));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(h2 * 10.0f));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(dir * h2 * 30.0f));
        return true;
    }
}

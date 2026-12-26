package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.impl.combat.FakePlayer;
import zombie.client.util.CombatAssist;
import zombie.client.util.ElytraSilentLook;
import zombie.client.util.Rotations;
import zombie.client.util.SprintReset;
import zombie.mixin.client.InputAccessor;

/**
 * Movement corrections for a silent look, without taking over the camera or the elytra course.
 *
 * <p>The correction changes the input, not the player's yaw: vanilla therefore calculates the
 * movement speeds and the PlayerInput packet from the same corrected keys. Legit uses a diagonal
 * near the cone edge and a strafe farther away; rage uses a deliberate strafe towards the current
 * opponent. A W-tap always owns the input and sprint while it is running, so the two modules never
 * fight over the same key or packet.</p>
 */
public final class MoveFix extends Module {
    private static MoveFix instance;

    private final ModeSetting mode = add(new ModeSetting("Режим", "Легит", "Легит", "Рейдж"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC")
            .describe("Профиль угла, при котором сайлент-поворот уже нельзя объяснить обычным спринтом"));

    private PlayerEntity target;
    private long nextTargetScanAt;
    private int lastSide = 1;

    /* The previous tick's input is kept only to undo our own edit if a non-keyboard input did not
     * replace it. Identity checks are important: KeyboardInput creates new objects every tick. */
    private Vec2f rawVector = Vec2f.ZERO;
    private PlayerInput rawKeys = PlayerInput.DEFAULT;
    private Vec2f correctedVector;
    private PlayerInput correctedKeys;
    private boolean inputCorrected;

    private boolean stoppedByMoveFix;
    private long restoreAt;

    public MoveFix() {
        super("MoveFix", "Коррекция спринта и стороны движения под сайлент-ротации: Легит с W-TAP, Рейдж с противником",
                Category.MOVEMENT);
        instance = this;
    }

    @Override
    public String suffix() {
        return mode.get() + " · " + bypass.get();
    }

    public static MoveFix active() {
        return instance != null && instance.isEnabled() ? instance : null;
    }

    @Override
    protected void onDisable() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        restoreInputIfCurrent(player);
        if (stoppedByMoveFix && player != null && !WTap.isResetting() && !SprintReset.isResetting()
                && player.input.getMovementInput().y > 0.1f && CombatAssist.sprintAllowed(player)) {
            player.setSprinting(true);
        }
        resetState();
    }

    /** Undo our edit before vanilla reads the next tick's input. */
    public static void beforeTick(ClientPlayerEntity player) {
        MoveFix self = instance;
        if (self != null) {
            self.restoreInputIfCurrent(player);
        }
    }

    /** Called just after input.tick(), before vanilla decides whether to start or stop sprinting. */
    public static void beforeMovementInput(ClientPlayerEntity player) {
        MoveFix self = instance;
        if (self == null) {
            return;
        }
        self.restoreInputIfCurrent(player);
        if (self.isEnabled()) {
            self.correct(player);
        }
    }

    private void correct(ClientPlayerEntity player) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (player == null || client.player != player || client.world == null || !canCorrect(player)) {
            finish(player, player == null ? Vec2f.ZERO : player.input.getMovementInput(),
                    System.currentTimeMillis());
            return;
        }

        // A real W-tap is a higher-priority input owner. In particular, do not press a strafe key
        // while its short forward release is still running.
        if (WTap.isResetting() || SprintReset.isResetting()) {
            stoppedByMoveFix = false;
            restoreAt = 0L;
            finish(player, player.input.getMovementInput(), System.currentTimeMillis());
            return;
        }

        Vec2f raw = player.input.getMovementInput();
        PlayerInput keys = player.input.playerInput;
        rawVector = raw;
        rawKeys = keys;
        long now = System.currentTimeMillis();
        float cone = CombatAssist.sprintGuardDeg(bypass.get());
        if (!Rotations.silentActive() || cone > 180.0f || raw.lengthSquared() < 1.0e-4f) {
            finish(player, raw, now);
            return;
        }

        float[] look = Rotations.lookThisTick();
        float divergence = Math.abs(MathHelper.wrapDegrees(look[0] - player.getYaw()));
        if (divergence <= cone) {
            finish(player, raw, now);
            return;
        }

        if (mode.is("Рейдж")) {
            updateTarget(client, player, now);
            if (target == null) {
                finish(player, raw, now);
                return;
            }
        }

        PlayerInput corrected = correctedKeys(player, keys, look[0], divergence, cone);
        Vec2f correctedVector = vectorFor(corrected);
        if (!corrected.equals(keys) && setInput(player, correctedVector, corrected)) {
            this.correctedVector = player.input.getMovementInput();
            this.correctedKeys = corrected;
            inputCorrected = true;
        }
        correctSprint(player, true, now);
    }

    /** End this tick's correction and, after a human delay, hand sprint back if it was ours. */
    private void finish(ClientPlayerEntity player, Vec2f raw, long now) {
        restoreInputIfCurrent(player);
        if (player != null) {
            correctSprint(player, false, now, raw);
            // Until our own restore delay expires, keep vanilla from starting sprint again just
            // because the physical sprint key is still held. This is input state, not another
            // ClientCommand packet; vanilla sends the actual transition at the end of the tick.
            if (stoppedByMoveFix && now < restoreAt) {
                suppressSprintInput(player);
            }
        }
    }

    private boolean canCorrect(ClientPlayerEntity player) {
        return player.isAlive() && !player.isSpectator() && !player.hasVehicle() && !player.isGliding()
                && !ElytraSilentLook.active() && !player.getAbilities().flying && !player.isClimbing()
                && !player.isTouchingWater() && !player.isInLava() && !player.isSneaking() && !player.isUsingItem();
    }

    /**
     * Legit starts with a diagonal and becomes a strafe only for a large divergence. Rage always
     * chooses a strafe, using the opponent's bearing rather than the camera's shortest turn.
     */
    private PlayerInput correctedKeys(ClientPlayerEntity player, PlayerInput raw, float packetYaw,
                                      float divergence, float cone) {
        int side;
        if (mode.is("Рейдж") && target != null) {
            var center = target.getBoundingBox().getCenter();
            float[] bearing = Rotations.anglesTo(center.x, center.y, center.z);
            float delta = MathHelper.wrapDegrees(bearing[0] - player.getYaw());
            side = Math.abs(delta) < 12.0f ? lastSide : (delta > 0.0f ? -1 : 1);
        } else {
            float delta = MathHelper.wrapDegrees(packetYaw - player.getYaw());
            side = delta >= 0.0f ? -1 : 1;
        }
        lastSide = side;

        boolean diagonal = !mode.is("Рейдж") && divergence <= cone + 35.0f
                && raw.forward() != raw.backward();
        return new PlayerInput(
                diagonal && raw.forward(), diagonal && raw.backward(),
                side > 0, side < 0,
                raw.jump(), raw.sneak(), false);
    }

    private static Vec2f vectorFor(PlayerInput keys) {
        float forward = keys.forward() == keys.backward() ? 0.0f : (keys.forward() ? 1.0f : -1.0f);
        float side = keys.left() == keys.right() ? 0.0f : (keys.left() ? 1.0f : -1.0f);
        return new Vec2f(side, forward).normalize();
    }

    private static boolean setInput(ClientPlayerEntity player, Vec2f vector, PlayerInput keys) {
        if (player == null || player.input == null) {
            return false;
        }
        Object input = player.input;
        if (input instanceof InputAccessor accessor) {
            accessor.zombie$setMovementVector(vector);
        }
        // The key record is public even on input implementations without our accessor. Keeping it
        // in sync also suppresses vanilla's sprint restart; the accessor is what corrects physics.
        player.input.playerInput = keys;
        return true;
    }

    /** Temporarily clear only the sprint bit while MoveFix still owns the sprint release. */
    private void suppressSprintInput(ClientPlayerEntity player) {
        if (inputCorrected || player.input == null) {
            return;
        }
        Vec2f vector = player.input.getMovementInput();
        PlayerInput keys = player.input.playerInput;
        if (!keys.sprint()) {
            return;
        }
        PlayerInput suppressed = new PlayerInput(keys.forward(), keys.backward(), keys.left(), keys.right(),
                keys.jump(), keys.sneak(), false);
        if (setInput(player, vector, suppressed)) {
            rawVector = vector;
            rawKeys = keys;
            correctedVector = player.input.getMovementInput();
            correctedKeys = suppressed;
            inputCorrected = true;
        }
    }

    private void restoreInputIfCurrent(ClientPlayerEntity player) {
        if (!inputCorrected) {
            return;
        }
        if (player != null && player.input != null
                && player.input.getMovementInput() == correctedVector
                && player.input.playerInput == correctedKeys) {
            setInput(player, rawVector, rawKeys);
        }
        inputCorrected = false;
        correctedVector = null;
        correctedKeys = null;
    }

    private void correctSprint(ClientPlayerEntity player, boolean correcting, long now) {
        correctSprint(player, correcting, now, rawVector);
    }

    private void correctSprint(ClientPlayerEntity player, boolean correcting, long now, Vec2f raw) {
        if (WTap.isResetting() || SprintReset.isResetting()) {
            stoppedByMoveFix = false;
            restoreAt = 0L;
            return;
        }
        if (correcting) {
            if (player.isSprinting()) {
                // Vanilla's sendSprintingPacket sends this transition once at the end of the tick.
                player.setSprinting(false);
                stoppedByMoveFix = true;
                restoreAt = now + 80L + (long) (ThreadLocalRandom.current().nextDouble() * 100.0);
            }
            return;
        }
        if (!stoppedByMoveFix || now < restoreAt) {
            return;
        }
        if (raw.y > 0.1f && CombatAssist.sprintAllowed(player) && !player.isSprinting()) {
            player.setSprinting(true);
        }
        stoppedByMoveFix = false;
        restoreAt = 0L;
    }

    /** Rage only steers towards a real opponent; friends, bots and our own fake player are excluded. */
    private void updateTarget(MinecraftClient client, ClientPlayerEntity player, long now) {
        if (target != null && !validTarget(target, player)) {
            target = null;
        }
        if (now < nextTargetScanAt) {
            return;
        }
        nextTargetScanAt = now + 250L;
        if (target != null) {
            return;
        }
        if (AttackAura.currentTarget() instanceof PlayerEntity aura && validTarget(aura, player)) {
            target = aura;
            return;
        }
        PlayerEntity best = null;
        double bestDistance = 48.0 * 48.0;
        for (Entity entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity other) || !validTarget(other, player)) {
                continue;
            }
            double distance = other.squaredDistanceTo(player);
            if (distance < bestDistance) {
                bestDistance = distance;
                best = other;
            }
        }
        target = best;
    }

    private static boolean validTarget(PlayerEntity other, ClientPlayerEntity player) {
        return other != null && other != player && other.isAlive() && !other.isSpectator()
                && !Friends.protects(other) && !AntiBot.isBot(other) && !FakePlayer.isDummy(other)
                && other.squaredDistanceTo(player) <= 48.0 * 48.0;
    }

    private void resetState() {
        target = null;
        nextTargetScanAt = 0L;
        lastSide = 1;
        rawVector = Vec2f.ZERO;
        rawKeys = PlayerInput.DEFAULT;
        correctedVector = null;
        correctedKeys = null;
        inputCorrected = false;
        stoppedByMoveFix = false;
        restoreAt = 0L;
    }
}

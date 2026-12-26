package zombie.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.util.CombatAssist;

/**
 * Critical hits the honest way — real falling crits only.
 *
 * <p>The old "packet" mode sent two extra {@code PositionAndOnGround} packets (y+0.0625, then
 * back down, {@code onGround=false}) right before every hit to fake a tiny hop. That trick is
 * from the 1.8 era: on a modern simulation anticheat it is strictly worse than useless — two
 * extra movement packets in one tick is itself a Timer/BadPackets violation, the ground-spoofed
 * hop does not match the velocity the server simulates from the player's inputs, and the moment
 * the server checks {@code fallDistance} against its own simulation the "crit" evaporates. No
 * packet can manufacture a crit on Grim-class servers; only actually falling can. That mode is
 * gone (a saved "Пакет" value now falls back to «Умный»).
 *
 * <p>What remains is the real mechanic, end to end:
 * <ul>
 *   <li><b>«Прыжок»</b> — hop while fighting so hits land while falling (cooldown-gated).</li>
 *   <li><b>«Умный»</b> — the same setup, plus: when a manual hit would otherwise land on the
 *       ground at full charge, the hit is HELD (the attack packet is never sent), a hop is
 *       started, and the strike goes out falling. Sprint is released with one explicit STOP
 *       packet right before a falling hit, because a sprinting hit is a sprint-knockback hit,
 *       not a crit — vanilla drops sprint only as part of the attack itself, too late for the
 *       server's crit check. A hold that cannot become a fall (low ceiling) times out and the
 *       hit is allowed through rather than deadlocking combat.</li>
 *   <li><b>«Только криты»</b> — never let a non-crit melee packet leave at all.</li>
 * </ul>
 *
 * <p>When an automated combat module (AttackAura/TriggerBot/AutoClicker/Reach) is enabled it
 * owns attack timing and already has its own crit logic, so Criticals then only adds the
 * sprint-release and jump setup and never cancels its hits — two holders fighting over one
 * packet would just eat swings.
 */
public final class Criticals extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Умный", "Умный", "Прыжок"));
    private final BoolSetting onlyWeapon = add(new BoolSetting("Только с оружием", true));
    private final BoolSetting onlyCrit = add(new BoolSetting("Только криты", false)
            .describe("Не пропускать удары вне окна крита вообще (ручные атаки придерживаются)"));

    /** When the current hold started — a ceiling that makes falling impossible must not deadlock. */
    private long holdSince;
    private int holdTargetId = -1;

    public Criticals() {
        super("Criticals", "Настоящие падающие криты: прыжок, удержание удара, сброс спринта перед критом — без пакетного фейка", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    @Override
    protected void onDisable() {
        holdSince = 0L;
        holdTargetId = -1;
    }

    /**
     * Called at the HEAD of every melee attack (see the interaction-manager mixin), before the
     * attack packet exists. Returns false to HOLD the hit — the packet is never sent.
     */
    public static boolean beforeAttack(Entity target) {
        Criticals module = ModuleManager.get(Criticals.class);
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (module == null || !module.isEnabled() || player == null || !(target instanceof LivingEntity)) {
            return true;
        }
        if (module.onlyWeapon.enabled() && !holdingWeapon(player)) {
            return true;
        }

        // The crit is actually there: release sprint (one STOP, server-side too) and strike.
        if (CombatAssist.canCrit(player)) {
            module.holdSince = 0L;
            return true;
        }
        if (CombatAssist.critReleaseReady(player)) {
            CombatAssist.releaseSprintForCrit(player);
            module.holdSince = 0L;
            return true;
        }

        boolean automated = automatedCombatEnabled();
        long now = System.currentTimeMillis();
        if (module.holdTargetId != target.getId()) {
            module.holdTargetId = target.getId();
            module.holdSince = 0L;
        }
        // A hold that outlasts a human hop (0.65s) is a ceiling/geometry problem, not patience:
        // let the hit through instead of eating every swing forever.
        if (module.holdSince != 0L && now - module.holdSince <= 650L) {
            return false;
        }
        if (module.holdSince != 0L) {
            module.holdSince = 0L; // timed out — this one goes through
            return true;
        }

        if (module.onlyCrit.enabled() && !automated) {
            module.holdSince = now;
            module.setupHop(player);
            return false;
        }
        if (modeIsJump(module)) {
            return true; // «Прыжок» never holds: it only sets the rhythm up in onTick
        }
        // «Умный», manual attacks only: a ground hit at full charge is a wasted crit — hold it,
        // hop, and let it land falling.
        if (!automated) {
            if (canSetupCrit(player)) {
                module.holdSince = now;
                module.setupHop(player);
                return false;
            }
        }
        return true;
    }

    private static boolean modeIsJump(Criticals module) {
        return module.mode.is("Прыжок");
    }

    private static boolean canSetupCrit(ClientPlayerEntity player) {
        return player.isOnGround() && !player.getAbilities().flying && !player.isUsingItem()
                && !player.isClimbing() && !player.isTouchingWater() && !player.isInLava()
                && !player.hasVehicle() && !player.hasStatusEffect(StatusEffects.BLINDNESS)
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3
                && player.getAttackCooldownProgress(0.5f) >= 0.9f;
    }

    private void setupHop(ClientPlayerEntity player) {
        if (player.isOnGround() && !player.getAbilities().flying && !player.isUsingItem()) {
            player.jump();
        }
    }

    /** Automated modules own their timing; Criticals must not cancel their packets. */
    private static boolean automatedCombatEnabled() {
        try {
            return ModuleManager.get(AttackAura.class).isEnabled()
                    || ModuleManager.get(zombie.client.module.impl.combat.TriggerBot.class).isEnabled()
                    || ModuleManager.get(zombie.client.module.impl.combat.AutoClicker.class).isEnabled()
                    || ModuleManager.get(zombie.client.module.impl.combat.Reach.class).isEnabled();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || !player.isAlive()) {
            return;
        }
        if (CombatAssist.canCrit(player)) {
            holdSince = 0L;
        }
        if (onlyWeapon.enabled() && !holdingWeapon(player)) {
            return;
        }
        // Set up real crits: hop while in combat so hits land while falling. Both modes jump —
        // «Умный» additionally holds manual ground hits (above), «Прыжок» just sets the rhythm.
        boolean fighting = AttackAura.currentTarget() != null
                || client.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult;
        if (fighting && player.isOnGround() && !player.getAbilities().flying
                && !player.isUsingItem()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3
                && player.getAttackCooldownProgress(0.5f) > 0.65f) {
            player.jump();
        }
    }

    private static boolean holdingWeapon(ClientPlayerEntity player) {
        ItemStack stack = player.getInventory().getStack(player.getInventory().getSelectedSlot());
        if (stack.isEmpty()) {
            return false;
        }
        String id = Registries.ITEM.getId(stack.getItem()).getPath();
        // the mace crits through fall damage scaling, not the classic crit — but a falling
        // smash is exactly what its handler wants, so it counts as a weapon here too
        return id.contains("sword") || id.contains("axe") || id.contains("trident") || id.contains("mace");
    }
}

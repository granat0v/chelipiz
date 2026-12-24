package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Anticheat;
import zombie.client.util.Clicks;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;
import zombie.client.util.SprintReset;

/**
 * Hits the target under the crosshair after a human-like delay — with the same smart crits and
 * sprint resets as AttackAura, and built to pair perfectly with AimAssist: while the assist is
 * still sweeping the camera toward the target, the trigger holds its fire and strikes the moment
 * the crosshair settles, so the two modules never fight over one hit.
 */
public final class TriggerBot extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 3.2, 2.5, 6.0, 0.1, " bl"));
    private final NumberSetting cooldown = add(new NumberSetting("Cooldown", 95, 50, 100, 1, "%"));
    private final BoolSetting players = add(new BoolSetting("Players", true));
    private final BoolSetting mobs = add(new BoolSetting("Mobs", false));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар"));
    private final BoolSetting smartCrit = add(new BoolSetting("Умные криты", true)
            .describe("Держать удар ради крита и бить сразу, когда окно крита открыто"));
    private final BoolSetting autoJump = add(new BoolSetting("Прыжок для критов", false)
            .visibleWhen(smartCrit::enabled));
    private final BoolSetting onlyCrit = add(new BoolSetting("Только криты", false));
    private final BoolSetting sprintReset = add(new BoolSetting("Сброс спринта", true)
            .describe("Настоящий W-tap пакетами: STOP_SPRINTING перед ударом, START_SPRINTING после"));
    private final BoolSetting aimAssistLink = add(new BoolSetting("Связка с AimAssist", true)
            .describe("Придержать удар, пока AimAssist доводит прицел — бить в момент наведения"));

    private LivingEntity aimed;
    private long aimedSince;
    private long delayMs;

    public TriggerBot() {
        super("TriggerBot", "Hits the target under the crosshair: smart crits, sprint resets, perfect pair with AimAssist", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        aimed = null;
    }

    @Override
    protected void onDisable() {
        SprintReset.cancel();
        SprintReset.restore(MinecraftClient.getInstance());
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        // real bypasses: Grim hard-flags hits past 3.0 blocks — the profile caps the reach
        double effRange = "Выкл".equals(bypass.get()) ? range.get()
                : Math.min(range.get(), CombatAssist.entityReach(bypass.get(), !player.isOnGround()));
        LivingEntity target = null;
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living && living.isAlive() && living != player
                && !Friends.protects(living) && !AntiBot.isBot(living)
                && living.getBoundingBox().squaredMagnitude(player.getEyePos()) <= effRange * effRange) {
            boolean allowed = living instanceof PlayerEntity p ? players.enabled() && !p.isSpectator()
                    : mobs.enabled();
            if (allowed) {
                target = living;
            }
        }
        long now = System.currentTimeMillis();
        SprintReset.tick(client); // the human W-tap presses "W" back in, in its own time
        if (target != aimed) {
            aimed = target;
            aimedSince = now;
            // human reaction: a real hand needs this long after the target appears — attacking
            // in the acquisition tick is the first thing every combat rhythm check looks for
            long reaction = CombatAssist.reactionDelayMs(bypass.get());
            delayMs = Math.max(triggerDelay() + (long) (Clicks.intervalMs(12, 16, 1.0) * 0.35), reaction);
            return;
        }
        if (aimed == null) {
            return;
        }

        boolean critWindow = CombatAssist.canCrit(player);

        // Crit setup: a small hop while the crosshair is on the target sets the crit up, and the
        // crit window itself never waits out the human delay — real hands click the moment the
        // hit is there.
        if (smartCrit.enabled() && autoJump.enabled() && player.isOnGround()) {
            CombatAssist.critAutoJump(player);
        }
        if (onlyCrit.enabled() && !critWindow) {
            return;
        }
        long wait = critWindow ? Math.min(delayMs, 25L) : delayMs;
        if (now - aimedSince < wait) {
            return;
        }
        if (smartCrit.enabled() && !critWindow && CombatAssist.holdForCrit(player, true, onlyCrit.enabled())) {
            return;
        }

        // AimAssist link: while the assist is still sweeping the camera toward the target the hit
        // would be swung mid-turn — hold the fire and strike the tick the crosshair settles on
        // the target. This is what makes the pair work as one hand.
        if (aimAssistLink.enabled() && AimAssist.appliedYawDelta() > 2.5f) {
            return;
        }
        if (player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0 && !critWindow) {
            return;
        }
        // the crosshair ray already proved the look passes through the target — that is exactly
        // the server's own validation; the movement packet this tick carries this very look

        // no look packet is sent — and the hit is gated on the ray the movement packet will
        // actually carry (this tick's predicted look): the server judges the attack against
        // exactly that packet, so a hit that would miss it is never thrown, whoever steers
        float[] packetLook = Rotations.lookThisTick();
        if (!CombatRay.hitsBox(player.getEyePos(), packetLook[0], packetLook[1],
                aimed.getBoundingBox(), 0.1)) {
            return;
        }
        client.interactionManager.attackEntity(player, aimed);
        player.swingHand(Hand.MAIN_HAND);
        // vanilla drops sprint server-side on the hit itself; the reset is the human W-tap after it
        if (sprintReset.enabled()) {
            SprintReset.afterHit(player);
        }
        aimedSince = now;
        delayMs = triggerDelay();
    }

    private long triggerDelay() {
        long[] range = Anticheat.triggerDelayMs(bypass.get());
        return range[0] + java.util.concurrent.ThreadLocalRandom.current().nextLong(range[1] - range[0] + 1);
    }
}

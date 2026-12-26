package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/**
 * Attacks slightly beyond vanilla reach — honestly gated, which the old version was not.
 *
 * <p>Two hard truths shape this module. First, on any simulation anticheat the reach budget is
 * what it is: Grim rewinds the target's hitbox history and flags anything past 3.0 blocks
 * (measured to the closest point of the rewound box) the moment it lands, so under a Grim-class
 * profile this module's effective range IS 3.0-3.05 and barely does anything — the old code
 * min'd the slider with a 3.0 cap and then required distance &gt; 3.0, which made it a dead
 * module under Grim by construction. Second, a hit past vanilla reach is only even possible
 * when latency/rewind puts the box closer than it looks — so the gate here is the server's own
 * test, run by us first: the ray THIS tick's movement packet carries must pass through the box
 * (expanded by vanilla's 0.1) AND enter it within the profile's reach cap, the angle is judged
 * on the packet look (not the camera), the attack cooldown must be charged (a half-charged
 * extra hit is both weak and a rhythm anomaly), and the chance roll happens once per charged
 * opportunity, not per tick.
 */
public final class Reach extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 3.15, 3.0, 6.0, 0.05, " bl")
            .describe("Дальше профиля всё равно не выйдет: Grim/Grim-класс режет на 3.0–3.05"));
    private final NumberSetting angle = add(new NumberSetting("Angle", 3.5, 1.0, 15.0, 0.5, "°"));
    private final NumberSetting chance = add(new NumberSetting("Chance", 35, 5, 100, 5, "%"));
    private final BoolSetting onlyMoving = add(new BoolSetting("Only moving", true));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар", "Вулкан", "Матрикс"));

    private long nextAt;

    public Reach() {
        super("Reach", "Удар чуть дальше ванильной дистанции — только когда луч пакетного взгляда реально проходит через хитбокс в капе профиля", Category.COMBAT);
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || !client.options.attackKey.isPressed()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextAt) {
            return;
        }
        // a charged swing only: spamming extra hits between cooldowns is the loudest part of
        // the old module and deals a fraction of the damage anyway
        if (player.getAttackCooldownProgress(0.5f) < 0.9f) {
            return;
        }
        if (onlyMoving.enabled() && player.getVelocity().horizontalLengthSquared() < 1.0e-3) {
            return;
        }
        double cap = Math.min(range.get(), CombatAssist.entityReach(bypass.get(), !player.isOnGround()));
        float[] packetLook = Rotations.lookThisTick();
        double halfAngle = angle.get() / 2.0;
        PlayerEntity best = null;
        double bestEntry = Double.MAX_VALUE;
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity target) || target == player || !target.isAlive()
                    || target.isSpectator()
                    || zombie.client.module.impl.Friends.protects(target)
                    || zombie.client.module.impl.AntiBot.isBot(target)) {
                continue;
            }
            // the server's test: ray along the packet look through the box, entered within cap
            double entry = CombatRay.rayEntryDistance(player.getEyePos(), packetLook[0], packetLook[1],
                    target.getBoundingBox(), 0.1);
            if (entry < 0.0 || entry > cap) {
                continue;
            }
            // vanilla reach already covers the short zone from the camera — this module is only
            // for the marginal band; require the entry past point-blank so it never double-hits
            if (entry <= 2.6) {
                continue;
            }
            float[] ang = Rotations.anglesTo(target.getBoundingBox().getCenter().x,
                    target.getBoundingBox().getCenter().y, target.getBoundingBox().getCenter().z);
            double yawDiff = Math.abs(MathHelper.wrapDegrees(ang[0] - packetLook[0]));
            double pitchDiff = Math.abs(ang[1] - packetLook[1]);
            if (yawDiff > halfAngle || pitchDiff > halfAngle) {
                continue;
            }
            if (entry < bestEntry) {
                bestEntry = entry;
                best = target;
            }
        }
        if (best == null) {
            return;
        }
        if (ThreadLocalRandom.current().nextDouble() * 100.0 > chance.get()) {
            nextAt = now + 120L;
            return;
        }
        client.interactionManager.attackEntity(player, best);
        player.swingHand(Hand.MAIN_HAND);
        nextAt = now + 350L;
    }
}

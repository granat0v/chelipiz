package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.util.Anticheat;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/** Hits the target under the crosshair after a human-like delay. */
public final class TriggerBot extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 3.2, 2.5, 6.0, 0.1, " bl"));
    private final NumberSetting cooldown = add(new NumberSetting("Cooldown", 95, 50, 100, 1, "%"));
    private final BoolSetting players = add(new BoolSetting("Players", true));
    private final BoolSetting mobs = add(new BoolSetting("Mobs", false));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар"));

    private LivingEntity aimed;
    private long aimedSince;
    private long delayMs;

    public TriggerBot() {
        super("TriggerBot", "Hits the target under the crosshair after a human-like delay", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        aimed = null;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        LivingEntity target = null;
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living && living.isAlive() && living != player
                && !Friends.protects(living) && !AntiBot.isBot(living)
                && living.getBoundingBox().squaredMagnitude(player.getEyePos()) <= range.get() * range.get()) {
            boolean allowed = living instanceof PlayerEntity p ? players.enabled() && !p.isSpectator()
                    : mobs.enabled();
            if (allowed) {
                target = living;
            }
        }
        long now = System.currentTimeMillis();
        if (target != aimed) {
            aimed = target;
            aimedSince = now;
            delayMs = triggerDelay() + (long) (zombie.client.util.Clicks.intervalMs(12, 16, 1.0) * 0.35);
            return;
        }
        if (aimed == null || now - aimedSince < delayMs) {
            return;
        }
        if (player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0) {
            return;
        }
        // the crosshair was aimed with the camera — make the server have exactly that look now
        zombie.client.util.Rotations.sendLookNow(player, player.getYaw(), player.getPitch());
        client.interactionManager.attackEntity(player, aimed);
        player.swingHand(Hand.MAIN_HAND);
        aimedSince = now;
        delayMs = triggerDelay();
    }

    private long triggerDelay() {
        long[] range = Anticheat.triggerDelayMs(bypass.get());
        return range[0] + java.util.concurrent.ThreadLocalRandom.current().nextLong(range[1] - range[0] + 1);
    }
}

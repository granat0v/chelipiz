package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.Friends;
import zombie.client.module.impl.ServerProfile;
import zombie.client.module.setting.BoolSetting;

/** Clicks at a humanized rate with randomized intervals. */
public final class AutoClicker extends Module {
    private final BoolSetting holdAttack = add(new BoolSetting("Hold attack", true));
    private final BoolSetting jitter = add(new BoolSetting("Jitter", true));

    private long nextClickAt;

    public AutoClicker() {
        super("AutoClicker", "Clicks at a humanized rate with randomized intervals", Category.COMBAT);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        if (holdAttack.enabled() && !client.options.attackKey.isPressed()) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextClickAt) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double cps = ServerProfile.minCps() + random.nextDouble() * (ServerProfile.maxCps() - ServerProfile.minCps());
        if (jitter.enabled()) {
            cps = Math.max(1, cps + (random.nextDouble() - 0.5) * 1.5);
        }
        nextClickAt = now + (long) (1000.0 / cps);
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity target && target.isAlive()
                && target != player && !Friends.protects(target)) {
            client.interactionManager.attackEntity(player, target);
        }
        player.swingHand(Hand.MAIN_HAND);
    }
}

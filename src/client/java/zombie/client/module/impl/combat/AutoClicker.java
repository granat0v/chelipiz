package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.Friends;
import zombie.client.util.Anticheat;
import zombie.client.module.setting.BoolSetting;

/** Clicks at a humanized rate with randomized intervals. */
public final class AutoClicker extends Module {
    private final BoolSetting holdAttack = add(new BoolSetting("Hold attack", true));
    private final BoolSetting jitter = add(new BoolSetting("Jitter", true));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар"));
    private final zombie.client.module.setting.NumberSetting minCps =
            add(new zombie.client.module.setting.NumberSetting("Min CPS", 9, 1, 20, 1));
    private final zombie.client.module.setting.NumberSetting maxCps =
            add(new zombie.client.module.setting.NumberSetting("Max CPS", 13, 1, 20, 1));

    private long nextClickAt;

    public AutoClicker() {
        super("AutoClicker", "Clicks at a humanized rate with randomized intervals", Category.COMBAT);
    }

    @Override
    public void onTickStart() {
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
        nextClickAt = now + zombie.client.util.Clicks.intervalMs(
                minCps.getInt(), maxCps.getInt(),
                Anticheat.clickChaos(bypass.get()) * (jitter.enabled() ? 1.0 : 0.35));
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity target && target.isAlive()
                && target != player && !Friends.protects(target)) {
            // no extra look packet — and the hit is gated on the ray this tick's movement packet
            // will actually carry: the server judges the attack against exactly that packet
            float[] packetLook = zombie.client.util.Rotations.lookThisTick();
            if (zombie.client.util.CombatRay.hitsBox(player.getEyePos(), packetLook[0], packetLook[1],
                    target.getBoundingBox(), 0.1)) {
                client.interactionManager.attackEntity(player, target);
            }
        }
        player.swingHand(Hand.MAIN_HAND);
    }
}

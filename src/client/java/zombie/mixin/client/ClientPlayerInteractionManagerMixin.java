package zombie.mixin.client;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.hud.HudEvents;

/** Melee hits feed the island, the effects and the FakePlayer dummy. */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void zombie$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        HudEvents.onAttack(target);
        zombie.client.render.fx.FxEvents.onAttack(target);
        // hits on the FakePlayer dummy stay on the client: the server has never heard of that entity id
        if (zombie.client.module.impl.combat.FakePlayer.attack(player, target)) {
            ci.cancel();
        }
    }
}

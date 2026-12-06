package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.hud.HudEvents;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Reports melee hits so the island can show the current target. */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void aquamarine$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        HudEvents.onAttack(target);
    }
}

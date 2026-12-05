package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.util.FriendManager;
import aquamarine.aquamarine2.client.util.I18nClient;
import aquamarine.aquamarine2.client.util.TpsTracker;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void aquamarine$onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        Aquamarine2Client app = Aquamarine2Client.INSTANCE;
        if (app == null || target == null) return;

        if (app.modules().noFriendHit.isEnabled() && target instanceof PlayerEntity pe) {
            String name = pe.getName().getString();
            if (FriendManager.isFriend(name)) {
                NotificationManager.INSTANCE.pushInfo(
                        app.modules().noFriendHit.name(),
                        I18nClient.tr("Удар по другу заблокирован: " + name, "Blocked hit on friend: " + name)
                );
                ci.cancel();
                return;
            }
        }

        app.hud().targetHud.recordAttackedEntity(target);
        app.modules().sprintReset.notifyAttack();
        app.modules().hitFeedback.onAttackLanded();
        TpsTracker.recordHit();
    }
}

package zombie.mixin.client.aqua;

import zombie.client.aqua.hud.CooldownTracker;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemCooldownManager.class)
public abstract class ItemCooldownManagerMixin {
    @Inject(method = "set(Lnet/minecraft/util/Identifier;I)V", at = @At("TAIL"))
    private void aquamarine$onSetCooldown(Identifier groupId, int duration, CallbackInfo ci) {
        CooldownTracker.onCooldownSet((ItemCooldownManager) (Object) this, groupId, duration);
    }

    @Inject(method = "remove(Lnet/minecraft/util/Identifier;)V", at = @At("TAIL"))
    private void aquamarine$onRemoveCooldown(Identifier groupId, CallbackInfo ci) {
        CooldownTracker.onCooldownRemoved((ItemCooldownManager) (Object) this, groupId);
    }
}

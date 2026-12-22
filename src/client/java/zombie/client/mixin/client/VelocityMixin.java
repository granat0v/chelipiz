package zombie.client.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import zombie.client.module.impl.combat.Velocity;

/**
 * Масштабирует силу отбрасывания для локального игрока (модуль Velocity).
 */
@Mixin(LivingEntity.class)
public class VelocityMixin {

    @ModifyVariable(method = "takeKnockback", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private double aqua$scaleKnockback(double strength) {
        Velocity velocity = Velocity.get();
        if (velocity == null || !velocity.isEnabled()) {
            return strength;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || (Object) this != client.player) {
            return strength;
        }
        return strength * velocity.knockbackScale();
    }
}

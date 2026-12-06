package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Velocity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Optional;
import java.util.function.Consumer;

/** Velocity: scales the knockback packets aimed at the local player. */
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    @Redirect(method = "onEntityVelocityUpdate", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/Entity;setVelocityClient(Lnet/minecraft/util/math/Vec3d;)V"))
    private void aquamarine$velocity(Entity entity, Vec3d velocity) {
        Velocity module = Velocity.active();
        if (module != null && entity == MinecraftClient.getInstance().player) {
            entity.setVelocityClient(module.blend(entity.getVelocity(), velocity));
            return;
        }
        entity.setVelocityClient(velocity);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Redirect(method = "onExplosion", at = @At(value = "INVOKE",
            target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V"))
    private void aquamarine$explosion(Optional knockback, Consumer action) {
        Velocity module = Velocity.active();
        if (module != null && knockback.isPresent() && knockback.get() instanceof Vec3d push) {
            action.accept(module.scale(push));
            return;
        }
        knockback.ifPresent(action);
    }
}

package zombie.mixin.client;

import zombie.client.module.impl.Velocity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Optional;
import java.util.function.Consumer;

/** Velocity: scales the knockback packets aimed at the local player. */
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    /** Client commands ({@code .friends ...}) never leave the client. */
    @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
    private void zombie$clientCommands(String content, org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        if (zombie.client.command.CommandManager.handle(content)) {
            ci.cancel();
        }
    }

    @Redirect(method = "onEntityVelocityUpdate", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/Entity;setVelocityClient(Lnet/minecraft/util/math/Vec3d;)V"))
    private void zombie$velocity(Entity entity, Vec3d velocity) {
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
    private void zombie$explosion(Optional knockback, Consumer action) {
        Velocity module = Velocity.active();
        if (module != null && knockback.isPresent() && knockback.get() instanceof Vec3d push) {
            action.accept(module.scale(push));
            return;
        }
        knockback.ifPresent(action);
    }

    /**
     * Totem pops and deaths (TotemPops). {@code onEntityStatus} first runs on the network thread, where
     * {@code forceMainThread} re-schedules it and throws, so TAIL is only reached once, on the client thread.
     */
    @Inject(method = "onEntityStatus", at = @At("TAIL"))
    private void zombie$entityStatus(net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket packet,
                                         org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null) {
            return;
        }
        Entity entity = packet.getEntity(mc.world);
        if (entity == null) {
            return;
        }
        if (packet.getStatus() == 35) {
            zombie.client.combat.TotemPops.onPop(entity);
        } else if (packet.getStatus() == 3) {
            zombie.client.combat.TotemPops.onDeath(entity);
        }
    }

    /** Explosions hurt the FakePlayer dummy too. */
    @Inject(method = "onExplosion", at = @At("TAIL"))
    private void zombie$fakeExplosion(net.minecraft.network.packet.s2c.play.ExplosionS2CPacket packet,
                                          org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        zombie.client.module.impl.combat.FakePlayer.onExplosion(packet.center(), packet.radius());
    }
}

package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;

/** Client commands, totem pops (TotemPops) and the explosion hook for the FakePlayer dummy. */
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    /** Client commands ({@code .friends ...}) never leave the client. */
    @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
    private void zombie$clientCommands(String content, org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        if (zombie.client.command.CommandManager.handle(content)) {
            ci.cancel();
        }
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

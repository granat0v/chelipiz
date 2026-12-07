package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.render.FuckTrash;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** FuckTrash "Fewer particles": only the chosen share of vanilla particles is ever created. */
@Mixin(ParticleManager.class)
public abstract class FxFuckTrashParticleMixin {
    @Inject(method = "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$thin(ParticleEffect parameters, double x, double y, double z,
                                 double velocityX, double velocityY, double velocityZ,
                                 CallbackInfoReturnable<Particle> cir) {
        if (FuckTrash.dropParticle()) {
            cir.setReturnValue(null);
        }
    }

    /** Particle effects "From totem": the vanilla totem fountain is replaced by ours. */
    @Inject(method = "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;I)V",
            at = @At("HEAD"), cancellable = true)
    private void aquamarine$totem(net.minecraft.entity.Entity entity, ParticleEffect parameters, int maxAge,
                                  CallbackInfo ci) {
        if (parameters.getType() == net.minecraft.particle.ParticleTypes.TOTEM_OF_UNDYING
                && aquamarine.aquamarine2.client.module.impl.visual.Particles.hidesVanillaTotem()) {
            ci.cancel();
        }
    }

    /** Block breaking / hit particles are added as ready particles. */
    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V", at = @At("HEAD"), cancellable = true)
    private void aquamarine$thinReady(Particle particle, CallbackInfo ci) {
        if (FuckTrash.dropParticle()) {
            ci.cancel();
        }
    }
}

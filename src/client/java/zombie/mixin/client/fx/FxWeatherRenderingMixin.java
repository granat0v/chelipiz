package zombie.mixin.client.fx;

import zombie.client.module.impl.render.FuckTrash;
import zombie.client.module.impl.visual.WeatherFx;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hides vanilla rain/snow sheets (for 3D rain or FuckTrash weather removal) and weather particles/sounds. */
@Mixin(WeatherRendering.class)
public abstract class FxWeatherRenderingMixin {
    @Inject(method = "renderPrecipitation", at = @At("HEAD"), cancellable = true)
    private void zombie$hide(VertexConsumerProvider vertexConsumers, Vec3d pos, WeatherRenderState state,
                                 CallbackInfo ci) {
        if (WeatherFx.replacesVanilla() || FuckTrash.hideVanillaWeather()) {
            ci.cancel();
        }
    }

    @Inject(method = "addParticlesAndSound", at = @At("HEAD"), cancellable = true)
    private void zombie$hideParticlesAndSound(ClientWorld world, Camera camera, int ticks,
                                              ParticlesMode particlesMode, int radius, CallbackInfo ci) {
        if (FuckTrash.hideVanillaWeather() || WeatherFx.suppressVanillaParticles()) {
            // No Minecraft water splash particles: our ballistic 3D droplets own every impact instead
            ci.cancel();
        }
    }
}

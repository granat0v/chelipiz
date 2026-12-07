package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.WeatherFx;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Particle effects "3D rain": the flat vanilla rain and snow sheets give way to our 3D drops. */
@Mixin(WeatherRendering.class)
public abstract class FxWeatherRenderingMixin {
    @Inject(method = "renderPrecipitation", at = @At("HEAD"), cancellable = true)
    private void aquamarine$hide(VertexConsumerProvider vertexConsumers, Vec3d pos, WeatherRenderState state,
                                 CallbackInfo ci) {
        if (WeatherFx.replacesVanilla()) {
            ci.cancel();
        }
    }
}

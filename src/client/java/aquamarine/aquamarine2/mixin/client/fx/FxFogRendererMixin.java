package aquamarine.aquamarine2.mixin.client.fx;

import aquamarine.aquamarine2.client.module.impl.visual.CustomFog;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.ByteBuffer;

/** CustomFog: colour and distance of the world fog, written where the fog uniform buffer is filled. */
@Mixin(FogRenderer.class)
public abstract class FxFogRendererMixin {
    private static final String WRITE = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    @Inject(method = WRITE, at = @At("HEAD"))
    private void aquamarine$fogColor(ByteBuffer buffer, int pos, Vector4f color, float environmentalStart,
                                     float environmentalEnd, float renderDistanceStart, float renderDistanceEnd,
                                     float skyEnd, float cloudEnd, CallbackInfo ci) {
        aquamarine.aquamarine2.client.render.fx.NightSkyPass.captureFog(environmentalEnd);
        CustomFog module = CustomFog.active();
        if (module != null && renderDistanceEnd < 1.0e30f) {
            module.tint(color);
        }
    }

    /** FuckTrash: weather / biome haze and the liquid fog pushed out of sight. */
    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float aquamarine$envStart(float value) {
        return aquamarine.aquamarine2.client.module.impl.render.FuckTrash.environmentalFog(value);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float aquamarine$envEnd(float value) {
        return aquamarine.aquamarine2.client.module.impl.render.FuckTrash.environmentalFog(value);
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private float aquamarine$fogStart(float value) {
        CustomFog module = CustomFog.active();
        return aquamarine.aquamarine2.client.module.impl.render.FuckTrash.distanceFog(module == null ? value : module.start(value));
    }

    @ModifyVariable(method = WRITE, at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float aquamarine$fogEnd(float value) {
        CustomFog module = CustomFog.active();
        return aquamarine.aquamarine2.client.module.impl.render.FuckTrash.distanceFog(module == null ? value : module.end(value));
    }
}
